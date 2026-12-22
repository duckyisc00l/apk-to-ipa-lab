# Android-lite: FossifyNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.8M
dex2jar: 1 dex files -> 5156 classes
ctorfix: 32 interface-method calls fixed in 20 classes
ctorfix: 788 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1436 shared return tails copied onto their paths in 623 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 239 with too small a max stack, 241 new arrays given a slot of their own
ctorfix: 792 constructors put back in 756 classes
app classes: 5262 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 16 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 99.5% (44015 of 44245 framework uses), 47 missing classes, 78 missing members
type limit: already in MobiVM's compiler
sootcheck: 5699 classes, 30493 methods read, 0 MobiVM can't read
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
- android.text.method.ArrowKeyMovementMethod (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.media.MediaScannerConnection (2)
- android.print.PrintAttributes$Builder (2)
- android.view.ScrollCaptureTarget (2)
verify: 0 of 30493 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 63 classes generated (96 overrides inherited from the runtime), 79 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Create a new note' -> opened a dialog
- tap 'Previous' -> nothing changed
- tap 'Next' -> nothing changed
- tap 'Insert text here' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 22 views measured
- one-view relayout: 0.24 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 4.0 ms, worst 81.1 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: focus org.fossify.commons.views.MyEditText{56c4278e id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{56c4278e id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{5a3bc7ed id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{5a3bc7ed id 7f0903b7}
D/ProfileInstaller: Installing profile for org.fossify.notes
droid: focus org.fossify.commons.views.MyEditText{63fbfaeb id 7f09030e}
droid: focus org.fossify.commons.views.MyEditText{63fbfaeb id 7f09030e}
droid: focus org.fossify.commons.views.MyEditText{5a3bc7ed id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{63fbfaeb id 7f09030e}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus com.google.android.material.textfield.TextInputEditText{2c1156a7 id 7f090204}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
