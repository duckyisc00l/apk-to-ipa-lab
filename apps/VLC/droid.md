# Android-lite: VLC

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 117 files in the APK, 0 under names that start with a dot
dex2jar: 6 dex files -> 33388 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 33386 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 590
compat: 32 missing methods rewritten, 29 without helper, 27 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.3% (112179 of 112984 framework uses), 111 missing classes, 247 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (29)
- android.transition.Visibility (27)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.animation.TimeAnimator (17)
- android.media.tv.TvContract (17)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.media.browse.MediaBrowser (13)
- android.app.Presentation (12)
- android.transition.TransitionSet (11)
- android.media.RemoteControlClient (10)
- android.speech.SpeechRecognizer (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.print.PrintAttributes$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.text.PrecomputedText (7)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 218540 app methods have code the JVM cannot map
autostub: 160 classes generated (124 overrides inherited from the runtime), 250 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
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
- tap 'CUSTOMIZE' -> opened SecondaryActivity; error: droid-crash: uncaught on main @coroutine#17: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'
- tap 'content' -> nothing changed
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: uncaught on main @coroutine#17: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 14 views measured
- one-view relayout: 0.19 ms, 10 views measured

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

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "logcat": an iPhone app can't start other programs (3)
- ContentResolver.query content://android.media.tv (2)

## Errors the runtime caught (the app kept going)
- uncaught on main @coroutine#17: java.lang.UnsatisfiedLinkError: 'void org.videolan.libvlc.LibVLC.nativeNew(java.lang.String[], java.lang.String)' (3)
- the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running (2)
