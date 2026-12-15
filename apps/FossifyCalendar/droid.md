# Android-lite: FossifyCalendar

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 363 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.4M
dex2jar: 1 dex files -> 5179 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 772 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 282 with too small a max stack
ctorfix: 776 constructors put back in 736 classes
app classes: 5290 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 17 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 610 files from the APK added to app.jar
coverage: 99.3% (50875 of 51214 framework uses), 64 missing classes, 102 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.widget.Magnifier$Builder (7)
- android.graphics.pdf.PdfDocument (5)
- android.icu.text.BreakIterator (5)
- android.media.MediaDrm (5)
- android.print.PrintAttributes$Builder (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.print.PrintDocumentInfo$Builder (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.view.ContentInfo (3)
verify: 0 of 34171 app methods have code the JVM cannot map
autostub: 85 classes generated (111 overrides inherited from the runtime), 103 members added, 0 filled in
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
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Change view' -> opened a dialog
- tap 'Settings' -> opened SettingsActivity
- tap 'Go to previous month' -> the screen changed
- tap 'December' -> opened a dialog
- tap 'Go to next month' -> the screen changed
- tap '29 November' -> the screen changed
- tap 'Go to previous day' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 295 views measured
- one-view relayout: 0.28 ms, 99 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.calendar density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.calendar
droid: focus wg{2a7686a7 id 7f09052a}
droid: focus wg{2a7686a7 id 7f09052a}
droid: focus wg{2a7686a7 id 7f09052a}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
