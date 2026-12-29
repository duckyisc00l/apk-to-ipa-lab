SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 2 with an error

## Missing Android features hit
- view class fragment
- framework drawable @android:drawable/list_selector_background

## Exploring (taps on the app's screens)
- tap 'ARTISTS' -> nothing changed
- tap 'ALBUMS' -> the screen changed
- tap 'TRACKS' -> the screen changed
- tap 'PLAYLISTS' -> the screen changed
- tap 'GENRES' -> the screen changed
- tap 'FILES' -> nothing changed; error: droid-crash: onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
- tap 'Play all' -> nothing changed
- tap '..' -> nothing changed; error: droid-crash: onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
- errors after taps: 2

## Errors after taps (first line of each)
- droid-crash: onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
- droid-crash: onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 42 views measured
- one-view relayout: 0.04 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 3.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ch.blinkenlights.android.vanilla density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: focus android.widget.EditText{6ae5aa72 id 7d012a6b}
droid-missing: view class fragment
droid-missing: framework drawable @android:drawable/list_selector_background
W/VanillaMusic: Failed to load state
java.io.FileNotFoundException: /tmp/wide/VanillaMusic/out/headless/data/files/state (No such file or directory)
	at java.base/java.io.FileInputStream.open0(Native Method)
	at java.base/java.io.FileInputStream.open(FileInputStream.java:216)
	at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
	at android.content.Context.openFileInput(Context.java:187)
	at ch.blinkenlights.android.vanilla.PlaybackService.loadState(Unknown Source)
	at ch.blinkenlights.android.vanilla.PlaybackService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$2.run(Services.java:41)
	at lab.droid.Droid.runOnMain(Droid.java:463)
	at lab.droid.Services.start(Services.java:40)
	at android.content.Context.startService(Context.java:231)
	at ch.blinkenlights.android.vanilla.PlaybackActivity.onStart(Unknown Source)
	at ch.blinkenlights.android.vanilla.LibraryActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:118)
	at android.app.Activity.performResume(Activity.java:124)
	at android.app.Activity.performCreate(Activity.java:111)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

W/VanillaMusic: Returning default media-library preferences due to error: java.io.FileNotFoundException: /tmp/wide/VanillaMusic/out/headless/data/files/_prefs-v1.obj (No such file or directory)
V/VanillaMusic: xxx --- starting scan of type 104
V/VanillaMusic: NativeLibraryScanner finished, mtime mark is now at 0
V/VanillaMusic: xxx --- starting scan of type 104
V/VanillaMusic: NativeLibraryScanner finished, mtime mark is now at 1
V/VanillaMusic: xxx --- starting scan of type 103
droid: 6 widget provider(s) drawing their iPhone widgets
droid: widget ch_blinkenlights_android_vanilla_OneCellWidget-small drawn 510x510 px, 2 place(s) to tap, in 55 ms
droid: widget ch_blinkenlights_android_vanilla_OneCellWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 24 ms
droid: widget ch_blinkenlights_android_vanilla_OneCellWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 46 ms
droid: widget ch_blinkenlights_android_vanilla_FourLongWidget-small drawn 510x510 px, 1 place(s) to tap, in 20 ms
droid: widget ch_blinkenlights_android_vanilla_FourLongWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 23 ms
droid: widget ch_blinkenlights_android_vanilla_FourLongWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 47 ms
droid: widget ch_blinkenlights_android_vanilla_FourWhiteWidget-small drawn 510x510 px, 1 place(s) to tap, in 25 ms
droid: widget ch_blinkenlights_android_vanilla_FourWhiteWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 28 ms
droid: widget ch_blinkenlights_android_vanilla_FourWhiteWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 55 ms
droid: widget ch_blinkenlights_android_vanilla_WidgetE-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget ch_blinkenlights_android_vanilla_WidgetE-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget ch_blinkenlights_android_vanilla_WidgetE-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
droid: widget ch_blinkenlights_android_vanilla_FourSquareWidget-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget ch_blinkenlights_android_vanilla_FourSquareWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget ch_blinkenlights_android_vanilla_FourSquareWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
droid: widget ch_blinkenlights_android_vanilla_WidgetD-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget ch_blinkenlights_android_vanilla_WidgetD-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget ch_blinkenlights_android_vanilla_WidgetD-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
droid-crash: onItemClick: java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
	at ch.blinkenlights.android.vanilla.LibraryPagerAdapter.onItemClick(Unknown Source)
	at android.widget.AdapterView$1.run(AdapterView.java:41)
	at lab.droid.Droid.guard(Droid.java:467)
	at android.widget.AdapterView.performItemClick(AdapterView.java:41)
	at android.widget.AbsListView$2.onClick(AbsListView.java:79)
	at android.view.View$17.run(View.java:741)
	at lab.droid.Droid.guard(Droid.java:467)
	at android.view.View.performClick(View.java:741)
	at android.view.View$14.run(View.java:241)
	at lab.droid.headless.HeadlessBackend.tapAt(HeadlessBackend.java:185)
	at lab.droid.headless.Main.explore(Main.java:225)
	at lab.droid.headless.Main.main(Main.java:98)

droid-crash: onItemClick (again, x2): java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "android.view.View.getTag()" is null
```
