SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- full relayout: 0.2 ms, 33 views measured
- one-view relayout: 0.22 ms, 22 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 2.7 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start nodomain.freeyourgadget.gadgetbridge density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/greenDAO: Creating tables for schema version 166
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 61c7ba7f-8750-4e3a-8023-a60f0e2b7c48 (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 626396ba-4539-49bd-91d4-d0670983c057 (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 626396ba-4539-49bd-91d4-d0670983c057
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=626396ba-4539-49bd-91d4-d0670983c057, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 421c997a-72dc-4dc0-9323-d0bf7b56108f (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 421c997a-72dc-4dc0-9323-d0bf7b56108f
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=421c997a-72dc-4dc0-9323-d0bf7b56108f, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 54d47273-ef5a-47f4-90ac-78039fb676e3 (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 54d47273-ef5a-47f4-90ac-78039fb676e3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=54d47273-ef5a-47f4-90ac-78039fb676e3, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=626396ba-4539-49bd-91d4-d0670983c057, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=626396ba-4539-49bd-91d4-d0670983c057, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=421c997a-72dc-4dc0-9323-d0bf7b56108f, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=421c997a-72dc-4dc0-9323-d0bf7b56108f, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=54d47273-ef5a-47f4-90ac-78039fb676e3, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=54d47273-ef5a-47f4-90ac-78039fb676e3, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker
D/WM-WorkerWrapper: Starting work for nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=54d47273-ef5a-47f4-90ac-78039fb676e3, class=nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker, tags={ nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=626396ba-4539-49bd-91d4-d0670983c057, class=nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker, tags={ nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=421c997a-72dc-4dc0-9323-d0bf7b56108f, class=nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker, tags={ nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker } ]
D/WM-Processor: Processor 54d47273-ef5a-47f4-90ac-78039fb676e3 executed; reschedule = false
D/WM-SystemJobService: 54d47273-ef5a-47f4-90ac-78039fb676e3 executed on JobScheduler
D/WM-Processor: Processor 626396ba-4539-49bd-91d4-d0670983c057 executed; reschedule = false
D/WM-SystemJobService: 626396ba-4539-49bd-91d4-d0670983c057 executed on JobScheduler
D/WM-Processor: Processor 421c997a-72dc-4dc0-9323-d0bf7b56108f executed; reschedule = false
D/WM-SystemJobService: 421c997a-72dc-4dc0-9323-d0bf7b56108f executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 54d47273-ef5a-47f4-90ac-78039fb676e3
D/WM-GreedyScheduler: Cancelling work ID 626396ba-4539-49bd-91d4-d0670983c057
D/WM-GreedyScheduler: Cancelling work ID 421c997a-72dc-4dc0-9323-d0bf7b56108f
droid: widget nodomain_freeyourgadget_gadgetbridge_SleepAlarmWidget-small drawn 510x510 px, 1 place(s) to tap, in 23 ms
droid: widget nodomain_freeyourgadget_gadgetbridge_SleepAlarmWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget nodomain_freeyourgadget_gadgetbridge_SleepAlarmWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 40 ms
D/ProfileInstaller: Installing profile for nodomain.freeyourgadget.gadgetbridge
droid: focus com.google.android.material.textfield.MaterialAutoCompleteTextView{39651a82 id 7f0a00d9}
```
