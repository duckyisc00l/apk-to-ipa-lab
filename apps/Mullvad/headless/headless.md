SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.11 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.mullvad.mullvadvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/mullvad: ManagementService connection state: Closed
droid: can't create service net.mullvad.mullvadvpn.app.service.MullvadVpnService: java.lang.UnsatisfiedLinkError: no mullvad_jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
I/mullvad: DaemonScreenEvent: Remove
D/ProfileInstaller: Installing profile for net.mullvad.mullvadvpn
```
