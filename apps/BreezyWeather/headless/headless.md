SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start org.breezyweather.ui.main.MainActivity: java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'java.lang.UnsatisfiedLinkError' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 15 views measured
- one-view relayout: 0.13 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.breezyweather density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start org.breezyweather.ui.main.MainActivity: java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at a5.invoke(Unknown Source)
	at lp5.getValue(Unknown Source)
	at li.o(Unknown Source)
	at hi.invoke(Unknown Source)
	at li.d(Unknown Source)
	at li.l(Unknown Source)
	at lc5.a(Unknown Source)
	at me.invokeSuspend(Unknown Source)
	at me.invoke(Unknown Source)
	at me.invoke(Unknown Source)
	at qe.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at ki1.run(Unknown Source)
	at h6.run(Unknown Source)
	at bs5.run(Unknown Source)
	at e11.run(Unknown Source)

```
