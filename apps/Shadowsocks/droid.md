# Android-lite: Shadowsocks

android.jar: /tmp/android-34.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.2M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7665 classes
ctorfix: 1898 shared return tails copied onto their paths in 1006 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 198 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 7665 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 5
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 92 files from the APK added to app.jar
coverage: 99.6% (42213 of 42389 framework uses), 18 missing classes, 61 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8102 classes, 41918 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.VpnService$Builder (18)
- android.net.LocalSocket (14)
- android.service.quicksettings.Tile (13)
- android.app.ApplicationExitInfo (12)
- android.net.VpnService (12)
- android.service.quicksettings.TileService (7)
- android.app.AppComponentFactory (6)
- android.database.AbstractWindowedCursor (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.net.DnsResolver (2)
- android.net.LocalServerSocket (2)
- android.net.LocalSocketAddress (2)
- android.net.LocalSocketAddress$Namespace (2)
- android.content.Intent$ShortcutIconResource (1)
- android.view.PixelCopy (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- dalvik.system.DelegateLastClassLoader (1)

## Missing methods and fields in classes the runtime has (uses)
- android.text.TextPaint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | not swapped: the app's shrinker renamed Google's ads classes, so its ads don't show | keep com.google.android.gms.ads.** in the app's ProGuard rules and convert again |
| ML Kit | only the parts bundled in the app work | Vision framework |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: 0 of 41918 app methods have code the JVM cannot map
lx: translated and assembled on Linux (7.1M for both iPhone and Simulator)
autostub: 33 classes generated (33 overrides inherited from the runtime), 58 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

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
- ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
- ContentResolver.query content://com.google.android.gsf.gservices
- android.net.VpnService.<init>

## Exploring (taps on the app's screens)
- tap 'Profiles' -> nothing changed
- tap 'Add Profile' -> opened a menu or pop-up
- tap 'Search' -> the screen changed
- tap '▲ 0 B' -> nothing changed
- tap '0 B/s' -> nothing changed
- tap '▼ 0 B' -> nothing changed
- tap 'search_go' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 77 views measured
- one-view relayout: 0.12 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 9.2 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.shadowsocks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 18.2.1 for com.github.shadowsocks
droid-missing: ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
W/DynamiteModule: Failed to retrieve remote module version.
E/DynamiteModule: Failed to load IDynamiteLoader from GmsCore: com.google.android.gms.chimera.container.DynamiteLoaderImpl
I/DynamiteModule: Considering local module com.google.android.gms.measurement.dynamite:51 and remote module com.google.android.gms.measurement.dynamite:0
I/DynamiteModule: Selected local version of com.google.android.gms.measurement.dynamite
E/DynamiteModule: Failed to load IDynamiteLoader from GmsCore: com.google.android.gms.chimera.container.DynamiteLoaderImpl
droid-missing: ContentResolver.query content://com.google.android.gsf.gservices
I/FA: App measurement initialized, version: 42097
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app com.github.shadowsocks
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/FA: Tag Manager is not found and thus will not be used

## Not covered yet: Android parts the app called while running (calls)
- android.net.VpnService.<init> (2)
- ContentResolver.query content://com.google.android.gsf.gservices (2)
- ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging (2)
