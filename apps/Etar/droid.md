# Android-lite: Etar

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: 4 dex files -> 10234 classes
ctorfix: 240 interface-method calls fixed in 123 classes
ctorfix: 20 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 846 shared return tails copied onto their paths in 791 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 212 with too small a max stack, 322 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 10227 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 36 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 99.3% (88575 of 89162 framework uses), 76 missing classes, 219 missing members
type limit: already in MobiVM's compiler
sootcheck: 10871 classes, 77255 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.text.util.Rfc822Token (28)
- android.util.MonthDisplayHelper (21)
- android.location.GnssStatus (15)
- android.content.AsyncTaskLoader (13)
- android.app.Notification$ProgressStyle (11)
- android.text.util.Rfc822Tokenizer (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.content.CursorLoader (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (9)
- android.location.GpsSatellite (8)
- android.view.inspector.PropertyReader (8)
- android.widget.QuickContactBadge (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.accessibility.AccessibilityNodeInfo$StructuredDataInfo (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.text.DynamicLayout (5)
- android.view.accessibility.AccessibilityNodeInfo$Selection (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:www.google.com</string></array>
</dict></plist>
```
verify: 0 of 77255 app methods have code the JVM cannot map
autostub: 101 classes generated (126 overrides inherited from the runtime), 215 members added, 0 filled in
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
- android.content.ContentResolver.requestSync()
- android.text.util.Rfc822Tokenizer.<init>
- android.text.util.Rfc822Tokenizer.tokenize()

## Exploring (taps on the app's screens)
- tap 'Today' -> nothing changed
- tap 'December 2026' -> opened a dialog
- tap 'New event' -> opened EditEventActivity
- tap '20' -> nothing changed
- tap 'Sun' -> nothing changed
- tap '21' -> nothing changed
- tap 'Mon' -> nothing changed
- tap '22' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 51 views measured
- one-view relayout: 0.09 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 132.4 ms over 8 taps
- frame rate after taps: 59.2 fps (10 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ws.xsoh.etar density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ExtensionsFactory: No custom extensions.
D/ExtensionsFactory: AllInOneMenuExtensions not found in properties file.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.content.ContentResolver.requestSync()
droid: 3 widget provider(s) drawing their iPhone widgets
D/ProfileInstaller: Installing profile for ws.xsoh.etar
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
droid-missing: android.text.util.Rfc822Tokenizer.<init>

## Not covered yet: Android parts the app called while running (calls)
- android.text.util.Rfc822Tokenizer.tokenize() (2)
- android.text.util.Rfc822Tokenizer.<init> (2)
- android.content.ContentResolver.requestSync() (2)
