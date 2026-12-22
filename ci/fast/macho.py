#!/usr/bin/env python3
"""Add a weak dylib load command to an iPhone app's main binary, in the padding after its load commands (thin or
universal), the way insert_dylib does, without a Mac. Used by pack.py --dylib (the offline switch's shim).

  macho.py BINARY @executable_path/Frameworks/LabOffline.dylib
"""
import struct, sys

MH64 = 0xfeedfacf
LC_SEGMENT_64, LC_LOAD_WEAK_DYLIB = 0x19, 0x80000018
LOADS = {0xc, 0x80000018, 0x8000001f, 0x80000023}   # LC_LOAD_DYLIB, weak, reexport, upward


def _slice(b, off, name):
    magic, cpu, sub, ftype, ncmds, sizeofcmds, flags, _ = struct.unpack_from("<IiiIIIII", b, off)
    if magic != MH64:
        raise ValueError(f"not a 64-bit Mach-O slice (magic {magic:#x})")
    p, first = off + 32, None
    for _ in range(ncmds):
        cmd, size = struct.unpack_from("<II", b, p)
        if cmd in LOADS:
            no = struct.unpack_from("<I", b, p + 8)[0]
            if bytes(b[p + no:p + size]).split(b"\0")[0].decode() == name:
                return False   # already there
        if cmd == LC_SEGMENT_64:
            nsects = struct.unpack_from("<I", b, p + 64)[0]
            for i in range(nsects):
                s = p + 72 + 80 * i
                soff = struct.unpack_from("<I", b, s + 48)[0]
                stype = struct.unpack_from("<I", b, s + 64)[0] & 0xff
                if soff and stype not in (0x1, 0xc, 0x12):   # zerofill kinds have no bytes in the file
                    first = soff if first is None else min(first, soff)
        p += size
    raw = name.encode() + b"\0"
    cmdsize = (24 + len(raw) + 7) & ~7
    end = off + 32 + sizeofcmds
    if first is None or end + cmdsize > off + first:
        raise ValueError("no room after the load commands")
    if any(b[end:end + cmdsize]):
        raise ValueError("the space after the load commands is not empty")
    b[end:end + cmdsize] = struct.pack("<IIIIII", LC_LOAD_WEAK_DYLIB, cmdsize, 24, 2, 0x10000, 0x10000) + raw + b"\0" * (cmdsize - 24 - len(raw))
    struct.pack_into("<II", b, off + 16, ncmds + 1, sizeofcmds + cmdsize)
    return True


def add_dylib(path, name):
    b = bytearray(open(path, "rb").read())
    if struct.unpack_from(">I", b, 0)[0] == 0xcafebabe:
        n = struct.unpack_from(">I", b, 4)[0]
        changed = [_slice(b, struct.unpack_from(">IIIII", b, 8 + 20 * i)[2], name) for i in range(n)]
    else:
        changed = [_slice(b, 0, name)]
    open(path, "wb").write(b)
    return any(changed)


if __name__ == "__main__":
    print("added" if add_dylib(sys.argv[1], sys.argv[2]) else "already there")
