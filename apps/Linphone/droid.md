# Android-lite: Linphone

android.jar: /tmp/android-34.jar
assets: 30 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4804 classes
ctorfix: 654 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1223 shared return tails copied onto their paths in 432 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 1612 with too small a max stack, 212 new arrays given a slot of their own
ctorfix: 655 constructors put back in 615 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4927 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 2662
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 99.7% (72625 of 72830 framework uses), 29 missing classes, 61 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5571 classes, 33921 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (31)
- android.telecom.DisconnectCause (17)
- android.graphics.pdf.PdfRenderer$Page (8)
- android.telecom.CallControl (8)
- android.telecom.CallAudioState (7)
- android.app.ApplicationExitInfo (6)
- android.bluetooth.BluetoothDevice (6)
- android.graphics.pdf.PdfRenderer (5)
- android.telecom.CallAttributes$Builder (4)
- android.telecom.CallEndpoint (3)
- android.telecom.ConnectionRequest (3)
- android.telecom.PhoneAccount$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedImageDrawable (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.telecom.PhoneAccountHandle (2)
- android.app.AppComponentFactory (1)
- android.app.NotificationManager$Policy (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.net.InetAddresses (1)
- android.telecom.CallException (1)
- android.telecom.ConnectionService (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 33921 app methods have code the JVM cannot map
lx: translated and assembled on Linux (102M for both iPhone and Simulator)
autostub: 42 classes generated (96 overrides inherited from the runtime), 61 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
