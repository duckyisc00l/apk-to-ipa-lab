SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'RedReader' -> nothing changed
- tap 'DECLINE' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 29 views measured
- one-view relayout: 0.20 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 97.4 ms, worst 97.4 ms over 2 taps
- frame rate after taps: 58.7 fps (4 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.quantumbadger.redreader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/RedReader: Application created.
I/Fonts: Fonts created
I/RedditOAuth: Got exception during init
java.io.FileNotFoundException: reddit_auth.txt
	at android.content.res.AssetManager.open(AssetManager.java:14)
	at org.quantumbadger.redreader.RedReader.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.boot(Droid.java:144)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)

I/RedReader: Config: org.quantumbadger.redreader (release)
I/RedditChangeDataIO: Running initial read...
I/RedditChangeDataIO: Data file at '/tmp/wide/RedReader/out/headless/data/files/rr_change_data.dat'
I/RedditChangeDataIO: Data file does not exist. Aborting read.
I/RedditChangeDataManager: Pruning for all users...
I/RedditChangeDataManager: Pruning complete.
I/RedReader: Checking for new messages.
E/AnnouncementDownloader: Error downloading announcements: Reddit authentication failure: If you compiled this copy of RedReader yourself, you must specify the Reddit client ID. Please see CONTRIBUTING.md for more details, or contact the developer. (http: null, thrown: null)
I/CacheManager: Pruning 0 files
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/RedReader: Checking for new messages.
I/RegularCachePruner: Pruning cache...
I/RedditChangeDataManager: Pruning for all users...
I/RedditChangeDataManager: Pruning complete.
I/CacheManager: Pruning 0 files
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/RawObjectDB: Query string: CREATE TABLE objects(RawObjectDB_id TEXT PRIMARY KEY ON CONFLICT REPLACE,RawObjectDB_timestamp INTEGER,serialised TEXT)
E/AnnouncementDownloader: Error downloading announcements: Reddit authentication failure: If you compiled this copy of RedReader yourself, you must specify the Reddit client ID. Please see CONTRIBUTING.md for more details, or contact the developer. (http: null, thrown: null)
D/ProfileInstaller: Installing profile for org.quantumbadger.redreader
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnnouncementDownloader: No announcement found in shared prefs
I/RawObjectDB: Query string: CREATE TABLE objects(RawObjectDB_id TEXT PRIMARY KEY ON CONFLICT REPLACE,RawObjectDB_timestamp INTEGER,serialised TEXT)
I/MainActivity: [Migration] App version: 119
I/MainActivity: [Migration] Showing first run message
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/SharedPrefsWrapper: Acquiring write lock
I/SharedPrefsWrapper: Write lock acquired, performing action...
I/AnnouncementDownloader: No announcement found in shared prefs
```
