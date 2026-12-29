# Android-lite: Vinyl

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 11537 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 3894 shared return tails copied onto their paths in 2181 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 462 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 11535 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 22 missing methods rewritten, 3 without helper, 8 classes absent from the rt
java resources: 108 files from the APK added to app.jar
coverage: 99.4% (90564 of 91088 framework uses), 75 missing classes, 186 missing members
type limit: already in MobiVM's compiler
sootcheck: 12179 classes, 85932 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (16)
- android.print.PrintAttributes$Builder (16)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.media.RemoteControlClient (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.service.media.MediaBrowserService (8)
- android.app.AppComponentFactory (7)
- android.graphics.pdf.PdfDocument (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.media.audiofx.DynamicsProcessing (5)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
verify: 0 of 85932 app methods have code the JVM cannot map
autostub: 101 classes generated (86 overrides inherited from the runtime), 193 members added, 0 filled in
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
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.setSessionToken()

## Exploring (taps on the app's screens)
- tap 'Vinyl Music Player' -> nothing changed
- tap 'Playing queue' -> nothing changed
- tap 'Welcome to Vinyl Music Player,' -> nothing changed
- tap 'lightweight music player for A' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 21 views measured
- one-view relayout: 0.19 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 0.6 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.poupa.vinylmusicplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
droid-toast: Imported 0 playlists
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetBig-small drawn 510x510 px, 4 place(s) to tap, in 62 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetBig-medium drawn 1092x510 px, 4 place(s) to tap, in 35 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetBig-large drawn 1092x1146 px, 4 place(s) to tap, in 46 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetClassic-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetClassic-medium drawn 1092x510 px, 4 place(s) to tap, in 22 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetClassic-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetSmall-small drawn 510x510 px, 4 place(s) to tap, in 16 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetSmall-medium drawn 1092x510 px, 4 place(s) to tap, in 21 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetSmall-large drawn 1092x1146 px, 4 place(s) to tap, in 44 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetCard-small drawn 510x510 px, 4 place(s) to tap, in 11 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetCard-medium drawn 1092x510 px, 4 place(s) to tap, in 23 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetCard-large drawn 1092x1146 px, 4 place(s) to tap, in 43 ms
D/ProfileInstaller: Installing profile for com.poupa.vinylmusicplayer
```

## Not covered yet: Android parts the app called while running (calls)
- android.service.media.MediaBrowserService.setSessionToken() (2)
- android.service.media.MediaBrowserService.<init> (2)
