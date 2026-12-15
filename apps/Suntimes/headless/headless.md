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
D/DEBUG: WelcomeAdapter.onSaveInstanceState
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048583
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/DEBUG: Appearance: initViews: monet_system, monet_system, SMALL, system .. com.forrestguice.suntimeswidget.welcome.WelcomeAppearanceView{475835b1}
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048584
D/DEBUG: onClick: initViews0
D/DEBUG: onClick: initViews1
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048585
D/DEBUG: initFragments: newInstance()
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048586
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048587
E/NotificationManager: areNotificationsPaused: successfully invoked: returned: false
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048588
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048589
```
