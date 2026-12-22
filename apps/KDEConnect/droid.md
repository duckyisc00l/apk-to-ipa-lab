# Android-lite: KDEConnect

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 8579 classes
ctorfix: 1268 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2476 shared return tails copied onto their paths in 885 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1068 new arrays given a slot of their own
ctorfix: 1274 constructors put back in 1215 classes
app classes: 8763 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 19 missing methods rewritten, 8 without helper, 16 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 98.9% (46925 of 47445 framework uses), 89 missing classes, 110 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9407 classes, 56910 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityService (27)
- android.bluetooth.BluetoothSocket (22)
- android.bluetooth.BluetoothDevice (19)
- android.telephony.SmsManager (19)
- android.drm.DrmManagerClient (17)
- android.service.controls.Control$StatefulBuilder (17)
- android.provider.Telephony$Mms (15)
- android.telephony.SubscriptionInfo (14)
- android.app.Notification$ProgressStyle (11)
- android.telephony.SubscriptionManager (10)
- android.widget.Magnifier (10)
- android.accessibilityservice.GestureDescription$Builder (9)
- android.service.notification.NotificationListenerService (8)
- android.provider.Telephony$Mms$Inbox (7)
- android.widget.Magnifier$Builder (7)
- android.drm.DrmConvertedStatus (6)
- android.inputmethodservice.KeyboardView (6)
- android.media.MediaDrm (6)
- android.service.controls.Control$StatelessBuilder (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.view.RoundedCorner (5)
verify: 0 of 56882 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 112 classes generated (121 overrides inherited from the runtime), 111 members added, 0 filled in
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
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing
- android.net.Network.bindSocket()

## Exploring (taps on the app's screens)
- tap 'Open' -> the screen changed
- tap 'iPhone' -> the screen changed
- tap 'Devices' -> nothing changed
- tap 'Settings' -> the screen changed
- tap 'Device name' -> opened a dialog
- tap 'Choose theme' -> opened a dialog
- tap 'System Default' -> opened a dialog
- tap 'Persistent notification' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 41 views measured
- one-view relayout: 0.22 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 8.4 ms, worst 52.7 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)
- open Settings (this app's page)

## Log (last 200 lines)
```
droid: start org.kde.kdeconnect_tp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/KdeConnect/Application: onCreate
D/ThemeUtil: Theme preference not set, using system default.
I/KDE/SslHelper: Key algorithm: EC
I/KDE/SslHelper: Generating a certificate
I/PluginFactory: Loaded 24 plugins
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MainActivity: Loading selected device from persistent storage
D/KDE/BackgroundService: ForceRefreshConnections
D/KdeConnect/BgService: onCreate
E/BluetoothLinkProvider: No bluetooth adapter found.
I/UdpListener: Starting UDP listener
I/KDE/LanLink: Using port 1716
droid-missing: NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing
I/MdnsDiscovery: My MDNS info: name: 0b298c0250784179ac0c5e3d0acb9ed4, type: _kdeconnect._udp, host: null, port: 1716
D/KDE/BackgroundService: onStartCommand
D/KDE/BackgroundService: onNetworkChange
I/BluetoothLinkProvider: onNetworkChange called

## Not covered yet: Android parts the app called while running (calls)
- android.net.Network.bindSocket() (2)
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing (2)
