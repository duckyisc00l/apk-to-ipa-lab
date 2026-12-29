# Android-lite: xWikiCommons

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 16578 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1688 shared return tails copied onto their paths in 1307 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 339 new arrays given a slot of their own
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 16577 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 716
compat: 19 missing methods rewritten, 4 without helper, 12 classes absent from the rt
java resources: 90 files from the APK added to app.jar
coverage: 99.7% (63436 of 63597 framework uses), 28 missing classes, 82 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.os.MemoryFile (6)
- android.graphics.BitmapRegionDecoder (5)
- android.media.ExifInterface (5)
- android.os.SharedMemory (5)
- android.os.DropBoxManager$Entry (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.icu.text.ListFormatter (2)
- android.media.MediaScannerConnection (2)
- android.os.DropBoxManager (2)
- android.view.ScrollCaptureTarget (2)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaDrm (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.RoundedCorner (1)
- android.view.ScrollCaptureSession (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 93699 app methods have code the JVM cannot map
autostub: 48 classes generated (71 overrides inherited from the runtime), 87 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Show password' -> nothing changed
- tap 'Forgot Password?' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 54 views measured
- one-view relayout: 0.34 ms, 51 views measured

## Speed on the bench (taps)
- tap response: median 2.9 ms, worst 2.9 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)
- in-app browser https://commons.wikimedia.org/wiki/Special:PasswordReset

## Log (last 200 lines)
```
droid: start fr.free.nrw.commons density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for fr.free.nrw.commons, initializing...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget fr_free_nrw_commons_widget_PicOfDayAppWidget-small drawn 510x510 px, 1 place(s) to tap, in 42 ms
droid: widget fr_free_nrw_commons_widget_PicOfDayAppWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 30 ms
droid: widget fr_free_nrw_commons_widget_PicOfDayAppWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
V/OkHttp: --> GET https://thumb.wikimedia.org/wikipedia/commons/thumb/4/44/Palenis_December_2021-1.jpg/330px-Palenis_December_2021-1.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail
V/OkHttp: <-- 200 OK https://thumb.wikimedia.org/wikipedia/commons/thumb/4/44/Palenis_December_2021-1.jpg/330px-Palenis_December_2021-1.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail (161ms, 42696-byte body)
D/ProfileInstaller: Installing profile for fr.free.nrw.commons
D/UrlUtilsKt: Launching web url https://commons.wikimedia.org/wiki/Special:PasswordReset
headless: in-app browser https://commons.wikimedia.org/wiki/Special:PasswordReset
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
