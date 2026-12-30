SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-app` -> saved 01-app.png
- `expect text:VPN: off` -> PASS
- `tap text:Connect` -> ok
- `wait 1000` -> ok
- `shot 02-after-connect` -> saved 02-after-connect.png
- `expect text:VPN: not allowed` -> PASS

## Missing Android features hit
- VPN: this build can't make an iPhone VPN (no Network Extension)

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 11 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.vpncheck density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: VPN: this build can't make an iPhone VPN (no Network Extension)
```
