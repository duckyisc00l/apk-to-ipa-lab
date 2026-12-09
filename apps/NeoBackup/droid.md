# Android-lite: NeoBackup

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7731 classes
ctorfix: 99 interface-method calls fixed in 54 classes
ctorfix: 1568 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 266 with too small a max stack
ctorfix: 1572 constructors put back in 1511 classes
app classes: 7917 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 159
compat: 31 missing methods rewritten, 10 without helper, 19 classes absent from the rt
java resources: 151 files from the APK added to app.jar
coverage: 98.1% (37299 of 38032 framework uses), 79 missing classes, 289 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.system.Os (12)
- android.view.textclassifier.TextClassification (12)
- android.app.AppOpsManager (10)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.media.MediaDrm (10)
- android.widget.Magnifier (10)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.inputmethod.InputContentInfo (9)
- android.provider.DocumentsContract (8)
- android.app.ActivityOptions (7)
- android.app.usage.StorageStats (7)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.telephony.SmsMessage (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.provider.Telephony$Sms (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 110 classes generated (89 overrides inherited from the runtime), 291 members added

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
- android.system.Os.gettid()
- system service android.hardware.biometrics.BiometricManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.backup density 3.0 screen 1170x2289
droid-missing: android.system.Os.gettid()
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 31 definitions in 0.284 ms
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/NeoBackup>NeoApp:-1::onCreate: ======================================== app NeoApp@4c12331b PID=4242
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: su -c 'nsenter --mount=/proc/1/ns/mnt sh'
D/LIBSU: 
java.lang.ClassNotFoundException: android.app.ActivityThread
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.topjohnwu.superuser.internal.BuilderImpl.build(Unknown Source)
	at com.topjohnwu.superuser.internal.BuilderImpl.exec(Unknown Source)
	at com.topjohnwu.superuser.internal.MainShell.get(Unknown Source)
	at com.machiav3lli.backup.manager.handler.ShellHandler$Companion.needFreshShell(Unknown Source)
	at com.machiav3lli.backup.manager.handler.ShellHandler$Companion.validateSuCommand(Unknown Source)
	at com.machiav3lli.backup.manager.handler.ShellHandler$Companion.findSuCommand(Unknown Source)
	at com.machiav3lli.backup.manager.handler.ShellHandler.<init>(Unknown Source)
	at com.machiav3lli.backup.NeoApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

E/NeoBackup>Room:-1::logException: needFreshShell : 
NullPointerException
Cannot invoke "Object.getClass()" because "<parameter1>" is null
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with 1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code 1:

## Not covered yet: Android parts the app called while running (calls)
- android.system.Os.gettid() (2)
- system service android.hardware.biometrics.BiometricManager (1)

## Errors the runtime caught (the app kept going)
- start com.machiav3lli.backup.ui.activities.NeoActivity: java.lang.IllegalStateException: You need to use a Theme.AppCompat theme (or descendant) with this activity. (1)
