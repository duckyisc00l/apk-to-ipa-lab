# Android-lite: SimpleX

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 161 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 7 dex files -> 65100 classes
ctorfix: 1732 interface-method calls fixed in 734 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 921 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 0 constructors put back in 0 classes
app classes: 65100 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 42
compat: 80 missing methods rewritten, 7 without helper, 40 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 98.4% (92006 of 93472 framework uses), 172 missing classes, 294 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.media.MediaParser (42)
- android.transition.Transition (42)
- android.view.WindowInsetsAnimationController (27)
- android.media.MediaDrm (22)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.graphics.Movie (16)
- android.transition.TransitionValues (16)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (16)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.ContentInfo$Builder (14)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.MediaMuxer (12)
- android.media.RemoteControlClient (12)
- android.print.PrintAttributes (12)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 385002 app methods have code the JVM cannot map
autostub: 224 classes generated (142 overrides inherited from the runtime), 298 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 180 s, heap 44 of 2048 MB; main thread RUNNABLE
    	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
    	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
    	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
    	at app//android.os.Handler$Task.run(Handler.java:38)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
    	at app//lab.droid.headless.Main.main(Main.java:45)

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
"main" RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
[90.058s] Safepoint "ThreadDump", Time since last: 30000384489 ns, Reaching safepoint: 103439 ns, Cleanup: 6581 ns, At safepoint: 36941 ns, Total: 146961 ns
[120.059s] Safepoint "ThreadDump", Time since last: 30000368162 ns, Reaching safepoint: 102593 ns, Cleanup: 11293 ns, At safepoint: 38455 ns, Total: 152341 ns
[150.056s] Safepoint "ThreadDump", Time since last: 29996860040 ns, Reaching safepoint: 83815 ns, Cleanup: 13124 ns, At safepoint: 187981 ns, Total: 284920 ns
[150.059s] Safepoint "ThreadDump", Time since last: 3208654 ns, Reaching safepoint: 73517 ns, Cleanup: 5449 ns, At safepoint: 33117 ns, Total: 112083 ns
[180.060s] Safepoint "ThreadDump", Time since last: 30000385421 ns, Reaching safepoint: 106472 ns, Cleanup: 13301 ns, At safepoint: 55971 ns, Total: 175744 ns
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 60 s, heap 44 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 90 s, heap 44 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 120 s, heap 44 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 150 s, heap 44 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)
droid-watch: step 'start' running 180 s, heap 44 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:38)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at app//lab.droid.headless.Main.main(Main.java:45)

## Not covered yet: Android parts the app called while running (calls)
- android.net.LocalServerSocket.accept() (1)
- android.net.LocalServerSocket.<init> (1)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no app-lib in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (1)
