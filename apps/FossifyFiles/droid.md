# Android-lite: FossifyFiles

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6022 classes
ctorfix: 99 interface-method calls fixed in 43 classes
ctorfix: 789 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 318 with too small a max stack
ctorfix: 793 constructors put back in 750 classes
app classes: 6147 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 99.4% (52344 of 52683 framework uses), 57 missing classes, 98 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.graphics.Gainmap (17)
- android.transition.TransitionSet (16)
- android.telephony.PhoneNumberUtils (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.widget.Magnifier$Builder (7)
- android.icu.text.BreakIterator (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.MediaDrm (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)
verify: 0 of 42988 app methods have code the JVM cannot map
autostub: 78 classes generated (104 overrides inherited from the runtime), 99 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Sort by' -> opened a dialog
- tap 'Add to favorites' -> the screen changed
- tap 'Go to favorite' -> opened a dialog
- tap 'Internal' -> nothing changed
- tap 'files' -> the screen changed
- tap '0 items' -> the screen changed
- tap 'Go to home folder' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 142 views measured
- one-view relayout: 0.57 ms, 18 views measured

## Notes (system actions)
- open Settings (this app's page)

## Log (last 200 lines)
```
droid: start org.fossify.filemanager density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.filemanager
droid: focus hj{1608bcbd id 7f0903e8}
droid: focus hj{1608bcbd id 7f0903e8}
droid: focus hj{1608bcbd id 7f0903e8}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
headless: open Settings (this app's page)
W/Glide: Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored
```

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "/system/bin/sh": an iPhone app can't start other programs (18)
