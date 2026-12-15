#!/usr/bin/env python3
"""Rank the Android features that break the most apps in an Android-lite survey.
   rank.py <results dir (one sub-dir per app, as published to r-droid-survey-<Name>)> <out .md>
Each app dir holds droid.md, coverage.md, headless/headless.md, headless-console.log, source.txt."""
import os, re, sys
from collections import defaultdict

root, out = sys.argv[1], sys.argv[2]


def read(p):
    try:
        with open(p, encoding="utf-8", errors="replace") as f:
            return f.read()
    except OSError:
        return ""


def section(text, title):
    m = re.search(r"^## " + re.escape(title) + r"[^\n]*\n(.*?)(?=^## |\Z)", text, re.M | re.S)
    return m.group(1) if m else ""


def bullets(text):
    for l in text.splitlines():
        m = re.match(r"- (.+?)(?: \((\d+)\))?$", l.strip())
        if m:
            yield m.group(1), int(m.group(2) or 1)


def crash_key(block):
    """A crash, boiled down to what the runtime lacks: the exception, its message with app names hidden, and the
    first frame inside the runtime (android.* / lab.droid.*)."""
    first = block.strip().splitlines()[0]
    m = re.match(r"droid-crash: (.*?): ([\w.$]+(?:Exception|Error))(?:: (.*))?$", first)
    if not m:
        return first[:160]
    exc, msg = m.group(2).split(".")[-1], (m.group(3) or "")
    msg = re.sub(r"(?<![\w.$])(?!android\.|java\.|lab\.)[a-z]\w*(\.\w+){2,}[\w.$]*", "<app>", msg)[:160]
    frame = ""
    for l in block.splitlines()[1:]:
        f = re.match(r"\s+at ((?:android|lab\.droid|java\.lang\.Class|java\.lang\.reflect)\.[\w.$<>]+)", l)
        if f:
            frame = f.group(1)
            break
    causes = re.findall(r"(?m)^Caused by: ([\w.$]+)(?::\s*(.*))?$", block)
    root = ""
    if causes:
        ce, cm = causes[-1]
        cm = re.sub(r"(?<![\w.$])(?!android\.|java\.|lab\.)[a-z]\w*(\.\w+){2,}[\w.$]*", "<app>", cm or "")[:120]
        root = f" <- {ce.split('.')[-1]}: {cm}"
    return f"{exc}: {msg}" + (f" (in {frame})" if frame else "") + root


apps = []
for name in sorted(os.listdir(root)):
    d = os.path.join(root, name)
    if not os.path.isdir(d):
        continue
    a = {"name": name, "missing": [], "classes": {}, "members": {}, "crashes": [], "cov": "?", "stage": "?", "src": ""}
    src = read(os.path.join(d, "source.txt"))
    a["src"] = src.splitlines()[0] if src else ""
    droid = read(os.path.join(d, "droid.md"))
    m = re.search(r"coverage: ([\d.]+)%", droid)
    a["cov"] = m.group(1) + "%" if m else "?"
    cov = read(os.path.join(d, "coverage.md"))
    a["classes"] = dict(bullets(section(cov, "Missing Android classes")))
    a["members"] = dict(bullets(section(cov, "Missing methods and fields")))
    hl = read(os.path.join(d, "headless", "headless.md"))
    con = read(os.path.join(d, "headless-console.log"))
    # errors after the bench's exploring taps are reported on their own (wide/rank.py), not as launch crashes
    con = con.split("== bench: exploring past the first screen ==", 1)[0]
    a["missing"] = [k for k, _ in bullets(section(hl, "Missing Android features hit"))]
    # Compose catches errors in composition itself and logs them; the screen stays empty, so count them as crashes
    con = re.sub(r"(?m)^E/ComposeInternal: Error was captured in composition\.\n([\w.$]+(?:Exception|Error))", r"droid-crash: composition: \1", con)
    blocks = re.split(r"(?m)^(?=droid-crash: )", con)
    a["crashes"] = sorted({crash_key(b) for b in blocks if b.startswith("droid-crash: ")})
    started = re.search(r"^## start failed\n```\n(.*?)\n", hl, re.M | re.S)
    if started:
        a["crashes"].insert(0, "start failed: " + started.group(1)[:200])
    trees = sorted(f for f in os.listdir(os.path.join(d, "headless")) if f.endswith(".tree.txt")) if os.path.isdir(os.path.join(d, "headless")) else []
    shown = 0
    for t in trees[:1]:
        for l in read(os.path.join(d, "headless", t)).splitlines():
            if "The app hit an error" in l:
                continue
            if re.search(r"\[\d+,\d+ [1-9]\d*x[1-9]\d*\]", l):
                shown += 1
    a["shown"] = shown
    sm = section(hl, "Smoothness")
    il = re.search(r"idle layouts: (\d+)", sm); sl = re.search(r"(\d+) over 16 ms", sm); fr = re.search(r"full relayout: ([\d.]+) ms, (\d+) views", sm)
    ol = re.search(r"one-view relayout: ([\d.]+) ms, (\d+) views", sm)
    if not il or not fr:
        a["smooth"] = "?"
    else:
        n, slow, ms, views = int(il.group(1)), int(sl.group(1)) if sl else 0, float(fr.group(1)), int(fr.group(2))
        if n >= 30: a["smooth"] = f"relayouts every frame while idle ({n}/s)"
        elif n > 3: a["smooth"] = f"relayouts while idle ({n}/s)"
        elif slow: a["smooth"] = f"main thread stalls while idle ({slow})"
        elif ms > 16: a["smooth"] = f"slow relayout ({ms:g} ms, {views} views)"
        else: a["smooth"] = f"smooth (full relayout {ms:g} ms, {views} views" + (f"; one change {float(ol.group(1)):g} ms, {ol.group(2)} views" if ol else "") + ")"
    if "prep=failure" in src or not droid:
        a["stage"] = "prep failed"
    elif not hl:
        a["stage"] = "headless didn't run"
    elif started:
        a["stage"] = "runtime failed to start"
    elif a["crashes"] and shown <= 2:
        a["stage"] = "crashed, nothing on screen"
    elif a["crashes"]:
        a["stage"] = f"screen shown ({shown} views), errors logged"
    elif "SUMMARY: PASS" in hl:
        a["stage"] = f"screen shown ({shown} views), clean"
    else:
        a["stage"] = f"ran ({shown} views)"
    apps.append(a)


def rank(get, weight=None):
    by = defaultdict(set)
    uses = defaultdict(int)
    for a in apps:
        for k in get(a):
            by[k].add(a["name"])
            if weight:
                uses[k] += weight(a, k)
    return sorted(by.items(), key=lambda kv: (-len(kv[1]), -uses.get(kv[0], 0), kv[0])), uses


L = [f"# Android-lite survey: {len(apps)} apps", ""]
L += ["| App | F-Droid build | Coverage | Headless result | Smoothness |", "|---|---|---|---|---|"]
for a in apps:
    L.append(f"| {a['name']} | {a['src']} | {a['cov']} | {a['stage']} | {a.get('smooth', '?')} |")
L += ["", "Smoothness is measured on the Linux bench after the steps: layouts and main-thread work during one idle second,",
      "the time to measure and lay out the whole screen once warm, and the time when one deep view changes (the measure",
      "cache keeps that to the views on its path). JVM time: a guide to relative cost, not iPhone ms.", ""]
L += ["", "## What stops apps at launch (crashes, by apps hit)", ""]
for k, ns in rank(lambda a: a["crashes"])[0]:
    L.append(f"- **{len(ns)}** {k}  _({', '.join(sorted(ns))})_")
L += ["", "## Missing Android features hit while running (by apps hit)", ""]
for k, ns in rank(lambda a: a["missing"])[0][:60]:
    L.append(f"- **{len(ns)}** {k}  _({', '.join(sorted(ns))})_")
L += ["", "## Missing Android classes the apps' code uses (static, by apps, then uses)", ""]
r, uses = rank(lambda a: a["classes"].keys(), lambda a, k: a["classes"][k])
for k, ns in r[:60]:
    L.append(f"- **{len(ns)}** apps, {uses[k]} uses: {k}")
L += ["", "## Missing methods in classes the runtime has (static, by apps, then uses)", ""]
r, uses = rank(lambda a: a["members"].keys(), lambda a, k: a["members"][k])
for k, ns in r[:60]:
    L.append(f"- **{len(ns)}** apps, {uses[k]} uses: {k}")
with open(out, "w", encoding="utf-8") as f:
    f.write("\n".join(L) + "\n")
print("\n".join(L[:40]))
