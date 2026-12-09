# Android-lite: FossifyKeyboard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 5074 classes
ctorfix: 32 interface-method calls fixed in 20 classes
ctorfix: 777 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 230 with too small a max stack
ctorfix: 781 constructors put back in 745 classes
app classes: 5177 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 13 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 611 files from the APK added to app.jar
coverage: 98.4% (43169 of 43891 framework uses), 78 missing classes, 253 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (31)
- android.inputmethodservice.InputMethodService (24)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.view.inputmethod.InputMethodInfo (7)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.inputmethod.ExtractedTextRequest (5)
- android.content.UriPermission (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.icu.text.BreakIterator (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
autostub: 118 classes generated (141 overrides inherited from the runtime), 254 members added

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
- full relayout: 0.6 ms, 60 views measured
- one-view relayout: 0.13 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.keyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start org.fossify.keyboard.activities.MainActivity: java.lang.NullPointerException: findDrawableByLayerId(...) must not be null
	at org.fossify.keyboard.activities.MainActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at b.j.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at b5.i.a(Unknown Source)
	at D0.c.Z(Unknown Source)
	at org.fossify.keyboard.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.keyboard
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.fossify.keyboard.activities.MainActivity: java.lang.NullPointerException: findDrawableByLayerId(...) must not be null (2)
