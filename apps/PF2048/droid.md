# Android-lite: PF2048

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 8737 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 2994 shared return tails copied onto their paths in 1654 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 224 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 8737 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 74 files from the APK added to app.jar
coverage: 99.3% (76312 of 76821 framework uses), 66 missing classes, 173 missing members
type limit: already in MobiVM's compiler
sootcheck: 9381 classes, 63869 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
verify: 0 of 63869 app methods have code the JVM cannot map
autostub: 89 classes generated (86 overrides inherited from the runtime), 170 members added, 0 filled in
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
- ContentResolver.openInputStream android.resource://org.secuso.privacyfriendly2048
- ContentResolver.openAssetFileDescriptor android.resource

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> nothing changed
- tap 'Learn how to move the numbers!' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'In the following slides you wi' -> nothing changed
- tap 'how to play the Game 2048.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 26 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 2.6 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendly2048 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Glide: Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored
droid-missing: ContentResolver.openInputStream android.resource://org.secuso.privacyfriendly2048
droid-missing: ContentResolver.openAssetFileDescriptor android.resource
```

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.openInputStream android.resource://org.secuso.privacyfriendly2048 (2)
- ContentResolver.openAssetFileDescriptor android.resource (2)
