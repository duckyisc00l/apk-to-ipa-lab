SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- ContentResolver.query content://android.media.tv

## App errors (first line of each)
- droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- tap 'CUSTOMIZE' -> opened SecondaryActivity; error: droid-crash: uncaught on main @coroutine#23: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
- tap 'content' -> nothing changed
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: uncaught on main @coroutine#23: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 14 views measured
- one-view relayout: 0.28 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 14.3 ms, worst 214.0 ms over 3 taps
- frame rate after taps: 57.8 fps (10 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.videolan.vlc density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/VersionMigration: Starting migrateSettings
I/VersionMigration: Migrating preferences to Version 1
I/VersionMigration: Migrating version to Version 2: flush all the video thumbnails
I/VersionMigration: Migrating to Version 3: remove all WatchNext programs
droid-missing: ContentResolver.query content://android.media.tv
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/VersionMigration: Migrating to Version 4: migrate from video_hud_timeout to video_hud_timeout_in_s
I/VersionMigration: Migrating to Version 5: force the TV ui setting if device is TV
I/VersionMigration: Migrating to Version 6: Migrate the Video hud timeout to the new range
I/VersionMigration: Migrating to Version 7: migrate PlaylistManager PLAYLIST_REPEASE_MODE_KEY to PLAYLIST_VIDEO_REPEAT_MODE_KEY and PLAYLIST_AUDIO_REPEAT_MODE_KEY
I/VersionMigration: Migration to Version 8: split force_play_all and add force_play_all_audio to separately handle video and audio
I/VersionMigration: Migration to Version 9: migrate the screenshot setting to a multiple entry value
I/VersionMigration: Migration to Version 10: Migrate the subtitle color setting
I/VersionMigration: Migration to Version 11: Migrate the  playlists' display in grid setting
I/VersionMigration: Migration to Version 12: Migrate the show all files pref to show only multimedia files
I/VersionMigration: Migration to Version 13: refactor to move all FORCE_PLAY_ALL_VIDEO/AUDIO to PLAYLIST_MODE_VIDEO/AUDIO
I/VersionMigration: Migration to Version 14: refactor to move all playback_speed/playback_speed_video to KEY_PLAYBACK_SPEED_AUDIO_GLOBAL/KEY_PLAYBACK_SPEED_VIDEO_GLOBAL
I/VersionMigration: Migrate after implementation of the default playback actions
I/VersionMigration: Migrate to version 16: Migrate the fast play speed setting
I/VersionMigration: Migrate to version 17: Migrate the wrongly typed remote_access_medialibrary_content setting
E/VLC/LibVLC/Util: WARNING: Can't find shared library
W/VLC/LibVLC/Util: WARNING: Unable to read libvlcjni.so; cannot check device ABI!
W/VLC/LibVLC/Util: Could not find maximum CPU frequency!
D/VLC/LibVLC/Util: machineSpecs: hasArmV6: true, hasArmV7: true, hasX86: true, is64bits: true
D/VLC/VLCConfig: Used bogoMIPS due to lack of frequency info
E/VLC/LibVLC: Can't load c++_shared library
E/VLC/LibVLC: Can't load vlcjni library: java.lang.UnsatisfiedLinkError: no vlc in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running
E/VLC/VlcCrashHandler: lab.droid.AppQuit: the app asked to quit (System.exit(1))
	at Android.MODEL(iPhone)
	at Android.VERSION(14)
	at Android.FINGERPRINT(Apple/iphone/iphone:14/AL1/1:user/release-keys)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [CoroutineId(1), "coroutine#1":StandaloneCoroutine{Cancelling}@15e3fa83, Dispatchers.Main.immediate]

E/VLC/VlcCrashHandler: Cannot write logcat to disk
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget org_videolan_vlc_widget_VLCAppWidgetProviderWhite-small drawn 510x510 px, 1 place(s) to tap, in 25 ms
droid: widget org_videolan_vlc_widget_VLCAppWidgetProviderWhite-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget org_videolan_vlc_widget_VLCAppWidgetProviderWhite-large drawn 1092x1146 px, 1 place(s) to tap, in 27 ms
droid: widget org_videolan_vlc_widget_VLCAppWidgetProviderBlack-small drawn 510x510 px, 1 place(s) to tap, in 6 ms
droid: widget org_videolan_vlc_widget_VLCAppWidgetProviderBlack-medium drawn 1092x510 px, 1 place(s) to tap, in 11 ms
droid: widget org_videolan_vlc_widget_VLCAppWidgetProviderBlack-large drawn 1092x1146 px, 1 place(s) to tap, in 23 ms
D/ProfileInstaller: Installing profile for org.videolan.vlc
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
W/BottomSheetBehavior: Cannot set state: 5
I/FloatingActionButton: Setting a custom background is not supported.
D/VLC/VLCConfig: Used bogoMIPS due to lack of frequency info
E/VLC/VlcCrashHandler: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
	at org.videolan.libvlc.LibVLC.nativeNew(Native Method)
	at org.videolan.libvlc.LibVLC.<init>(Unknown Source)
	at org.videolan.libvlc.LibVLCFactory.getFromOptions(Unknown Source)
	at org.videolan.resources.VLCInstance.init(Unknown Source)
	at org.videolan.resources.VLCInstance._init_$lambda$0(Unknown Source)
	at org.videolan.resources.VLCInstance$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.tools.SingletonHolder.getInstance(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser$lambda$2(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$parseSubDirectoriesImpl$2$1.invokeSuspend(Unknown Source)
	at _COROUTINE._BOUNDARY._(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.parseSubDirectoriesImpl(BrowserProvider.kt:306)
	at org.videolan.vlc.providers.BrowserProvider$browserActor$1.invokeSuspend(BrowserProvider.kt:148)
	at Android.MODEL(iPhone)
	at Android.VERSION(14)
	at Android.FINGERPRINT(Apple/iphone/iphone:14/AL1/1:user/release-keys)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [CoroutineId(23), "coroutine#23":ActorCoroutine{Cancelling}@766a4535, Dispatchers.Main.immediate]
Caused by: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
	at org.videolan.libvlc.LibVLC.nativeNew(Native Method)
	at org.videolan.libvlc.LibVLC.<init>(Unknown Source)
	at org.videolan.libvlc.LibVLCFactory.getFromOptions(Unknown Source)
	at org.videolan.resources.VLCInstance.init(Unknown Source)
	at org.videolan.resources.VLCInstance._init_$lambda$0(Unknown Source)
	at org.videolan.resources.VLCInstance$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.tools.SingletonHolder.getInstance(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser$lambda$2(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$parseSubDirectoriesImpl$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/VLC/VlcCrashHandler: Cannot write logcat to disk
E/VLC/VlcCrashHandler: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
	at org.videolan.libvlc.LibVLC.nativeNew(Native Method)
	at org.videolan.libvlc.LibVLC.<init>(Unknown Source)
	at org.videolan.libvlc.LibVLCFactory.getFromOptions(Unknown Source)
	at org.videolan.resources.VLCInstance.init(Unknown Source)
	at org.videolan.resources.VLCInstance._init_$lambda$0(Unknown Source)
	at org.videolan.resources.VLCInstance$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.tools.SingletonHolder.getInstance(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser$lambda$2(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$parseSubDirectoriesImpl$2$1.invokeSuspend(Unknown Source)
	at _COROUTINE._BOUNDARY._(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.parseSubDirectoriesImpl(BrowserProvider.kt:306)
	at org.videolan.vlc.providers.BrowserProvider$browserActor$1.invokeSuspend(BrowserProvider.kt:148)
	at Android.MODEL(iPhone)
	at Android.VERSION(14)
	at Android.FINGERPRINT(Apple/iphone/iphone:14/AL1/1:user/release-keys)
	at Android.MODEL(iPhone)
	at Android.VERSION(14)
	at Android.FINGERPRINT(Apple/iphone/iphone:14/AL1/1:user/release-keys)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [CoroutineId(23), "coroutine#23":ActorCoroutine{Cancelling}@766a4535, Dispatchers.Main.immediate]
Caused by: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
	at org.videolan.libvlc.LibVLC.nativeNew(Native Method)
	at org.videolan.libvlc.LibVLC.<init>(Unknown Source)
	at org.videolan.libvlc.LibVLCFactory.getFromOptions(Unknown Source)
	at org.videolan.resources.VLCInstance.init(Unknown Source)
	at org.videolan.resources.VLCInstance._init_$lambda$0(Unknown Source)
	at org.videolan.resources.VLCInstance$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.tools.SingletonHolder.getInstance(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser$lambda$2(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$parseSubDirectoriesImpl$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/VLC/VlcCrashHandler: Cannot write logcat to disk
droid-crash: uncaught on main @coroutine#23: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
	at org.videolan.libvlc.LibVLC.nativeNew(Native Method)
	at org.videolan.libvlc.LibVLC.<init>(Unknown Source)
	at org.videolan.libvlc.LibVLCFactory.getFromOptions(Unknown Source)
	at org.videolan.resources.VLCInstance.init(Unknown Source)
	at org.videolan.resources.VLCInstance._init_$lambda$0(Unknown Source)
	at org.videolan.resources.VLCInstance$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.tools.SingletonHolder.getInstance(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser$lambda$2(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$parseSubDirectoriesImpl$2$1.invokeSuspend(Unknown Source)
	at _COROUTINE._BOUNDARY._(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.parseSubDirectoriesImpl(BrowserProvider.kt:306)
	at org.videolan.vlc.providers.BrowserProvider$browserActor$1.invokeSuspend(BrowserProvider.kt:148)
	at Android.MODEL(iPhone)
	at Android.VERSION(14)
	at Android.FINGERPRINT(Apple/iphone/iphone:14/AL1/1:user/release-keys)
	at Android.MODEL(iPhone)
	at Android.VERSION(14)
	at Android.FINGERPRINT(Apple/iphone/iphone:14/AL1/1:user/release-keys)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [CoroutineId(23), "coroutine#23":ActorCoroutine{Cancelling}@766a4535, Dispatchers.Main.immediate]
Caused by: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
	at org.videolan.libvlc.LibVLC.nativeNew(Native Method)
	at org.videolan.libvlc.LibVLC.<init>(Unknown Source)
	at org.videolan.libvlc.LibVLCFactory.getFromOptions(Unknown Source)
	at org.videolan.resources.VLCInstance.init(Unknown Source)
	at org.videolan.resources.VLCInstance._init_$lambda$0(Unknown Source)
	at org.videolan.resources.VLCInstance$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.tools.SingletonHolder.getInstance(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser$lambda$2(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider.initBrowser(Unknown Source)
	at org.videolan.vlc.providers.BrowserProvider$parseSubDirectoriesImpl$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

```
