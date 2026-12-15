# Android-lite: BreezyWeather

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
Detail Error Information in File ./classes-error.zip
dex2jar: 1 dex files -> 8602 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1105 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1111 constructors put back in 1081 classes
app classes: 8722 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 73
compat: 16 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 15 files from the APK added to app.jar
coverage: 99.0% (51168 of 51695 framework uses), 69 missing classes, 114 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.MeasureUnit (45)
- android.widget.Magnifier (10)
- android.icu.text.DateTimePatternGenerator (9)
- android.icu.number.LocalizedNumberFormatter (8)
- android.icu.text.MeasureFormat (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.drm.DrmManagerClient (5)
- android.icu.util.Measure (5)
- android.icu.util.ULocale$Builder (5)
- android.media.MediaDrm (5)
- android.text.BidiFormatter (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.service.quicksettings.Tile (4)
- android.text.PrecomputedText$Params (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
verify: 0 of 49363 app methods have code the JVM cannot map
autostub: 93 classes generated (103 overrides inherited from the runtime), 114 members added, 0 filled in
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.breezyweather.ui.main.MainActivity: java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
