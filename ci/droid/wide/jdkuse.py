#!/usr/bin/env python3
"""Which Java library classes an app actually used on the Linux bench that the iPhone's runtime (robovm-rt) lacks.

The bench runs on a full JDK, so a call into java.time or java.nio.file works there and would stop the app on the
iPhone with NoClassDefFoundError. The JVM's class-resolution log (-Xlog:class+resolve=debug) names the class that
made each reference, so this keeps references made by the app's own classes, to java/javax classes robovm-rt lacks.
  jdkuse.py <resolve.log> <app.jar> <robovm-rt.jar> <out.txt>
"""
import collections, re, sys, zipfile

log, app, rt, out = sys.argv[1:5]
def classes(jar, skip=()):
    s = set()
    for n in zipfile.ZipFile(jar).namelist():
        if n.endswith(".class") and not n.startswith(skip): s.add(n[:-6].replace("/", "."))
    return s
own = classes(app, ("lab/", "org/threeten/bp/"))   # the app's classes, not the stand-ins and backports the translator adds
have = classes(rt)
line = re.compile(r"\[class,resolve\] (\S+) (\S+)")
uses = collections.OrderedDict()
probes = collections.OrderedDict()     # looked up by reflection (Class.forName ...): apps usually catch the failure
with open(log, errors="replace") as f:
    for l in f:
        m = line.search(l)
        if not m: continue
        src, dst = m.group(1), m.group(2)
        if not dst.startswith(("java.", "javax.")) or dst.startswith("java.lang.invoke.") or dst in have: continue
        top = src.split("$")[0]
        if src not in own and top not in own: continue
        (probes if l.rstrip().endswith("(reflection)") else uses).setdefault(dst, collections.Counter())[src] += 1
with open(out, "w") as w:
    if not uses:
        w.write("none\n")
    for dst, by in sorted(uses.items(), key=lambda kv: -len(kv[1])):
        w.write(f"{dst}\t{len(by)} app classes, e.g. {', '.join(c for c, _ in by.most_common(3))}\n")
    for dst, by in sorted(probes.items(), key=lambda kv: -len(kv[1])):
        if dst not in uses: w.write(f"reflection {dst}\t{len(by)} app classes, e.g. {', '.join(c for c, _ in by.most_common(3))}\n")
print(f"JDK classes used at run time that the iPhone runtime lacks: {len(uses)}" + (f" ({', '.join(list(uses)[:6])}{' ...' if len(uses) > 6 else ''})" if uses else ""))
