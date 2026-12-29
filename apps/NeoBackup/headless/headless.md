SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'ROOT missing!' -> nothing changed
- tap 'Because applications are isola' -> nothing changed
- tap 'each other, superuser access i' -> nothing changed
- tap 'OK' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 3.5 ms, worst 37.4 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.backup density 3.0 screen 1170x2289
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 31 definitions in 0.279 ms
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/NeoBackup>NeoApp:-1::onCreate: ======================================== app NeoApp@4bbf6d0e PID=4242
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: su -c 'nsenter --mount=/proc/1/ns/mnt sh'
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
Unable to create a shell!
IOException
cause: Cannot run program "sh": an iPhone app can't start other programs
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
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
E/NeoBackup>ShellHandler:-1::<init>: No good utilbox found (using com.machiav3lli.backup.manager.handler.ShellHandler$UtilBox@5316e95f)
D/NeoBackup>NeoApp:-1::onCreate: registerReceiver: PackageUnInstalledReceiver = null
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/NeoBackup>NeoActivity:-1::onCreate: fresh start
W/NeoBackup>NeoActivity:-1::onCreate$com$machiav3lli$backup$ui$activities$BaseActivity: ======================================== create NeoActivity@9d157ff
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NeoBackup>NeoActivity:-1::doIntent: Main: command android.intent.action.MAIN -> null
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>NeoActivity:-1::onResume$com$machiav3lli$backup$ui$activities$BaseActivity: ---------------------------------------- resume NeoActivity@9d157ff
D/ProfileInstaller: Installing profile for com.machiav3lli.backup
droid: the app asked to quit (System.exit(0)); an iPhone app can't quit itself, so it keeps running
W/NeoBackup>NeoActivity:-1::onDestroy$com$machiav3lli$backup$ui$activities$BaseActivity: ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ destroy NeoActivity@9d157ff
W/NeoBackup>NeoActivity:-1::onCreate: fresh start, main changed (was NeoActivity@9d157ff)
W/NeoBackup>NeoActivity:-1::onCreate$com$machiav3lli$backup$ui$activities$BaseActivity: ======================================== create NeoActivity@7a1f45ed
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NeoBackup>NeoActivity:-1::doIntent: Main: command null -> null
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>NeoActivity:-1::onResume$com$machiav3lli$backup$ui$activities$BaseActivity: ---------------------------------------- resume NeoActivity@7a1f45ed
```
