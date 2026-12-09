# Android-lite: SimpleX

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 7 dex files -> 65087 classes
ctorfix: 1732 interface-method calls fixed in 734 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 921 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 0 constructors put back in 0 classes
app classes: 65087 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 42
compat: 57 missing methods rewritten, 25 without helper, 92 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 96.7% (90428 of 93475 framework uses), 247 missing classes, 609 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (108)
- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.hardware.camera2.CaptureRequest (58)
- android.view.TextureView (46)
- android.graphics.SurfaceTexture (43)
- android.media.MediaParser (42)
- android.transition.Transition (42)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (40)
- android.hardware.camera2.CaptureResult (40)
- android.media.ImageReader (40)
- android.media.Image (39)
- android.hardware.camera2.params.OutputConfiguration (37)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraDevice (31)
- android.view.WindowInsetsAnimationController (27)
- android.hardware.camera2.CameraCaptureSession$StateCallback (25)
- android.hardware.camera2.params.StreamConfigurationMap (24)
- android.hardware.camera2.CameraManager (23)
- android.media.CamcorderProfile (23)
- android.provider.DocumentsContract (23)
- android.media.MediaDrm (22)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 327 classes generated (220 overrides inherited from the runtime), 494 members added

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 270 s, heap 37 of 2048 MB; main thread RUNNABLE
    	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
    	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
    	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
    	at app//android.os.Handler$Task.run(Handler.java:32)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
    	at app//lab.droid.headless.Main.main(Main.java:24)

## Linux test run (headless Android-lite)
exit 137
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 150 s, heap 37 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 180 s, heap 37 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 210 s, heap 37 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 240 s, heap 37 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)
droid-watch: step 'start' running 270 s, heap 37 of 2048 MB; main thread RUNNABLE
	at app//chat.simplex.app.SimplexApp.onCreate$lambda$0(Unknown Source)
	at app//chat.simplex.app.SimplexApp.$r8$lambda$eoLc_YR8Y_Vqo24L3vub_SdCX9o(Unknown Source)
	at app//chat.simplex.app.SimplexApp$$ExternalSyntheticLambda0.run(Unknown Source)
	at app//android.os.Handler$Task.run(Handler.java:32)
	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at app//lab.droid.headless.Main.main(Main.java:24)

## Not covered yet: Android parts the app called while running (calls)
- android.net.LocalServerSocket.accept() (1)
- android.net.LocalServerSocket.<init> (1)

## Errors the runtime caught (the app kept going)
- start chat.simplex.app.MainActivity: java.lang.ExceptionInInitializerError (1)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no app-lib in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (1)
