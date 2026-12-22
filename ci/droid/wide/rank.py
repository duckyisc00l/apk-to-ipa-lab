#!/usr/bin/env python3
"""Rank a wide survey: where each app stops, then (for apps on the Android-lite route) the survey ranker's crash,
missing-feature and smoothness tables.
    rank.py <results dir (one sub-dir per app, from wide/bench.sh)> <resolve.md or -> <out .md>"""
import os, re, shutil, subprocess, sys, tempfile
from collections import Counter, defaultdict

root, resolve_md, out = sys.argv[1:4]
HERE = os.path.dirname(os.path.abspath(__file__))


def read(p):
    try:
        with open(p, encoding="utf-8", errors="replace") as f:
            return f.read()
    except OSError:
        return ""


def kv(text):
    d = {}
    for l in text.splitlines():
        k, s, v = l.partition("=")
        if s:
            d[k.strip()] = v.strip()
    return d


ENGINE_NAMES = {"native": "Java/Kotlin views", "native-compose": "Jetpack Compose"}
DROID = ("native", "native-compose")
apps, droid_dirs = [], []
for name in sorted(os.listdir(root)):
    d = os.path.join(root, name)
    if not os.path.isdir(d):
        continue
    s = kv(read(os.path.join(d, "source.txt")))
    a = {"name": name, "engine": s.get("engine", "?"), "src": s.get("src", "").split(":")[0], "secs": int(s.get("seconds", "0") or 0)}
    a["libs"] = [l for l in read(os.path.join(d, "native-libs.txt")).split() if l]
    gms = read(os.path.join(d, "gms.md"))
    a["gms"] = [m.group(1) for m in re.finditer(r"^\| ([^|]+?) \| (?:not available|not mapped)", gms, re.M)]
    if s.get("download") != "success":
        a["stage"] = "download failed"
    elif s.get("bundle") != "success":
        a["stage"] = "couldn't make one APK"
    elif a["engine"] not in DROID:
        a["stage"] = "other engine (not this runtime)"
    else:
        a["stage"] = "droid"
        droid_dirs.append(d)
    apps.append(a)

# the survey ranker reads the same per-app files; give it the apps on this route
tmp = tempfile.mkdtemp()
for d in droid_dirs:
    os.symlink(os.path.abspath(d), os.path.join(tmp, os.path.basename(d)))
survey_md = os.path.join(tmp, "_survey.md")
if droid_dirs:
    subprocess.run([sys.executable, "-I", os.path.join(HERE, "..", "survey", "rank.py"), tmp, survey_md], stdout=subprocess.DEVNULL)
survey = read(survey_md)
stages = {}
for l in survey.splitlines():
    m = re.match(r"\| ([^|]+?) \| [^|]* \| [^|]* \| ([^|]+?) \| ([^|]+?) \|$", l)
    if m and m.group(1) != "App":
        stages[m.group(1)] = (m.group(2), m.group(3))
for a in apps:
    if a["stage"] == "droid":
        a["stage"], a["smooth"] = stages.get(a["name"], ("?", "?"))


def explored(d):
    """the bench's look past the first screen (headless 'explore' step): taps, what they opened, errors after them"""
    h = read(os.path.join(d, "headless", "headless.md"))
    if "## Exploring" not in h:
        return None
    part = h[h.index("## Exploring"):]
    part = part[:part.find("\n## Smoothness")] if "\n## Smoothness" in part else part
    taps = re.findall(r"^- tap '(.*)' -> (.*)$", part, re.M)
    errs = []
    if "## Errors after taps" in part:
        errs = [l[2:] for l in part[part.index("## Errors after taps"):].splitlines()[1:] if l.startswith("- ")]
    opened = sum(1 for _, w in taps if w.startswith("opened"))
    hit = sum(1 for _, w in taps if "; error: " in w)
    kb = [w for _, w in taps if "keyboard came up" in w]
    typed = sum(1 for w in kb if "typed text showed" in w)
    return {"taps": len(taps), "opened": opened, "hit": hit, "errs": errs, "kb": len(kb), "typed": typed}


def speed(d):
    """tap response (median ms) and frame rate after taps from the bench's speed section, or None"""
    h = read(os.path.join(d, "headless", "headless.md"))
    m = re.search(r"tap response: median ([\d.]+) ms, worst ([\d.]+) ms over (\d+) taps", h)
    f = re.search(r"frame rate after taps: ([\d.]+) fps", h)
    return {"tap": float(m.group(1)), "worst": float(m.group(2)), "fps": float(f.group(1)) if f else None} if m else None


PREV = os.environ.get("PREV_DIR", "")   # the previous round's apps/, to flag slowdowns
for a in apps:
    d = os.path.join(root, a["name"])
    a["explore"] = explored(d) if os.path.isdir(d) and a["engine"] in DROID else None
    a["speed"] = speed(d) if os.path.isdir(d) and a["engine"] in DROID else None
    a["prev_speed"] = speed(os.path.join(PREV, a["name"])) if PREV and a["speed"] else None


def bucket(st):
    if st.endswith("clean"): return "screen shown, clean"
    if "errors logged" in st: return "screen shown, errors logged"
    return re.sub(r" \(\d+ views\)", "", st)


n = len(apps)
by_stage = Counter(bucket(a["stage"]) for a in apps)
droid_n = sum(1 for a in apps if a["engine"] in DROID and a["stage"] not in ("download failed", "couldn't make one APK"))
clean = by_stage.get("screen shown, clean", 0)
shown = clean + by_stage.get("screen shown, errors logged", 0)
L = [f"# Wide survey: {n} apps", ""]
L += [f"Of the {droid_n} apps built with Android's own Java/Kotlin (this runtime's route), **{shown}** show a screen on the "
      f"Linux bench ({round(100 * shown / max(droid_n, 1))}%) and **{clean}** run with no error logged ({round(100 * clean / max(droid_n, 1))}%).", ""]
# apps with errors whose first error is native code the bench can't load (it has none of Android's .so libraries)
NATIVE = re.compile(r"UnsatisfiedLinkError|java\.library\.path|LIBRARY_UNAVAILABLE|Failed to load native|load native librar|load shared librar|Could not find .lib\S*\.so")
errs = [a for a in apps if bucket(a["stage"]) == "screen shown, errors logged"]
def first_error(a):
    """the first error's line, and its cause lines where the log still has them"""
    t = read(os.path.join(root, a["name"], "headless", "headless.md"))
    m = re.search(r"^## App errors[^\n]*\n+- (.*)$", t, re.M)
    if not m: return ""
    first = m.group(1)
    log = t[t.find("## Log"):] if "## Log" in t else ""
    i = log.find(first[:120])
    if i >= 0:
        block = log[i:].splitlines()[1:80]
        first += "\n" + "\n".join(l for l in block if l.startswith("Caused by"))
    return first
nat = [a["name"] for a in errs if NATIVE.search(first_error(a))]
if errs:
    L += [f"Of the **{len(errs)}** with errors logged, **{len(nat)}** stop first at native code the Linux bench can't load "
          f"(it has none of Android's .so libraries); the other **{len(errs) - len(nat)}** are " + (", ".join(sorted(set(a["name"] for a in errs) - set(nat))) or "none") + ".", ""]
ex = [a for a in apps if a.get("explore") and a["explore"]["taps"]]
if ex:
    T = sum(a["explore"]["taps"] for a in ex); O = sum(a["explore"]["opened"] for a in ex)
    H = sum(a["explore"]["hit"] for a in ex); K = sum(1 for a in ex if a["explore"]["errs"])
    L += [f"Past the first screen, the bench tapped **{T}** buttons, rows and tabs in **{len(ex)}** apps (never ones that pay, "
          f"send, delete or sign in): **{O}** opened a screen, dialog or menu, and **{H}** caused an error "
          f"({K} apps had an error after a tap).", ""]
    KB = sum(a["explore"].get("kb", 0) for a in ex); TY = sum(a["explore"].get("typed", 0) for a in ex)
    if KB:
        L += [f"**{KB}** of those taps brought up the keyboard for a text box the app draws itself (Compose and the like); "
              f"typed letters showed on screen after **{TY}** of them.", ""]
sp = [a for a in apps if a.get("speed")]
if sp:
    taps_ms = sorted(a["speed"]["tap"] for a in sp); fpss = sorted(a["speed"]["fps"] for a in sp if a["speed"]["fps"] is not None)
    L += ["## Speed on the bench", "",
          f"Across **{len(sp)}** apps the bench tapped: median tap response **{taps_ms[len(taps_ms) // 2]:.0f} ms** "
          f"(slowest app {taps_ms[-1]:.0f} ms); frame rate after taps **{fpss[len(fpss) // 2]:.1f} fps** median, lowest {fpss[0]:.1f} fps. "
          "These are the Linux bench's own numbers (its JVM, not an iPhone), kept to compare rounds.", ""]
    slow = []
    for a in sp:
        p = a.get("prev_speed")
        if not p: continue
        t, pt = a["speed"]["tap"], p["tap"]
        if t >= 1.5 * pt and t - pt >= 20: slow.append(f"- **{a['name']}**: tap response {pt:.0f} ms -> {t:.0f} ms")
        if a["speed"]["fps"] is not None and p.get("fps") is not None and p["fps"] - a["speed"]["fps"] >= 5:
            slow.append(f"- **{a['name']}**: frame rate {p['fps']:.1f} -> {a['speed']['fps']:.1f} fps")
    if any(a.get("prev_speed") for a in sp):
        L += (["Slower than last round:", ""] + slow + [""]) if slow else ["Nothing slower than last round.", ""]
L += ["## Where apps stop", "", "| Stage | Apps |", "|---|---|"]
order = ["screen shown, clean", "screen shown, errors logged", "ran", "crashed, nothing on screen", "runtime failed to start",
         "headless didn't run", "prep failed", "other engine (not this runtime)", "couldn't make one APK", "download failed"]
for k in sorted(by_stage, key=lambda k: order.index(k) if k in order else 99):
    L.append(f"| {k} | {by_stage[k]} |")
L += ["", "## What the apps are built with", ""]
for e, c in Counter(a["engine"] for a in apps if a["stage"] not in ("download failed", "couldn't make one APK")).most_common():
    names = sorted(a["name"] for a in apps if a["engine"] == e and e not in DROID)
    L.append(f"- **{c}** {ENGINE_NAMES.get(e, e)}" + (f"  _({', '.join(names)})_" if names else ""))
libs = defaultdict(set)
for a in apps:
    for l in a["libs"]:
        libs[l].add(a["name"])
if libs:
    L += ["", "## Native code libraries the apps ship (by apps; the native-code work covers these)", ""]
    for l, ns in sorted(libs.items(), key=lambda kv: (-len(kv[1]), kv[0]))[:40]:
        L.append(f"- **{len(ns)}** {l}  _({', '.join(sorted(ns)[:12])}{', …' if len(ns) > 12 else ''})_")
g = defaultdict(set)
for a in apps:
    for f in a["gms"]:
        g[f].add(a["name"])
if g:
    L += ["", "## Google checks flagged, not faked (by apps)", ""]
    for f, ns in sorted(g.items(), key=lambda kv: -len(kv[1])):
        L.append(f"- **{len(ns)}** {f}  _({', '.join(sorted(ns))})_")
if ex:
    errs = defaultdict(set)
    for a in ex:
        for e in a["explore"]["errs"]:
            errs[re.sub(r"\s+", " ", e)[:220]].add(a["name"])
    if errs:
        L += ["", "## Errors after taps (by apps hit)", ""]
        for e, ns in sorted(errs.items(), key=lambda kv: (-len(kv[1]), kv[0]))[:60]:
            L.append(f"- **{len(ns)}** {e}  _({', '.join(sorted(ns))})_")


def taps(a):
    e = a.get("explore")
    if not e:
        return ""
    return f"{e['taps']} taps, {e['opened']} opened" + (f", {e['hit']} error" + ("s" if e["hit"] != 1 else "") if e["hit"] else "")


L += ["", "## Every app", "", "| App | Source | Built with | Result | Smoothness | Taps past the first screen | Bench time |", "|---|---|---|---|---|---|---|"]
for a in apps:
    L.append(f"| {a['name']} | {a['src']} | {ENGINE_NAMES.get(a['engine'], a['engine'])} | {a['stage']} | {a.get('smooth', '')} | {taps(a)} | {a['secs']} s |")
if resolve_md != "-" and os.path.exists(resolve_md):
    r = read(resolve_md)
    if "## Could not find" in r:
        L += ["", r[r.index("## Could not find"):].strip()]
if survey:
    L += ["", "---", "", "# The apps on this runtime's route, in detail", ""] + survey.splitlines()[1:]
with open(out, "w", encoding="utf-8") as f:
    f.write("\n".join(L) + "\n")
shutil.rmtree(tmp, ignore_errors=True)
print("\n".join(L[:30]))
