SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.ContentResolver.getPersistedUriPermissions()
- android.view.View.saveHierarchyState()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 77 views measured
- one-view relayout: 0.29 ms, 21 views measured

## Notes (system actions)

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
droid-missing: android.content.ContentResolver.getPersistedUriPermissions()
I/StorageProbe: Full sd card access probe: true
V/FsSettings: Using port: 2121
droid-missing: android.view.View.saveHierarchyState()
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: Server is not running (null serverThread)
V/FsSettings: Using port: 2121
D/FsService: Server is not running (null serverThread)
D/FsService: Server is not running (null serverThread)
D/PreferenceFragment: onResume: Registering the FTP server actions
D/ProfileInstaller: Installing profile for be.ppareit.swiftp_free
```
