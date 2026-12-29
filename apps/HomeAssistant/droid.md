# Android-lite: HomeAssistant

android.jar: /tmp/android-34.jar
assets: 10 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.4M
dex2jar: 9 dex files -> 51774 classes
ctorfix: 3835 interface-method calls fixed in 1428 classes
ctorfix: 24 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4488 shared return tails copied onto their paths in 4017 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 980 with too small a max stack, 1258 new arrays given a slot of their own
ctorfix: 12 constructors put back in 12 classes
app classes: 51760 (dropped 14 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 408
compat: 92 missing methods rewritten, 9 without helper, 12 classes absent from the rt
java resources: 181 files from the APK added to app.jar
coverage: 98.2% (112008 of 114073 framework uses), 353 missing classes, 320 missing members
type limit: already in MobiVM's compiler
sootcheck: 52404 classes, 353975 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.TileService (99)
- android.health.connect.datatypes.NutritionRecord (86)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.media.browse.MediaBrowser (37)
- android.media.MediaDrm (26)
- android.bluetooth.BluetoothDevice (23)
- android.bluetooth.le.ScanResult (22)
- android.service.voice.VoiceInteractionService (21)
- android.service.media.MediaBrowserService (20)
- android.bluetooth.BluetoothGattCharacteristic (19)
- android.opengl.GLException (19)
- android.bluetooth.BluetoothGatt (18)
- android.hardware.biometrics.BiometricPrompt$Builder (18)
- android.bluetooth.le.AdvertiseData$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.net.http.HttpEngine$Builder (16)
- android.renderscript.Allocation (16)
- android.location.GnssStatus (15)
- android.service.quicksettings.Tile (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.TransactionTooLargeException (14)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:my.home-assistant.io</string><string>applinks:www.home-assistant.io</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 353975 app methods have code the JVM cannot map
lx: translated and assembled on Linux (43M for both iPhone and Simulator)
autostub: 456 classes generated (329 overrides inherited from the runtime), 327 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()

## Exploring (taps on the app's screens)
- tap 'Home Assistant' -> nothing changed
- tap 'Companion app' -> nothing changed
- tap 'Access your Home Assistant ser' -> nothing changed
- tap 'Home Assistant is open source' -> nothing changed
- tap 'that puts local control and pr' -> nothing changed
- tap 'by a worldwide community of ti' -> nothing changed
- tap 'enthusiasts.' -> nothing changed
- tap 'Learn more' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 15.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- open https://companion.home-assistant.io/docs/getting_started/

## Log (last 200 lines)
```
droid: start io.homeassistant.companion.android.minimal density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HomeAssistantApplication: Running 2026.12.3-minimal on SDK 34
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 39582d5a-4a42-4822-9cb1-d93d6b2bbc39 (io.homeassistant.companion.android.common.sensors.SensorWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 39582d5a-4a42-4822-9cb1-d93d6b2bbc39
D/HomeAssistantApplication: Current webview package com.android.webview and version 130.0.6723.58
D/WM-GreedyScheduler: Starting tracking for 39582d5a-4a42-4822-9cb1-d93d6b2bbc39
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0)
D/HaMediaSessionService$Companion: Starting HaMediaSessionService
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
