#!/usr/bin/env python3
"""Bytecode of the app's own methods at the top of each droid-crash stack.

Usage: crashcode.py <headless.md> <app.jar> <out.txt>
Writes javap -c output for at most 8 methods, each cut to 120 lines, so a
round's crashes can be diagnosed without the APK."""
import re, subprocess, sys, zipfile
md, jar, out = sys.argv[1:4]
text = open(md, errors="replace").read()
SKIP = ("android.", "androidx.", "lab.", "java.", "javax.", "kotlin.", "kotlinx.", "sun.", "jdk.", "dalvik.", "libcore.")
seen, want = set(), []
for block in re.split(r"\ndroid-crash: ", text)[1:]:
    head = block.split("\n", 1)[0]
    frames = re.findall(r"\n\tat ([\w$.]+)\.([\w$<>]+)\(", block)
    for cls, m in frames[:6]:
        if cls.startswith(SKIP):
            continue
        if (cls, m) not in seen:
            seen.add((cls, m)); want.append((cls, m, head[:160]))
        break
    if len(want) >= 8:
        break
names = set(zipfile.ZipFile(jar).namelist())
res = []
for cls, m, head in want:
    if cls.replace(".", "/") + ".class" not in names:
        continue
    try:
        r = subprocess.run(["javap", "-c", "-p", "-cp", jar, cls], capture_output=True, text=True, timeout=60).stdout
    except Exception as e:
        continue
    lines, keep, on = r.splitlines(), [], False
    for ln in lines:
        if re.match(r"^  \S.*[ .]" + re.escape(m) + r"\(", ln) or (m == "<init>" and re.match(r"^  \S.*" + re.escape(cls) + r"\(", ln)):
            on = True; keep.append(ln); continue
        if on:
            if ln.strip() == "" : on = False; keep.append("  ..."); continue
            keep.append(ln)
    res.append("## %s.%s\n# %s\n%s\n" % (cls, m, head, "\n".join(keep[:240])))
open(out, "w").write("\n".join(res))
print("crashcode: %d methods" % len(res))
