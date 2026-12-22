# Android-lite: FossifyRecorder

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5287 classes
ctorfix: 83 interface-method calls fixed in 50 classes
ctorfix: 2 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 748 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2174 shared return tails copied onto their paths in 823 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 147 with too small a max stack, 257 new arrays given a slot of their own
ctorfix: 752 constructors put back in 713 classes
app classes: 5390 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 20 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 99.4% (42007 of 42245 framework uses), 43 missing classes, 81 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6034 classes, 36330 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.widget.Magnifier$Builder (7)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.media.MediaDrm (3)
- android.media.MediaScannerConnection (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
verify: 0 of 36330 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.1M for both iPhone and Simulator)
autostub: 61 classes generated (89 overrides inherited from the runtime), 82 members added, 0 filled in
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
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> opened a dialog
- tap '00:00' -> opened a dialog
- tap 'Previous' -> opened a dialog
- tap 'Play / Pause' -> opened a dialog
- tap 'Next' -> opened a dialog
- tap 'The recycle bin is empty' -> opened a dialog
- tap 'Player' -> opened a dialog
- tap 'Recycle bin' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 102 views measured
- one-view relayout: 0.11 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 2.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.voicerecorder density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_voicerecorder_helpers_MyWidgetRecordDisplayProvider-small drawn 510x510 px, 1 place(s) to tap, in 30 ms
droid: widget org_fossify_voicerecorder_helpers_MyWidgetRecordDisplayProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget org_fossify_voicerecorder_helpers_MyWidgetRecordDisplayProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
D/ProfileInstaller: Installing profile for org.fossify.voicerecorder
droid: focus dh{7ceb3185 id 7f090375}
droid: focus dh{7ceb3185 id 7f090375}
droid: focus dh{7ceb3185 id 7f090375}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
