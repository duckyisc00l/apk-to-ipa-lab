# Android-lite: RadioDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 13556 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 2 with too small a max stack
ctorfix:   com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V
ctorfix:   com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V
ctorfix: 0 constructors put back in 0 classes
app classes: 13555 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V, class kept as it was
compat: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V, class kept as it was
compat: 18 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 98.9% (88680 of 89659 framework uses), 114 missing classes, 171 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.media.MediaParser (42)
- android.media.RoutingSessionInfo$Builder (38)
- android.media.MediaRoute2ProviderService (30)
- android.media.MediaDrm (22)
- android.media.MediaRouter2$RoutingController (22)
- android.transition.TransitionSet (22)
- android.media.tv.TvContract (20)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.media.MediaRoute2Info (16)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.media.MediaRoute2Info$Builder (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.renderscript.Allocation (14)
- android.view.ContentInfo$Builder (14)
- android.media.RemoteControlClient (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
verify: could not resize com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon2.<clinit> ()V
verify: could not resize com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.class: org.objectweb.asm.MethodTooLargeException: Method too large: com/mikepenz/iconics/typeface/library/community/material/CommunityMaterial$Icon.<clinit> ()V
verify: 2 of 98581 app methods have code the JVM cannot map (see verify.md)
autostub: 153 classes generated (105 overrides inherited from the runtime), 178 members added, 0 filled in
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
- idle layouts: 1 in 1 s (119 views measured)
- idle main thread: longest task 21 ms, 1 over 16 ms
- full relayout: 1.4 ms, 202 views measured
- one-view relayout: 0.20 ms, 20 views measured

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
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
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
I/DNS: Found: /2a01:4f8:1c1d:699:0:0:0:1 -> de1.api.radio-browser.info
I/DNS: Added entry: 'de1.api.radio-browser.info'
D/DNS: doDnsServerListing() Found servers: 2
D/SRV: Selected new default server: de1.api.radio-browser.info
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/bycountryexact/internet?order=clickcount&reverse=true

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
