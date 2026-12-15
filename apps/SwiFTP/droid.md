# Android-lite: SwiFTP

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 9656 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 7 constructors put back in 7 classes
app classes: 9648 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 19 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 66 files from the APK added to app.jar
coverage: 99.3% (73460 of 73967 framework uses), 59 missing classes, 184 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.transition.TransitionSet (22)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.text.PrecomputedText (7)
- android.view.ContentInfo (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.service.quicksettings.Tile (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 81027 app methods have code the JVM cannot map
autostub: 93 classes generated (63 overrides inherited from the runtime), 181 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing

## Exploring (taps on the app's screens)
- tap 'FTP Server (Free)' -> nothing changed
- tap 'FTP Server' -> the screen changed
- tap 'at ftp://10.1.0.51:2121/' -> the screen changed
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
- one-view relayout: 0.24 ms, 21 views measured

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
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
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
D/ProfileInstaller: Installing profile for be.ppareit.swiftp_free
D/FsService: Server is not running (null serverThread)
D/FsNotification: Setting up the notification
D/LocalNetwork: Candidates to advertise, best first: [(eth0, /10.1.0.51)]
I/LocalNetwork: Advertising /10.1.0.51 on eth0
V/FsSettings: Using port: 2121

## Not covered yet: Android parts the app called while running (calls)
- NsdManager: local network service discovery isn't connected on iPhone yet; searches find nothing (1)
