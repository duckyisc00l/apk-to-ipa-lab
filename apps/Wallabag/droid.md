# Android-lite: Wallabag

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 36 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.7M
dex2jar: 3 dex files -> 10420 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 6 constructors put back in 6 classes
app classes: 10409 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 27 missing methods rewritten, 5 without helper, 8 classes absent from the rt
java resources: 197 files from the APK added to app.jar
coverage: 99.3% (83495 of 84087 framework uses), 76 missing classes, 197 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (42)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.ViewDebug$ExportedProperty (9)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.text.PrecomputedText (7)
- android.net.LocalSocket (6)
- android.view.ContentInfo (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
verify: 0 of 80332 app methods have code the JVM cannot map
autostub: 108 classes generated (66 overrides inherited from the runtime), 197 members added, 0 filled in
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

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- tap 'wallabag.it' -> nothing changed
- tap 'Other' -> the screen changed
- tap 'wallabag' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 26 views measured
- one-view relayout: 0.12 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.gaulupeau.apps.InThePoche density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/MainActivity: setCurrentFragment(fragment_article_lists, false)
D/MainActivity: getFragment() type: fragment_article_lists
D/MainActivity: getFragment() creating new instance
D/MainActivity: getFragment() fragment is savable
V/MainActivity: setParametersToFragment() started
V/ArticleListsFragment: onPageSelected() position: 1
V/ArticleListsFragment: setParametersToFragment() started
V/ArticleListsFragment: onSaveInstanceState()
V/MainActivity: onSaveInstanceState()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: onCreateOptionsMenu()
D/ProfileInstaller: Installing profile for fr.gaulupeau.apps.InThePoche
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
