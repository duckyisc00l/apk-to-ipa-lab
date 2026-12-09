# Android-lite: Termux

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 2696 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 85 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 2695 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 5
compat: 15 missing methods rewritten, 2 without helper, 9 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 98.3% (34585 of 35186 framework uses), 36 missing classes, 214 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.system.OsConstants (59)
- android.app.SearchableInfo (31)
- android.transition.Transition (20)
- android.transition.TransitionSet (20)
- android.system.Os (18)
- android.system.StructStat (17)
- android.widget.GridLayout (14)
- android.view.inputmethod.BaseInputConnection (8)
- android.view.KeyCharacterMap (7)
- android.app.AppComponentFactory (6)
- android.system.StructTimespec (6)
- android.widget.GridLayout$LayoutParams (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.media.SoundPool$Builder (4)
- android.system.ErrnoException (4)
- android.text.PrecomputedText$Params (4)
- android.text.util.Linkify (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.InputConnectionWrapper (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.media.SoundPool (3)
autostub: 41 classes generated (47 overrides inherited from the runtime), 190 members added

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

## Not covered yet: Android parts the app called while running (calls)
- android.widget.GridLayout.setRowCount() (2)
- android.widget.GridLayout.setColumnCount() (2)
- android.widget.GridLayout.<init> (2)
- android.system.Os.lstat() (2)
- android.provider.DocumentsProvider.<init> (2)
- android.media.SoundPool$Builder.setMaxStreams() (2)
- android.media.SoundPool$Builder.setAudioAttributes() (2)
- android.media.SoundPool$Builder.build() (2)
- android.media.SoundPool$Builder.<init> (2)
- system service device_policy (1)
- android.system.Os.stat() (1)

## Errors the runtime caught (the app kept going)
- start com.termux.app.TermuxActivity: java.lang.NullPointerException: Cannot invoke "android.media.SoundPool.load(android.content.Context, int, int)" because "<local1>" is null (2)
- layout: java.lang.NullPointerException: Cannot read field "width" because "<parameter1>" is null (2)
- layout (again, x3): java.lang.NullPointerException: Cannot read field "width" because "<parameter1>" is null (1)
- layout (again, x2): java.lang.NullPointerException: Cannot read field "width" because "<parameter1>" is null (1)
