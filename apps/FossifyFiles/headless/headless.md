SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- ContentResolver.query content://media
- system service storagestats

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 143 views measured
- one-view relayout: 0.60 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.filemanager density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: ContentResolver.query content://media
droid-missing: system service storagestats
droid-crash: uncaught on Thread-2: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at org.fossify.filemanager.fragments.StorageFragment.getVolumeStorageStats(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.setupFragment$lambda$15(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.l(Unknown Source)
	at x03.invoke(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.a(Unknown Source)
	at l6.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at org.fossify.filemanager.fragments.StorageFragment.getVolumeStorageStats(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.onResume$lambda$20(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.r(Unknown Source)
	at x03.invoke(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.a(Unknown Source)
	at l6.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-7: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at org.fossify.filemanager.fragments.StorageFragment.getVolumeStorageStats(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.onResume$lambda$20(Unknown Source)
	at org.fossify.filemanager.fragments.StorageFragment.r(Unknown Source)
	at x03.invoke(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Unknown Source)
	at org.fossify.commons.helpers.ConstantsKt.a(Unknown Source)
	at l6.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.filemanager
```
