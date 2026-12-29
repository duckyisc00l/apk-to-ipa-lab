SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing

## Exploring (taps on the app's screens)
- tap 'FTP Server (Free)' -> nothing changed
- tap 'FTP Server' -> the screen changed
- tap 'at ftp://10.1.0.48:2121/' -> the screen changed
- tap 'Toggle the state of the FTP server' -> the screen changed
- tap 'Show server notification' -> nothing changed
- tap 'Market version' -> nothing changed
- tap 'Settings' -> nothing changed
- tap 'Manage users…' -> opened ManageUsersActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 77 views measured
- one-view relayout: 0.27 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 2.4 ms, worst 67.5 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)
- open Settings (this app's page)
- open https://play.google.com/store/apps/details?id=be.ppareit.swiftp

## Log (last 200 lines)
```
droid: start be.ppareit.swiftp_free density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/FsService: Server is not running (null serverThread)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: created
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: Server is not running (null serverThread)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/StorageProbe: Full sd card access probe: true
V/FsSettings: Using port: 2121
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: Server is not running (null serverThread)
V/FsSettings: Using port: 2121
D/FsService: Server is not running (null serverThread)
D/FsService: Server is not running (null serverThread)
D/PreferenceFragment: onResume: Registering the FTP server actions
droid: 1 widget provider(s) drawing their iPhone widgets
V/FsWidgetProvider: Received broadcast: android.appwidget.action.APPWIDGET_ENABLED
V/FsWidgetProvider: Received broadcast: android.appwidget.action.APPWIDGET_UPDATE
D/FsWidgetProvider: onUpdated called
D/FsService: Server is not running (null serverThread)
droid: widget be_ppareit_swiftp_gui_FsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 50 ms
droid: widget be_ppareit_swiftp_gui_FsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 33 ms
droid: widget be_ppareit_swiftp_gui_FsWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
D/ProfileInstaller: Installing profile for be.ppareit.swiftp_free
D/FsService: Server is not running (null serverThread)
D/FsNotification: Setting up the notification
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
V/FsSettings: Using port: 2121
D/FsService: Creating server thread
D/FsService: Server thread running
D/LocalNetwork: Can serve on [eth0]
I/FsService: Active network=100, capabilities=android.net.NetworkCapabilities@2a7128f9, linkProperties=android.net.LinkProperties@2e4eb96f
I/FsService: Interface docker0: displayName=docker0, up=false, loopback=false, virtual=false, multicast=true
I/FsService: Interface docker0 address=172.17.0.1, siteLocal=true, linkLocal=false, loopback=false
I/FsService: Interface eth0: displayName=eth0, up=true, loopback=false, virtual=false, multicast=true
I/FsService: Interface eth0 address=fe80:0:0:0:20d:3aff:fecf:916e%eth0, siteLocal=false, linkLocal=true, loopback=false
I/FsService: Interface eth0 address=10.1.0.48, siteLocal=true, linkLocal=false, loopback=false
I/FsService: Interface lo: displayName=lo, up=true, loopback=true, virtual=false, multicast=false
I/FsService: Interface lo address=0:0:0:0:0:0:0:1%lo, siteLocal=false, linkLocal=false, loopback=true
I/FsService: Interface lo address=127.0.0.1, siteLocal=false, linkLocal=false, loopback=true
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
I/FsService: Selected local FTP address=10.1.0.48
V/FsSettings: Using port: 2121
I/FsService: FTP listener bound to 0.0.0.0/0.0.0.0:2121
I/FsService: Ftp Server up and running, broadcasting ACTION_STARTED
D/FsService: Server is alive
D/NsdService: onReceive broadcast: be.ppareit.swiftp.FTPSERVER_STARTED
D/NsdService: onCreate: Entered
V/FsSettings: Using port: 2121
D/NsdService: onStartCommand: Entered
D/NsdService: onCreate: Trying to get the NsdManager
D/NsdService: onCreate: Got the NsdManager
D/ServerStateBroadcastReceiver: Received broadcast: be.ppareit.swiftp.FTPSERVER_STARTED, notifying plugin host
D/ServerStateBroadcastReceiver: No plugin host listens for com.twofortyfouram.locale.intent.action.REQUEST_QUERY
D/ServerStateBroadcastReceiver: No plugin host listens for com.twofortyfouram.locale.intent.action.REQUEST_QUERY
V/PreferenceFragment$1: action received: be.ppareit.swiftp.FTPSERVER_STARTED
D/FsService: Server is alive
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
V/FsSettings: Using port: 2121
V/FsWidgetProvider: Received broadcast: be.ppareit.swiftp.FTPSERVER_STARTED
D/FsService: Server is alive
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
D/Logging: Logging enabled: false
I/FsService: onDestroy() Stopping server
I/FsService: Terminating 0 session thread(s)
D/FsService: Exiting cleanly, returning from run()
D/FsService: serverThread join()ed ok
I/FsService: Closing listenSocket
D/FsService: FTPServerService.onDestroy() finished
D/NsdService: onReceive broadcast: be.ppareit.swiftp.FTPSERVER_STOPPED
D/NsdService: onDestroy: Entered
E/NsdService: Unable to unregister NSD service, error: listener not registered
D/ServerStateBroadcastReceiver: Received broadcast: be.ppareit.swiftp.FTPSERVER_STOPPED, notifying plugin host
D/ServerStateBroadcastReceiver: No plugin host listens for com.twofortyfouram.locale.intent.action.REQUEST_QUERY
D/ServerStateBroadcastReceiver: No plugin host listens for com.twofortyfouram.locale.intent.action.REQUEST_QUERY
V/PreferenceFragment$1: action received: be.ppareit.swiftp.FTPSERVER_STOPPED
D/FsService: Server is not running (null serverThread)
V/FsWidgetProvider: Received broadcast: be.ppareit.swiftp.FTPSERVER_STOPPED
D/FsService: Server is not running (null serverThread)
E/NsdService: NsdManager is no longer needed, bailing out
D/FsService: Server is not running (null serverThread)
D/FsNotification: Setting up the notification
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
V/FsSettings: Using port: 2121
D/FsService: Creating server thread
D/FsService: Server thread running
D/LocalNetwork: Can serve on [eth0]
I/FsService: Active network=100, capabilities=android.net.NetworkCapabilities@ee74a71, linkProperties=android.net.LinkProperties@20b5dd
I/FsService: Interface docker0: displayName=docker0, up=false, loopback=false, virtual=false, multicast=true
I/FsService: Interface docker0 address=172.17.0.1, siteLocal=true, linkLocal=false, loopback=false
I/FsService: Interface eth0: displayName=eth0, up=true, loopback=false, virtual=false, multicast=true
I/FsService: Interface eth0 address=fe80:0:0:0:20d:3aff:fecf:916e%eth0, siteLocal=false, linkLocal=true, loopback=false
I/FsService: Interface eth0 address=10.1.0.48, siteLocal=true, linkLocal=false, loopback=false
I/FsService: Interface lo: displayName=lo, up=true, loopback=true, virtual=false, multicast=false
I/FsService: Interface lo address=0:0:0:0:0:0:0:1%lo, siteLocal=false, linkLocal=false, loopback=true
I/FsService: Interface lo address=127.0.0.1, siteLocal=false, linkLocal=false, loopback=true
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
I/FsService: Selected local FTP address=10.1.0.48
V/FsSettings: Using port: 2121
I/FsService: FTP listener bound to 0.0.0.0/0.0.0.0:2121
I/FsService: Ftp Server up and running, broadcasting ACTION_STARTED
D/FsService: Server is alive
D/Logging: Logging enabled: false
D/NsdService: onReceive broadcast: be.ppareit.swiftp.FTPSERVER_STARTED
D/NsdService: onCreate: Entered
V/FsSettings: Using port: 2121
D/NsdService: onStartCommand: Entered
D/NsdService: onCreate: Trying to get the NsdManager
D/NsdService: onCreate: Got the NsdManager
D/ServerStateBroadcastReceiver: Received broadcast: be.ppareit.swiftp.FTPSERVER_STARTED, notifying plugin host
D/ServerStateBroadcastReceiver: No plugin host listens for com.twofortyfouram.locale.intent.action.REQUEST_QUERY
D/ServerStateBroadcastReceiver: No plugin host listens for com.twofortyfouram.locale.intent.action.REQUEST_QUERY
V/PreferenceFragment$1: action received: be.ppareit.swiftp.FTPSERVER_STARTED
D/FsService: serverThread non-null but !isAlive()
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
V/FsSettings: Using port: 2121
V/FsWidgetProvider: Received broadcast: be.ppareit.swiftp.FTPSERVER_STARTED
D/FsService: serverThread non-null but !isAlive()
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
droid-missing: NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing
headless: open Settings (this app's page)
D/NsdService: onServiceRegistered: iPhone FTP Server
headless: open https://play.google.com/store/apps/details?id=be.ppareit.swiftp
V/PreferenceFragment: onPause: Unregistering the FTPServer actions
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: serverThread non-null but !isAlive()
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
V/FsSettings: Using port: 2121
V/FsSettings: Using port: 2121
I/FloatingActionButton: Setting a custom background is not supported.
V/FsSettings: Using anon max connections: 1
D/FsService: serverThread non-null but !isAlive()
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.48)]
I/LocalNetwork: Advertising /10.1.0.48 on eth0
V/FsSettings: Using port: 2121
D/PreferenceFragment: onResume: Registering the FTP server actions
```
