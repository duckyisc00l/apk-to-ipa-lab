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
D/CachingPagerAdapter: creating new instance
V/ArticleListFragment: Fragment 0 onAttach()
V/ArticleListFragment: Fragment 0 onCreate()
D/DbConnection: creating new db session
D/WallabagDbOpenHelper: onCreate() creating tables
I/greenDAO: Creating tables for schema version 108
D/DbConnection: using existing db session
V/RecyclerVLFragment: onCreate()
V/ArticleListsFragment: setParametersToFragment() started
V/ArticleListFragment: Fragment 0 onAttach()
V/ArticleListFragment: Fragment 1 onCreate()
D/DbConnection: using existing db session
V/RecyclerVLFragment: onCreate()
V/ArticleListsFragment: setParametersToFragment() started
V/ArticleListFragment: Fragment 0 onAttach()
V/ArticleListFragment: Fragment 2 onCreate()
D/DbConnection: using existing db session
V/RecyclerVLFragment: onCreate()
V/ArticleListsFragment: setParametersToFragment() started
V/ArticleListsFragment: onSaveInstanceState()
V/RecyclerVLFragment: onSaveInstanceState()
V/RecyclerVLFragment: onSaveInstanceState()
V/RecyclerVLFragment: onSaveInstanceState()
V/MainActivity: onSaveInstanceState()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: onCreateOptionsMenu()
V/ArticleListFragment: Fragment 0 onCreateOptionsMenu()
droid: 1 widget provider(s) drawing their iPhone widgets
D/IconUnreadWidget: onUpdate() appWidgetIds.length=3
D/IconUnreadWidget: updateAppWidget() appWidgetId=10
D/DbConnection: using existing db session
D/IconUnreadWidget: updateAppWidget() read from database unreadCount=0
D/IconUnreadWidget: updateAppWidget() setting unread_count_text to 0
D/IconUnreadWidget: updateAppWidget() appWidgetId=11
D/DbConnection: using existing db session
D/IconUnreadWidget: updateAppWidget() read from database unreadCount=0
D/IconUnreadWidget: updateAppWidget() setting unread_count_text to 0
D/IconUnreadWidget: updateAppWidget() appWidgetId=12
D/DbConnection: using existing db session
D/IconUnreadWidget: updateAppWidget() read from database unreadCount=0
D/IconUnreadWidget: updateAppWidget() setting unread_count_text to 0
droid: widget fr_gaulupeau_apps_Poche_ui_IconUnreadWidget-small drawn 510x510 px, 1 place(s) to tap, in 64 ms
droid: widget fr_gaulupeau_apps_Poche_ui_IconUnreadWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 24 ms
droid: widget fr_gaulupeau_apps_Poche_ui_IconUnreadWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
D/ProfileInstaller: Installing profile for fr.gaulupeau.apps.InThePoche
```
