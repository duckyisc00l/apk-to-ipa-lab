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
