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
stdout: checkroot: access to / -> 24 -> OK
stderr: checkroot: NO full access to /app/ -> 0
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: su -c 'nsenter --mount=/proc/1/ns/mnt sh'
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: su --mount-master
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
The main shell died during initialization
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: su --mount-master
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: sh -c "exec $(which su kp) -c 'nsenter --mount=/proc/1/ns/mnt sh'"
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
The main shell died during initialization
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: sh -c "exec $(which su kp) -c 'nsenter --mount=/proc/1/ns/mnt sh'"
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: su
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
The main shell died during initialization
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: su
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: /system/bin/su
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
The main shell died during initialization
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: /system/bin/su
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: sh
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
The main shell died during initialization
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: sh
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: /data/local/toybox --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) /data/local/toybox --version ended with -1
D/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> /data/local/toybox --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: /data/local/toybox
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) /data/local/toybox ended with -1
I/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> /data/local/toybox
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox-ext --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox-ext --version ended with -1
D/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox-ext --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox-ext
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox-ext ended with -1
I/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox-ext
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox_vendor --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox_vendor --version ended with -1
D/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox_vendor --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox_vendor
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox_vendor ended with -1
I/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox_vendor
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox-stock --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox-stock --version ended with -1
D/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox-stock --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox-stock
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox-stock ended with -1
I/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox-stock
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox --version ended with -1
D/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox --version
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: toybox
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) toybox ended with -1
I/NeoBackup>ShellHandler:-1::<init>: utilBox FAILED: ----------> toybox
I/NeoBackup>ShellHandler:-1::<init>: /data/local/toybox: ShellHandler$ShellCommandFailedException
com.machiav3lli.backup.manager.handler.ShellHandler$ShellCommandFailedException
ShellHandler$ShellCommandFailedException
cause: null
I/NeoBackup>ShellHandler:-1::<init>: toybox-ext: ShellHandler$ShellCommandFailedException
com.machiav3lli.backup.manager.handler.ShellHandler$ShellCommandFailedException
ShellHandler$ShellCommandFailedException
cause: null
I/NeoBackup>ShellHandler:-1::<init>: toybox_vendor: ShellHandler$ShellCommandFailedException
com.machiav3lli.backup.manager.handler.ShellHandler$ShellCommandFailedException
ShellHandler$ShellCommandFailedException
cause: null
I/NeoBackup>ShellHandler:-1::<init>: toybox-stock: ShellHandler$ShellCommandFailedException
com.machiav3lli.backup.manager.handler.ShellHandler$ShellCommandFailedException
ShellHandler$ShellCommandFailedException
cause: null
I/NeoBackup>ShellHandler:-1::<init>: toybox: ShellHandler$ShellCommandFailedException
com.machiav3lli.backup.manager.handler.ShellHandler$ShellCommandFailedException
ShellHandler$ShellCommandFailedException
cause: null
E/NeoBackup>ShellHandler:-1::<init>: No good utilbox found (using com.machiav3lli.backup.manager.handler.ShellHandler$UtilBox@3b79fd76)
D/NeoBackup>NeoApp:-1::onCreate: registerReceiver: PackageUnInstalledReceiver = null
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/NeoBackup>NeoActivity:-1::onCreate: fresh start
W/NeoBackup>NeoActivity:-1::onCreate$com$machiav3lli$backup$ui$activities$BaseActivity: ======================================== create NeoActivity@e70f13a
droid-missing: system service android.hardware.biometrics.BiometricManager
E/BiometricManager: Failure in canAuthenticate(). BiometricManager was null.
droid-crash: start com.machiav3lli.backup.ui.activities.NeoActivity: java.lang.IllegalStateException: You need to use a Theme.AppCompat theme (or descendant) with this activity.
	at it.krzeminski.snakeyaml.engine.kmp.api.LoadSettings$$ExternalSyntheticLambda1.m$4(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at androidx.activity.compose.ComponentActivityKt.setContent$default(Unknown Source)
	at com.machiav3lli.backup.ui.activities.NeoActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.machiav3lli.backup
```
