#!/usr/bin/env python3
"""a32java.py OUT.S --jar APP.jar LIB.so...

The host functions the Java runtime finds by name for the guest libraries' Java_* exports. On iPhone the app's
libraries are linked in and MobiVM looks a native method up as the symbol Java_<class>_<method>[__<args>]. For each
such export of the 32-bit libraries (whose descriptor the app's jar gives), this writes a host function of that name:
it loads its number into x9 and joins the JNI bridge's common entry (a32jnistubs.S), and a table gives each number
its export name and descriptor, which a32_lx_start (a32lx.c) turns into the guest address and signature the bridge
uses. Natives that a library registers itself (RegisterNatives in JNI_OnLoad, as Unity does) need none of this.
"""
import argparse
import os
import struct
import sys
import zipfile

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
sys.path.insert(0, os.path.join(HERE, "..", "lx"))
from elf32 import Elf32  # noqa: E402
from translate import class_natives, jni_mangle  # noqa: E402

MAX = 1024   # the bridge keeps 2048 slots; the rest stay for RegisterNatives


def descriptors(jar):
    short, full = {}, {}
    if not jar or not os.path.isfile(jar):
        return short, full
    with zipfile.ZipFile(jar) as z:
        for nm in z.namelist():
            if not nm.endswith(".class"):
                continue
            try:
                found = class_natives(z.read(nm))
            except (struct.error, IndexError, ValueError, TypeError):
                continue
            for cls, meth, desc in found:
                s = "Java_" + jni_mangle(cls) + "_" + jni_mangle(meth)
                short.setdefault(s, set()).add(desc)
                full[s + "__" + jni_mangle(desc[1:desc.index(")")])] = desc
    return short, full


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("out")
    ap.add_argument("--jar")
    ap.add_argument("libs", nargs="+")
    a = ap.parse_args()
    short, full = descriptors(a.jar)
    rows, seen, nosig = [], set(), []
    for p in a.libs:
        e = Elf32(open(p, "rb").read())
        for s in e.syms:
            if not (s.defined and s.name.startswith("Java_") and s.bind in (1, 2)) or s.name in seen:
                continue
            seen.add(s.name)
            d = full.get(s.name) or (next(iter(short[s.name])) if len(short.get(s.name, ())) == 1 else None)
            if d:
                rows.append((s.name, d))
            else:
                nosig.append(s.name)
    rows = rows[:MAX]
    o = ["// made by a32java.py: host functions for the guest libraries' Java_* exports", "#ifdef __APPLE__",
         "#define SYM(x) _##x", "#else", "#define SYM(x) x", "#endif", ".text", ".p2align 2"]
    for k, (n, _) in enumerate(rows):
        o += [".globl SYM(%s)" % n, "SYM(%s):" % n, "    mov x9, #%d" % k, "    b SYM(a32jn_common)"]
    o += [".data", ".p2align 3", ".globl SYM(a32_javanat_n)", "SYM(a32_javanat_n): .word %d" % len(rows), ".p2align 3",
          ".globl SYM(a32_javanat)", "SYM(a32_javanat):"]
    o += [".quad Ljn%d, Ljd%d" % (k, k) for k in range(len(rows))]
    for k, (n, d) in enumerate(rows):
        o += ['Ljn%d: .asciz "%s"' % (k, n), 'Ljd%d: .asciz "%s"' % (k, d.replace("\\", "\\\\").replace('"', '\\"'))]
    open(a.out, "w").write("\n".join(o) + "\n")
    print("a32java: %d Java_* functions for the Java side%s" % (len(rows), ", %d without a descriptor in the jar (left out)" % len(nosig) if nosig else ""))


if __name__ == "__main__":
    main()
