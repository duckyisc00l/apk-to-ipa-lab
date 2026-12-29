SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions()
- android.media.VolumeProvider.<init>
- android.media.session.MediaSession.setPlaybackToRemote()

## Exploring (taps on the app's screens)
- tap 'Gramophone' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'List' -> nothing changed
- tap '0 Songs' -> nothing changed
- tap 'Play all' -> nothing changed
- tap 'Shuffle all' -> nothing changed
- tap 'Sort' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.5 ms, 114 views measured
- one-view relayout: 0.29 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 6.2 ms, worst 30.9 ms over 7 taps
- frame rate after taps: 59.9 fps (1 of 630 frames dropped)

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
I/MediaController: Init 6ebf0f36 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/GramoPlaybackService: +onCreate()
I/ExoPlayerImpl: Init 2baa8d82 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
E/PostAmpAudioSink: failed to register volume cb
  java.lang.IllegalStateException: failed to add vol cb
      at org.nift4.gramophone.hificore.AudioSystemHiddenApi.addVolumeCallback(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.<init>(Unknown Source)
      at org.akanework.gramophone.logic.utils.exoplayer.GramophoneRenderFactory.createRenderers(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImpl.<init>(Unknown Source)
      at org.akanework.gramophone.logic.GramophonePlaybackService.onCreate(Unknown Source)
      at lab.droid.Services$1.run(Services.java:29)
      at lab.droid.Droid.guard(Droid.java:391)
      at lab.droid.Services.get(Services.java:29)
      at lab.droid.Services$5.run(Services.java:66)
      at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
      at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
      at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
      at lab.droid.headless.Main.main(Main.java:70)
  Caused by: java.lang.NoClassDefFoundError: android/media/AudioManager$VolumeGroupCallback
      at java.base/java.lang.ClassLoader.defineClass1(Native Method)
      at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1017)
      at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:150)
      at java.base/java.net.URLClassLoader.defineClass(URLClassLoader.java:524)
      at java.base/java.net.URLClassLoader$1.run(URLClassLoader.java:427)
      at java.base/java.net.URLClassLoader$1.run(URLClassLoader.java:421)
      at java.base/java.security.AccessController.doPrivileged(AccessController.java:712)
      at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:420)
      at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
      at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
      at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
      at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
      at java.base/java.lang.Class.forName0(Native Method)
      at java.base/java.lang.Class.forName(Class.java:377)
      at uk.akane.libphonograph.reader.Reader$$ExternalSyntheticLambda12.invoke(Unknown Source)
      at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
      ... 13 more
  Caused by: java.lang.ClassNotFoundException: android.media.AudioManager$VolumeGroupCallback
      at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
      at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
      at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
      at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
      at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
      ... 29 more

I/DefaultRenderersFactory: Loaded MidiRenderer.
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 672f11c2 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
droid-missing: android.media.VolumeProvider.<init>
droid-missing: android.media.session.MediaSession.setPlaybackToRemote()
I/MediaController: Init 3a80515c [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/GramoPlaybackService: onConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: onPostConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/MediaController: Init 33c2bd [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/GramoPlaybackService: onConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: onPostConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: -onCreate()
I/MainActivity: onLibraryLoaded()
I/MainActivity: doPlayFromIntent(Intent { act=android.intent.action.MAIN cmp=org.akanework.gramophone/.ui.MainActivity })
droid: widget org_akanework_gramophone_ui_LyricWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 38 ms
D/EventLogger: audioSessionId [eventTime=0.12, mediaPos=0.00, window=0, 2]
I/PostAmpAudioSink: set session id to 2
E/PostAmpAudioSink: failed to check if DPE is available
  java.lang.NoSuchFieldException: EFFECT_TYPE_NULL
      at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
      at uk.akane.libphonograph.reader.Reader$$ExternalSyntheticLambda12.invoke(Unknown Source)
      at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
      at org.nift4.gramophone.hificore.ReflectionAudioEffect$Companion.getEFFECT_TYPE_NULL(Unknown Source)
      at uk.akane.libphonograph.reader.Reader$$ExternalSyntheticLambda12.invoke(Unknown Source)
      at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
      at kotlin.ResultKt.isDpeAvailable(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.mySetAudioSessionId(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.setAudioSessionId(Unknown Source)
      at androidx.media3.common.BasePlayer.setAudioSessionId(Unknown Source)
      at androidx.media3.exoplayer.audio.DecoderAudioRenderer.handleMessage(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImplInternal.sendMessageInternal(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImplInternal.handleMessage(Unknown Source)
      at android.os.Handler.dispatchMessage(Handler.java:83)
      at android.os.Handler$Task.run(Handler.java:38)
      at android.os.Looper.loop(Looper.java:45)
      at android.os.HandlerThread.run(HandlerThread.java:14)

E/PostAmpAudioSink: failed to check if volume is available
  java.lang.NoSuchFieldException: EFFECT_TYPE_NULL
      at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
      at uk.akane.libphonograph.reader.Reader$$ExternalSyntheticLambda12.invoke(Unknown Source)
      at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
      at org.nift4.gramophone.hificore.ReflectionAudioEffect$Companion.getEFFECT_TYPE_NULL(Unknown Source)
      at uk.akane.libphonograph.reader.Reader$$ExternalSyntheticLambda12.invoke(Unknown Source)
      at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
      at kotlin.ResultKt.isVolumeAvailable(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.mySetAudioSessionId(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.setAudioSessionId(Unknown Source)
      at androidx.media3.common.BasePlayer.setAudioSessionId(Unknown Source)
      at androidx.media3.exoplayer.audio.DecoderAudioRenderer.handleMessage(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImplInternal.sendMessageInternal(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImplInternal.handleMessage(Unknown Source)
      at android.os.Handler.dispatchMessage(Handler.java:83)
      at android.os.Handler$Task.run(Handler.java:38)
      at android.os.Looper.loop(Looper.java:45)
      at android.os.HandlerThread.run(HandlerThread.java:14)

I/PostAmpAudioSink: didn't init volume or dpe, e=false E=false o=false O=false
I/GramoPlaybackService: broadcast audio session open: 2
I/GramoPlaybackService: onConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: onPostConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
droid: widget org_akanework_gramophone_ui_LyricWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_akanework_gramophone_ui_LyricWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_akanework_gramophone_ui_LyricWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_akanework_gramophone_ui_LyricWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_akanework_gramophone_ui_LyricWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
D/ProfileInstaller: Installing profile for org.akanework.gramophone
droid: focus androidx.appcompat.widget.AppCompatEditText{2b9b7f1f id 7f0900f2}
droid: focus androidx.appcompat.widget.AppCompatEditText{2b9b7f1f id 7f0900f2}
droid: focus androidx.appcompat.widget.AppCompatEditText{2b9b7f1f id 7f0900f2}
D/EventLogger: shuffleModeEnabled [eventTime=17.86, mediaPos=0.00, window=0, true]
I/GramoPlaybackService: re-shuffling playlist
I/LastPlayedManager: skipped save
```
