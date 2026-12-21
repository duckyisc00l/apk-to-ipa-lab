# Android-lite: VLC

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 117 files in the APK, 0 under names that start with a dot
own APK kept for native code: 10M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 33388 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 13 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1690 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 33386 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 590
compat: 32 missing methods rewritten, 29 without helper, 27 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.4% (112315 of 112984 framework uses), 92 missing classes, 243 missing members
sootcheck: 34030 classes, 218540 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.animation.TimeAnimator (17)
- android.media.tv.TvContract (17)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.app.Presentation (12)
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
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.graphics.RegionIterator (5)
- android.app.SharedElementCallback (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 218540 app methods have code the JVM cannot map
autostub: 137 classes generated (113 overrides inherited from the runtime), 246 members added, 0 filled in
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

## Missing Android features hit
- ContentResolver.query content://android.media.tv

## App errors (first line of each)
- droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 14 views measured
- one-view relayout: 0.33 ms, 10 views measured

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

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://android.media.tv (2)
- Cannot run program "logcat": an iPhone app can't start other programs (1)

## Errors the runtime caught (the app kept going)
- the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running (3)
native code folders in the APK: arm64-v8a (4 files)
autostub: 137 classes generated (113 overrides inherited from the runtime), 246 members added, 0 filled in
app: VLC 3.7.2 (13070206), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 24200 of 34030 classes (71%), 171556 of 229884 methods (74%) can run; 7020 kept by name
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/lx-e53ca9.s:140255:3: error: fixup value out of range
  ldrsw x9, [x9, lx2_t+27432428@PAGEOFF]
  ^
native libraries: translation failed, the app is built without them
MobiVM heap: 8601m
MobiVM sim build: still going after 2400 s, stopped (see robovm-slow-sim.txt)
Simulator build: exit 143 in 2417 s
MobiVM ipa build: still going after 2400 s, stopped (see robovm-slow-ipa.txt)
iPhone build: exit 143 in 2410 s
total 0
drwxr-xr-x   2 runner  staff   64 Dec 21 18:33 .
drwxr-xr-x  18 runner  staff  576 Dec 21 19:12 ..
