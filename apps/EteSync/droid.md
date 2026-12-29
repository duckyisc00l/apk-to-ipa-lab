# Android-lite: EteSync

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7347 classes
ctorfix: 2390 shared return tails copied onto their paths in 1296 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 247 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 7344 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 558
compat: 15 missing methods rewritten, 10 without helper, 19 classes absent from the rt
java resources: 1427 files from the APK added to app.jar
coverage: 99.2% (35550 of 35831 framework uses), 22 missing classes, 54 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7988 classes, 50693 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.SyncStats (58)
- android.content.AbstractThreadedSyncAdapter (44)
- android.content.SyncResult (40)
- android.content.Entity (7)
- android.content.EntityIterator (7)
- android.app.AppComponentFactory (6)
- android.content.Entity$NamedContentValues (4)
- android.content.Loader (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.os.DropBoxManager$Entry (3)
- android.os.DropBoxManager (2)
- android.provider.CalendarContract$CalendarEntity (2)
- android.provider.ContactsContract$SyncState (2)
- android.security.KeyChain (2)
- android.app.LoaderManager (1)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.AsyncTaskLoader (1)
- android.content.PeriodicSync (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 50684 app methods have code the JVM cannot map
lx: translated and assembled on Linux (12M for both iPhone and Simulator)
autostub: 31 classes generated (9 overrides inherited from the runtime), 57 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- android.content.ContentResolver.setMasterSyncAutomatically() (2)
- android.content.ContentResolver.getMasterSyncAutomatically() (2)
- android.content.ContentResolver.addStatusChangeListener() (2)

## Errors the runtime caught (the app kept going)
- onDraw: java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null (3)
- onDraw (again, x3): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null (2)
- onDraw (again, x2): java.lang.NullPointerException: Cannot invoke "android.graphics.Bitmap.eraseColor(int)" because "this.mEraserBitmap" is null (2)
