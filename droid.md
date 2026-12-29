# Android-lite: wLibrera

android.jar: /tmp/android-34.jar
assets: 44 files in the APK, 0 under names that start with a dot, 1 apktool left out, taken from the APK
own APK kept for native code: 5.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3689 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: 555 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 687 shared return tails copied onto their paths in 401 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 286 with too small a max stack, 280 new arrays given a slot of their own
ctorfix: 558 constructors put back in 530 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3802 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 161
compat: 30 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 115 files from the APK added to app.jar
coverage: 99.7% (38673 of 38799 framework uses), 21 missing classes, 41 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.media.MediaDrm (11)
- android.media.browse.MediaBrowser (6)
- android.service.media.MediaBrowserService$Result (6)
- android.service.media.MediaBrowserService (5)
- android.app.ActivityManager$RecentTaskInfo (4)
- android.app.ApplicationExitInfo (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.hardware.biometrics.BiometricPrompt$Builder (4)
- android.media.browse.MediaBrowser$MediaItem (3)
- android.view.RoundedCorner (3)
- android.app.PictureInPictureUiState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.text.TextRunShaper (1)
- android.hardware.biometrics.BiometricPrompt (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.service.media.MediaBrowserService$BrowserRoot (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 21097 app methods have code the JVM cannot map
autostub: 30 classes generated (35 overrides inherited from the runtime), 44 members added, 0 filled in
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
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- BitmapShader

## Exploring (taps on the app's screens)
- tap 'Application menu' -> the screen changed
- tap 'Sort results Date, Descending' -> opened a menu or pop-up
- tap 'View menu Grid' -> opened a menu or pop-up
- tap 'Alice's Adventures in Wonderland' -> opened HorizontalViewActivity
- tap 'Lewis Carroll' -> opened a menu or pop-up
- tap 'EPUB' -> opened a dialog
- tap '0%' -> opened HorizontalViewActivity
- tap 'Add to Favorites' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 893 views measured
- one-view relayout: 0.35 ms, 97 views measured

## Speed on the bench (taps)
- tap response: median 8.6 ms, worst 35.1 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.foobnix.pro.pdf.reader density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/Librera: native [djvu, mobi, hqx] + MuPDF 1.28.5
D/device_id: 3B0FFBC3E69A667BD064B80B696EF730
D/DEVICE_ID: DEVICE_ID 3B0FFBC3E69A667BD064B80B696EF730
D/IS_TEST_DEVICE: IS_TEST_DEVICE  false
D/IS_LOG: IS_LOG false
D/device_id: 3B0FFBC3E69A667BD064B80B696EF730
D/Build: Build.TestDeviceID :3B0FFBC3E69A667BD064B80B696EF730
D/Build: Build.MODEL :iPhone
D/Build: Build.DEVICE:iphone
I/greenDAO: Creating tables for schema version 11
droid-missing: BitmapShader
D/WM-SystemJobScheduler: Scheduling work ID bf9fe872-c3ac-4a14-83ed-298c0cc69b2d (com.foobnix.work.SearchAllBooksWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for bf9fe872-c3ac-4a14-83ed-298c0cc69b2d

## Not covered yet: Android parts the app called while running (calls)
- BitmapShader (2)
