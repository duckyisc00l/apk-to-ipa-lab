SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.ContentResolver.getMasterSyncAutomatically()
- android.content.ContentResolver.addStatusChangeListener()
- android.content.ContentResolver.setMasterSyncAutomatically()

## Exploring (taps on the app's screens)
- tap 'EteSync' -> the screen changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Welcome to EteSync!' -> the screen changed
- tap 'ENABLE' -> the screen changed
- tap 'Settings' -> opened AppSettingsActivity
- tap 'System-wide automatic' -> the screen changed
- tap 'EteSync. Click here to add one' -> nothing changed
- errors after taps: 3

## Errors after taps (first line of each)
- droid-crash: onDraw: java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null
- droid-crash: onDraw (again, x2): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null
- droid-crash: onDraw (again, x3): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 71 views measured
- one-view relayout: 0.28 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 65.0 ms over 7 taps
- frame rate after taps: 59.7 fps (3 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.etesync.syncadapter density 3.0 screen 1170x2289
I/ACRA: Migrating unsent ACRA reports to new file locations
I/ACRA: Migrated 0 unsent reports
I/ACRA: Converting unsent ACRA reports to json
I/ACRA: Converted 0 unsent reports
I/ACRA: ACRA is enabled for com.etesync.syncadapter, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: android.content.ContentResolver.getMasterSyncAutomatically()
droid-missing: android.content.ContentResolver.addStatusChangeListener()
D/tourguide: getHeight: 2289
D/tourguide: getWidth: 1170
D/tourguide: enforceMotionType 1
D/tourguide: enforceMotionType 2
I/TOURGUIDE: **********PADDING: 30**********
I/TOURGUIDE: **********PADDING: 30**********
D/ProfileInstaller: Installing profile for com.etesync.syncadapter
I/TOURGUIDE: **********PADDING: 30**********
I/TOURGUIDE: **********PADDING: 30**********
I/TOURGUIDE: **********PADDING: 30**********
I/TOURGUIDE: **********PADDING: 30**********
I/TOURGUIDE: **********PADDING: 30**********
droid-missing: android.content.ContentResolver.setMasterSyncAutomatically()
I/TOURGUIDE: **********PADDING: 30**********
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: onDraw: java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null
	at tourguide.tourguide.FrameLayoutWithHole.onDraw(Unknown Source)
	at android.view.View.draw(View.java:1009)
	at android.view.View$25.run(View.java:1026)
	at lab.droid.Droid.guard(Droid.java:467)
	at android.view.View.lab$drawNative(View.java:1026)
	at lab.droid.headless.HNode.paint(HNode.java:47)
	at lab.droid.headless.HNode.paint(HNode.java:52)
	at lab.droid.headless.HNode.paint(HNode.java:52)
	at lab.droid.headless.HNode.paint(HNode.java:52)
	at lab.droid.headless.HNode.paint(HNode.java:52)
	at lab.droid.headless.HNode.paint(HNode.java:52)
	at lab.droid.headless.HNode.paint(HNode.java:52)
	at lab.droid.headless.HeadlessBackend.screenshot(HeadlessBackend.java:273)
	at lab.droid.headless.Main.targets(Main.java:185)
	at lab.droid.headless.Main.explore(Main.java:217)
	at lab.droid.headless.Main.main(Main.java:98)

droid-crash: onDraw (again, x2): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null
droid-crash: onDraw (again, x3): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null
```
