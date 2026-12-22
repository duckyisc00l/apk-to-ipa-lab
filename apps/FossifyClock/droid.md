# Android-lite: FossifyClock

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.4M
dex2jar: 1 dex files -> 5361 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1381 shared return tails copied onto their paths in 620 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 240 with too small a max stack, 244 new arrays given a slot of their own
ctorfix: 874 constructors put back in 837 classes
app classes: 5471 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 22 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 611 files from the APK added to app.jar
coverage: 99.5% (44950 of 45171 framework uses), 40 missing classes, 80 missing members
type limit: already in MobiVM's compiler
sootcheck: 6115 classes, 34459 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaDrm (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
verify: 0 of 34459 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 58 classes generated (80 overrides inherited from the runtime), 81 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.AnalogClock.<init>

## Exploring (taps on the app's screens)
- tap '1:56:52 PM' -> nothing changed
- tap 'Tue, 22 Dec' -> nothing changed
- tap '1:56:53 PM' -> nothing changed
- tap '7:00 am' -> opened a dialog
- tap '1:56:54 PM' -> nothing changed
- tap 'Mon, Tue, Wed, Thu, Fri' -> opened a dialog
- tap '1:56:55 PM' -> nothing changed
- tap '9:00 am' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 1 in 1 s (12 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.4 ms, 101 views measured
- one-view relayout: 0.69 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 51.0 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.widget.AnalogClock.<init>
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 40 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 18 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
D/ProfileInstaller: Installing profile for org.fossify.clock
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's

## Not covered yet: Android parts the app called while running (calls)
- android.widget.AnalogClock.<init> (2)
