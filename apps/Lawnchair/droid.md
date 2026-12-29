# Android-lite: Lawnchair

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4008 classes
ctorfix: 284 shared return tails copied onto their paths in 272 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 82 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4008 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 8 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 41 files from the APK added to app.jar
coverage: 99.8% (88523 of 88696 framework uses), 20 missing classes, 55 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4445 classes, 26321 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.Intent$ShortcutIconResource (15)
- android.content.pm.LauncherApps$PinItemRequest (14)
- android.service.notification.NotificationListenerService (10)
- android.renderscript.Allocation (8)
- android.renderscript.ScriptIntrinsicBlur (8)
- android.graphics.BitmapRegionDecoder (7)
- android.util.MutableInt (7)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.service.notification.NotificationListenerService$Ranking (3)
- android.animation.FloatArrayEvaluator (2)
- android.media.ExifInterface (2)
- android.renderscript.Element (2)
- android.renderscript.RenderScript (2)
- android.text.style.TtsSpan$TextBuilder (2)
- android.widget.Advanceable (2)
- android.renderscript.Allocation$MipmapControl (1)
- android.service.notification.NotificationListenerService$RankingMap (1)
- android.support.v7.app.c (1)
- android.support.v7.widget.SearchView$SearchAutoComplete (1)
- android.support.v7.widget.ap (1)

## Missing methods and fields in classes the runtime has (uses)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |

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
verify: 0 of 26321 app methods have code the JVM cannot map
autostub: 25 classes generated (14 overrides inherited from the runtime), 56 members added, 0 filled in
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
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap 'December29' -> nothing changed
- tap 'TUESDAY, 2026' -> nothing changed
- tap 'Apps list' -> the screen changed
- tap 'Search Apps' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 39 views measured
- one-view relayout: 0.06 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 1.4 ms, worst 4.9 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)
- openUrl content://com.android.calendar/time/1798542942190
- openUrl content://com.android.calendar/time/1798542942695

## Log (last 200 lines)
```
droid: start ch.deletescape.lawnchair density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Launcher: LauncherAppState inited
V/LauncherClient: version: 1
droid-missing: bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
V/GridSizeMigrationTask: Workspace migration completed in 3
D/Launcher.Model: loadWorkspace: loading default favorites
D/LauncherProvider: loading default workspace
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.CALL_BUTTON }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.media.action.STILL_IMAGE_CAMERA }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.CAMERA_BUTTON }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.MAIN }
V/GridSizeMigrationTask: Workspace migration completed in 1
D/Launcher.Model: loadWorkspace: loading default favorites
droid-missing: ContentResolver.openInputStream content://com.android.calendar
links: can't read content://com.android.calendar/time/1798542942190: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1798542942190
headless: open content://com.android.calendar/time/1798542942190

## Not covered yet: Android parts the app called while running (calls)
- bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox (2)
- ContentResolver.openInputStream content://com.android.calendar (2)
- Cannot run program "/system/bin/getprop": an iPhone app can't start other programs (2)
