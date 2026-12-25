"""A Simulator steps file (ci/sim/steps/NAME.txt) as steps for the test bench: python3 steps.py IN OUT
Taps in % of the screen and waits carry over; things only a Simulator has (accessibility labels, Settings) are left out."""
import re, sys
out = ["wait 8000", "shot 00-early"]; n = 0
for l in open(sys.argv[1], encoding="utf-8"):
    l = l.strip(); w = l.split()
    if l.startswith("#bench "): out.append(l[7:]); continue   # for the bench alone
    if not l or l.startswith("#"): continue
    if w[0] == "wait": out.append(f"wait {int(float(w[1]) * 1000)}")
    elif w[0] in ("tap", "hold") and len(w) >= 3 and all(re.fullmatch(r"[\d.]+%", x) for x in w[1:3]): out.append(f"tapxy {w[1]} {w[2]}")
    elif w[0] == "two" and len(w) >= 5: out += ["two " + " ".join(w[1:5]) + " 2500", "shot " + (w[6] if len(w) > 6 else "two")]
    elif w[0] == "shot": out.append(f"shot {w[1]}")
if not any(o.startswith("tapxy") for o in out): out += ["wait 8000", "shot 01-later", "tapxy 50% 50%", "wait 4000", "shot 02-after-tap"]
total = 0; keep = []
for o in out:   # the bench gives a run about four minutes
    if o.startswith("wait"): total += int(o.split()[1])
    if total > 200000: break
    keep.append(o)
open(sys.argv[2], "w").write("\n".join(keep) + "\nshot 99-end\n")
