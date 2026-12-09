# Android-lite: FossifyPhone

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 5271 classes
ctorfix: 46 interface-method calls fixed in 25 classes
ctorfix: 810 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 247 with too small a max stack
ctorfix: 814 constructors put back in 777 classes
app classes: 5379 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 13 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1784 files from the APK added to app.jar
coverage: 98.4% (45071 of 45823 framework uses), 80 missing classes, 247 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Call (31)
- android.telephony.PhoneNumberUtils (25)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.provider.ContactsContract$Data (10)
- android.telecom.InCallService (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.telecom.Call$Details (8)
- android.provider.ContactsContract$Contacts (7)
- android.telecom.TelecomManager (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.role.RoleManager (6)
- android.provider.DocumentsContract (6)
- android.telecom.CallScreeningService$CallResponse$Builder (6)
- android.telecom.PhoneAccountHandle (6)
- android.app.AppOpsManager (5)
- android.icu.text.BreakIterator (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.text.format.Time (5)
autostub: 120 classes generated (105 overrides inherited from the runtime), 248 members added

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
- system service android.app.role.RoleManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 24 views measured
- one-view relayout: 0.24 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.phone density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service android.app.role.RoleManager
droid-crash: start org.fossify.phone.activities.MainActivity: java.lang.NullPointerException
	at H4.a.W(Unknown Source)
	at org.fossify.phone.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at b.h.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at A5.d.a(Unknown Source)
	at U5.a.d0(Unknown Source)
	at org.fossify.phone.activities.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.fossify.phone
```

## Not covered yet: Android parts the app called while running (calls)
- system service android.app.role.RoleManager (2)

## Errors the runtime caught (the app kept going)
- start org.fossify.phone.activities.MainActivity: java.lang.NullPointerException (2)
