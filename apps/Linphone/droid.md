# Android-lite: Linphone

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 4804 classes
ctorfix: 654 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 1612 with too small a max stack
ctorfix: 655 constructors put back in 615 classes
app classes: 4928 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 2662
compat: 14 missing methods rewritten, 2 without helper, 13 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 99.0% (72124 of 72837 framework uses), 70 missing classes, 218 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.Camera (47)
- android.telecom.Connection (31)
- android.view.TextureView (26)
- android.hardware.Camera$Parameters (19)
- android.telecom.DisconnectCause (17)
- android.text.PrecomputedText$Params (12)
- android.widget.GridLayout (11)
- android.graphics.pdf.PdfRenderer$Page (8)
- android.telecom.CallControl (8)
- android.hardware.Camera$CameraInfo (7)
- android.media.RingtoneManager (7)
- android.telecom.CallAudioState (7)
- android.view.ContentInfo$Builder (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.ApplicationExitInfo (6)
- android.bluetooth.BluetoothDevice (6)
- android.hardware.camera2.CameraCharacteristics (6)
- android.media.MediaMetadataRetriever$BitmapParams (6)
- android.media.Ringtone (6)
- android.os.ParcelUuid (6)
- android.app.AppOpsManager (5)
- android.app.ApplicationStartInfo (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 109 classes generated (167 overrides inherited from the runtime), 219 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.03 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.linphone density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.linphone.core.FactoryImpl.<clinit>(Unknown Source)
	at org.linphone.core.Factory.instance(Unknown Source)
	at org.linphone.LinphoneApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized
	at a.a.F(Unknown Source)
	at I3.k.getTheme(Unknown Source)
	at android.content.Context.setTheme(Context.java:35)
	at android.view.ContextThemeWrapper.setTheme(ContextThemeWrapper.java:14)
	at android.app.Activity.setTheme(Activity.java:52)
	at k.h.setTheme(Unknown Source)
	at android.app.Activity.attach(Activity.java:42)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.linphone
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
