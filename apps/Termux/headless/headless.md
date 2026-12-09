SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsProvider.<init>
- android.system.Os.lstat()
- android.media.SoundPool$Builder.<init>
- android.media.SoundPool$Builder.setMaxStreams()
- android.media.SoundPool$Builder.setAudioAttributes()
- android.media.SoundPool$Builder.build()
- android.widget.GridLayout.<init>
- android.widget.GridLayout.setRowCount()
- android.widget.GridLayout.setColumnCount()
- android.system.Os.stat()
- system service device_policy

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 8 views measured
- one-view relayout: 0.18 ms, 32 views measured

## Notes (system actions)
- notify Termux Crash Report: 

## Log (last 200 lines)
```
droid: start com.termux density 3.0 screen 1170x2289
droid-missing: android.provider.DocumentsProvider.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.system.Os.lstat()
E/Termux: Failed to get file type for file at path "/data/data/com.termux/files/home/crash_log.md": Cannot read field "st_mode" because "<parameter1>" is null
E/Termux: Failed to get file type for file at path "/tmp/wide/Termux/out/headless/data/cache/report_activity": Cannot read field "st_mode" because "<parameter1>" is null
W/Termux:SharedProperties: Not loading properties since file is null
droid-missing: android.media.SoundPool$Builder.<init>
droid-missing: android.media.SoundPool$Builder.setMaxStreams()
droid-missing: android.media.SoundPool$Builder.setAudioAttributes()
droid-missing: android.media.SoundPool$Builder.build()
droid-crash: start com.termux.app.TermuxActivity: java.lang.NullPointerException: Cannot invoke "android.media.SoundPool.load(android.content.Context, int, int)" because "<local1>" is null
	at com.termux.app.terminal.TermuxTerminalSessionClient.getBellSoundPool(Unknown Source)
	at com.termux.app.terminal.TermuxTerminalSessionClient.onResume(Unknown Source)
	at com.termux.app.TermuxActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.widget.GridLayout.<init>
droid-missing: android.widget.GridLayout.setRowCount()
droid-missing: android.widget.GridLayout.setColumnCount()
droid-crash: layout: java.lang.NullPointerException: Cannot read field "width" because "<parameter1>" is null
	at android.view.ViewGroup$LayoutParams.<init>(ViewGroup.java:23)
	at android.view.ViewGroup$MarginLayoutParams.<init>(ViewGroup.java:36)
	at android.widget.GridLayout$LayoutParams.<init>(Unknown Source)
	at com.termux.shared.terminal.io.extrakeys.ExtraKeysView.reload(Unknown Source)
	at com.termux.app.terminal.io.TerminalToolbarViewPager$PageAdapter.instantiateItem(Unknown Source)
	at androidx.viewpager.widget.ViewPager.addNewItem(Unknown Source)
	at androidx.viewpager.widget.ViewPager.populate(Unknown Source)
	at androidx.viewpager.widget.ViewPager.populate(Unknown Source)
	at androidx.viewpager.widget.ViewPager.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:477)
	at android.widget.RelativeLayout.place(RelativeLayout.java:107)
	at android.widget.RelativeLayout.onMeasure(RelativeLayout.java:144)
	at android.view.View.measure(View.java:477)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:111)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at com.termux.app.terminal.TermuxActivityRootView.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:477)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:111)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:477)
	at lab.droid.Droid.layoutNow0(Droid.java:253)
	at lab.droid.Droid.layoutNow(Droid.java:241)
	at lab.droid.Frames.frame(Frames.java:60)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.system.Os.stat()
E/Termux: Failed to get file type for file at path "/data/data/com.termux/files": Cannot read field "st_mode" because "<parameter1>" is null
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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
java.io.IOException: Cannot run program "/system/bin/sh" (in directory "/"): error=2, No such file or directory
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1143)
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1073)
	at java.base/java.lang.Runtime.exec(Runtime.java:594)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.file.TermuxFileUtils.getTermuxFilesStatMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.io.IOException: error=2, No such file or directory
	at java.base/java.lang.ProcessImpl.forkAndExec(Native Method)
	at java.base/java.lang.ProcessImpl.<init>(ProcessImpl.java:314)
	at java.base/java.lang.ProcessImpl.start(ProcessImpl.java:244)
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1110)
	... 13 more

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
java.io.IOException: Cannot run program "/system/bin/sh" (in directory "/"): error=2, No such file or directory
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1143)
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1073)
	at java.base/java.lang.Runtime.exec(Runtime.java:594)
	at com.termux.shared.shell.TermuxTask.execute(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getLogcatDumpMarkdownString(Unknown Source)
	at com.termux.shared.termux.TermuxUtils.getTermuxDebugMarkdownString(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.io.IOException: error=2, No such file or directory
	at java.base/java.lang.ProcessImpl.forkAndExec(Native Method)
	at java.base/java.lang.ProcessImpl.<init>(ProcessImpl.java:314)
	at java.base/java.lang.ProcessImpl.start(ProcessImpl.java:244)
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1110)
	... 13 more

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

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
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: system service device_policy
E/Termux: Failed to get file type for file at path "/data/data/com.termux/files": Cannot read field "st_mode" because "<parameter1>" is null
E/Termux: Failed to get run "/system/bin/getprop" to get system properties.:
java.io.IOException: Cannot run program "/system/bin/getprop": error=2, No such file or directory
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1143)
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1073)
	at com.termux.shared.termux.AndroidUtils.getSystemProperties(Unknown Source)
	at com.termux.shared.termux.AndroidUtils.getDeviceInfoMarkdownString(Unknown Source)
	at com.termux.app.utils.CrashUtils.sendCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.sendBootstrapCrashReportNotification(Unknown Source)
	at com.termux.app.TermuxInstaller.setupBootstrapIfNeeded(Unknown Source)
	at com.termux.app.TermuxActivity.onServiceConnected(Unknown Source)
	at lab.droid.Services$5$2.run(Services.java:71)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services$5.run(Services.java:71)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.io.IOException: error=2, No such file or directory
	at java.base/java.lang.ProcessImpl.forkAndExec(Native Method)
	at java.base/java.lang.ProcessImpl.<init>(ProcessImpl.java:314)
	at java.base/java.lang.ProcessImpl.start(ProcessImpl.java:244)
	at java.base/java.lang.ProcessBuilder.start(ProcessBuilder.java:1110)
	... 12 more

headless: notification Termux Crash Report / 
E/Termux: dialog
droid-crash: layout (again, x2): java.lang.NullPointerException: Cannot read field "width" because "<parameter1>" is null
droid-crash: layout (again, x3): java.lang.NullPointerException: Cannot read field "width" because "<parameter1>" is null
```
