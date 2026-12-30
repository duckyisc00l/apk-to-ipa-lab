#!/usr/bin/env python3
"""Lets MobiVM's garbage collector stop an app with up to 8192 threads, not 1024 (libgc.a, arm64 and arm64 Simulator).

On iPhone the collector (bdwgc's darwin_stop_world.c) lists every thread of the app each time it stops the world and
keeps them in a table of 1024 (GC_mach_threads); one more and it ends the app with "Too many threads". Android has no
such limit, and some games make hundreds of threads at once: Capybara Adventure retries a failed Unity Ads load about
20 times a second and each try holds a waiting thread for 30 s, so the app stopped 45 s into the retries (Dec 30).
The table becomes 8192 long (64 KB) and the check reads 8192. Run again, it changes nothing.
"""
import struct, sys

OLD, NEW = 0x71100108, 0x71400908   # subs w8, w8, #0x400  ->  subs w8, w8, #0x2, lsl #12 (8192)
SIZE_OLD, SIZE_NEW = 1024 * 8, 8192 * 8   # the common symbol's size: entries of thread port + suspended flag


def members(d):   # BSD ar: (name, data offset, size); "#1/N" names are N bytes long, at the start of the data
    i = 8
    while i + 60 <= len(d):
        name, size = d[i:i + 16].decode().strip(), int(d[i + 48:i + 58].decode().strip())
        off, n = i + 60, size
        if name.startswith("#1/"):
            k = int(name[3:]); name = d[off:off + k].rstrip(b"\0").decode(); off += k; n -= k
        yield name, off, n
        i += 60 + size + (size & 1)


def fix(path):
    d = bytearray(open(path, "rb").read())
    m = [x for x in members(bytes(d)) if x[0] == "darwin_stop_world.o"]
    if len(m) != 1: print(f"MobiVM thread limit: {path}: no darwin_stop_world.o; left as it is"); return
    _, o, n = m[0]
    obj = d[o:o + n]
    old, new = struct.pack("<I", OLD), struct.pack("<I", NEW)
    if obj.count(old) + obj.count(new) != 1: print(f"MobiVM thread limit: {path}: the check isn't where it was expected; left as it is"); return
    # the table: an undefined external (common) symbol whose n_value is its size
    ncmds = struct.unpack_from("<I", obj, 16)[0]; p = 32; sym = None
    for _ in range(ncmds):
        cmd, sz = struct.unpack_from("<II", obj, p)
        if cmd == 2: symoff, nsyms, stroff, _s = struct.unpack_from("<IIII", obj, p + 8); sym = (symoff, nsyms, stroff)
        p += sz
    ent = None
    if sym:
        for k in range(sym[1]):
            e = sym[0] + 16 * k; strx, typ = struct.unpack_from("<IB", obj, e)
            nm = obj[sym[2] + strx:obj.index(b"\0", sym[2] + strx)]
            if nm == b"_GC_mach_threads" and typ == 0x01: ent = e + 8
    if ent is None: print(f"MobiVM thread limit: {path}: no GC_mach_threads table; left as it is"); return
    size = struct.unpack_from("<Q", obj, ent)[0]
    if obj.count(new) == 1 and size == SIZE_NEW: return
    if size != SIZE_OLD: print(f"MobiVM thread limit: {path}: the table is {size} bytes, not {SIZE_OLD}; left as it is"); return
    i = obj.index(old); obj[i:i + 4] = new; struct.pack_into("<Q", obj, ent, SIZE_NEW)
    d[o:o + n] = obj
    open(path, "wb").write(bytes(d))
    print(f"MobiVM thread limit: {path.split('/lib/vm/')[-1]}: 8192 threads (was 1024)")


if __name__ == "__main__":
    for a in sys.argv[1:]:
        try: fix(a)
        except (OSError, ValueError, struct.error) as e: print(f"MobiVM thread limit: {a}: {e}; left as it is")
