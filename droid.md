# Android-lite: SwiFTP

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 9656 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 7 constructors put back in 7 classes
app classes: 9649 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 2 missing methods rewritten, 14 without helper, 40 classes absent from the rt
java resources: 66 files from the APK added to app.jar
coverage: 98.1% (72558 of 73974 framework uses), 98 missing classes, 486 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.Location (148)
- android.transition.Transition (44)
- android.provider.DocumentsContract (33)
- android.app.SearchableInfo (31)
- android.location.LocationManager (31)
- android.transition.TransitionSet (22)
- android.security.keystore.KeyGenParameterSpec$Builder (19)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.security.keystore.KeyGenParameterSpec (16)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.net.TrafficStats (11)
- android.text.util.Linkify (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.location.LocationRequest$Builder (8)
- android.util.AtomicFile (8)
autostub: 155 classes generated (105 overrides inherited from the runtime), 363 members added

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
- android.content.ContentResolver.getPersistedUriPermissions()
- android.view.View.saveHierarchyState()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 71 views measured
- one-view relayout: 0.34 ms, 21 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start be.ppareit.swiftp_free density 3.0 screen 1170x2289
D/FsService: Server is not running (null serverThread)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: created
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
E/PreferenceGroup: Found duplicated key: "settings". This can cause unintended behaviour, please use unique keys for every preference.
D/FsService: Server is not running (null serverThread)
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

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.saveHierarchyState() (2)
- android.content.ContentResolver.getPersistedUriPermissions() (2)
