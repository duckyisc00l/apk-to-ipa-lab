SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?colorM3SurfaceVariant (a theme attribute the theme doesn't set)
- drawable ?appkitToolbarBackground (a theme attribute the theme doesn't set)
- drawable ?colorM3OutlineVariant (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Moshidon' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 45 views measured
- one-view relayout: 0.32 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 1.3 ms, worst 1.3 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start org.joinmastodon.android.moshinda density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PushSubscriptionManager: tryRegisterFCM: no token found or app was updated. Trying to get push token...
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid-missing: drawable ?colorM3SurfaceVariant (a theme attribute the theme doesn't set)
droid-missing: drawable ?appkitToolbarBackground (a theme attribute the theme doesn't set)
droid-missing: drawable ?colorM3OutlineVariant (a theme attribute the theme doesn't set)
I/PushSubscriptionManager: Successfully registered for FCM
```
