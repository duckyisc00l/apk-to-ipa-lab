# Android-lite: Antimine

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4181 classes
ctorfix: 3 interface-method calls fixed in 2 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 292 constructors put back in 283 classes
app classes: 4181 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 16
compat: 2 missing methods rewritten, 9 without helper, 9 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 98.5% (47742 of 48478 framework uses), 50 missing classes, 289 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.opengl.GLES20 (94)
- android.transition.Transition (39)
- android.app.SearchableInfo (31)
- android.transition.TransitionSet (18)
- android.transition.TransitionValues (16)
- android.opengl.GLSurfaceView (12)
- android.location.Location (8)
- android.view.KeyCharacterMap (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.system.Os (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.widget.GridLayout (5)
- android.app.AppOpsManager (4)
- android.location.LocationManager (4)
- android.media.SoundPool$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.ViewAnimationUtils (4)
- android.view.inputmethod.BaseInputConnection (4)
autostub: 90 classes generated (88 overrides inherited from the runtime), 264 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.lucanlm.antimine density 3.0 screen 1170x2289
droid: application class dev.lucasnlm.antimine.MainApplication failed: java.lang.ExceptionInInitializerError
W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file
droid-crash: start dev.lucasnlm.antimine.main.MainActivity: java.lang.IllegalStateException: KoinApplication has not been started
	at t5.c.q(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.ThemedActivity$special$$inlined$inject$default$1.b(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.ThemedActivity$usingTheme$2.b(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.a.s(Unknown Source)
	at dev.lucasnlm.antimine.ui.ext.a.onCreate(Unknown Source)
	at dev.lucasnlm.antimine.main.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$7.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:223)
	at lab.droid.Droid.launch(Droid.java:127)
	at lab.droid.Droid.start(Droid.java:64)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for dev.lucanlm.antimine
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start dev.lucasnlm.antimine.main.MainActivity: java.lang.IllegalStateException: KoinApplication has not been started (2)
