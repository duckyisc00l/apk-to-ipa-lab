# Android-lite: Suntimes

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 1251 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 5349 classes
ctorfix: 1591 shared return tails copied onto their paths in 906 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 260 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 5348 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 35 files from the APK added to app.jar
coverage: 99.7% (62010 of 62195 framework uses), 21 missing classes, 68 missing members
type limit: already in MobiVM's compiler
sootcheck: 5785 classes, 36027 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GpsSatellite (17)
- android.service.quicksettings.TileService (15)
- android.location.GnssStatus$Callback (10)
- android.location.GnssStatus (9)
- android.app.AppComponentFactory (6)
- android.app.AutomaticZenRule (6)
- android.content.pm.PermissionInfo (5)
- android.media.VolumeShaper$Configuration$Builder (5)
- android.service.quicksettings.Tile (5)
- android.service.notification.ConditionProviderService (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.location.GpsStatus (3)
- android.media.VolumeShaper$Configuration (3)
- android.icu.text.MessageFormat (2)
- android.app.NotificationManager$Policy (1)
- android.media.VolumeShaper (1)
- android.media.VolumeShaper$Operation (1)
- android.service.notification.Condition (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

verify: 0 of 36027 app methods have code the JVM cannot map
autostub: 25 classes generated (27 overrides inherited from the runtime), 64 members added, 0 filled in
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

## Missing Android features hit
- view class AdapterViewFlipper

## Exploring (taps on the app's screens)
- tap 'Suntimes' -> nothing changed
- tap 'Displays sunlight and moonlight times.' -> nothing changed
- tap 'ONLINE HELP' -> nothing changed
- tap 'Appearance' -> nothing changed
- tap 'Material You (System Default)' -> opened a dialog
- tap 'Text Size' -> nothing changed
- tap 'Small' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.6 ms, 181 views measured
- one-view relayout: 0.32 ms, 28 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 34.1 ms over 7 taps
- frame rate after taps: 59.9 fps (1 of 630 frames dropped)

## Notes (system actions)
- open https://forrestguice.codeberg.page/Suntimes/help/configuration/welcome

## Log (last 200 lines)
```
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/WidgetUpdate: onReceive: ACTION_APPWIDGET_UPDATE :: class com.forrestguice.suntimeswidget.widgets.AlarmWidget0
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1797950941690
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 22, 2:49:01 PM --> suntimes.ALARM_WIDGET_UPDATE(130) :: 1h

## Not covered yet: Android parts the app called while running (calls)
- view class AdapterViewFlipper (1)
