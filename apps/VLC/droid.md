# Android-lite: VLC

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 6 dex files -> 33388 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 33388 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 590
compat: 9 missing methods rewritten, 46 without helper, 56 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 98.6% (111397 of 113026 framework uses), 170 missing classes, 529 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (29)
- android.transition.Visibility (27)
- android.widget.TabHost (27)
- android.widget.PopupMenu (24)
- android.provider.DocumentsContract (21)
- android.app.ActivityOptions (19)
- android.preference.Preference (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.animation.TimeAnimator (17)
- android.media.tv.TvContract (17)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.widget.GridLayout (14)
- android.media.browse.MediaBrowser (13)
- android.app.Presentation (12)
- android.widget.TimePicker (12)
- android.transition.TransitionSet (11)
- android.hardware.display.DisplayManager (10)
- android.media.RemoteControlClient (10)
- android.speech.SpeechRecognizer (10)
- android.text.util.Linkify (10)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 246 classes generated (250 overrides inherited from the runtime), 435 members added

## Linux test run (headless Android-lite)
exit 1
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more
Caused by: java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.base does not "opens java.util" to unnamed module @7137feef
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:354)
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:297)
	at java.base/java.lang.reflect.Field.checkCanSetAccessible(Field.java:178)
	at java.base/java.lang.reflect.Field.setAccessible(Field.java:172)
	at j$.util.DesugarCollections.<clinit>(Unknown Source)
	... 19 more

I/VersionMigration: Migrating to Version 3: remove all WatchNext programs
droid-missing: ContentResolver.query content://android.media.tv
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

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://android.media.tv (1)

## Errors the runtime caught (the app kept going)
- start org.videolan.vlc.StartActivity: java.lang.RuntimeException: can't create activity org.videolan.vlc.StartActivity (1)
