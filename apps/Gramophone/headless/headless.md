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
    at lab.droid.MediaProvider.query(MediaProvider.java:193)
    at android.content.ContentResolver.query(ContentResolver.java:77)
    at coil3.decode.BitmapFactoryDecoder$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
    at org.akanework.gramophone.ui.MainActivity$updateLibrary$1.invokeSuspend(Unknown Source)
    at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
    at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
    Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@4ff2abac, Dispatchers.Default]
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
E/GramophoneApplication: Error on thread DefaultDispatcher-worker-9:
 kotlin.NotImplementedError: Fatal exception in coroutines machinery for DispatchedContinuation[Dispatchers.Default, Continuation at org.akanework.gramophone.ui.MainActivity$updateLibrary$1@35c2ee6f]. Please read KDoc to 'handleFatalException' method and report this incident to maintainers
    at kotlinx.coroutines.DispatchedTask.handleFatalException$kotlinx_coroutines_core(Unknown Source)
    at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
    Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@4ff2abac, Dispatchers.Default]
Caused by: lab.droid.AppQuit: the app asked to quit (System.exit(10))
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
E/GramophoneApplication: Error on thread DefaultDispatcher-worker-9:
 lab.droid.AppQuit: the app asked to quit (System.exit(10))
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
E/GramophoneApplication: Error on thread DefaultDispatcher-worker-9:
 lab.droid.AppQuit: the app asked to quit (System.exit(10))
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
I/GramoPlaybackService: +onCreate()
I/ExoPlayerImpl: Init 754777cd [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
E/PostAmpAudioSink: failed to register volume cb
  java.lang.IllegalStateException: failed to add vol cb
      at org.nift4.gramophone.hificore.AudioSystemHiddenApi.addVolumeCallback(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.<init>(Unknown Source)
      at org.akanework.gramophone.logic.utils.exoplayer.GramophoneRenderFactory.createRenderers(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImpl.<init>(Unknown Source)
      at org.akanework.gramophone.logic.GramophonePlaybackService.onCreate(Unknown Source)
      at lab.droid.Services$1.run(Services.java:29)
      at lab.droid.Droid.guard(Droid.java:321)
      at lab.droid.Services.get(Services.java:29)
      at lab.droid.Services$5.run(Services.java:66)
      at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
      at lab.droid.headless.Main.main(Main.java:45)
  Caused by: java.lang.NoClassDefFoundError: android/media/AudioManager$VolumeGroupCallback
      at java.base/java.lang.ClassLoader.defineClass1(Native Method)
      at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1017)
      at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:150)
      at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:862)
      at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(BuiltinClassLoader.java:760)
      at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:681)
      at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
      at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
      at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
      at java.base/java.lang.Class.forName0(Native Method)
      at java.base/java.lang.Class.forName(Class.java:377)
      at uk.akane.libphonograph.reader.Reader$$ExternalSyntheticLambda12.invoke(Unknown Source)
      at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
      ... 11 more
  Caused by: java.lang.ClassNotFoundException: android.media.AudioManager$VolumeGroupCallback
      at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
      at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
      at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
      ... 24 more

I/DefaultRenderersFactory: Loaded MidiRenderer.
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 40f33492 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
droid-missing: android.media.VolumeProvider.<init>
droid-missing: android.media.session.MediaSession.setPlaybackToRemote()
I/MediaController: Init 21680803 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/GramoPlaybackService: onConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: onPostConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/MediaController: Init 610db97e [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/GramoPlaybackService: onConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: onPostConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: -onCreate()
I/MediaController: Release 2807bdeb [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34] [media3.common, media3.session, media3.exoplayer, media3.decoder]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EventLogger: audioSessionId [eventTime=0.14, mediaPos=0.00, window=0, 2]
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
      at android.os.Looper.loop(Looper.java:39)
      at android.os.HandlerThread.run(HandlerThread.java:14)

I/GramoPlaybackService: broadcast audio session open: 2
I/GramoPlaybackService: onConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
I/GramoPlaybackService: onPostConnect(): ControllerInfo {pkg=org.akanework.gramophone, uid=10042}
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
      at android.os.Looper.loop(Looper.java:39)
      at android.os.HandlerThread.run(HandlerThread.java:14)

I/PostAmpAudioSink: didn't init volume or dpe, e=false E=false o=false O=false
D/ProfileInstaller: Installing profile for org.akanework.gramophone
```
