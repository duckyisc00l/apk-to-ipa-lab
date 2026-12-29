# Android-lite: Wallabag

android.jar: /tmp/android-34.jar
assets: 36 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.7M
dex2jar: 3 dex files -> 10420 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1101 shared return tails copied onto their paths in 867 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 314 new arrays given a slot of their own
ctorfix: 6 constructors put back in 6 classes
app classes: 10408 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 27 missing methods rewritten, 5 without helper, 8 classes absent from the rt
java resources: 197 files from the APK added to app.jar
coverage: 99.5% (83662 of 84083 framework uses), 56 missing classes, 176 missing members
type limit: already in MobiVM's compiler
sootcheck: 11052 classes, 80271 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (19)
- android.location.GnssStatus (15)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.ViewDebug$ExportedProperty (9)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.net.LocalSocket (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.service.media.MediaBrowserService$Result (4)
- android.view.ViewDebug$FlagToString (4)
- android.media.VolumeProvider (3)
- android.net.LocalServerSocket (3)
verify: 0 of 80331 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.3M for both iPhone and Simulator)
autostub: 79 classes generated (48 overrides inherited from the runtime), 176 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- tap 'wallabag.it' -> nothing changed
- tap 'Other' -> the screen changed
- tap 'wallabag' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 26 views measured
- one-view relayout: 0.07 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 11.5 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.gaulupeau.apps.InThePoche density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: setCurrentFragment(fragment_article_lists, false)
D/MainActivity: getFragment() type: fragment_article_lists
D/MainActivity: getFragment() creating new instance
D/MainActivity: getFragment() fragment is savable
V/MainActivity: setParametersToFragment() started
V/ArticleListsFragment: onPageSelected() position: 1
V/ArticleListsFragment: setParametersToFragment() started
D/MainActivity: onCreateOptionsMenu()
D/CachingPagerAdapter: instantiateItem() position: 1
D/CachingPagerAdapter: getItem() position: 1
D/CachingPagerAdapter: getFragment 1
D/CachingPagerAdapter: creating new instance
D/CachingPagerAdapter: instantiateItem() position: 0
D/CachingPagerAdapter: getItem() position: 0
D/CachingPagerAdapter: getFragment 0
D/CachingPagerAdapter: creating new instance
D/CachingPagerAdapter: instantiateItem() position: 2
D/CachingPagerAdapter: getItem() position: 2
D/CachingPagerAdapter: getFragment 2

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
