SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'ESC' -> opened a dialog
- tap 'HOME' -> nothing changed
- tap 'END' -> nothing changed
- tap 'PGUP' -> nothing changed
- tap 'CTRL' -> nothing changed
- tap 'ALT' -> nothing changed
- tap 'PGDN' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 62 views measured
- one-view relayout: 0.06 ms, 10 views measured

## Notes (system actions)
- notify Termux Crash Report: 
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10

## Log (last 200 lines)
```
droid: start com.termux density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/Termux:SharedProperties: Not loading properties since file is null
audio: player /tmp/wide/Termux/out/work/bundle/res/raw/bell.ogg
E/Termux:TermuxInstaller: (150) FileUtils Error: The termux files directory not found at path "/data/data/com.termux/files".
TERMUX_FILES_DIR: `/data/data/com.termux/files`
E/Termux:SELinuxUtils: Failed to call getFileContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.termux.shared.android.SELinuxUtils.getFileContext(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.file.TermuxFileUtils.getTermuxFilesStatMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:ReflectionUtils: Failed to get "seInfoUser" field for "android.content.pm.ApplicationInfo" class:
java.lang.NoSuchFieldException: seInfoUser
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.termux.shared.reflection.ReflectionUtils.getDeclaredField(Unknown Source)
	at com.termux.shared.reflection.ReflectionUtils.invokeField(Unknown Source)
	at com.termux.shared.packages.PackageUtils.getApplicationInfoSeInfoUserForPackage(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.file.TermuxFileUtils.getTermuxFilesStatMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:ReflectionUtils: Failed to get "seInfo" field for "android.content.pm.ApplicationInfo" class:
java.lang.NoSuchFieldException: seInfo
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.termux.shared.reflection.ReflectionUtils.getDeclaredField(Unknown Source)
	at com.termux.shared.reflection.ReflectionUtils.invokeField(Unknown Source)
	at com.termux.shared.packages.PackageUtils.getApplicationInfoSeInfoForPackage(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.file.TermuxFileUtils.getTermuxFilesStatMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:SELinuxUtils: Failed to call getContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.termux.shared.android.SELinuxUtils.getContext(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.file.TermuxFileUtils.getTermuxFilesStatMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:TermuxFileUtils: (1) Termux Files Stat Command:
Previous State: `Executing`
Current State: `Failed`

Stdout: -
Stderr: -
Exit Code: -

Error Code: `2`
Error Message:
```
Failed to execute "(1) Termux Files Stat Command" termux task command
```

StackTraces:
```
java.io.IOException: Cannot run program "/system/bin/sh": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:228)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:232)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.file.TermuxFileUtils.getTermuxFilesStatMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

```

E/Termux:SELinuxUtils: Failed to call getFileContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.termux.shared.android.SELinuxUtils.getFileContext(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getLogcatDumpMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:ReflectionUtils: Failed to get "seInfoUser" field for "android.content.pm.ApplicationInfo" class:
java.lang.NoSuchFieldException: seInfoUser
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.termux.shared.reflection.ReflectionUtils.getDeclaredField(Unknown Source)
	at com.termux.shared.reflection.ReflectionUtils.invokeField(Unknown Source)
	at com.termux.shared.packages.PackageUtils.getApplicationInfoSeInfoUserForPackage(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getLogcatDumpMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:ReflectionUtils: Failed to get "seInfo" field for "android.content.pm.ApplicationInfo" class:
java.lang.NoSuchFieldException: seInfo
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.termux.shared.reflection.ReflectionUtils.getDeclaredField(Unknown Source)
	at com.termux.shared.reflection.ReflectionUtils.invokeField(Unknown Source)
	at com.termux.shared.packages.PackageUtils.getApplicationInfoSeInfoForPackage(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getLogcatDumpMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:SELinuxUtils: Failed to call getContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.termux.shared.android.SELinuxUtils.getContext(Unknown Source)
	at com.termux.shared.shell.TermuxShellUtils.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxShellEnvironmentClient.buildEnvironment(Unknown Source)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getLogcatDumpMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:TermuxUtils: (1) Logcat dump command:
Previous State: `Executing`
Current State: `Failed`

Stdout: -
Stderr: -
Exit Code: -

Error Code: `2`
Error Message:
```
Failed to execute "(1) Logcat dump command" termux task command
```

StackTraces:
```
java.io.IOException: Cannot run program "/system/bin/sh": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:228)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:232)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getLogcatDumpMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

```

E/Termux:SELinuxUtils: Failed to call getContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.termux.shared.android.SELinuxUtils.getContext(Unknown Source)
	at com.termux.shared.termux.AndroidUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownStringInner(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.app.utils.CrashUtils.sendCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:SELinuxUtils: Failed to call getFileContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.termux.shared.android.SELinuxUtils.getFileContext(Unknown Source)
	at com.termux.shared.termux.AndroidUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownStringInner(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.app.utils.CrashUtils.sendCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:ReflectionUtils: Failed to get "seInfoUser" field for "android.content.pm.ApplicationInfo" class:
java.lang.NoSuchFieldException: seInfoUser
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.termux.shared.reflection.ReflectionUtils.getDeclaredField(Unknown Source)
	at com.termux.shared.reflection.ReflectionUtils.invokeField(Unknown Source)
	at com.termux.shared.packages.PackageUtils.getApplicationInfoSeInfoUserForPackage(Unknown Source)
	at com.termux.shared.termux.AndroidUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownStringInner(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.app.utils.CrashUtils.sendCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux:ReflectionUtils: Failed to get "seInfo" field for "android.content.pm.ApplicationInfo" class:
java.lang.NoSuchFieldException: seInfo
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.termux.shared.reflection.ReflectionUtils.getDeclaredField(Unknown Source)
	at com.termux.shared.reflection.ReflectionUtils.invokeField(Unknown Source)
	at com.termux.shared.packages.PackageUtils.getApplicationInfoSeInfoForPackage(Unknown Source)
	at com.termux.shared.termux.AndroidUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownStringInner(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getAppInfoMarkdownString(Unknown Source)
	at com.termux.app.utils.CrashUtils.sendCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

E/Termux: Failed to get run "/system/bin/getprop" to get system properties.:
java.io.IOException: Cannot run program "/system/bin/getprop": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_ProcessBuilder__start(Compat.java:233)
	at com.termux.shared.termux.AndroidUtils.getSystemProperties(Unknown Source)
	at com.termux.shared.termux.AndroidUtils.getDeviceInfoMarkdownString(Unknown Source)
	at com.termux.app.utils.CrashUtils.sendCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

headless: notification Termux Crash Report / 
E/Termux: dialog
bench: keyboard up for com.termux.view.TerminalView (input type 0x0, action 0)
```
