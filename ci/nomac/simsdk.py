"""An iPhone Simulator SDK made from an iPhone SDK's text stubs, so Linux can link apps for Apple's Simulator.
Usage: python3 -I simsdk.py <iPhoneOS*.sdk> <out iPhoneSimulator*.sdk>

The two SDKs name the same libraries; a stub (.tbd) only says which platform it is for. Headers and everything else
are linked to the iPhone SDK's files; each .tbd is rewritten: arm64-ios -> arm64-ios-simulator (arm64e's symbols go with
it), the old 32-bit entries become x86_64's. SDKSettings gets the Simulator's names (MobiVM and clang read them).
"""
import json, os, plistlib, re, sys

src, dst = map(os.path.abspath, sys.argv[1:3])
MAP = {"arm64-ios": "arm64-ios-simulator", "arm64e-ios": "arm64-ios-simulator", "armv7-ios": "x86_64-ios-simulator",
       "armv7s-ios": "x86_64-ios-simulator", "i386-ios": "x86_64-ios-simulator", "x86_64-ios": "x86_64-ios-simulator"}
LIST = re.compile(r"(targets:\s*\[)([^\]]*)(\])")
UUID = re.compile(r"(target:\s*)([\w-]+)")


def relabel(m):
    seen = []
    for t in (x.strip() for x in m.group(2).replace("\n", " ").split(",")):
        t = MAP.get(t, t)
        if t and t not in seen:
            seen.append(t)
    return f"{m.group(1)} {', '.join(seen)} {m.group(3)}"


def v3to4(s):
    """the older stub format (private frameworks) has no word for the Apple-chip Simulator: written again as version 4"""
    both = "[ arm64-ios-simulator, x86_64-ios-simulator ]"
    out, re_ex, skip = [], [], False
    for line in s.split("\n"):
        key = re.match(r"( *)(?:- )?([a-z-]+):", line)
        if skip and not key:   # the rest of a list that runs over several lines
            if skip == "re":
                re_ex.append(line)
            continue
        skip = False
        if line.startswith("--- !tapi-tbd-v3"):
            out += ["--- !tapi-tbd", "tbd-version:     4", f"targets:         {both}"]; continue
        if key:
            top, k = key.group(1) == "" and not line.startswith(" "), key.group(2)
            if top and k in ("archs", "platform", "objc-constraint", "uuids", "parent-umbrella"):
                skip = "drop"; continue
            if top and k == "exports" and re_ex is not None:
                out.append("@REEXPORTS@")
            if k == "archs":
                line = re.sub(r"archs:\s*\[[^\]]*\]", f"targets:         {both}", line)
            elif k == "re-exports":
                re_ex.append(line.split(":", 1)[1]); skip = "re"; continue
            elif k == "weak-def-symbols":
                line = line.replace("weak-def-symbols:", "weak-symbols:    ")
        out.append(line)
    names = re.findall(r"[^\s\[\],]+", " ".join(re_ex))
    lib = f"reexported-libraries:\n  - targets:         {both}\n    libraries:       [ {', '.join(names)} ]" if names else ""
    t = "\n".join(out).replace("@REEXPORTS@\n", lib + "\n" if lib else "")
    # an export section left with nothing but its targets
    t = re.sub(r"  - targets:[^\n]*\n(?=  - |\.\.\.|undefineds|$)", "", t)
    return re.sub(r"exports:\s*\n(?=\.\.\.)", "", t)


n = 0
for d, dirs, files in os.walk(src):
    rel = os.path.relpath(d, src); out = os.path.normpath(os.path.join(dst, rel)); os.makedirs(out, exist_ok=True)
    for x in list(dirs):   # folders that are links (a framework's Headers -> Versions/...): the same link
        p = os.path.join(d, x)
        if os.path.islink(p):
            dirs.remove(x); os.symlink(os.readlink(p), os.path.join(out, x))
        elif x in ("include", "Headers", "Modules") or x.endswith(".swiftmodule"):   # nothing to change inside
            dirs.remove(x); os.symlink(p, os.path.join(out, x))
    for f in files:
        p, q = os.path.join(d, f), os.path.join(out, f)
        if os.path.islink(p):
            os.symlink(os.readlink(p), q); continue
        if f.endswith(".tbd"):
            s = open(p, encoding="utf-8", errors="surrogateescape").read()
            if s.startswith("--- !tapi-tbd-v3"):
                s = v3to4(s)
            elif "tbd-version:" in s and "4" in s[:200]:
                s = LIST.sub(relabel, s); s = UUID.sub(lambda m: m.group(1) + MAP.get(m.group(2), m.group(2)), s)
            open(q, "w", encoding="utf-8", errors="surrogateescape").write(s); n += 1
        elif rel == "." and f in ("SDKSettings.plist", "SDKSettings.json"):
            pl = f.endswith(".plist"); o = plistlib.load(open(p, "rb")) if pl else json.load(open(p))
            v = o.get("Version", "16.5"); o["CanonicalName"] = f"iphonesimulator{v}"; o["DisplayName"] = f"Simulator - iOS {v}"
            o["MinimalDisplayName"] = f"Simulator - {v}"
            o.setdefault("DefaultProperties", {})["PLATFORM_NAME"] = "iphonesimulator"
            (plistlib.dump(o, open(q, "wb")) if pl else json.dump(o, open(q, "w")))
        else:
            os.symlink(p, q)
print(f"Simulator SDK: {n} library stubs relabelled")
