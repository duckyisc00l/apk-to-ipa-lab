"""Finds the places in a library's unwind tables (.eh_frame and the C++ exception tables it points to) that hold
pc-relative offsets from read-only data to writable data. On Android the two sit a fixed distance apart; after
translation they live in different Mach-O segments, so each such offset is re-emitted as `.long target - .`.
These are the personality routine pointer in each CIE and the catch-type (typeinfo) entries of each LSDA."""
import struct

PT_GNU_EH_FRAME = 0x6474E550


class Reader:
    def __init__(self, e, va):
        self.e, self.va = e, va

    def u8(self):
        v = self.e.read(self.va, 1)[0]
        self.va += 1
        return v

    def fixed(self, fmt, n):
        v = struct.unpack("<" + fmt, self.e.read(self.va, n))[0]
        self.va += n
        return v

    def uleb(self):
        r = s = 0
        while True:
            b = self.u8()
            r |= (b & 0x7F) << s
            s += 7
            if b < 0x80:
                return r

    def sleb(self):
        r = s = 0
        while True:
            b = self.u8()
            r |= (b & 0x7F) << s
            s += 7
            if b < 0x80:
                return r - (1 << s) if b & 0x40 else r

    def enc(self, enc):
        """read a DW_EH_PE-encoded value; returns (field_va, raw, size, absolute value or None)"""
        if enc == 0xFF:
            return None
        at = self.va
        fmt = enc & 0x0F
        if fmt == 0x00:
            raw, size = self.fixed("Q", 8), 8
        elif fmt == 0x01:
            raw, size = self.uleb(), 0
        elif fmt == 0x02:
            raw, size = self.fixed("H", 2), 2
        elif fmt == 0x03:
            raw, size = self.fixed("I", 4), 4
        elif fmt == 0x04:
            raw, size = self.fixed("Q", 8), 8
        elif fmt == 0x09:
            raw, size = self.sleb(), 0
        elif fmt == 0x0A:
            raw, size = self.fixed("h", 2), 2
        elif fmt == 0x0B:
            raw, size = self.fixed("i", 4), 4
        elif fmt == 0x0C:
            raw, size = self.fixed("q", 8), 8
        else:
            raise ValueError(f"pointer encoding {enc:#x}")
        val = at + raw if (enc & 0x70) == 0x10 else (raw if (enc & 0x70) == 0 else None)
        return at, raw, size, val


def eh_frame_range(e):
    for p in e.phdrs:
        if p["type"] == PT_GNU_EH_FRAME:
            r = Reader(e, p["vaddr"])
            r.u8()
            ptr_enc = r.u8()
            r.u8(); r.u8()
            _, _, _, v = r.enc(ptr_enc)
            return v
    for s in e.sections:
        if s.get("name") == ".eh_frame":
            return s["addr"]
    return None


def fixups(e, rw_lo, rw_hi):
    """list of (field_va, size, target_va) for pc-relative fields in read-only unwind data that point into [rw_lo, rw_hi)"""
    start = eh_frame_range(e)
    out, seen_lsda = [], set()
    if start is None:
        return out, 0

    def keep(f, enc):
        if f is None:
            return
        at, raw, size, val = f
        if (enc & 0x70) == 0x10 and val is not None and rw_lo <= val < rw_hi and size in (4, 8):
            out.append((at, size, val))

    cies, va, nfde = {}, start, 0
    while True:
        r = Reader(e, va)
        try:
            length = r.fixed("I", 4)
        except Exception:
            break
        if length == 0:
            break
        if length == 0xFFFFFFFF:
            break   # 64-bit DWARF: not produced by the NDK
        body, nxt = r.va, r.va + length
        cie_id = r.fixed("I", 4)
        if cie_id == 0:   # CIE
            r.u8()
            aug = b""
            while True:
                c = r.u8()
                if c == 0:
                    break
                aug += bytes([c])
            r.uleb(); r.sleb()
            r.uleb()   # return address register (version 1 uses a byte; NDK emits version 1 with a byte < 0x80)
            info = {"fde_enc": 0, "lsda_enc": 0xFF}
            if aug.startswith(b"z"):
                r.uleb()
                for ch in aug[1:]:
                    if ch == ord("R"):
                        info["fde_enc"] = r.u8()
                    elif ch == ord("L"):
                        info["lsda_enc"] = r.u8()
                    elif ch == ord("P"):
                        penc = r.u8()
                        keep(r.enc(penc), penc)
                    elif ch in (ord("S"), ord("B")):
                        pass
            cies[va] = info
        else:             # FDE
            cie = cies.get(body - cie_id)
            if cie:
                nfde += 1
                r.enc(cie["fde_enc"]); r.enc(cie["fde_enc"] & 0x0F)
                if cie["lsda_enc"] != 0xFF:
                    r.uleb()
                    f = r.enc(cie["lsda_enc"])
                    if f and f[3] and f[3] not in seen_lsda:
                        seen_lsda.add(f[3])
                        try:
                            lsda(e, f[3], keep)
                        except Exception:
                            pass
        va = nxt
    return out, nfde


def lsda(e, va, keep):
    r = Reader(e, va)
    lp_enc = r.u8()
    if lp_enc != 0xFF:
        r.enc(lp_enc)
    tt_enc = r.u8()
    if tt_enc == 0xFF:
        return
    tt_off = r.uleb()
    tt_base = r.va + tt_off
    cs_enc = r.u8()
    cs_len = r.uleb()
    cs_end = r.va + cs_len
    action_offs = []
    while r.va < cs_end:
        r.enc(cs_enc); r.enc(cs_enc); r.enc(cs_enc)
        a = r.uleb()
        if a:
            action_offs.append(a)
    actions_start = r.va
    # follow each call site's chain of action records to find the highest catch-type index
    max_type, done = 0, set()
    for a in action_offs:
        a_va = actions_start + a - 1
        for _ in range(256):
            if a_va in done:
                break
            done.add(a_va)
            ar = Reader(e, a_va)
            filt = ar.sleb()
            nxt_at = ar.va
            nxt = ar.sleb()
            if filt > 0:
                max_type = max(max_type, filt)
            if nxt == 0:
                break
            a_va = nxt_at + nxt
    size = {0x00: 8, 0x03: 4, 0x04: 8, 0x0B: 4, 0x0C: 8}.get(tt_enc & 0x0F)
    if not size:
        return
    for i in range(1, max_type + 1):
        tr = Reader(e, tt_base - i * size)
        keep(tr.enc(tt_enc), tt_enc)
