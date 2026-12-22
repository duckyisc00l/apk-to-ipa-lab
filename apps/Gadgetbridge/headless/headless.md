SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> nothing changed
- tap 'Gadgetbridge' -> nothing changed
- tap 'Show dropdown menu' -> opened a menu or pop-up
- tap 'Break free from the proprietar' -> nothing changed
- tap 'apps and cloud services of' -> nothing changed
- tap 'gadget vendors.' -> nothing changed
- tap 'System' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 33 views measured
- one-view relayout: 0.38 ms, 22 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.4 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start nodomain.freeyourgadget.gadgetbridge density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/greenDAO: Creating tables for schema version 160
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 6ed6f85b-c844-4c32-8b45-fe7974a3deb4Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID b76a493e-f076-4285-a619-9cc28addb7b9Job ID 1
D/WM-GreedyScheduler: Starting work for b76a493e-f076-4285-a619-9cc28addb7b9
D/WM-SystemJobScheduler: Scheduling work ID 1d06f3b5-625c-41b8-9484-00c27ffb9819Job ID 2
D/WM-GreedyScheduler: Starting work for 1d06f3b5-625c-41b8-9484-00c27ffb9819
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b76a493e-f076-4285-a619-9cc28addb7b9, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1d06f3b5-625c-41b8-9484-00c27ffb9819, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e11f10ac-d8b4-4837-a53e-b2886edce6daJob ID 3
D/WM-GreedyScheduler: Starting work for e11f10ac-d8b4-4837-a53e-b2886edce6da
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b76a493e-f076-4285-a619-9cc28addb7b9, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1d06f3b5-625c-41b8-9484-00c27ffb9819, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=b76a493e-f076-4285-a619-9cc28addb7b9, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=1d06f3b5-625c-41b8-9484-00c27ffb9819, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e11f10ac-d8b4-4837-a53e-b2886edce6da, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e11f10ac-d8b4-4837-a53e-b2886edce6da, generation=0)
D/WM-WorkerWrapper: Starting work for nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=e11f10ac-d8b4-4837-a53e-b2886edce6da, generation=0) is already enqueued for processing
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker
D/WM-WorkerWrapper: Starting work for nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b76a493e-f076-4285-a619-9cc28addb7b9, tags={ nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e11f10ac-d8b4-4837-a53e-b2886edce6da, tags={ nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1d06f3b5-625c-41b8-9484-00c27ffb9819, tags={ nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker } ]
D/WM-Processor: Processor b76a493e-f076-4285-a619-9cc28addb7b9 executed; reschedule = false
D/WM-SystemJobService: b76a493e-f076-4285-a619-9cc28addb7b9 executed on JobScheduler
D/WM-Processor: Processor e11f10ac-d8b4-4837-a53e-b2886edce6da executed; reschedule = false
D/WM-SystemJobService: e11f10ac-d8b4-4837-a53e-b2886edce6da executed on JobScheduler
D/WM-Processor: Processor 1d06f3b5-625c-41b8-9484-00c27ffb9819 executed; reschedule = false
D/WM-SystemJobService: 1d06f3b5-625c-41b8-9484-00c27ffb9819 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b76a493e-f076-4285-a619-9cc28addb7b9
D/WM-GreedyScheduler: Cancelling work ID e11f10ac-d8b4-4837-a53e-b2886edce6da
D/WM-GreedyScheduler: Cancelling work ID 1d06f3b5-625c-41b8-9484-00c27ffb9819
droid: widget nodomain_freeyourgadget_gadgetbridge_SleepAlarmWidget-small drawn 510x510 px, 1 place(s) to tap, in 32 ms
droid: widget nodomain_freeyourgadget_gadgetbridge_SleepAlarmWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget nodomain_freeyourgadget_gadgetbridge_SleepAlarmWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
D/ProfileInstaller: Installing profile for nodomain.freeyourgadget.gadgetbridge
droid: focus com.google.android.material.textfield.MaterialAutoCompleteTextView{7c4fc2bf id 7f0a00d9}
```
