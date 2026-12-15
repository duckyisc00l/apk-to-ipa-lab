# Android-lite: FossifyContacts

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.0M
dex2jar: 2 dex files -> 11061 classes
ctorfix: 205 interface-method calls fixed in 134 classes
ctorfix: 2 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 351 with too small a max stack
ctorfix: 4 constructors put back in 4 classes
app classes: 11054 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 99.4% (48837 of 49140 framework uses), 52 missing classes, 88 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.transition.TransitionSet (17)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$Builder (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.telephony.PhoneNumberUtils (7)
- android.widget.Magnifier$Builder (7)
- android.icu.text.BreakIterator (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.graphics.drawable.AnimatedStateListDrawable (2)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 69284 app methods have code the JVM cannot map
autostub: 75 classes generated (102 overrides inherited from the runtime), 90 members added, 0 filled in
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
- `explore 8` -> 8 taps, 5 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Sort by' -> opened a dialog
- tap 'Filter' -> opened a dialog
- tap 'Change filter' -> opened a dialog
- tap 'Add favorites' -> opened a dialog
- tap 'Create group' -> opened a dialog
- tap 'handleImage' -> nothing changed
- tap 'Favorites' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 98 views measured
- one-view relayout: 0.43 ms, 20 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.contacts density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.contacts
droid: focus androidx.appcompat.widget.l{5669c5fb id 7f090431}
droid: focus androidx.appcompat.widget.l{5669c5fb id 7f090431}
droid: focus androidx.appcompat.widget.l{5669c5fb id 7f090431}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus com.google.android.material.textfield.TextInputEditText{4cc61eb1 id 7f09022a}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
