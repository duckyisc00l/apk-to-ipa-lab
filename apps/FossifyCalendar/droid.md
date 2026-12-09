# Android-lite: FossifyCalendar

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 5179 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 772 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 282 with too small a max stack
ctorfix: 776 constructors put back in 736 classes
app classes: 5290 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 0 without helper, 14 classes absent from the rt
java resources: 610 files from the APK added to app.jar
coverage: 98.3% (50338 of 51214 framework uses), 98 missing classes, 277 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (31)
- android.widget.DatePicker (21)
- android.graphics.Gainmap (17)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.RingtoneManager (12)
- android.app.TimePickerDialog (10)
- android.provider.ContactsContract$Data (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.app.DatePickerDialog (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.graphics.pdf.PdfDocument (5)
- android.icu.text.BreakIterator (5)
- android.media.MediaDrm (5)
- android.print.PrintAttributes$Builder (5)
- android.provider.CalendarContract$Calendars (5)
- android.provider.CalendarContract$Events (5)
autostub: 154 classes generated (147 overrides inherited from the runtime), 278 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 295 views measured
- one-view relayout: 0.43 ms, 99 views measured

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
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
