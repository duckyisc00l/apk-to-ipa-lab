"""lx: link an app's Android arm64 libraries (.so) into an iPhone app at build time, no JIT.

The machine code is already arm64, so it is kept byte for byte. What changes is everything around it:
  * Each library's read-only part (code + constants) goes into __TEXT, its writable part (GOT, data, bss) into
    __DATA. Code that reaches its data with ADRP gets that ADRP re-aimed by the assembler (the low 12 bits stay
    right because both parts keep their 4 KB page offsets).
  * Every dynamic relocation becomes a pointer the iPhone's own loader (dyld) fills in: inside a library, to
    another translated library (ELF symbol lookup order kept), or to the "shim" that stands in for Android's
    libc/liblog/libandroid/... on iOS. Nothing is patched at run time.
  * Thread pointer reads (mrs xN, tpidr_el0: stack protector and thread-locals) jump to a tiny stub that returns
    an Android-style thread block kept in an iOS thread-local; the stack-guard pattern becomes two plain loads.
  * Thread-local variables get one static layout for the whole app (TLSDESC answered without a call).
Output: one assembly file (+ the raw images it includes) for clang, and a report of anything it could not keep.

Usage: python3 -I translate.py OUTDIR --shim-names FILE [--passthrough FILE] lib1.so [lib2.so ...]
"""
import argparse, os, re, struct, sys, json
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from ehfix import fixups as eh_fixups
from elf import Elf, R, RNAME, PF_W, PF_X  # noqa: E402

GUARD = 0x5ADC0FFEE15CA7E5   # stack canary: any constant works, it only has to match itself
PAGE = 4096


def page(x):
    return x & ~(PAGE - 1)


def objdump_tool():
    """an LLVM objdump (Linux: llvm-objdump; Mac: objdump or xcrun objdump), or None"""
    import shutil, subprocess
    import glob
    versioned = sorted(glob.glob("/usr/bin/llvm-objdump-*") + glob.glob("/usr/lib/llvm-*/bin/llvm-objdump"), reverse=True)
    for cmd in [["llvm-objdump"]] + [[v] for v in versioned] + [["objdump"], ["xcrun", "objdump"]]:
        if not shutil.which(cmd[0]):
            continue
        try:
            v = subprocess.run(cmd + ["--version"], capture_output=True, text=True, timeout=30).stdout
        except Exception:
            continue
        if "LLVM" in v:
            return cmd
    return None


X18 = re.compile(r"\b[xw]18\b")


def x18_uses(path, ranges):
    """(address, mnemonic, operands) of every instruction that names x18 or w18, from an LLVM disassembly.
    Apple's kernel clears x18 (the platform register) whenever a thread is switched out, so old Android code that
    used it as a scratch register (GCC did) loses its value at random: each such instruction is moved to a stub
    that keeps x18 in a per-thread slot instead."""
    import subprocess
    tool = objdump_tool()
    if not tool:
        return None
    # read the disassembly as it comes, line by line: kept whole, a 60 MB library's (Unity's il2cpp) took about 3 GB
    # and LibreOffice's 181 MB one about 9, which starved a 7 GB Apple-chip runner until it dropped off (Dec 21)
    res = []
    try:
        proc = subprocess.Popen(tool + ["-d", "--no-show-raw-insn", path], stdout=subprocess.PIPE, stderr=subprocess.DEVNULL,
                                text=True, bufsize=1 << 20)
    except Exception:
        return None
    for line in proc.stdout:
        if "18" not in line:
            continue
        m = re.match(r"\s*([0-9a-f]+):\s+([a-z][\w.]*)\s*(.*)$", line)
        if not m:
            continue
        ops = re.sub(r"\s*(//|;).*$", "", m.group(3)).strip()
        if not X18.search(ops):
            continue
        a = int(m.group(1), 16)
        if any(lo <= a < hi for lo, hi in ranges):
            res.append((a, m.group(2), ops))
    try:
        proc.wait(timeout=1800)
    except Exception:
        proc.kill()
        return None
    return res


def tp_stub(lab, n, back):
    """replaces one read of the thread pointer: x<n> = this thread's Android-style tp; ___lx_tp is reached by
    address, because the stub sits beside its library's code, which can be far from __lx_stubs"""
    return [f"{lab}:", "  sub sp, sp, #64", "  stp x0, x1, [sp]", "  stp x16, x17, [sp, #16]", "  stp x30, x2, [sp, #32]",
            "  mrs x2, nzcv", "  str x2, [sp, #48]", "  adrp x0, ___lx_tp@PAGE", "  add x0, x0, ___lx_tp@PAGEOFF", "  blr x0",
            "  str x0, [sp, #56]", "  ldr x2, [sp, #48]", "  msr nzcv, x2",
            "  ldp x0, x1, [sp]", "  ldp x16, x17, [sp, #16]", "  ldp x30, x2, [sp, #32]", f"  ldr x{n}, [sp, #56]",
            "  add sp, sp, #64", f"  b {back}"]


NEWER = re.compile(r"(irg|gmi|addg|subg|subps?|stz?2?g|stgp|ldgm?|stz?gm|cpyf?[pme][a-z]*|setg?[pme][a-z]*|ldtp|sttp|"
                   r"ldt(add|clr|set|swp)[a-z]*|stt(add|clr|set)[a-z]*|ldclrp[a-z]*|ldsetp[a-z]*|swpp[a-z]*|ldiapp|stilp|"
                   r"rcw[a-z]*|gcs[a-z]*)$")


def clang_rejects(L, xu, patches, lit_stubs, psize):
    """the x18 sites whose stub clang won't assemble for iOS (Unreal 5 has Armv9 paths chosen at run time: MTE,
    MOPS, LSUI, CMPBR...): all stubs assembled once in a scratch file, and the sites with an error left alone"""
    import shutil, subprocess, tempfile
    cc = os.environ.get("LX_CLANG") or shutil.which("clang")
    if not cc:
        return set()
    out, owner = [".text"], {}
    lab_of = lambda v: f"{L.tag}_r{v:x}" if v < L.text_end else (f"{L.tag}_dp{v - L.rw_floor:x}" if L.rw_floor <= v < L.rw_end + PAGE else None)
    for pc, mnem, ops in xu:
        prev = patches.get(pc)
        if prev and len(prev) == 1 and prev[0].startswith("b L"):
            slab = prev[0][2:]
            st = next((t for t in lit_stubs if t[0] == f"{slab}:"), None)
            r = x18_stub(slab, "Lback", mnem, ops, L.tag, set(), lines=st[1:-1]) if st else None
        elif pc in psize:
            r = None
        else:
            r = x18_stub(f"Lx{pc:x}", "Lback", mnem, ops, L.tag, set(), lines=prev, addr=lab_of)
        if isinstance(r, list):
            for x in r:
                out.append(x if not x.startswith("1:") else x)
                owner[len(out)] = pc
    out.append("Lback: ret")
    with tempfile.TemporaryDirectory() as d:
        f = os.path.join(d, "x18check.s")
        open(f, "w").write("\n".join(out) + "\n")
        p = subprocess.run([cc, "-target", "arm64-apple-ios14.0", "-c", f, "-o", os.path.join(d, "x.o"), "-ferror-limit=0"],
                           capture_output=True, text=True)
    bad = set()
    for m in re.finditer(r"x18check\.s:(\d+):\d+: error", p.stderr):
        if int(m.group(1)) in owner:
            bad.add(owner[int(m.group(1))])
    return bad


def x18_stub(lab, back, mnem, ops, tag, rets, lines=None, addr=None):
    """the stub for one x18 instruction (or the lines that replace it), or a reason it can't be done"""
    n = lambda r: re.compile(rf"\b[xw]{r}\b")
    used = {r for r in range(31) if n(r).search(ops + " " + " ".join(lines or []))}
    tls = ["  mrs x17, tpidrro_el0", "  and x17, x17, #0xfffffffffffffff8", "  adrp x16, ___lx_x18off@PAGE",
           "  ldr x16, [x16, ___lx_x18off@PAGEOFF]", "  ldr x16, [x17, x16]"]
    if mnem in ("br", "blr", "ret", "braaz", "blraaz"):   # a jump through x18: x16/x17 are free at any call or jump
        return [f"{lab}:"] + tls + [f"  {mnem} x16"] + ([f"  b {back}"] if mnem.startswith("bl") else [])
    if re.search(r"\b[zp]\d+(\.[bhsdq]|/[zm])|\bza\b|\bzt0\b", ops + " " + " ".join(lines or [])):
        # SVE or SME (OpenSSL's ChaCha/Poly paths, chosen at run time): Apple's assembler takes neither, and Apple's
        # chips run neither, so the code is never reached there; left as it was rather than failing the whole library
        return "SVE/SME, never run on Apple chips"
    if NEWER.match(mnem) or any(NEWER.match(x.split()[0]) for x in (lines or []) if x.strip() and not x.strip().endswith(":")):
        # memory tagging, memory-copy (MOPS), unprivileged atomics and 128-bit atomics: chosen at run time by the
        # library (Unreal's memcpy), never on Apple chips, and clang won't assemble them for iOS
        return "newer Arm extension, never run on Apple chips"
    if re.match(r"sp\b|wsp\b", ops) or re.search(r"\[sp[^\]]*\]!|\[sp\],", ops):
        return "it moves the stack pointer"
    free = [r for r in range(9, 16) if r not in used]
    if len(free) < 2:
        return "no free scratch register"
    S, T = free[0], free[1]
    sub = lambda t: re.sub(r"\bx18\b", f"x{S}", re.sub(r"\bw18\b", f"w{S}", t))
    load = [f"  stp x{S}, x{T}, [sp, #-128]", f"  mrs x{T}, tpidrro_el0", f"  and x{T}, x{T}, #0xfffffffffffffff8",
            f"  adrp x{S}, ___lx_x18off@PAGE", f"  ldr x{S}, [x{S}, ___lx_x18off@PAGEOFF]", f"  add x{T}, x{T}, x{S}",
            f"  ldr x{S}, [x{T}]"]
    done = [f"  str x{S}, [x{T}]", f"  ldp x{S}, x{T}, [sp, #-128]"]
    if lines is not None:   # already rewritten by an earlier pass (ADRP re-aimed, literal load)
        return [f"{lab}:"] + load + ["  " + sub(x.strip()) for x in lines] + done + [f"  b {back}"]
    if mnem in ("cbz", "cbnz", "tbz", "tbnz"):
        m = re.match(r"(.*?),?\s*(?:0x)?([0-9a-f]+)\s*(<.*>)?$", ops)
        if not m:
            return "branch target not read"
        tgt = int(m.group(2), 16)
        rets.add(tgt)
        return ([f"{lab}:"] + load + [f"  {mnem} {sub(m.group(1).rstrip(','))}, 1f"] + done + [f"  b {back}"] +
                ["1:"] + done + [f"  b {tag}_r{tgt:x}"])
    m = re.match(r"([xw]18),\s*(?:#)?(?:0x)?([0-9a-f]+)\s*(<.*>)?$", ops)
    if mnem in ("adr", "adrp", "ldr", "ldrsw") and m and addr:   # pc-relative into x18: worked out from the label
        e, w = addr(int(m.group(2), 16)), m.group(1)[0]
        if e is None:
            return "pc-relative outside the library"
        body = {"adrp": [f"  adrp x{S}, {e}@PAGE"], "adr": [f"  adrp x{S}, {e}@PAGE", f"  add x{S}, x{S}, {e}@PAGEOFF"],
                # a literal load only needs its target 4-byte aligned, but ldr's page offset needs it aligned to the
                # load's size (Unreal 5: "fixup error ... not 8-byte aligned"): add the offset, then load from [x]
                "ldr": [f"  adrp x{S}, {e}@PAGE", f"  add x{S}, x{S}, {e}@PAGEOFF", f"  ldr {w}{S}, [x{S}]"],
                "ldrsw": [f"  adrp x{S}, {e}@PAGE", f"  add x{S}, x{S}, {e}@PAGEOFF", f"  ldrsw x{S}, [x{S}]"]}[mnem]
        return [f"{lab}:"] + load + body + done + [f"  b {back}"]
    if mnem in ("adr", "adrp", "ldr", "ldrsw", "prfm") and re.search(r"#?-?0x[0-9a-f]+\s*<|^\S+,\s*(#)?0x[0-9a-f]+$", ops):
        return "pc-relative"
    return [f"{lab}:"] + load + [f"  {mnem} {sub(ops)}"] + done + [f"  b {back}"]


class Lib:
    def __init__(self, idx, path):
        self.i, self.path = idx, path
        self.e = Elf(path)
        self.name = os.path.basename(path)
        self.tag = f"lx{idx}"
        loads = self.e.loads
        ro = [p for p in loads if not p["flags"] & PF_W]
        rw = [p for p in loads if p["flags"] & PF_W]
        if not ro:
            raise ValueError(f"{self.name}: no read-only segment")
        self.text_end = max(p["vaddr"] + p["memsz"] for p in ro)
        if rw:
            if min(p["vaddr"] for p in rw) < self.text_end:
                raise ValueError(f"{self.name}: writable segment before code (unusual layout)")
            self.rw_floor = page(min(p["vaddr"] for p in rw))
            if self.rw_floor < self.text_end:
                raise ValueError(f"{self.name}: code and data share a 4 KB page")
            self.rw_end = max(p["vaddr"] + p["memsz"] for p in rw)
        else:
            self.rw_floor = self.rw_end = (self.text_end + PAGE - 1) & ~(PAGE - 1)
        # scan only code: executable sections when the library still has a section table (old linkers put read-only
        # data such as .rodata and .eh_frame in the executable segment, and data must not be decoded as instructions)
        xs = [(s["addr"], s["addr"] + s["size"]) for s in self.e.sections if s["flags"] & 4 and s["type"] == 1 and s["addr"]]
        self.exec_ranges = xs or [(p["vaddr"], p["vaddr"] + p["filesz"]) for p in loads if p["flags"] & PF_X]
        self.exec_ranges = [((lo + 3) & ~3, hi & ~3) for lo, hi in self.exec_ranges]
        self.notes = []
        self.tls_off = None

    def addr(self, va):
        """assembler expression for this library's ELF virtual address va"""
        if va >= self.rw_floor:
            return f"{self.tag}_d+{va - self.rw_floor}"
        return f"{self.tag}_t+{va}"



CHUNK = 1 << 16
ESC = [chr(b) if 32 <= b < 127 and b not in (34, 92) else f"\\{b:03o}" for b in range(256)]


def write_chunks(path, image):
    """the image as 64 KB files for the long runs between patches. The assembler reads the whole file into memory
    for every .incbin and keeps it to the end: Unreal's 194 MB of code with a million patches ran out of memory
    and address space (Dec 22). Each piece has one spare byte at the end (a file of whole pages is copied, not mapped)."""
    for i in range(0, max(len(image), 1), CHUNK):
        open(f"{path}.{i // CHUNK}", "wb").write(bytes(image[i:i + CHUNK]) + b"\0")


def incbin(asm, path, image, cur, end):
    """bytes cur..end of image: a run under 16 KB written out as a string (cheap for the assembler), a longer one
    from the 64 KB pieces"""
    if end - cur < (16 << 10):
        for a in range(cur, end, 4096):
            asm.append('.ascii "' + "".join(map(ESC.__getitem__, image[a:min(end, a + 4096)])) + '"')
        return
    base = os.path.basename(path)
    while cur < end:
        ce = min(end, (cur // CHUNK + 1) * CHUNK)
        asm.append(f'.incbin "{base}.{cur // CHUNK}", {cur % CHUNK}, {ce - cur}')
        cur = ce


def mangle(lib, name):
    return "_" + lib.tag + "_" + re.sub(r"[^A-Za-z0-9_]", lambda m: f"${ord(m.group()):02x}", name)


# ---------- native methods the Java side declares (for Java_* exports: their stack arguments) ----------
def jni_mangle(s):
    out = []
    for ch in s:
        if ch == "/": out.append("_")
        elif ch == "_": out.append("_1")
        elif ch == ";": out.append("_2")
        elif ch == "[": out.append("_3")
        elif ch.isascii() and ch.isalnum(): out.append(ch)
        else: out.append(f"_0{ord(ch):04x}")
    return "".join(out)


def class_natives(data):
    """(class name, method name, descriptor) for each native method in one .class file"""
    if data[:4] != b"\xca\xfe\xba\xbe":
        return []
    n, off, cp = struct.unpack_from(">H", data, 8)[0], 10, [None]
    i = 1
    while i < n:
        t = data[off]
        if t == 1:
            ln = struct.unpack_from(">H", data, off + 1)[0]
            cp.append(data[off + 3:off + 3 + ln].decode("utf-8", "replace")); off += 3 + ln
        elif t in (7, 8, 16, 19, 20):
            cp.append(struct.unpack_from(">H", data, off + 1)[0]); off += 3
        elif t == 15:
            cp.append(None); off += 4
        elif t in (3, 4, 9, 10, 11, 12, 17, 18):
            cp.append(None); off += 5
        elif t in (5, 6):
            cp += [None, None]; off += 9; i += 1
        else:
            return []
        i += 1
    this = cp[cp[struct.unpack_from(">H", data, off + 2)[0]]]
    off += 6
    nif = struct.unpack_from(">H", data, off)[0]; off += 2 + 2 * nif
    def members(off, want):
        cnt = struct.unpack_from(">H", data, off)[0]; off += 2; got = []
        for _ in range(cnt):
            acc, ni, di, na = struct.unpack_from(">HHHH", data, off); off += 8
            for _ in range(na):
                off += 6 + struct.unpack_from(">I", data, off + 2)[0]
            if want and acc & 0x100:
                got.append((this, cp[ni], cp[di]))
        return off, got
    off, _ = members(off, False)
    _, got = members(off, True)
    return got


def stack_plan(desc):
    """the plan ___lxj_native_repack follows (lx_jni.c plan_for), or None when nothing needs moving"""
    if not desc.startswith("("):
        return None
    p, ngr, nfp, t = 1, 2, 0, []
    while p < len(desc) and desc[p] != ")":
        q = p
        while desc[q] == "[": q += 1
        q = desc.index(";", q) + 1 if desc[q] == "L" else q + 1
        c = "L" if desc[p] in "[L" else desc[p]
        p = q
        fp = c in "FD"
        if (nfp if fp else ngr) < 8:
            if fp: nfp += 1
            else: ngr += 1
            continue
        t.append(c)
    ret = desc[p + 1] if p + 1 < len(desc) else "V"
    if not any(c not in "JDL" for c in t) and ret not in "ZBCS":
        return None
    return ret, "".join(t)


def java_plans(jar):
    """Java_<class>_<method>[__<args>] -> plan, for every native method in the app's jar that needs one"""
    plans = {}
    if not jar or not os.path.isfile(jar):
        return plans
    import zipfile
    with zipfile.ZipFile(jar) as z:
        for nm in z.namelist():
            if not nm.endswith(".class"):
                continue
            try:
                found = class_natives(z.read(nm))
            except (struct.error, IndexError, ValueError, TypeError):
                continue
            for cls, meth, desc in found:
                pl = stack_plan(desc)
                if pl:
                    short = "Java_" + jni_mangle(cls) + "_" + jni_mangle(meth)
                    plans.setdefault(short, pl)
                    plans[short + "__" + jni_mangle(desc[1:desc.index(")")])] = pl
    return plans


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("out")
    ap.add_argument("--shim-names", required=True, help="names the shim implements (one per line)")
    ap.add_argument("--passthrough", help="names safe to bind straight to iOS libc (one per line)")
    ap.add_argument("--jar", help="the app's classes (native method signatures for Java_* exports)")
    ap.add_argument("libs", nargs="*")   # none: only the 32-bit libraries (ci/natives/a32) use the shim
    a = ap.parse_args()
    os.makedirs(a.out, exist_ok=True)
    shim = {l.strip() for l in open(a.shim_names) if l.strip() and not l.startswith("#")}
    passthrough = {l.strip() for l in open(a.passthrough) if l.strip() and not l.startswith("#")} if a.passthrough else set()
    # apps also ship files named lib*.so that aren't libraries (a zip of Python modules, a program run with exec):
    # those are left out with a note, as Android's loader would never load them either
    keep, skipped = [], []
    for p in a.libs:
        try:
            with open(p, "rb") as f:
                head = f.read(64)
            if head[:4] != b"\x7fELF" or head[4] != 2 or head[5] != 1 or struct.unpack_from("<H", head, 16)[0] != 3:
                skipped.append((p, "not an arm64 shared library"))
                continue
            if any(ph["type"] == 3 for ph in Elf(p).phdrs):   # PT_INTERP: a program the app runs with exec
                skipped.append((p, "a program, not a library; iPhone apps can't start other programs"))
                continue
            keep.append(p)
        except ValueError as e:
            skipped.append((p, str(e).split(": ", 1)[-1]))
    for p, why in skipped:
        print(f"lx: left out {os.path.basename(p)} ({why})", file=sys.stderr)
    if not keep and a.libs:
        sys.exit("lx: no arm64 shared libraries to translate")   # none given at all: just the shim's tables (32-bit apps)
    libs = [Lib(i, p) for i, p in enumerate(keep)]
    # constructors run dependencies first (Android's linker order): sort by DT_NEEDED, keep the given order otherwise
    by_name, order, seen = {L.name: L for L in libs}, [], set()
    def visit(L):
        if L.name in seen:
            return
        seen.add(L.name)
        for n in L.e.needed:
            if n in by_name:
                visit(by_name[n])
        order.append(L)
    for L in libs:
        visit(L)
    libs = order

    # global symbol scope in load order (first definition wins, like the Android linker's global group)
    scope = {}
    for L in libs:
        for s in L.e.exports():
            if s.type == 6:   # STT_TLS
                continue
            if s.name not in scope or (scope[s.name][1].bind == 2 and s.bind == 1):
                scope[s.name] = (L, s)
    tls_scope = {s.name: (L, s) for L in libs for s in L.e.exports() if s.type == 6}

    # one static thread-local layout for the whole app: [slot -1][slots 0..7] then each library's TLS block
    tls_cursor, tls_image = 72, bytearray(72)
    struct.pack_into("<Q", tls_image, 8 + 5 * 8, GUARD)
    for L in libs:
        t = L.e.tls
        if t:
            al = max(t["align"], 1)
            start = (tls_cursor + al - 1) // al * al
            L.tls_off = start - 8          # offsets are from tp, which is slot 0 (8 bytes into the block)
            init = L.e.data[t["offset"]:t["offset"] + t["filesz"]]
            tls_image += b"\0" * (start - len(tls_image)) + init + b"\0" * (t["memsz"] - t["filesz"])
            tls_cursor = len(tls_image)

    imports, missing, report = {}, set(), {"libs": []}
    java_syms = set()
    jplans = java_plans(a.jar)
    lit_stubs = []
    asm = ["// generated by ci/natives/lx/translate.py", ".text"]
    stubs = []
    for L in libs:
        lit0, tp0 = len(lit_stubs), len(stubs)
        e = L.e
        rel_at = {}
        for (off, typ, si, add) in e.relocs:
            if typ == R["NONE"]:
                continue
            if not (L.rw_floor <= off < L.rw_end):
                L.notes.append(f"relocation {RNAME.get(typ, typ)} at {off:#x} outside the writable part (text relocation)")
                continue
            rel_at[off] = (typ, si, add)

        def target(name, weak):
            if name in scope:
                M, s = scope[name]
                return M.addr(s.value)
            if name in shim:
                imports[name] = "shim"
                return "_lxs_" + name
            if name in passthrough:
                imports[name] = "libc"
                return "_" + name
            if weak:
                return "0"
            missing.add(name)
            return "_lxm_" + name

        def value_of(typ, si, add, off):
            if typ == R["RELATIVE"]:
                v = add if add is not None else e.u64(off)
                return L.addr(v)
            s = e.syms[si] if si else None
            if typ in (R["ABS64"], R["GLOB_DAT"], R["JUMP_SLOT"]):
                if s is None:
                    return str(add or 0)
                base = target(s.name, s.bind == 2) if not (s.defined and s.bind == 0) else L.addr(s.value)
                return base if not add else f"{base}+{add}"
            if typ == R["TLS_TPREL64"]:
                M, ts = (L, s) if (s is None or s.defined) else tls_scope.get(s.name, (None, None))
                if M is None or M.tls_off is None:
                    L.notes.append(f"thread-local {s.name if s else '?'} not found")
                    return "0"
                return str(M.tls_off + (ts.value if ts else 0) + (add or 0))
            if typ == R["IRELATIVE"]:
                L.notes.append(f"IRELATIVE (ifunc) at {off:#x}: not supported")
                return "0"
            L.notes.append(f"relocation {RNAME.get(typ, typ)} at {off:#x}: not supported")
            return "0"

        # ---------- code + constants (__TEXT) ----------
        bin_t = os.path.join(a.out, f"{L.tag}.text.bin")
        img = bytearray(L.text_end)
        for p in e.loads:
            if not p["flags"] & PF_W:
                img[p["vaddr"]:p["vaddr"] + p["filesz"]] = e.data[p["offset"]:p["offset"] + p["filesz"]]
        write_chunks(bin_t, img)
        patches = {}     # vaddr -> list of asm lines replacing the 4-byte word there
        dpages = set()   # data page offsets that code reaches with ADRP (each gets a label)
        rets = set()     # code offsets that thread pointer stubs branch back to (each gets a label)
        psize = {}       # patch sizes other than 4 bytes
        ehf, nfde = eh_fixups(e, L.rw_floor, L.rw_end)
        for at, size, tgt in ehf:
            if at < L.text_end:
                dpages.add(tgt - L.rw_floor)
                patches[at] = [f"  .{'long' if size == 4 else 'quad'} {L.tag}_dp{tgt - L.rw_floor:x} - ."]
                psize[at] = size
        counts_eh = len(ehf)
        counts = dict(adrp=0, guard=0, tp=0, adr_rw=0, adr_fixed=0, svc=0, tp_write=0)
        for lo, hi in L.exec_ranges:
            words = struct.unpack_from(f"<{(hi - lo) // 4}I", img, lo)
            k = 0
            while k < len(words):
                w, pc = words[k], lo + 4 * k
                if w & 0x9F000000 == 0x90000000:   # ADRP
                    imm = ((w >> 29) & 3) | (((w >> 5) & 0x7FFFF) << 2)
                    if imm & (1 << 20):
                        imm -= 1 << 21
                    tgt = page(pc) + (imm << 12)
                    if tgt >= L.rw_floor and tgt < L.rw_end + PAGE:
                        dpages.add(tgt - L.rw_floor)
                        patches[pc] = [f"adrp x{w & 31}, {L.tag}_dp{tgt - L.rw_floor:x}@PAGE"]
                        counts["adrp"] += 1
                elif w & 0x9F000000 == 0x10000000 or w & 0xBF000000 == 0x18000000:   # ADR / LDR (literal)
                    imm = ((w >> 5) & 0x7FFFF)
                    if w & 0x9F000000 == 0x10000000:
                        imm = (imm << 2) | ((w >> 29) & 3)
                        imm = imm - (1 << 21) if imm & (1 << 20) else imm
                    else:
                        imm = (imm - (1 << 19) if imm & (1 << 18) else imm) * 4
                    tgt = pc + imm
                    if L.rw_floor <= tgt < L.rw_end:
                        rd, lab = w & 31, f"{L.tag}_dp{tgt - L.rw_floor:x}"
                        is_adr = w & 0x9F000000 == 0x10000000
                        op = w >> 24
                        if is_adr and k > 0 and words[k - 1] == 0xD503201F and (pc - 4) not in patches:
                            # linker relaxation turned "adrp+add" into "nop; adr": turn it back
                            dpages.add(tgt - L.rw_floor)
                            patches[pc - 4] = [f"adrp x{rd}, {lab}@PAGE"]
                            patches[pc] = [f"add x{rd}, x{rd}, {lab}@PAGEOFF"]
                            counts["adr_fixed"] += 1
                        elif is_adr or op in (0x18, 0x58, 0x98):
                            # out-of-line: compute the address (or load from it) in a stub, then come back
                            dpages.add(tgt - L.rw_floor)
                            # (a literal needs only 4-byte alignment: add the page offset, then load, see x18_stub)
                            body = ([f"add x{rd}, x{rd}, {lab}@PAGEOFF"] if is_adr else
                                    [f"add x{rd}, x{rd}, {lab}@PAGEOFF", f"ldr w{rd}, [x{rd}]"] if op == 0x18 else
                                    [f"add x{rd}, x{rd}, {lab}@PAGEOFF", f"ldr x{rd}, [x{rd}]"] if op == 0x58 else
                                    [f"add x{rd}, x{rd}, {lab}@PAGEOFF", f"ldrsw x{rd}, [x{rd}]"])
                            slab = f"L{L.tag}_lit{len(lit_stubs)}"
                            lit_stubs.append([f"{slab}:", f"  adrp x{rd}, {lab}@PAGE"] + ["  " + b for b in body] + [f"  b {L.tag}_r{pc + 4:x}"])
                            patches[pc] = [f"b {slab}"]
                            rets.add(pc + 4)
                            counts["adr_fixed"] += 1
                        else:
                            counts["adr_rw"] += 1   # floating-point literal load from writable data: left as is
                elif w & 0xFFFFFFE0 == 0xD53BD040:   # mrs xN, tpidr_el0
                    n = w & 31
                    nxt = words[k + 1] if k + 1 < len(words) else 0
                    if nxt == (0xF9401400 | (n << 5) | n):   # ldr xN, [xN, #40]: the stack protector's canary
                        patches[pc] = [f"adrp x{n}, ___lx_stack_guard@PAGE"]
                        patches[pc + 4] = [f"ldr x{n}, [x{n}, ___lx_stack_guard@PAGEOFF]"]
                        counts["guard"] += 1
                        k += 2
                        continue
                    lab = f"L{L.tag}_tp{len(stubs)}"
                    stubs.append((lab, n, f"{L.tag}_r{pc + 4:x}"))
                    rets.add(pc + 4)
                    patches[pc] = [f"b {lab}"]
                    counts["tp"] += 1
                elif w & 0xFFFFFFE0 == 0xD51BD040:
                    counts["tp_write"] += 1
                elif w & 0xFFE0001F == 0xD4000001:
                    counts["svc"] += 1
                k += 1
        # x18, the platform register on Apple: kept in a per-thread slot (see x18_uses)
        xu = x18_uses(L.path, L.exec_ranges)
        def tref(v):   # a code address as a label, not "lxN_t+offset": a page-offset fixup's addend must stay under 8 MB (VLC)
            if v < L.text_end:
                rets.add(v)
                return f"{L.tag}_r{v:x}"
            if L.rw_floor <= v < L.rw_end + PAGE:   # data too: a label of its own (Unreal: 1.1 GB into the data)
                dpages.add(v - L.rw_floor)
                return f"{L.tag}_dp{v - L.rw_floor:x}"
            return None   # outside the library: bytes in the code that only look like an instruction
        if xu is None:
            L.notes.append("x18 check skipped: no LLVM objdump here")
        elif xu:
            skipped = {}
            bad = clang_rejects(L, xu, patches, lit_stubs, psize)
            for pc, mnem, ops in xu:
                lab, back = f"L{L.tag}_x18_{pc:x}", f"{L.tag}_r{pc + 4:x}"
                if pc in bad:
                    skipped["an instruction clang won't assemble for iOS (newer Arm extension)"] = skipped.get(
                        "an instruction clang won't assemble for iOS (newer Arm extension)", 0) + 1
                    continue
                prev = patches.get(pc)
                if prev and len(prev) == 1 and prev[0].startswith("b L"):   # a literal-load stub: rewrite that stub
                    slab = prev[0][2:]
                    st = next((t for t in lit_stubs if t[0] == f"{slab}:"), None)
                    r = x18_stub(slab, back, mnem, ops, L.tag, rets, lines=st[1:-1]) if st else "stub not found"
                    if isinstance(r, list):
                        st[:] = r
                        counts["x18"] = counts.get("x18", 0) + 1
                    else:
                        skipped[r] = skipped.get(r, 0) + 1
                    continue
                if pc in psize:
                    continue
                r = x18_stub(lab, back, mnem, ops, L.tag, rets, lines=prev, addr=tref)
                if isinstance(r, str):
                    skipped[r] = skipped.get(r, 0) + 1
                    continue
                lit_stubs.append(r)
                patches[pc] = [f"b {lab}"]
                rets.add(pc + 4)
                counts["x18"] = counts.get("x18", 0) + 1
            seen = {pc for pc, _, _ in xu}
            for pc, prev in list(patches.items()):
                if pc in seen or pc in psize or prev[0].startswith("b ") or not any(X18.search(x) for x in prev):
                    continue
                lab = f"L{L.tag}_x18_{pc:x}"
                r = x18_stub(lab, f"{L.tag}_r{pc + 4:x}", "", "", L.tag, rets, lines=prev)
                if isinstance(r, str):
                    skipped[r] = skipped.get(r, 0) + 1
                    continue
                lit_stubs.append(r)
                patches[pc] = [f"b {lab}"]
                rets.add(pc + 4)
                counts["x18"] = counts.get("x18", 0) + 1
            L.notes.append(f"x18 (cleared by Apple's kernel): {counts.get('x18', 0)} instructions moved to stubs that keep it per thread"
                           + "".join(f"; {v} left as they were ({k})" for k, v in skipped.items()))
        if counts["adr_rw"]:
            L.notes.append(f"{counts['adr_rw']} floating-point literal loads from writable data (left as is: wrong address if reached)")
        if counts["svc"]:
            L.notes.append(f"{counts['svc']} raw system calls (svc): Linux system calls do not exist on iOS")
        if counts["tp_write"]:
            L.notes.append(f"{counts['tp_write']} writes to the thread pointer")

        # Dart AOT snapshots (Flutter's libapp.so) keep the distance from each instructions image to its BSS in the
        # image's header and add it at run time, where the runtime then writes. With the data moved to __DATA that
        # distance changes (Flutter wrote into this library's code pages and died of a bus error), so the stored
        # distance is re-aimed: found as a header word that leads from the image (or a few words into it) to the BSS.
        dsyms = {s.name: s for s in e.exports()}
        # the BSS symbols are often stripped (only the instructions and data ones are exported): then the stored
        # distance is the header word that leads from the image's start into the writable segment
        rw_lo = min((p["vaddr"] for p in e.loads if p["flags"] & PF_W), default=None)
        for kind in ("Vm", "Isolate"):
            ins, bss = dsyms.get(f"_kDart{kind}SnapshotInstructions"), dsyms.get(f"_kDart{kind}SnapshotBss")
            if not ins:
                continue
            hits = []
            for o in range(ins.value, min(ins.value + 256, L.text_end - 7), 8):
                v = struct.unpack_from("<Q", img, o)[0]
                if not 0 < v < 1 << 40:
                    continue
                if bss:
                    if 0 <= bss.value - v - ins.value <= 64 and (bss.value - v - ins.value) % 8 == 0:
                        hits.append((o, bss.value - v, bss.value))
                elif rw_lo is not None and rw_lo <= ins.value + v < L.rw_end and (ins.value + v) % 8 == 0:
                    hits.append((o, ins.value, ins.value + v))
            if len(hits) == 1 and hits[0][2] >= L.rw_floor:
                at, base, tgt = hits[0]
                dpages.add(tgt - L.rw_floor)
                patches[at] = [f"  .quad {L.tag}_dp{tgt - L.rw_floor:x} - . + {at - base}"]
                psize[at] = 8
                patches.pop(at + 4, None)
                L.notes.append(f"Dart {kind} snapshot: distance to its BSS (header word at {at:#x}, BSS at {tgt:#x}"
                               f"{'' if bss else ', found from the writable segment'}) re-aimed at the moved data")
            else:
                L.notes.append(f"Dart {kind} snapshot: distance to its BSS found {len(hits)} times in the image header; left as it was "
                               f"(exports: {' '.join(sorted(dsyms))[:200]})")

        # This library's stubs live in its own text section, half before it and half after, so every jump to a stub
        # and back stays inside B's 128 MB reach even for a 180 MB library (LibreOffice). The section is not marked as
        # instructions, so Apple's linker lays it out after its own call stubs (__stubs) rather than between the app's
        # code and them: nothing jumps into or across it from outside, so no branch islands are needed.
        site = {p[0][2:]: pc for pc, p in patches.items() if len(p) == 1 and p[0].startswith("b L")}
        mine = [(st[0][:-1], st) for st in lit_stubs[lit0:]] + [(t[0], tp_stub(*t)) for t in stubs[tp0:]]
        del lit_stubs[lit0:], stubs[tp0:]
        half = L.text_end // 2 if L.text_end > (96 << 20) else None
        early = [st for lab, st in mine if half is not None and site.get(lab, half) < half]
        late = [st for lab, st in mine if not (half is not None and site.get(lab, half) < half)]
        if half is not None:
            L.notes.append(f"code over 96 MB: {len(early)} stubs placed before it and {len(late)} after, within reach of their jumps")
        asm += [f".section __TEXT,__{L.tag}_t,regular", ".p2align 14"] + [x for st in early for x in st] + \
               [".p2align 14", f".globl {L.tag}_t", f"{L.tag}_t:"]
        cur = 0
        for pc in sorted(set(patches) | rets):
            if pc > cur:
                incbin(asm, bin_t, img, cur, pc)
                cur = pc
            if pc in rets:
                asm.append(f"{L.tag}_r{pc:x}:")
            if pc in patches:
                asm += patches[pc]
                cur = pc + psize.get(pc, 4)
        if cur < len(img):
            incbin(asm, bin_t, img, cur, len(img))
        asm += [".p2align 2"] + [x for st in late for x in st]

        # ---------- data (__DATA) ----------
        dimg = bytearray(L.rw_end - L.rw_floor)
        for p in e.loads:
            if p["flags"] & PF_W:
                o = p["vaddr"] - L.rw_floor
                dimg[o:o + p["filesz"]] = e.data[p["offset"]:p["offset"] + p["filesz"]]
        # a big zero-filled tail (Unreal keeps over 1 GB there) goes in a zero-fill section right after the data,
        # in a segment of the library's own, so it takes no space in the app; the split is on a 16 KB page
        fend = max([p["vaddr"] + p["filesz"] - L.rw_floor for p in e.loads if p["flags"] & PF_W] + [0])
        split = (fend + 0x3FFF) & ~0x3FFF
        bss_end = len(dimg)
        zseg = f"__{L.tag.upper()}D" if bss_end - split > (32 << 20) else None
        if zseg:
            dimg = dimg[:split]
            L.notes.append(f"{(bss_end - split) >> 20} MB of zeroed data kept out of the app (zero-fill)")
        bin_d = os.path.join(a.out, f"{L.tag}.data.bin")
        write_chunks(bin_d, dimg)
        asm += [f".section {zseg or '__DATA'},__{L.tag}_d", ".p2align 14", f".globl {L.tag}_d", f"{L.tag}_d:"]
        cur, nrel, inside = 0, 0, []
        marks = sorted(set(off - L.rw_floor for off in rel_at) | {p for p in dpages if p < len(dimg)})
        for o in marks:
            if o < cur:
                if o in dpages:   # a label inside a pointer just written (code reads one byte or half of it: OpenVPN, Dec 21)
                    inside.append(o)
                continue
            if o > cur:
                incbin(asm, bin_d, dimg, cur, o)
                cur = o
            if o in dpages:
                asm.append(f"{L.tag}_dp{o:x}:")
            if o + L.rw_floor not in rel_at:
                continue
            off = o + L.rw_floor
            typ, si, add = rel_at[off]
            if typ == R["TLSDESC"]:
                s = e.syms[si] if si else None
                M, ts = (L, s) if (s is None or s.defined) else tls_scope.get(s.name, (None, None))
                toff = (M.tls_off + (ts.value if ts else 0) + (add or 0)) if M and M.tls_off is not None else 0
                if not M or M.tls_off is None:
                    L.notes.append(f"TLSDESC {s.name if s else '?'} not found")
                asm += ["  .quad ___lx_tlsdesc_static", f"  .quad {toff}"]
                cur = o + 16
            else:
                asm.append(f"  .quad {value_of(typ, si, add, off)}")
                cur = o + 8
            nrel += 1
        # labels that fall inside a pointer slot: the slot is one .quad, so the label is set from the data start instead
        asm += [f".set {L.tag}_dp{o:x}, {L.tag}_d + {o}" for o in inside]
        if inside:
            L.notes.append(f"{len(inside)} data labels inside pointers, set from the data start")
        if zseg:   # labels in the zero-filled part: one zero-fill piece from each label to the next, in order
            if cur < len(dimg):
                incbin(asm, bin_d, dimg, cur, len(dimg))
            cur = len(dimg)
            cuts = sorted(x for x in dpages if x >= split)
            names = [f"L{L.tag}_bss"] + [f"{L.tag}_dp{x:x}" for x in cuts]
            starts = [split] + cuts
            ends = cuts + [max(bss_end, (cuts[-1] if cuts else 0) + 16)]
            for k, (nm, st, en) in enumerate(zip(names, starts, ends)):
                if en > st or k == len(names) - 1:
                    asm.append(f".zerofill {zseg},__{L.tag}_b,{nm},{max(en - st, 1)},{14 if k == 0 else 0}")
                else:   # two labels at the same place
                    asm.append(f".set {nm}, {names[k + 1]}")
            dpages = {x for x in dpages if x < split}
        for p in sorted(x for x in dpages if x >= len(dimg)):   # ADRP to the page just past the end
            if p > cur:
                incbin(asm, bin_d, dimg, cur, len(dimg)) if cur < len(dimg) else None
                asm.append(f".space {p - max(cur, len(dimg))}")
                cur = p
            asm.append(f"{L.tag}_dp{p:x}:")
        if cur < len(dimg):
            incbin(asm, bin_d, dimg, cur, len(dimg))

        # ---------- exports, constructors ----------
        inits = []
        for slot in e.init_array():
            if slot in rel_at:
                typ, si, add = rel_at[slot]
                inits.append(value_of(typ, si, add, slot))
            else:
                v = e.u64(slot)
                if v not in (0, 0xFFFFFFFFFFFFFFFF):
                    inits.append(L.addr(v))
        if 12 in e.dyn:  # DT_INIT runs before the init array
            inits.insert(0, L.addr(e.dyn[12]))
        exps = [s for s in e.exports() if s.type in (1, 2, 0) and s.name]
        asm += [".section __DATA,__const", ".p2align 3", f".globl _{L.tag}_info", f"_{L.tag}_info:",
                f"  .quad L{L.tag}_name, {len(inits)}, L{L.tag}_inits, {len(exps)}, L{L.tag}_exps, {L.tag}_t, {L.tag}_d",
                f"L{L.tag}_inits:"] + [f"  .quad {x}" for x in inits] + [f"L{L.tag}_exps:"]
        for j, s in enumerate(exps):
            asm.append(f"  .quad L{L.tag}_s{j}, {L.addr(s.value)}")
        # JNI functions the Java side finds by name (Java_<class>_<method>): a real symbol that enters the function
        # with the JNI env swapped for the wrapper the translated code expects (lx_jni.c, ___lxj_native_common)
        for j, s in enumerate(exps):
            if s.name.startswith("Java_") and s.name not in java_syms:
                java_syms.add(s.name)
                asm += [".section __DATA,__const", ".p2align 3", f"{L.tag}_jt{j}: .quad {L.addr(s.value)}"]
                pl = jplans.get(s.name)
                if pl:   # stack arguments to move into Android's 8-byte slots (struct lxj_plan)
                    ret, t = pl
                    asm += [".p2align 2", f"{L.tag}_jp{j}: .byte {ord(ret)}, {len(t)}", f"  .short {(8 * len(t) + 15) & ~15}"] + \
                           ([f"  .ascii \"{t}\""] if t else [])
                    counts["jni_repack"] = counts.get("jni_repack", 0) + 1
                # the first call logs the function's name (lx_jni.c lxj_java_first): which Java natives an app really uses
                asm += [".section __DATA,__data", f"{L.tag}_jf{j}: .byte 0"]
                asm += [".section __TEXT,__lx_jni,regular,pure_instructions", ".p2align 2", f".globl _{s.name}", f"_{s.name}:",
                        f"  adrp x16, {L.tag}_jf{j}@PAGE", f"  add x16, x16, {L.tag}_jf{j}@PAGEOFF", "  ldrb w9, [x16]",
                        f"  cbnz w9, L{L.tag}_jg{j}", f"  adr x17, L{L.tag}_jg{j}",
                        f"  adrp x9, L{L.tag}_s{j}@PAGE", f"  add x9, x9, L{L.tag}_s{j}@PAGEOFF", "  b ___lxj_java_first",
                        f"L{L.tag}_jg{j}:",
                        f"  adrp x17, {L.tag}_jt{j}@PAGE", f"  ldr x17, [x17, {L.tag}_jt{j}@PAGEOFF]"]
                asm += [f"  adrp x9, {L.tag}_jp{j}@PAGE", f"  add x9, x9, {L.tag}_jp{j}@PAGEOFF", "  b ___lxj_native_repack"] if pl \
                    else ["  b ___lxj_native_common"]
        if counts.get("jni_repack"):
            L.notes.append(f"Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): {counts['jni_repack']}")
        asm += [".section __TEXT,__cstring,cstring_literals", f'L{L.tag}_name: .asciz "{L.name}"']
        for j, s in enumerate(exps):
            asm.append(f'L{L.tag}_s{j}: .asciz "{s.name}"')
        report["libs"].append({"lib": L.name, "text": L.text_end, "data": L.rw_end - L.rw_floor, "relocs": nrel,
                               "exports": len(exps), "needed": e.needed, "inits": len(inits), "patches": counts, "unwind_fixups": counts_eh, "notes": L.notes})

    # ---------- thread pointer stubs ----------
    asm += [".section __TEXT,__lx_stubs,regular,pure_instructions", ".p2align 2"]
    for st in lit_stubs:
        asm += st
    for t in stubs:
        asm += tp_stub(*t)
    # ___lx_tp: x0 = this thread's tp (slot 0 of the Android-style block); keeps every register but x0 and x30 (x1 saved by caller)
    asm += [".globl ___lx_tp", ".p2align 2", "___lx_tp:", "  stp x29, x30, [sp, #-16]!",
            "  adrp x0, ___lx_tls@TLVPPAGE", "  ldr x0, [x0, ___lx_tls@TLVPPAGEOFF]", "  ldr x1, [x0]", "  blr x1",
            "  add x0, x0, #8", "  ldp x29, x30, [sp], #16", "  ret",
            ".globl ___lx_tlsdesc_static", ".p2align 2", "___lx_tlsdesc_static:", "  ldr x0, [x0, #8]", "  ret"]
    # missing imports: log the name once, return 0
    asm += [".section __TEXT,__lx_missing,regular,pure_instructions", ".p2align 2"]
    for j, name in enumerate(sorted(missing)):
        asm += [f".globl _lxm_{name}", f"_lxm_{name}:", f"  adrp x16, Lmiss{j}@PAGE", f"  add x16, x16, Lmiss{j}@PAGEOFF", "  b _lxs_missing"]
    asm += [".section __TEXT,__cstring,cstring_literals"] + [f'Lmiss{j}: .asciz "{n}"' for j, n in enumerate(sorted(missing))]
    # globals: stack guard, thread block template, library list
    asm += [".section __DATA,__data", ".p2align 3", ".globl ___lx_stack_guard", f"___lx_stack_guard: .quad {GUARD:#x}",
            ".section __DATA,__thread_data,thread_local_regular", ".p2align 4", "L_lx_tls_init:"]
    asm += [f"  .byte {','.join(str(b) for b in tls_image[i:i + 64])}" for i in range(0, len(tls_image), 64)]
    asm += [".section __DATA,__thread_vars,thread_local_variables", ".globl ___lx_tls", "___lx_tls:",
            "  .quad __tlv_bootstrap", "  .quad 0", "  .quad L_lx_tls_init",
            ".section __DATA,__const", ".p2align 3", ".globl ___lx_libs", "___lx_libs:", f"  .quad {len(libs)}"]
    asm += [f"  .quad _{L.tag}_info" for L in libs]
    open(os.path.join(a.out, "lx.s"), "w").write("\n".join(asm) + "\n")
    report.update(missing=sorted(missing), imports=imports, tls_bytes=len(tls_image))
    json.dump(report, open(os.path.join(a.out, "lx.json"), "w"), indent=1)
    for r in report["libs"]:
        print(f"{r['lib']}: code {r['text'] // 1024} KB, data {r['data'] // 1024} KB, {r['relocs']} pointers, {r['exports']} exports, "
              f"ADRP re-aimed {r['patches']['adrp']}, canary loads {r['patches']['guard']}, thread pointer stubs {r['patches']['tp']}, "
              f"unwind table fixes {r['unwind_fixups']}")
        for n in r["notes"]:
            print("  note:", n)
    print(f"imports: {len(imports)} bound ({sum(1 for v in imports.values() if v == 'shim')} shim), {len(missing)} missing" +
          (": " + " ".join(sorted(missing)[:40]) if missing else ""))


if __name__ == "__main__":
    main()
