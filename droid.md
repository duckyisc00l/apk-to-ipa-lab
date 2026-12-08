# Android-lite: OpenTracks

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 5 dex files -> 14393 classes
ctorfix: 78 interface-method calls fixed in 42 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 427 with too small a max stack
ctorfix: 6 constructors put back in 6 classes
app classes: 14388 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 2 missing methods rewritten, 40 without helper, 50 classes absent from the rt
java resources: 88 files from the APK added to app.jar
coverage: 96.7% (87215 of 90166 framework uses), 364 missing classes, 551 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.Location (185)
- android.health.connect.datatypes.NutritionRecord (91)
- android.health.connect.datatypes.NutritionRecord$Builder (48)
- android.transition.Transition (42)
- android.bluetooth.BluetoothGattCharacteristic (33)
- android.location.LocationManager (32)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (25)
- android.transition.TransitionSet (22)
- android.health.connect.HealthConnectManager (19)
- android.media.MediaRouter$RouteInfo (19)
- android.media.browse.MediaBrowser (19)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.media.MediaRouter$UserRouteInfo (18)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.bluetooth.BluetoothGatt (17)
- android.print.PrintAttributes$Builder (17)
- android.bluetooth.BluetoothDevice (16)
- android.media.RoutingSessionInfo$Builder (16)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
autostub: 436 classes generated (449 overrides inherited from the runtime), 426 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- framework drawable @android:drawable/ic_media_play

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.dennisguse.opentracks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/Startup: de.dennisguse.opentracks; BuildType: release; VersionName: v4.29.0irreproducible/v4.29.0 VersionCode: 6766
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: framework drawable @android:drawable/ic_media_play
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.dennisguse.opentracks
```

## Not covered yet: Android parts the app called while running (calls)
- framework drawable @android:drawable/ic_media_play (2)
