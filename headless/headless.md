SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- BitmapShader

## Exploring (taps on the app's screens)
- tap 'Application menu' -> the screen changed
- tap 'Sort results Date, Descending' -> opened a menu or pop-up
- tap 'View menu Grid' -> opened a menu or pop-up
- tap 'Alice's Adventures in Wonderland' -> opened HorizontalViewActivity
- tap 'Lewis Carroll' -> opened a menu or pop-up
- tap 'EPUB' -> opened a dialog
- tap '0%' -> opened HorizontalViewActivity
- tap 'Add to Favorites' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 893 views measured
- one-view relayout: 0.35 ms, 97 views measured

## Speed on the bench (taps)
- tap response: median 8.6 ms, worst 35.1 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.foobnix.pro.pdf.reader density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/Librera: native [djvu, mobi, hqx] + MuPDF 1.28.5
D/device_id: 3B0FFBC3E69A667BD064B80B696EF730
D/DEVICE_ID: DEVICE_ID 3B0FFBC3E69A667BD064B80B696EF730
D/IS_TEST_DEVICE: IS_TEST_DEVICE  false
D/IS_LOG: IS_LOG false
D/device_id: 3B0FFBC3E69A667BD064B80B696EF730
D/Build: Build.TestDeviceID :3B0FFBC3E69A667BD064B80B696EF730
D/Build: Build.MODEL :iPhone
D/Build: Build.DEVICE:iphone
I/greenDAO: Creating tables for schema version 11
droid-missing: BitmapShader
D/WM-SystemJobScheduler: Scheduling work ID bf9fe872-c3ac-4a14-83ed-298c0cc69b2d (com.foobnix.work.SearchAllBooksWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for bf9fe872-c3ac-4a14-83ed-298c0cc69b2d
D/WM-Processor: ke1: processing WorkGenerationalId(workSpecId=bf9fe872-c3ac-4a14-83ed-298c0cc69b2d, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bf9fe872-c3ac-4a14-83ed-298c0cc69b2d, generation=0)
D/WM-WorkerWrapper: Starting work for com.foobnix.work.SearchAllBooksWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=bf9fe872-c3ac-4a14-83ed-298c0cc69b2d, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bf9fe872-c3ac-4a14-83ed-298c0cc69b2d, class=com.foobnix.work.SearchAllBooksWorker, tags={ com.foobnix.work.SearchAllBooksWorker } ]
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/WM-Processor: ke1 bf9fe872-c3ac-4a14-83ed-298c0cc69b2d executed; reschedule = false
D/WM-SystemJobService: bf9fe872-c3ac-4a14-83ed-298c0cc69b2d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID bf9fe872-c3ac-4a14-83ed-298c0cc69b2d
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget com_foobnix_pdf_info_widget_BookCoverWidget-small drawn 510x510 px, 1 place(s) to tap, in 125 ms
droid: widget com_foobnix_pdf_info_widget_BookCoverWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget com_foobnix_pdf_info_widget_BookCoverWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 57 ms
D/ProfileInstaller: Installing profile for com.foobnix.pro.pdf.reader
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
```
