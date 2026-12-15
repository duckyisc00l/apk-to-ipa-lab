SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Design your ideal environment' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Save your favourite mixes' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 30 views measured
- one-view relayout: 0.51 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.ashutoshgngwr.noice density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AlarmInitReceiver: onReceive: rescheduling alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
D/SubscriptionStatusPoll: scheduling poll after 1m or sooner if sign-in state changes
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
I/SubscriptionRepository: getActive:
retrofit2.HttpException: HTTP 401 
	at h9.u.b(Unknown Source)
	at o3.c.m(Unknown Source)
	at n8.j.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/SoundDownloadsRefreshWo: doWork: user doesn't have an active subscription
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c2d9e9f4-196c-404f-ba38-18bb0dd1cbf8, tags={ com.github.ashutoshgngwr.noice.worker.SoundDownloadsRefreshWorker } ]
D/ProfileInstaller: Installing profile for com.github.ashutoshgngwr.noice
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome has been deselected.
D/Log: AppIntroBaseFragm: Slide Design your ideal environment has been selected.
D/Log: AppIntroBase: Change request will be allowed.
```
