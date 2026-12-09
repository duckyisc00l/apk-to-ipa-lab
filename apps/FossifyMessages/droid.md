# Android-lite: FossifyMessages

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 5398 classes
ctorfix: 44 interface-method calls fixed in 27 classes
ctorfix: 943 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 319 with too small a max stack
ctorfix: 947 constructors put back in 888 classes
app classes: 5526 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 30 missing methods rewritten, 4 without helper, 17 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 98.1% (47640 of 48541 framework uses), 103 missing classes, 266 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.Telephony$Mms (26)
- android.telephony.SmsManager (24)
- android.provider.Telephony$Sms (18)
- android.graphics.Gainmap (17)
- android.telephony.PhoneNumberUtils (17)
- android.telephony.SubscriptionInfo (17)
- android.provider.DocumentsContract (15)
- android.provider.Telephony$Threads (14)
- android.provider.ContactsContract$Data (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.telephony.SmsMessage (11)
- android.widget.Magnifier (10)
- android.app.Notification$ProgressStyle (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.telephony.SubscriptionManager (9)
- android.app.role.RoleManager (8)
- android.provider.Telephony$Mms$Inbox (8)
- android.provider.ContactsContract$Contacts (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.drm.DrmConvertedStatus (6)
autostub: 149 classes generated (116 overrides inherited from the runtime), 267 members added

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
- full relayout: 0.4 ms, 25 views measured
- one-view relayout: 0.22 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.messages density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service android.app.role.RoleManager
droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local5>" is null
	at l80.a(Unknown Source)
	at f.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:32)

D/ProfileInstaller: Installing profile for org.fossify.messages
```

## Not covered yet: Android parts the app called while running (calls)
- system service android.app.role.RoleManager (2)

## Errors the runtime caught (the app kept going)
- Handler: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local5>" is null (2)
