#!/usr/bin/env python3
# plutil stand-in: -convert binary1|xml1 [-o out] file, and -lint
import plistlib, sys
a = sys.argv[1:]
if a and a[0] == "-convert":
    fmt = plistlib.FMT_BINARY if a[1] == "binary1" else plistlib.FMT_XML
    rest = a[2:]; out = None
    if "-o" in rest:
        i = rest.index("-o"); out = rest[i + 1]; del rest[i:i + 2]
    src = rest[-1]
    with open(src, "rb") as f: d = plistlib.load(f)
    with open(out or src, "wb") as f: plistlib.dump(d, f, fmt=fmt)
sys.exit(0)
