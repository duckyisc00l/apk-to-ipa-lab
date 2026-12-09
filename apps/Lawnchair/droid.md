# Android-lite: Lawnchair

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 4008 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 4008 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 5 without helper, 0 classes absent from the rt
java resources: 41 files from the APK added to app.jar
coverage: 99.2% (88004 of 88696 framework uses), 63 missing classes, 163 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.appwidget.AppWidgetHostView (73)
- android.app.WallpaperManager (30)
- android.appwidget.AppWidgetHost (27)
- android.transition.TransitionSet (20)
- android.app.SearchableInfo (17)
- android.widget.TextClock (17)
- android.content.pm.LauncherApps (16)
- android.transition.Transition (16)
- android.content.Intent$ShortcutIconResource (15)
- android.content.pm.LauncherApps$PinItemRequest (14)
- android.support.v7.widget.ap (13)
- android.content.pm.LauncherActivityInfo (12)
- android.service.notification.NotificationListenerService (10)
- android.app.WallpaperInfo (8)
- android.renderscript.Allocation (8)
- android.renderscript.ScriptIntrinsicBlur (8)
- android.graphics.BitmapRegionDecoder (7)
- android.util.MutableInt (7)
- android.text.method.TextKeyListener (6)
- android.view.KeyCharacterMap (6)
- android.view.KeyCharacterMap$KeyData (6)
- android.content.pm.LauncherApps$ShortcutQuery (5)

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
autostub: 70 classes generated (31 overrides inherited from the runtime), 143 members added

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
- android.appwidget.AppWidgetHostView.getDefaultPaddingForWidget()
- system service launcherapps
- android.content.pm.LauncherApps$Callback.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ch.deletescape.lawnchair density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Launcher: LauncherAppState inited
droid-missing: android.appwidget.AppWidgetHostView.getDefaultPaddingForWidget()
droid-missing: system service launcherapps
droid-missing: android.content.pm.LauncherApps$Callback.<init>
droid-crash: start ch.deletescape.lawnchair.Launcher: java.lang.NullPointerException: Cannot invoke "android.content.pm.LauncherApps.registerCallback(android.content.pm.LauncherApps$Callback)" because "this.mLauncherApps" is null
	at ch.deletescape.lawnchair.compat.LauncherAppsCompatVL.addOnAppsChangedCallback(Unknown Source)
	at ch.deletescape.lawnchair.LauncherAppState.<init>(Unknown Source)
	at ch.deletescape.lawnchair.LauncherAppState.getInstance(Unknown Source)
	at ch.deletescape.lawnchair.Launcher.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```

## Not covered yet: Android parts the app called while running (calls)
- system service launcherapps (2)
- android.content.pm.LauncherApps$Callback.<init> (2)
- android.appwidget.AppWidgetHostView.getDefaultPaddingForWidget() (2)

## Errors the runtime caught (the app kept going)
- start ch.deletescape.lawnchair.Launcher: java.lang.NullPointerException: Cannot invoke "android.content.pm.LauncherApps.registerCallback(android.content.pm.LauncherApps$Callback)" because "this.mLaunc (2)
