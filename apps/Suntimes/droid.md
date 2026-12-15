# Android-lite: Suntimes

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 1251 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 5349 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 5348 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 35 files from the APK added to app.jar
coverage: 99.6% (61959 of 62195 framework uses), 30 missing classes, 79 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GpsSatellite (17)
- android.service.quicksettings.TileService (15)
- android.location.GnssStatus$Callback (10)
- android.transition.Transition (10)
- android.location.GnssStatus (9)
- android.transition.TransitionSet (9)
- android.app.AppComponentFactory (6)
- android.app.AutomaticZenRule (6)
- android.content.pm.PermissionInfo (5)
- android.media.VolumeShaper$Configuration$Builder (5)
- android.service.quicksettings.Tile (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.service.notification.ConditionProviderService (4)
- android.text.PrecomputedText$Params (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.location.GpsStatus (3)
- android.media.VolumeShaper$Configuration (3)
- android.text.PrecomputedText (3)
- android.icu.text.MessageFormat (2)
- android.transition.Transition$EpicenterCallback (2)
- android.transition.TransitionInflater (2)
- android.widget.RemoteViewsService (2)
verify: 0 of 36027 app methods have code the JVM cannot map
autostub: 36 classes generated (34 overrides inherited from the runtime), 75 members added, 0 filled in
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
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Suntimes' -> nothing changed
- tap 'Displays sunlight and moonlight times.' -> nothing changed
- tap 'ONLINE HELP' -> nothing changed
- tap 'Appearance' -> nothing changed
- tap 'Material You (System Default)' -> opened a dialog
- tap 'Text Size' -> nothing changed
- tap 'Small' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.6 ms, 181 views measured
- one-view relayout: 0.33 ms, 28 views measured

## Notes (system actions)
- open https://forrestguice.codeberg.page/Suntimes/help/configuration/welcome

## Log (last 200 lines)
```
droid: start com.forrestguice.suntimeswidget density 3.0 screen 1170x2289
I/TIME4A: Starting Time4A (v4.8-2021a published on 2021-03-27)
I/TIME4A: Main-Thread consumed in ms: 32
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048576
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/DEBUG: Appearance: initViews: monet_system, monet_system, NORMAL, system .. com.forrestguice.suntimeswidget.welcome.WelcomeAppearanceView{539d019}
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048577
D/DEBUG: onClick: initViews0
D/DEBUG: onClick: initViews1
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048578
D/DEBUG: initFragments: newInstance()
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048579
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048580
E/NotificationManager: areNotificationsPaused: successfully invoked: returned: false
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048581
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048582
I/LocationListTask: Place not found, adding it.. New York City:40.68620,-74.02619 [0]
headless: open https://forrestguice.codeberg.page/Suntimes/help/configuration/welcome
D/DEBUG: saveTextSizePref: SMALL

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
