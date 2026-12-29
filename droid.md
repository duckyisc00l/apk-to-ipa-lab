# Android-lite: FeatCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 5309 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 2158 shared return tails copied onto their paths in 1185 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 53 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5309 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 49 files from the APK added to app.jar
coverage: 98.3% (28790 of 29278 framework uses), 31 missing classes, 132 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5953 classes, 39251 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (16)
- android.location.GnssStatus (15)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.location.GpsStatus (4)
- android.database.AbstractWindowedCursor (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 39251 app methods have code the JVM cannot map
autostub: 50 classes generated (30 overrides inherited from the runtime), 130 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 12000` -> ok
- `shot 01-checks` -> saved 01-checks.png
- `dump 01-checks` -> saved 01-checks.tree.txt
- `notifytap Check notification | Reply | hi from the bench` -> ok
- `wait 800` -> ok
- `notifytap Check notification | Mark done` -> ok
- `wait 800` -> ok
- `notifytap Check notification` -> ok
- `wait 1500` -> ok
- `shot 02-tapped` -> saved 02-tapped.png
- `dump 02-tapped` -> saved 02-tapped.tree.txt
- `expect text:PASS notification tap` -> PASS
- `back` -> ok
- `wait 800` -> ok
- `tile 0` -> ok
- `wait 2500` -> ok
- `sms +15550100 | You WIN a free cruise, reply YES` -> junk
- `sms Bank | Your code is 123456, good for ten minutes and longer than one part of a text message can hold` -> allowed
- `pad connect` -> ok
- `pad A` -> ok
- `pad stick 0.6 0` -> ok
- `wait 500` -> ok
- `dump 03-all` -> saved 03-all.tree.txt
- `expectnot text:FAIL` -> PASS
- `expect text:PASS notification posted` -> PASS
- `expect text:PASS notification reply` -> PASS
- `expect text:PASS notification button` -> PASS
- `expect text:PASS haptics` -> PASS
- `expect text:PASS alarm clock` -> PASS
- `expect text:PASS alarm` -> PASS
- `expect text:PASS job` -> PASS
- `expect text:PASS work` -> PASS
- `expect text:PASS biometric` -> PASS
- `expect text:PASS keyguard` -> PASS
- `expect text:PASS sms send` -> PASS
- `expect text:PASS contacts query` -> PASS
- `expect text:PASS contact pick` -> PASS
- `expect text:PASS calendar query` -> PASS
- `expect text:PASS calendar delete` -> PASS
- `expect text:PASS calendar insert intent` -> PASS
- `expect text:PASS speech` -> PASS
- `expect text:PASS speech intent` -> PASS
- `expect text:PASS print` -> PASS
- `expect text:PASS foreground service` -> PASS
- `expect text:PASS tile click` -> PASS
- `expect text:PASS spam filter junk` -> PASS
- `expect text:PASS spam filter clean` -> PASS
- `expect text:PASS gamepad connect` -> PASS
- `expect text:PASS gamepad button` -> PASS
- `expect text:PASS gamepad stick` -> PASS
- `expect text:PASS bonjour find` -> PASS
- `expect text:PASS bonjour announce` -> PASS
- `expect text:PASS bluetooth scan` -> PASS
- `expect text:PASS bluetooth read` -> PASS
- `expect text:PASS bluetooth notify` -> PASS

## Missing Android features hit

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 98.3% of Android uses covered
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: methods too big for MobiVM's array-bounds analysis keep their bounds checks
type limit: big methods are typed with Soot's older type assigner when it can
autostub: 50 classes generated (30 overrides inherited from the runtime), 130 members added, 0 filled in
app: Feat Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
iPhone extensions: widgets smsfilter alarm
reach: 41461 methods, under 60000: every class is kept
case fix: no class names that differ only in case
licences: notices for 4 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 3225m
classes unchanged since the last arm64-simulator build: 0 of 3147 (no earlier build here)
Simulator build: exit 0 in 257 s
appex: widget extension com.duckyisc00l.featcheck.widgets added (0 widgets, small, medium and large; 1 Control Center control; Live Activities on)
appex: SMS spam filter com.duckyisc00l.featcheck.smsfilter added (125 MB; Settings > Apps > Messages > Unknown & Spam turns it on)
appex: iPhone alarms (AlarmKit, iOS 26) for setAlarmClock added
classes unchanged since the last arm64 build: 0 of 3147 (no earlier build here)
iPhone build: exit 0 in 282 s
/var/folders/td/609dj45d7gl546wl1mn7dsbh0000gn/T/appex-7czapcbe/Payload/FeatCheck.app/PlugIns/SmsFilter.appex: replacing existing signature
/var/folders/td/609dj45d7gl546wl1mn7dsbh0000gn/T/appex-7czapcbe/Payload/FeatCheck.app: replacing existing signature
appex: widget extension com.duckyisc00l.featcheck.widgets added (0 widgets, small, medium and large; 1 Control Center control; Live Activities on)
appex: SMS spam filter com.duckyisc00l.featcheck.smsfilter added (53 MB; Settings > Apps > Messages > Unknown & Spam turns it on)
appex: iPhone alarms (AlarmKit, iOS 26) for setAlarmClock added
IPA: debug symbols moved out to FeatCheck-symbols.zip (42.6 MB -> 29.7 MB)
total 85376
drwxr-xr-x   6 runner  staff       192 Dec 29 23:00 .
drwxr-xr-x  17 runner  staff       544 Dec 29 22:54 ..
-rw-r--r--   1 runner  staff  12858881 Dec 29 23:00 FeatCheck-symbols.zip
drwxrwxrwx  10 runner  staff       320 Dec 29 22:59 FeatCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 29 22:58 FeatCheck.app.dSYM
-rw-r--r--   1 runner  staff  29700673 Dec 29 23:00 FeatCheck.ipa
missing parts: 0 Android parts called but not translated; 98.3% of Android uses covered; IPA built
