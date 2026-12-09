"""Print the iOS orientations (JSON list) for a Godot project's handheld orientation setting.
Usage: python3 ci/fast/godot_orient.py proj/project.godot"""
import json, re, sys

t = open(sys.argv[1], errors="replace").read()
m = re.search(r'(?m)^window/handheld/orientation\s*=\s*"?([\w]+)"?', t) or \
    re.search(r'(?ms)^\[display\].*?^window/handheld/orientation\s*=\s*"?([\w]+)"?', t)
v = (m.group(1) if m else "landscape").lower()
# Godot 4 stores numbers, Godot 3 names
v = {"0": "landscape", "1": "portrait", "2": "reverse_landscape", "3": "reverse_portrait",
     "4": "sensor_landscape", "5": "sensor_portrait", "6": "sensor"}.get(v, v)
L = ["UIInterfaceOrientationLandscapeLeft", "UIInterfaceOrientationLandscapeRight"]
P = ["UIInterfaceOrientationPortrait"]
out = {"landscape": L, "reverse_landscape": L, "sensor_landscape": L, "portrait": P, "reverse_portrait": P,
       "sensor_portrait": P + ["UIInterfaceOrientationPortraitUpsideDown"], "sensor": P + L}.get(v, L)
print(json.dumps(out))
