SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.ContentResolver.setSyncAutomatically()
- android.content.ContentResolver.addPeriodicSync()
- android.media.browse.MediaBrowser$ConnectionCallback.<init>
- android.app.Activity.getMediaController()
- android.media.browse.MediaBrowser.<init>
- android.media.browse.MediaBrowser.connect()
- android.media.browse.MediaBrowser.disconnect()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.01 ms, 1 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.luhmer.owncloudnewsreader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
V/u30: Auto (Light / Dark)
V/u30: MODE_NIGHT_AUTO (Light Theme)
V/PostDelayHandler: stopRunningPostDelayHandler() called
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.content.ContentResolver.setSyncAutomatically()
droid-missing: android.content.ContentResolver.addPeriodicSync()
I/greenDAO: Creating tables for schema version 10
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: Creating new instance
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: updateCurrentRssView
V/de.luhmer.owncloudnewsreader.database.a: Time needed for insert: 0:0:0.0
droid-missing: android.media.browse.MediaBrowser$ConnectionCallback.<init>
droid-missing: android.app.Activity.getMediaController()
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: Time needed (init loading): 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Time needed (fetch folder list): 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Reload Adapter - time taken: 0:0:0.0
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.media.browse.MediaBrowser.<init>
D/MediaBrowserCompat: Connecting to a MediaBrowserService.
droid-missing: android.media.browse.MediaBrowser.connect()
V/de.luhmer.owncloudnewsreader.NewsReaderDetailFragment: onResume called!
droid-missing: android.media.browse.MediaBrowser.disconnect()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus android.widget.EditText{192f2f27 id 7d012a6b}
D/de.luhmer.owncloudnewsreader.services.OwnCloudSyncService: isSyncRunning() called
droid: 1 widget provider(s) drawing their iPhone widgets
V/WidgetProvider: onRecieve - WidgetID: [0] - android.appwidget.action.APPWIDGET_ENABLED
V/WidgetProvider: onRecieve - WidgetID: [10, 11, 12] - android.appwidget.action.APPWIDGET_UPDATE
V/rb1: DataSetChanged finished!
droid: widget de_luhmer_owncloudnewsreader_widget_WidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 72 ms
V/rb1: DataSetChanged finished!
droid: widget de_luhmer_owncloudnewsreader_widget_WidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 28 ms
V/rb1: DataSetChanged finished!
E/DownloadChangelogTask: skip empty line after version code in changelog (please fix changelog - remove all empty lines after the version code line - Line: 3)
E/DownloadChangelogTask: skip empty line after version code in changelog (please fix changelog - remove all empty lines after the version code line - Line: 20)
E/DownloadChangelogTask: skip empty line after version code in changelog (please fix changelog - remove all empty lines after the version code line - Line: 41)
droid: widget de_luhmer_owncloudnewsreader_widget_WidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 56 ms
V/de.luhmer.owncloudnewsreader.ListView.a: Time needed (fetch folder list): 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Reload Adapter - time taken: 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Fetched folder/feed counts in 0:0:0.0
V/de.luhmer.owncloudnewsreader.ListView.a: Fetched folder/feed counts in 0:0:0.0
D/ProfileInstaller: Installing profile for de.luhmer.owncloudnewsreader
```
