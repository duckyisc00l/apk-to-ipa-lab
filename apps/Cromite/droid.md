# Android-lite: Cromite

android.jar: /tmp/android-34.jar
assets: 335 files in the APK, 0 under names that start with a dot
own APK kept for native code: 65M
dex2jar: 2 dex files -> 18844 classes
ctorfix: 110 interface-method calls fixed in 70 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 5 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 10341 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1603 shared return tails copied onto their paths in 862 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 512 with too small a max stack, 494 new arrays given a slot of their own
ctorfix: 10346 constructors put back in 10291 classes
app classes: 19254 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; threads given Android's stack size: 2; native methods with no stand-in: 733
compat: 47 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.0% (130849 of 132143 framework uses), 173 missing classes, 254 missing members
type limit: already in MobiVM's compiler
sootcheck: 19898 classes, 71134 methods read, 1 MobiVM can't read (first: jo8 io8 d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.SurfaceControl$Transaction (37)
- android.nfc.NdefRecord (34)
- android.media.MediaDrm (26)
- android.app.RemoteAction (20)
- android.view.ViewStructure$HtmlInfo$Builder (20)
- android.app.ActivityManager$RecentTaskInfo (18)
- android.bluetooth.BluetoothDevice (18)
- android.net.MailTo (17)
- android.animation.TimeAnimator (16)
- android.graphics.HardwareRenderer (16)
- android.bluetooth.BluetoothGatt (15)
- android.accessibilityservice.AccessibilityServiceInfo (14)
- android.hardware.HardwareBuffer (14)
- android.view.SurfaceControl$Builder (13)
- android.view.textclassifier.TextClassification (12)
- android.bluetooth.le.ScanResult (11)
- android.nfc.NdefMessage (11)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.net.http.SslCertificate (10)
- android.view.DragAndDropPermissions (10)
- android.view.textclassifier.TextClassifier (10)
- android.widget.Magnifier (10)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 71134 app methods have code the JVM cannot map
lx: translated and assembled on Linux (515M for both iPhone and Simulator)
autostub: 224 classes generated (163 overrides inherited from the runtime), 254 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
