SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- VPN: this build can't make an iPhone VPN (no Network Extension)

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 42 views measured
- one-view relayout: 0.09 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dnsfilter.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: VPN: this build can't make an iPhone VPN (no Network Extension)
```
