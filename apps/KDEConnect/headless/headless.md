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
D/KDE/BackgroundService: ForceRefreshConnections
D/KDE/BackgroundService: onNetworkChange
I/BluetoothLinkProvider: onNetworkChange called
I/LanLinkProvider: Discarding second UDP packet from the same ip /10.0.139.37 received too quickly
I/BackgroundService: Valid network available
D/KDE/BackgroundService: onNetworkChange
I/BluetoothLinkProvider: onNetworkChange called
I/MdnsDiscovery: Service discovery started: _kdeconnect._udp
I/MdnsDiscovery: Registered 0b298c0250784179ac0c5e3d0acb9ed4
droid-missing: android.net.Network.bindSocket()
I/LanLinkProvider: Discarding second UDP packet from the same ip /10.0.139.37 received too quickly
I/MdnsDiscovery: MDNS discovery stopped: _kdeconnect._udp
I/MdnsDiscovery: Service discovery started: _kdeconnect._udp
I/MdnsDiscovery: MDNS discovery stopped: _kdeconnect._udp
I/MdnsDiscovery: Service discovery started: _kdeconnect._udp
E/DeviceHelper: Didn't find a device name for iPhone
droid: 1 widget provider(s) drawing their iPhone widgets
D/WidgetProvider: onReceive android.appwidget.action.APPWIDGET_ENABLED
D/WidgetProvider: onReceive android.appwidget.action.APPWIDGET_UPDATE
D/WidgetProvider: updateAppWidget: 10
D/WidgetProvider: updateAppWidget device: null
D/WidgetProvider: updateAppWidget: 11
D/WidgetProvider: updateAppWidget device: null
D/WidgetProvider: updateAppWidget: 12
D/WidgetProvider: updateAppWidget device: null
droid: widget org_kde_kdeconnect_plugins_runcommand_RunCommandWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 47 ms
droid: widget org_kde_kdeconnect_plugins_runcommand_RunCommandWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 18 ms
droid: widget org_kde_kdeconnect_plugins_runcommand_RunCommandWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
D/ProfileInstaller: Installing profile for org.kde.kdeconnect_tp
droid: focus androidx.appcompat.widget.AppCompatEditText{4e17913b id 1020003}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
headless: open Settings (this app's page)
```
