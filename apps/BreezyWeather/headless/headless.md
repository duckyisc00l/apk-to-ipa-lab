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
- droid-crash: uncaught on DefaultDispatcher-worker-3: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-4: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: uncaught on DefaultDispatcher-worker-6 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase

## Exploring (taps on the app's screens)
- tap 'java.lang.UnsatisfiedLinkError' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.09 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 13.7 ms, worst 13.7 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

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
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at ke.invokeSuspend(Unknown Source)
	at ke.invoke(Unknown Source)
	at ke.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)

droid: 13 widget provider(s) drawing their iPhone widgets
droid-crash: uncaught on DefaultDispatcher-worker-3: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at le.invokeSuspend(Unknown Source)
	at le.invoke(Unknown Source)
	at le.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	at oe.invoke(Unknown Source)
	at oe.invoke(Unknown Source)
	at s94.L(Unknown Source)
	at n81.b0(Unknown Source)
	at pe.d(Unknown Source)
	at pe.c(Unknown Source)
	at be3.d(Unknown Source)
	at qq6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@4426ce34, Dispatchers.IO]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "DefaultDispatcher-worker-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at ke.invokeSuspend(Unknown Source)
	at ke.invoke(Unknown Source)
	at ke.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	... 5 more

droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at le.invokeSuspend(Unknown Source)
	at le.invoke(Unknown Source)
	at le.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	at oe.invoke(Unknown Source)
	at oe.invoke(Unknown Source)
	at s94.L(Unknown Source)
	at n81.b0(Unknown Source)
	at pe.d(Unknown Source)
	at pe.c(Unknown Source)
	at be3.d(Unknown Source)
	at aq6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@c7b867a, Dispatchers.IO]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "DefaultDispatcher-worker-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at ke.invokeSuspend(Unknown Source)
	at ke.invoke(Unknown Source)
	at ke.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	... 5 more

droid-crash: uncaught on DefaultDispatcher-worker-4: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at le.invokeSuspend(Unknown Source)
	at le.invoke(Unknown Source)
	at le.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	at oe.invoke(Unknown Source)
	at oe.invoke(Unknown Source)
	at s94.L(Unknown Source)
	at n81.b0(Unknown Source)
	at pe.d(Unknown Source)
	at pe.c(Unknown Source)
	at be3.d(Unknown Source)
	at tp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@ec5b786, Dispatchers.IO]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "DefaultDispatcher-worker-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at ke.invokeSuspend(Unknown Source)
	at ke.invoke(Unknown Source)
	at ke.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	... 5 more

droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at le.invokeSuspend(Unknown Source)
	at le.invoke(Unknown Source)
	at le.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	at oe.invoke(Unknown Source)
	at oe.invoke(Unknown Source)
	at s94.L(Unknown Source)
	at n81.b0(Unknown Source)
	at pe.d(Unknown Source)
	at pe.c(Unknown Source)
	at be3.d(Unknown Source)
	at yp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@3bf064a2, Dispatchers.IO]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "DefaultDispatcher-worker-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at ke.invokeSuspend(Unknown Source)
	at ke.invoke(Unknown Source)
	at ke.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	... 5 more

droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at le.invokeSuspend(Unknown Source)
	at le.invoke(Unknown Source)
	at le.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	at oe.invoke(Unknown Source)
	at oe.invoke(Unknown Source)
	at s94.L(Unknown Source)
	at n81.b0(Unknown Source)
	at pe.d(Unknown Source)
	at pe.c(Unknown Source)
	at be3.d(Unknown Source)
	at rp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@250d5f9c, Dispatchers.IO]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "DefaultDispatcher-worker-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at io.requery.android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at b5.invoke(Unknown Source)
	at ht5.getValue(Unknown Source)
	at fi.n(Unknown Source)
	at bi.invoke(Unknown Source)
	at fi.d(Unknown Source)
	at fi.k(Unknown Source)
	at sg5.a(Unknown Source)
	at ke.invokeSuspend(Unknown Source)
	at ke.invoke(Unknown Source)
	at ke.invoke(Unknown Source)
	at oe.invokeSuspend(Unknown Source)
	... 5 more

droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
droid-crash: uncaught on DefaultDispatcher-worker-6 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
```
