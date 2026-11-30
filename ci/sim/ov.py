#!/usr/bin/env python3
"""Where is an on-screen control (ci/touch overlay)? The overlay logs one line per control:
   TC: control "Fire" center 780.0 340.0 size 76.0 view 874.0 402.0      (points, in the app's own view)
usage: ov.py <console log> <label> <screen width pts> <screen height pts> [dir] [fraction]
prints "X% Y%" (of the screen AXe sees) for the control's centre; with a direction (left/right/up/down) prints
"X1% Y1% X2% Y2%": from the centre to a point `fraction` of the control's radius away (a joystick push).
If the app is landscape but AXe's screen is portrait (AXe 1.6.0 gives raw portrait points), the app's view is the
screen turned a quarter: the app's top is the screen's right side (checked on the Simulator screenshots)."""
import re, sys
log, label, sw, sh = sys.argv[1], sys.argv[2], float(sys.argv[3]), float(sys.argv[4])
d = sys.argv[5] if len(sys.argv) > 5 else None
frac = float(sys.argv[6]) if len(sys.argv) > 6 else 0.7
rx = re.compile(r'control "%s" center ([\d.]+) ([\d.]+) size ([\d.]+) view ([\d.]+) ([\d.]+)' % re.escape(label))
m = rx.findall(open(log, errors="replace").read())
if not m:
    sys.exit("no overlay line for control %r in %s" % (label, log))
cx, cy, size, vw, vh = map(float, m[-1])
def conv(x, y):
    if vw > vh and sw < sh:        # app landscape, screen portrait: turned a quarter
        return 100 * (1 - y / vh), 100 * x / vw
    return 100 * x / vw, 100 * y / vh
out = conv(cx, cy)
if d:
    r = size / 2 * frac
    dx, dy = {"left": (-r, 0), "right": (r, 0), "up": (0, -r), "down": (0, r)}[d]
    out = out + conv(cx + dx, cy + dy)
print(" ".join("%.1f%%" % v for v in out))
