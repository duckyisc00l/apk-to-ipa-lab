# Android-lite: FossifyCalendarFlat

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5179 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 769 constructors put back in 729 classes
app classes: 5177 (dropped 2 that the runtime provides)
compat: 15 missing methods rewritten, 1 without helper, 14 classes absent from the rt
java resources: 610 files from the APK added to app.jar
coverage: 96.1% (49197 of 51214 framework uses), 169 missing classes, 409 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (231)
- android.view.accessibility.AccessibilityRecord (72)
- android.widget.AutoCompleteTextView (63)
- android.view.ViewStructure (48)
- android.graphics.RenderNode (34)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (31)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (30)
- android.graphics.ColorSpace (25)
- android.graphics.ColorSpace$Named (25)
- android.view.FocusFinder (22)
- android.widget.DatePicker (21)
- android.graphics.fonts.Font$Builder (20)
- android.text.Selection (20)
- android.view.inputmethod.CursorAnchorInfo$Builder (19)
- android.graphics.Gainmap (17)
- android.graphics.Typeface$CustomFallbackBuilder (17)
- android.view.inputmethod.ExtractedText (16)
- android.graphics.fonts.FontFamily$Builder (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.RingtoneManager (12)
- android.view.autofill.AutofillValue (12)
verify: stack sizes recomputed in 210 classes
stack sizes recomputed in 210 classes; verify: 0 of 30390 app methods have code the JVM cannot map
autostub: 243 classes generated (267 overrides inherited from the runtime), 408 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.ActivityManager.getHistoricalProcessExitReasons()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.calendar density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.calendar
```
      2 droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()
autostub: 243 classes generated (267 overrides inherited from the runtime), 408 members added
app: Calendar 1.12.2 (25), orientation any
Simulator build: exit 0 in 411 s
iPhone build: exit 0 in 379 s
total 56744
drwxr-xr-x   5 runner  staff       160 Dec 14 21:08 .
drwxr-xr-x  10 runner  staff       320 Dec 14 21:02 ..
drwxrwxrwx  10 runner  staff       320 Dec 14 21:08 FossifyCalendarFlat.app
drwxrwxrwx   3 runner  staff        96 Dec 14 21:08 FossifyCalendarFlat.app.dSYM
-rw-rw-rw-   1 runner  staff  28708008 Dec 14 21:08 FossifyCalendarFlat.ipa
