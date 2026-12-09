SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.View.setFadingEdgeLength()
- android.nfc.NfcAdapter.getDefaultAdapter()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 22 views measured
- one-view relayout: 0.17 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.sufficientlysecure.keychain density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.view.View.setFadingEdgeLength()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.nfc.NfcAdapter.getDefaultAdapter()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bb40ea4b-f258-46f4-8a2c-14fcf7cc7c16, tags={ org.sufficientlysecure.keychain.provider.TemporaryFileProvider$CleanupWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=39d666ff-fa3f-4cb4-acf7-77324048a659, tags={ org.sufficientlysecure.keychain.keysync.KeyserverSyncWorker } ]
D/ProfileInstaller: Installing profile for org.sufficientlysecure.keychain
```
