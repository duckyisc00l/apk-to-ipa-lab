SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.WindowInsets.getRoundedCorner()
- ContentResolver.query content://media

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.anilbeesetti.nextplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.view.WindowInsets.getRoundedCorner()
droid-missing: ContentResolver.query content://media
droid-crash: uncaught on main: java.lang.IllegalStateException: MediaStore returned no cursor for the video query
	at ms1.u(Unknown Source)
	at oq.r(Unknown Source)
	at oq.l(Unknown Source)
	at bv6.h(Unknown Source)
	at uq2.B0(Unknown Source)
	at qi.r(Unknown Source)
	at qi.b(Unknown Source)
	at s22.h(Unknown Source)
	at qh6.n(Unknown Source)
	at ph6.r(Unknown Source)
	at l20.g(Unknown Source)
	at af1.run(Unknown Source)
	at jb2.run(Unknown Source)
	at u17.run(Unknown Source)
	at mv0.run(Unknown Source)
	Suppressed: java.lang.IllegalStateException: MediaStore returned no cursor for the video query
		... 15 more
	Suppressed: ad1: [gr6{Cancelling}@29314cc9, Dispatchers.Main.immediate]

D/ProfileInstaller: Installing profile for dev.anilbeesetti.nextplayer
```
