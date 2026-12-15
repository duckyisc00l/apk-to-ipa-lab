#!/usr/bin/env python3
"""App name, version, orientation and icon file from a res.json bundle, tab-separated (for build.sh)."""
import json, sys, re
d = json.load(open(sys.argv[1])); m = d["manifest"]; v = d.get("values", {})
def s(x, depth=0):
    if not x or depth > 5: return x
    mm = re.match(r"@(?:\+)?string/(.+)", x)
    return s(v.get("string", {}).get(mm.group(1), x), depth + 1) if mm else x
from xml.sax.saxutils import escape
label = escape((s(m.get("label")) or d["package"].split(".")[-1]).strip().replace("\t", " "))
act = m.get("activities", {}).get(m.get("launcher") or "", {})
o = act.get("orientation", "")
orient = {"1": "portrait", "7": "portrait", "9": "portrait", "12": "portrait", "0": "landscape", "6": "landscape", "8": "landscape", "11": "landscape"}.get(o, "any")
# res.py draws the home screen icon (adaptive, vector or bitmap) into lab-appicon.png; older bundles: the icon's own file
icon = (m.get("icon") or "").split("/")[-1]
dr = (d["drawables"].get("mipmap/" + icon) if "mipmap/" in (m.get("icon") or "") else None) or (d["drawables"].get(icon) if icon else None)
f = m.get("appIcon") or (dr.get("file", "-") if isinstance(dr, dict) else "-")
perms = set(m.get("permissions") or [])
# what iOS must be told before the app may ask: camera, microphone (the Info.plist usage strings)
uses = ",".join(k for k, p in (("camera", "android.permission.CAMERA"), ("mic", "android.permission.RECORD_AUDIO")) if p in perms) or "-"
print("\t".join([label or "App", m.get("versionName") or "1.0", str(m.get("versionCode") or "1"), orient, f or "-", uses]))
