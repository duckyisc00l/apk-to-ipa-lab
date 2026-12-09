# Android-lite: KDEConnect

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 8579 classes
ctorfix: 1268 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1274 constructors put back in 1215 classes
app classes: 8763 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 10 missing methods rewritten, 14 without helper, 65 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 97.7% (46354 of 47451 framework uses), 131 missing classes, 323 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.accessibilityservice.AccessibilityService (27)
- android.bluetooth.BluetoothSocket (22)
- android.transition.Transition (22)
- android.bluetooth.BluetoothDevice (19)
- android.telephony.SmsManager (19)
- android.drm.DrmManagerClient (17)
- android.provider.DocumentsContract (17)
- android.service.controls.Control$StatefulBuilder (17)
- android.net.nsd.NsdServiceInfo (16)
- android.transition.TransitionSet (16)
- android.provider.Telephony$Mms (15)
- android.telephony.SubscriptionInfo (14)
- android.app.Notification$ProgressStyle (11)
- android.inputmethodservice.InputMethodService (11)
- android.telephony.SubscriptionManager (10)
- android.widget.Magnifier (10)
- android.accessibilityservice.GestureDescription$Builder (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.service.notification.NotificationListenerService (8)
- android.provider.Telephony$Mms$Inbox (7)
- android.system.Os (7)
autostub: 171 classes generated (152 overrides inherited from the runtime), 296 members added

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.kde.kdeconnect_tp density 3.0 screen 1170x2289
droid-crash: provider androidx.startup.InitializationProvider: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.Util.beginSection(java.lang.String)'
	at androidx.startup.InitializationProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/KdeConnect/Application: onCreate
D/ThemeUtil: Theme preference not set, using system default.
I/KDE/SslHelper: Key algorithm: EC
I/KDE/SslHelper: Generating a certificate
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(org.bouncycastle.asn1.x500.style.BCStyle)'
	at org.kde.kdeconnect.helpers.security.SslHelper.initialiseCertificate(Unknown Source)
	at org.kde.kdeconnect.KdeConnect.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.kde.kdeconnect.ui.MainActivity: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.Util.setDecorFitsSystemWindows(android.view.Window, boolean)'
	at androidx.activity.EdgeToEdgeApi29.setUp(Unknown Source)
	at androidx.activity.EdgeToEdge$$ExternalSyntheticLambda0.run(Unknown Source)
	at coil3.util.UtilsKt.enable(Unknown Source)
	at coil3.util.UtilsKt.enable$default(Unknown Source)
	at org.kde.kdeconnect.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.kde.kdeconnect.ui.MainActivity: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.Util.setDecorFitsSystemWindows(android.view.Window, boolean)' (2)
- provider androidx.startup.InitializationProvider: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.Util.beginSection(java.lang.String)' (2)
- Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(org.bouncycastle.asn1.x500.style.BCStyle)' (2)
