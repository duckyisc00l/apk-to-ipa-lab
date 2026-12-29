# Android-lite: wNextcloudTalk

android.jar: /tmp/android-34.jar
assets: 158 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 14766 classes
ctorfix: 170 interface-method calls fixed in 87 classes
ctorfix: 8 super calls on indirect superinterfaces routed through a direct one in 4 classes
ctorfix: 2265 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5380 shared return tails copied onto their paths in 1564 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 558 with too small a max stack, 862 new arrays given a slot of their own
ctorfix: 2271 constructors put back in 2217 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 14977 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 1873
compat: 69 missing methods rewritten, 7 without helper, 7 classes absent from the rt
java resources: 694 files from the APK added to app.jar
coverage: 99.1% (74504 of 75185 framework uses), 121 missing classes, 154 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (29)
- android.media.MediaDrm (27)
- android.opengl.GLException (19)
- android.media.AudioRecordingConfiguration (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.telecom.DisconnectCause (17)
- android.hardware.usb.UsbRequest (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ActivityManager$RecentTaskInfo (12)
- android.graphics.Movie (12)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.graphics.Gainmap (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.app.RemoteAction (7)
- android.bluetooth.BluetoothHeadset (7)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.SharedMemory (7)
- android.widget.Magnifier$Builder (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 82238 app methods have code the JVM cannot map
autostub: 173 classes generated (146 overrides inherited from the runtime), 160 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 134
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 10 of the app's libraries in memory
bench: 10 native libraries; 2076 native methods bound by name, 218 without a Java side here
lx-jni: field mNativePath J: not found
lx: JNI_OnLoad libandroidx.graphics.path.so -> 0xffffffff
lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
Exception in thread "main" java.lang.NoSuchFieldError: android.graphics.Path.mNativePath J
	at lab.natives.Lx.start0(Native Method)
	at lab.natives.Lx.start(Lx.java:39)
	at lab.droid.headless.NativeBench.start(NativeBench.java:61)
	at lab.droid.headless.Main.main(Main.java:61)
lx-jni: field descriptor I: not found
E/NativeCrypto: could not find field descriptor
lx: abort() was called
lx:   from libconscrypt_jni.so+0xf5988 (JNI_OnLoad+0xdc8)
lx:   from libconscrypt_jni.so+0xf4c30 (JNI_OnLoad+0x70)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
