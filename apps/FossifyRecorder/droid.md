# Android-lite: FossifyRecorder

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5287 classes
ctorfix: 83 interface-method calls fixed in 50 classes
ctorfix: 2 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 748 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 147 with too small a max stack
ctorfix: 752 constructors put back in 713 classes
app classes: 5390 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 14 missing methods rewritten, 2 without helper, 17 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 98.3% (41537 of 42245 framework uses), 72 missing classes, 254 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (47)
- android.graphics.Gainmap (17)
- android.media.MediaRecorder (15)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.media.AudioRecord (6)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.content.UriPermission (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
autostub: 115 classes generated (105 overrides inherited from the runtime), 255 members added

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
- android.provider.DocumentsContract.buildTreeDocumentUri()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 21 views measured
- one-view relayout: 0.22 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.voicerecorder density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.provider.DocumentsContract.buildTreeDocumentUri()
droid-crash: start org.fossify.voicerecorder.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null
	at y40.d(Unknown Source)
	at y40.l(Unknown Source)
	at k90.o(Unknown Source)
	at of1.invoke(Unknown Source)
	at bn.G(Unknown Source)
	at org.fossify.voicerecorder.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at xy.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at k3.invoke(Unknown Source)
	at dw2.k0(Unknown Source)
	at org.fossify.voicerecorder.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.voicerecorder
```

## Not covered yet: Android parts the app called while running (calls)
- android.provider.DocumentsContract.buildTreeDocumentUri() (2)

## Errors the runtime caught (the app kept going)
- start org.fossify.voicerecorder.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null (2)
