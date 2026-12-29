SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 5 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.graphics.PathDashPathEffect.<init>
- SQLiteStatement.simpleQueryForBlobFileDescriptor
- SQLiteStatement.simpleQueryForBlobFileDescriptor
- android.location.LocationManager.removeNmeaListener()

## Exploring (taps on the app's screens)
- tap 'GPS/GNSS…' -> opened a dialog
- tap 'Transfer…' -> the screen changed
- tap 'Preferences' -> opened PrefEditor
- tap 'Tools…' -> opened a menu or pop-up
- tap 'Find place…' -> opened a dialog
- tap 'Help' -> opened a dialog
- tap '© OpenStreetMap contributors,' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 136 views measured
- one-view relayout: 0.12 ms, 32 views measured

## Speed on the bench (taps)
- tap response: median 4.9 ms, worst 29.4 ms over 7 taps
- frame rate after taps: 59.9 fps (1 of 630 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 1000 ms)
- location updates stopped
- location updates started (accuracy 0 m, every 1000 ms)
- open https://wiki.osmfoundation.org/wiki/Terms_of_Use

## Log (last 200 lines)
```
D/Main: restarting element action mode
D/EasyEditManager: Trying to restart null
D/Main: showGPS: true
D/Main: triggerMenuInvalidation called
D/ImageryOffsetUtils: applyImageryOffsets
D/Main: setupLockButton mode MODE_EASYEDIT
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/ThemeUtils: themed color not found
D/Main: showing welcome dialog
D/Newbie: onAttach
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
D/Main: onCreateOptionsMenu
D/MenuUtil: pixel width 1170 DP width 390.0 maxItems 6
D/Main: inflated main menu on to bottom toolbar
D/TaskStorage: getTasks result count (no BB) 0
droid: SurfaceView 1170x2114 attached, 0 callbacks: surface created
D/Splash: onPostExecute
D/DownloadService: onCreate
I/Main: Service de.blau.android.services.DownloadService connected
D/TrackerService: onCreate
I/Track: Opened track
D/SavingHelper: preparing to load waypoints.dat
D/LoadThread: file not found waypoints.dat
D/SavingHelper: load thread finished
I/Track: No saved track
I/Track: Deleting broken or empty save file
E/TrackerService: reflection didn't find addNmeaListener or removeNmeaListener android.location.LocationManager.addNmeaListener(android.location.GpsStatus$NmeaListener)
I/Main: Service de.blau.android.services.TrackerService connected
I/Main: Setting up tracker
D/TrackerService: setListener de.blau.android.Main@5c530d1e
D/TrackerService: Enabling GPS updates
D/TrackerService: calling onLocationChanged Location[gps 51.500730,-0.124630 hAcc=8.0 et=2332695723] de.blau.android.Main@5c530d1e
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=2332695723]
D/TrackerService: Canceling Nmea Clients
headless: location updates started (accuracy 0 m, every 1000 ms)
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=2332695723]
D/Main: autoDownload
D/TrackerService: Stop auto-download
D/TrackerService: Stopping service
D/TrackerService: onDestroy
D/TrackerService: Stop tracking
D/Track: Trying to close track
I/Track: Track closed
D/TrackerService: Canceling Nmea Clients
D/Main: bugAutoDownload
D/TrackerService: Stop auto-download
D/TrackerService: Stopping service
D/Main: triggerMenuInvalidation called
D/Main: onCreateOptionsMenu
D/MenuUtil: pixel width 1170 DP width 390.0 maxItems 6
D/Main: inflated main menu on to bottom toolbar
D/TaskStorage: getTasks result count (no BB) 0
droid: SurfaceView 1170x2114 attached, 0 callbacks: surface created
I/Track: asyncLoad track loading finished, loaded entries: 0
D/Main: onCreateOptionsMenu
D/MenuUtil: pixel width 1170 DP width 390.0 maxItems 6
D/Main: inflated main menu on to bottom toolbar
D/TaskStorage: getTasks result count (no BB) 0
droid: SurfaceView 1170x2114 attached, 0 callbacks: surface created
D/TrackerService: calling onLocationChanged Location[gps 51.500730,-0.124630 hAcc=8.0 et=2831470121] de.blau.android.Main@5c530d1e
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=2831470121]
droid-missing: SQLiteStatement.simpleQueryForBlobFileDescriptor
droid-missing: SQLiteStatement.simpleQueryForBlobFileDescriptor
D/ProfileInstaller: Installing profile for de.blau.android
D/Main: onOptionsItemSelected
W/Main: Unknown menu item 2131362440
D/Main: onOptionsItemSelected
W/Main: Unknown menu item 2131362478
D/Main: onOptionsItemSelected
D/Main: onPause mode MODE_EASYEDIT
D/TrackerService: Disabling GPS updates
headless: location updates stopped
droid-missing: android.location.LocationManager.removeNmeaListener()
D/TrackerService: setListener null
D/Notificati: new notification cache size 5
D/Notificati: new notification cache size 5
D/SavingHelper: preparing to save edit.state
I/SaveThread: saving  edit.state
D/SavingHelper: renaming edit.state.1798543476535 size 1414 to edit.state
I/SaveThread: saved edit.state successfully
D/SavingHelper: save thread finished
D/SavingHelper: preparing to load copiedtags.dat
D/LoadThread: file not found copiedtags.dat
D/SavingHelper: load thread finished
D/Main: onStop
I/Main: saving data sync=false
I/StorageDelegator: storage delegator empty or not dirty, skipping save
I/TaskStorage: storage not dirty, skipping save
D/Map: saveLayerState (all)
D/MRUTags: Not dirty, not saving
D/Map: saving OpenStreetMap (Standard)
D/MapTilesLayer: Saving MRU size 0
D/SavingHelper: preparing to save de.blau.android.layer.tiles.MapTilesLayerlastServers
I/SaveThread: saving  de.blau.android.layer.tiles.MapTilesLayerlastServers
D/PrefEditorActivity: onCreate
D/SavingHelper: renaming de.blau.android.layer.tiles.MapTilesLayerlastServers.1798543476540 size 51 to de.blau.android.layer.tiles.MapTilesLayerlastServers
I/SaveThread: saved de.blau.android.layer.tiles.MapTilesLayerlastServers successfully
D/SavingHelper: save thread finished
D/Map: saving Grid
I/StyleableLayer: state not dirty, skipping save
D/Map: saving OpenStreetMap data
D/Map: saving Tasks
D/SavingHelper: preparing to save selectedtask.res
I/SaveThread: saving  selectedtask.res
D/SavingHelper: renaming selectedtask.res.1798543476543 size 1 to selectedtask.res
I/SaveThread: saved selectedtask.res successfully
D/SavingHelper: save thread finished
D/StorageDelegator: setting delegator to dirty
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/PrefEditorFragment: onCreatePreferences null
D/PrefEditorFragment: onResume
I/AdvancedPrefDatabase: getActiveStyle Color Round Nodes
I/DataStyleManager: getStyle Color Round Nodes
D/PrefEditorFragment: onResume done
D/Main: onActivityResult code 5 result 0 data null
D/Main: onStart
D/AuthorisationEnabledAct: onStart
I/AdvancedPrefDatabase: getActiveStyle Color Round Nodes
I/DataStyleManager: getStyle Color Round Nodes
D/ImageryOffsetUtils: applyImageryOffsets
D/TileLayerDatabaseView: updating layer OpenStreetMap (Standard)
D/MapTilesLayer: setRendererInfo MAPNIK
D/Main: showActionBar
D/Main: setupLockButton mode MODE_EASYEDIT
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/Main: onResume
D/SavingHelper: preparing to load edit.state
D/LoadThread: loading  edit.state
D/LoadThread: loaded edit.state successfully
D/SavingHelper: load thread finished
D/Notificati: trim 5/0/5
D/Notificati: trim 5/0/5
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/EditState: savedMode MODE_EASYEDIT
D/ViewBox: setBorders (-996215680,-850511287,996215680,850511287) ratio is 0.55345315
D/Main: updateActionbarEditMode
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/Main: restarting element action mode
D/EasyEditManager: Trying to restart null
D/Main: showGPS: true
D/TrackerService: Enabling GPS updates
D/TrackerService: calling onLocationChanged Location[gps 51.500730,-0.124630 hAcc=8.0 et=12839811422] null
D/TrackerService: Canceling Nmea Clients
headless: location updates started (accuracy 0 m, every 1000 ms)
D/Main: triggerMenuInvalidation called
D/ImageryOffsetUtils: applyImageryOffsets
D/Main: setupLockButton mode MODE_EASYEDIT
D/Logic: current mode MODE_EASYEDIT new mode MODE_EASYEDIT
D/ThemeUtils: themed color not found
D/TrackerService: setListener de.blau.android.Main@5c530d1e
D/Main: onCreateOptionsMenu
D/MenuUtil: pixel width 1170 DP width 390.0 maxItems 6
D/Main: inflated main menu on to bottom toolbar
D/TaskStorage: getTasks result count (no BB) 0
D/TrackerService: onCreate
I/Track: Opened track
E/TrackerService: reflection didn't find addNmeaListener or removeNmeaListener android.location.LocationManager.addNmeaListener(android.location.GpsStatus$NmeaListener)
I/Main: Service de.blau.android.services.TrackerService connected
I/Main: Setting up tracker
D/TrackerService: setListener de.blau.android.Main@5c530d1e
D/TrackerService: Enabling GPS updates
D/TrackerService: calling onLocationChanged Location[gps 51.500730,-0.124630 hAcc=8.0 et=12839811422] de.blau.android.Main@5c530d1e
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=12839811422]
D/TrackerService: Canceling Nmea Clients
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=12839811422]
D/Main: autoDownload
D/TrackerService: Stop auto-download
D/TrackerService: Stopping service
D/TrackerService: onDestroy
D/TrackerService: Stop tracking
D/Track: Trying to close track
I/Track: Track closed
D/TrackerService: Canceling Nmea Clients
D/Main: bugAutoDownload
D/TrackerService: Stop auto-download
D/TrackerService: Stopping service
D/Main: triggerMenuInvalidation called
D/Main: onCreateOptionsMenu
D/MenuUtil: pixel width 1170 DP width 390.0 maxItems 6
D/Main: inflated main menu on to bottom toolbar
D/TaskStorage: getTasks result count (no BB) 0
D/Main: onCreateOptionsMenu
D/MenuUtil: pixel width 1170 DP width 390.0 maxItems 6
D/Main: inflated main menu on to bottom toolbar
D/TaskStorage: getTasks result count (no BB) 0
I/Track: asyncLoad track loading finished, loaded entries: 0
D/TrackerService: calling onLocationChanged Location[gps 51.500730,-0.124630 hAcc=8.0 et=16053309350] de.blau.android.Main@5c530d1e
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=16053309350]
D/TrackerService: calling onLocationChanged Location[gps 51.500730,-0.124630 hAcc=8.0 et=16053309350] de.blau.android.Main@5c530d1e
D/Main: follow false Location[gps 51.500730,-0.124630 hAcc=8.0 et=16053309350]
D/Main: onOptionsItemSelected
W/Main: Unknown menu item 2131362463
D/Main: onOptionsItemSelected
D/FindPlace: onAttach
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Main: onOptionsItemSelected
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Logic: handleTouchEventDown creating checkpoints
headless: open https://wiki.osmfoundation.org/wiki/Terms_of_Use
```
