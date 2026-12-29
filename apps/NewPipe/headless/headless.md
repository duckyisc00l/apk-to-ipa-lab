SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.setSessionToken()
- android.service.media.MediaBrowserService.notifyChildrenChanged()

## Exploring (taps on the app's screens)
- tap 'Live' -> opened a dialog
- tap 'What's New' -> opened a dialog
- tap 'Bookmarked Playlists' -> opened a dialog
- tap 'Channel groups' -> opened a dialog
- tap 'List view mode' -> opened a dialog
- tap 'NEW' -> opened a dialog
- tap 'All' -> opened a dialog
- tap '¯\\_(ツ)_/¯' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.1 ms, 193 views measured
- one-view relayout: 0.49 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 11.8 ms, worst 30.6 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: App moved to foreground
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
D/ProfileInstaller: Installing profile for org.schabi.newpipe
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
droid: focus org.schabi.newpipe.views.NewPipeEditText{19650aa6 id 7f0a01b8}
droid: focus org.schabi.newpipe.views.NewPipeEditText{19650aa6 id 7f0a01b8}
```
