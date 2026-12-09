# Android-lite: FossifyPaint

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6104 classes
ctorfix: 43 interface-method calls fixed in 27 classes
ctorfix: 757 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 245 with too small a max stack
ctorfix: 761 constructors put back in 731 classes
app classes: 6206 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 608 files from the APK added to app.jar
coverage: 98.6% (58497 of 59340 framework uses), 101 missing classes, 269 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (39)
- android.provider.DocumentsContract (31)
- android.transition.TransitionSet (18)
- android.graphics.Gainmap (16)
- android.transition.TransitionValues (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.system.Os (6)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.graphics.pdf.PdfDocument (5)
- android.media.MediaDrm (5)
- android.print.PrintAttributes$Builder (5)
- android.sax.Element (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.content.UriPermission (4)
autostub: 145 classes generated (132 overrides inherited from the runtime), 268 members added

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
- full relayout: 0.4 ms, 29 views measured
- one-view relayout: 0.21 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.paint density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start org.fossify.paint.activities.MainActivity: java.lang.NullPointerException: getProgressDrawable(...) must not be null
	at org.fossify.commons.views.MySeekBar.a(Unknown Source)
	at z4.l.n(Unknown Source)
	at org.fossify.paint.activities.MainActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at b.j.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at k4.i.a(Unknown Source)
	at z4.l.l(Unknown Source)
	at org.fossify.paint.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.paint
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.fossify.paint.activities.MainActivity: java.lang.NullPointerException: getProgressDrawable(...) must not be null (2)
