# Android-lite: BreezyWeather

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
Detail Error Information in File ./classes-error.zip
dex2jar: 1 dex files -> 8822 classes
ctorfix: 274 interface-method calls fixed in 145 classes
ctorfix: 1178 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3046 shared return tails copied onto their paths in 1015 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 183 with too small a max stack, 451 new arrays given a slot of their own
ctorfix: 1182 constructors put back in 1152 classes
app classes: 8943 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 73
compat: 23 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 15 files from the APK added to app.jar
coverage: 99.2% (50863 of 51263 framework uses), 66 missing classes, 109 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9587 classes, 49960 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.MeasureUnit (55)
- android.icu.text.DateTimePatternGenerator (10)
- android.service.wallpaper.WallpaperService$Engine (10)
- android.widget.Magnifier (10)
- android.icu.number.LocalizedNumberFormatter (8)
- android.icu.text.MeasureFormat (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.icu.util.Measure (6)
- android.service.quicksettings.TileService (6)
- android.app.RemoteAction (5)
- android.icu.util.ULocale$Builder (5)
- android.media.MediaDrm (5)
- android.text.BidiFormatter (5)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.service.quicksettings.Tile (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 49960 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.3M for both iPhone and Simulator)
autostub: 88 classes generated (85 overrides inherited from the runtime), 111 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.breezyweather.ui.main.MainActivity: java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- uncaught on DefaultDispatcher-worker-6: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-6 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-4: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-3: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-2: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-2 (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-1: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-1 (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
