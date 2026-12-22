# Android-lite: FossifyMessages

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.9M
dex2jar: 1 dex files -> 5398 classes
ctorfix: 44 interface-method calls fixed in 27 classes
ctorfix: 943 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2508 shared return tails copied onto their paths in 813 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 319 with too small a max stack, 313 new arrays given a slot of their own
ctorfix: 947 constructors put back in 888 classes
app classes: 5526 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 37 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 99.1% (48104 of 48541 framework uses), 69 missing classes, 85 missing members
type limit: already in MobiVM's compiler
sootcheck: 6170 classes, 35460 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.Telephony$Mms (26)
- android.telephony.SmsManager (24)
- android.provider.Telephony$Sms (18)
- android.graphics.Gainmap (17)
- android.telephony.PhoneNumberUtils (17)
- android.telephony.SubscriptionInfo (17)
- android.provider.Telephony$Threads (14)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.telephony.SmsMessage (11)
- android.widget.Magnifier (10)
- android.app.Notification$ProgressStyle (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.telephony.SubscriptionManager (9)
- android.provider.Telephony$Mms$Inbox (8)
- android.widget.Magnifier$Builder (7)
- android.drm.DrmConvertedStatus (6)
- android.drm.DrmManagerClient (6)
- android.icu.text.BreakIterator (5)
- android.media.MediaDrm (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
verify: 0 of 35460 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 87 classes generated (82 overrides inherited from the runtime), 86 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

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
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Exploring (taps on the app's screens)
- tap 'Search' -> the app closed its screen
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 24 views measured
- one-view relayout: 0.10 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 0.7 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.messages density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: An unknown error occurred

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- the app closed its first screen 8 times in a row at launch; not restarting it again (3)
