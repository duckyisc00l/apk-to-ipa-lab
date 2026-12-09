SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.TextView.getMovementMethod()
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.setSessionToken()
- android.service.media.MediaBrowserService.notifyChildrenChanged()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 5.6 ms, 193 views measured
- one-view relayout: 0.84 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.schabi.newpipe density 3.0 screen 1170x2289
I/ACRA: ACRA is enabled for org.schabi.newpipe, initializing...
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: App moved to foreground
droid-missing: android.widget.TextView.getMovementMethod()
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
D/ProfileInstaller: Installing profile for org.schabi.newpipe
```
