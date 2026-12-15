# Android-lite: Gramophone

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5545 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 824 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 824 constructors put back in 795 classes
app classes: 5682 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 26
compat: 14 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 99.2% (55299 of 55751 framework uses), 81 missing classes, 131 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaRoute2Info (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.MediaRouter2$RoutingController (12)
- android.media.MediaRouter2 (11)
- android.transition.TransitionSet (11)
- android.os.MemoryFile (8)
- android.media.ExifInterface (7)
- android.media.audiofx.DynamicsProcessing (7)
- android.media.browse.MediaBrowser (7)
- android.os.SharedMemory (7)
- android.service.media.MediaBrowserService (7)
- android.bluetooth.BluetoothCodecConfig (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.media.MediaRouter2$RouteCallback (5)
- android.media.audiofx.DynamicsProcessing$Channel (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
verify: 0 of 36525 app methods have code the JVM cannot map
autostub: 130 classes generated (132 overrides inherited from the runtime), 130 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions()
- android.media.VolumeProvider.<init>
- android.media.session.MediaSession.setPlaybackToRemote()

## App errors (first line of each)
- droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running

## Exploring (taps on the app's screens)
- tap 'Oh no!' -> nothing changed
- tap '"Gramophone crashed :(' -> nothing changed
- tap 'what lead to this crash can be' -> nothing changed
- tap 'Each situation as unique as mu' -> nothing changed
- tap 'your help it is likely this bu' -> nothing changed
- tap 'be fixed!' -> nothing changed
- tap 'Gramophone version: 1.1.2.31bc' -> nothing changed
- tap '(org.akanework.gramophone)' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 23 views measured
- one-view relayout: 0.49 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.akanework.gramophone density 3.0 screen 1170x2289
droid-missing: org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GramophoneApplication: GramophoneApplication.onCreate()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/MainActivity: onCreate(Intent { act=android.intent.action.MAIN cmp=org.akanework.gramophone/.ui.MainActivity })
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 2807bdeb [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
droid: media query failed: [SQLITE_ERROR] SQL error or missing database (no such function: REGEXP) (code 1): , while compiling: SELECT _data, owner_package_name FROM m WHERE (_data NOT REGEXP '/\.pending-[^/]+$') in SELECT _data, owner_package_name FROM m WHERE (_data NOT REGEXP '/\.pending-[^/]+$')
E/GramophoneApplication: Error on thread DefaultDispatcher-worker-9:
 android.database.sqlite.SQLiteException: [SQLITE_ERROR] SQL error or missing database (no such function: REGEXP) (code 1): , while compiling: SELECT _data, owner_package_name FROM m WHERE (_data NOT REGEXP '/\.pending-[^/]+$')
    at android.database.sqlite.SQLiteDatabase.error(SQLiteDatabase.java:171)
    at android.database.sqlite.SQLiteDatabase.prepare(SQLiteDatabase.java:89)
    at android.database.sqlite.SQLiteProgram.<init>(SQLiteProgram.java:12)
    at android.database.sqlite.SQLiteQuery.<init>(SQLiteQuery.java:3)
    at android.database.sqlite.SQLiteDirectCursorDriver.query(SQLiteDirectCursorDriver.java:7)
    at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:203)
    at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:200)
    at android.database.sqlite.SQLiteDatabase.rawQuery(SQLiteDatabase.java:198)
    at lab.droid.MediaProvider.select(MediaProvider.java:243)
    at lab.droid.MediaProvider.run(MediaProvider.java:215)

## Not covered yet: Android parts the app called while running (calls)
- org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions() (2)
- android.media.session.MediaSession.setPlaybackToRemote() (1)
- android.media.VolumeProvider.<init> (1)

## Errors the runtime caught (the app kept going)
- the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running (5)
