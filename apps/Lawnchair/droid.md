# Android-lite: Lawnchair

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 4008 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 4008 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 8 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 41 files from the APK added to app.jar
coverage: 99.7% (88473 of 88696 framework uses), 26 missing classes, 56 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (20)
- android.transition.Transition (16)
- android.content.Intent$ShortcutIconResource (15)
- android.content.pm.LauncherApps$PinItemRequest (14)
- android.service.notification.NotificationListenerService (10)
- android.renderscript.Allocation (8)
- android.renderscript.ScriptIntrinsicBlur (8)
- android.graphics.BitmapRegionDecoder (7)
- android.util.MutableInt (7)
- android.text.method.TextKeyListener (6)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.service.notification.NotificationListenerService$Ranking (3)
- android.animation.FloatArrayEvaluator (2)
- android.media.ExifInterface (2)
- android.renderscript.Element (2)
- android.renderscript.RenderScript (2)
- android.text.style.TtsSpan$TextBuilder (2)
- android.transition.Transition$EpicenterCallback (2)
- android.widget.Advanceable (2)
- android.media.ThumbnailUtils (1)
- android.renderscript.Allocation$MipmapControl (1)
- android.service.notification.NotificationListenerService$RankingMap (1)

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
autostub: 34 classes generated (17 overrides inherited from the runtime), 57 members added, 0 filled in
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
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox
- ContentResolver.openInputStream content://com.android.calendar
- android.view.View.awakenScrollBars()

## Exploring (taps on the app's screens)
- tap 'December15' -> nothing changed
- tap 'TUESDAY, 2026' -> nothing changed
- tap 'Lawnchair' -> opened Launcher
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 45 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Notes (system actions)
- openUrl content://com.android.calendar/time/1797349901727
- openUrl content://com.android.calendar/time/1797349902280

## Log (last 200 lines)
```
droid: start ch.deletescape.lawnchair density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Launcher: LauncherAppState inited
V/LauncherClient: version: 1
droid-missing: bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
V/GridSizeMigrationTask: Workspace migration completed in 16
D/Launcher.Model: loadWorkspace: loading default favorites
D/LauncherProvider: loading default workspace
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.CALL_BUTTON }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.media.action.STILL_IMAGE_CAMERA }
W/DefaultLayoutParser: No preference or single system activity found for Intent { act=android.intent.action.CAMERA_BUTTON }
V/GridSizeMigrationTask: Workspace migration completed in 3
D/Launcher.Model: loadWorkspace: loading default favorites
droid-missing: ContentResolver.openInputStream content://com.android.calendar
links: can't read content://com.android.calendar/time/1797349901727: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1797349901727
headless: open content://com.android.calendar/time/1797349901727
links: can't read content://com.android.calendar/time/1797349902280: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1797349902280
headless: open content://com.android.calendar/time/1797349902280
droid-missing: android.view.View.awakenScrollBars()
```

## Not covered yet: Android parts the app called while running (calls)
- bindService com.android.launcher3.WINDOW_OVERLAY com.google.android.googlequicksearchbox (2)
- android.view.View.awakenScrollBars() (2)
- ContentResolver.openInputStream content://com.android.calendar (2)
- Cannot run program "/system/bin/getprop": an iPhone app can't start other programs (2)
