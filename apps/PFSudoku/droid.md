# Android-lite: PFSudoku

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7723 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 7721 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 75 files from the APK added to app.jar
coverage: 99.2% (68253 of 68813 framework uses), 79 missing classes, 187 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.transition.Transition (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.media.browse.MediaBrowser (13)
- android.media.RemoteControlClient (11)
- android.transition.TransitionSet (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.print.PrintAttributes$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.text.PrecomputedText (7)
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.view.ContentInfo (6)
- android.graphics.RegionIterator (5)
- android.text.PrecomputedText$Params$Builder (5)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:sudoku.secuso.org</string></array>
</dict></plist>
```
verify: 0 of 57670 app methods have code the JVM cannot map
autostub: 110 classes generated (80 overrides inherited from the runtime), 188 members added, 0 filled in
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
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> nothing changed
- tap 'Game mode' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Difficulty /' -> nothing changed
- tap 'custom sudoku' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 28 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlysudoku density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
