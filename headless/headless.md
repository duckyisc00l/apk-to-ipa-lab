SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 39 in h 1170x2289, 64 or more colours on screen

## Missing Android features hit
- system service textservices
- android.view.View.requestUnbufferedDispatch()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.davquar.halfdot density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service textservices
W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
W/AccessibilityBridge: can't access childNodeIdsField with reflection
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
E/SecureStorageAndroid: StorageCipher initialization failed
java.security.NoSuchProviderException: No such provider: AndroidKeyStoreBCWorkaround
	at java.base/javax.crypto.Cipher.getInstance(Cipher.java:647)
	at a0.f.i(Unknown Source)
	at a0.f.a(Unknown Source)
	at a0.h.<init>(Unknown Source)
	at a0.j.a(Unknown Source)
	at a0.m.a(Unknown Source)
	at z.a.i(Unknown Source)
	at z.a.f(Unknown Source)
	at z.a.m(Unknown Source)
	at z.e$b.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)

E/SecureStorageAndroid: StorageCipher initialization failed
java.security.NoSuchProviderException: No such provider: AndroidKeyStoreBCWorkaround
	at java.base/javax.crypto.Cipher.getInstance(Cipher.java:647)
	at a0.f.i(Unknown Source)
	at a0.f.a(Unknown Source)
	at a0.h.<init>(Unknown Source)
	at a0.j.a(Unknown Source)
	at a0.m.a(Unknown Source)
	at z.a.i(Unknown Source)
	at z.a.f(Unknown Source)
	at z.a.m(Unknown Source)
	at z.e$b.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)

droid: SurfaceView surface held 1985 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.view.View.requestUnbufferedDispatch()
```
