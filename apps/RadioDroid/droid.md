# Android-lite: RadioDroid

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 13556 classes
ctorfix: 4822 shared return tails copied onto their paths in 2838 methods
ctorfix: 7 methods with mixed-up value kinds repaired, 2 with too small a max stack, 389 new arrays given a slot of their own
ctorfix:   com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V
ctorfix:   com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 13555 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V, class kept as it was
compat: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V, class kept as it was
compat: 18 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.1% (88906 of 89673 framework uses), 92 missing classes, 157 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: still reading com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon2 <clinit> after 69 s
sootcheck: slow com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon2 void <clinit>(): 69 s
sootcheck: 14199 classes, 98581 methods read, 2 MobiVM can't read (first: com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial$Icon void <clinit>(): java.lang.OutOfMemoryError: Java heap space)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaParser (42)
- android.media.RoutingSessionInfo$Builder (38)
- android.media.MediaRoute2ProviderService (30)
- android.media.MediaDrm (22)
- android.media.tv.TvContract (20)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.MediaRoute2Info$Builder (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.renderscript.Allocation (14)
- android.media.RemoteControlClient (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.renderscript.ScriptIntrinsicBlur (11)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
verify: could not resize com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V
verify: could not resize com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V
verify: 2 of 98581 app methods have code the JVM cannot map (see verify.md)
autostub: 126 classes generated (89 overrides inherited from the runtime), 164 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Stations' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Sleep timer' -> opened a dialog
- tap 'Local' -> the screen changed
- tap 'Top Click' -> the screen changed
- tap 'Top Vote' -> the screen changed
- tap 'Changed Lately' -> the screen changed
- tap 'Playing' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 98 views measured
- one-view relayout: 0.27 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 10.3 ms, worst 16.6 ms over 8 taps
- frame rate after taps: 59.1 fps (11 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.programmierecke.radiodroid2 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HLP: Google helper not installed because compiled as FREE version.
W/SAVE: Load() no stations to load
W/SAVE: Load() no stations to load
W/ALARM: empty load() string
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/RadioDroid: FilesDir: /tmp/wide/RadioDroid/out/headless/data/files
D/RadioDroid: CacheDir: /tmp/wide/RadioDroid/out/headless/data/cache
W/BottomSheetBehavior: BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.
E/MAIN: countrycode length != 2
I/MediaRouter: Found default route: MediaRouter.RouteInfo{ uniqueId=android/androidx.mediarouter.media.SystemMediaRouteProvider:DEFAULT_ROUTE, name=Phone, description=null, iconUri=null, enabled=true, connectionState=0, canDisconnect=false, playbackType=0, playbackStream=3, deviceType=2, volumeHandling=1, volume=10, volumeMax=15, presentationDisplayId=-1, extras=null, settingsIntent=null, providerPackageName=android }
I/MediaRouter: Unselecting the current route because it is no longer selectable: null
D/STATIONS: onCreateView()
D/DNS: doDnsServerListing()
D/STATIONS: onCreateView()
I/DNS: Found: /91.98.4.78 -> de1.api.radio-browser.info
I/DNS: Added entry: 'de1.api.radio-browser.info'
I/DNS: Found: /5.222.54.53 -> fi1.api.radio-browser.info
I/DNS: Added entry: 'fi1.api.radio-browser.info'
I/DNS: Found: /2a01:4f8:1c1d:699:0:0:0:1 -> de1.api.radio-browser.info

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
