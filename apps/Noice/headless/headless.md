SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Intent.filterHashCode()
- android.view.KeyCharacterMap.load()
- android.media.AudioAttributes.getFlags()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 32 views measured
- one-view relayout: 0.59 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.ashutoshgngwr.noice density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.content.Intent.filterHashCode()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: android.view.KeyCharacterMap.load()
droid-crash: posted: java.lang.NullPointerException: Cannot invoke "android.view.KeyCharacterMap.getKeyboardType()" because the return value of "android.view.KeyCharacterMap.load(int)" is null
	at e.k0.K(Unknown Source)
	at e.k0.x(Unknown Source)
	at e.w.run(Unknown Source)
	at lab.droid.Droid.guard(Droid.java:270)
	at android.view.View$13.run(View.java:680)
	at lab.droid.Frames.frame(Frames.java:52)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

D/AlarmInitReceiver: onReceive: rescheduling alarms
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
droid-missing: android.media.AudioAttributes.getFlags()
droid-crash: uncaught on main: java.lang.ClassCastException: class android.os.Bundle cannot be cast to class android.media.MediaMetadata (android.os.Bundle and android.media.MediaMetadata are in unnamed module of loader 'app')
	at android.media.MediaMetadata$1.createFromParcel(MediaMetadata.java:40)
	at android.media.MediaMetadata$1.createFromParcel(MediaMetadata.java:40)
	at g2.u0.E(Unknown Source)
	at g2.s0.D(Unknown Source)
	at g2.s0.i(Unknown Source)
	at g2.e0.O(Unknown Source)
	at k1.s.O(Unknown Source)
	at k1.u0.c(Unknown Source)
	at n1.i.run(Unknown Source)
	at w.e.g(Unknown Source)
	at k1.l1.e1(Unknown Source)
	at k1.l1.a1(Unknown Source)
	at i4.j.j(Unknown Source)
	at kotlinx.coroutines.flow.o.c(Unknown Source)
	at com.github.ashutoshgngwr.noice.service.SoundPlaybackService$onCreate$1.t(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.l(Unknown Source)
	at f8.a.b(Unknown Source)
	at a8.x.I(Unknown Source)
	at a8.a.f0(Unknown Source)
	at x5.e.R(Unknown Source)
	at com.github.ashutoshgngwr.noice.service.SoundPlaybackService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$5.run(Services.java:66)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [h1{Cancelling}@5339bbad, Dispatchers.Main.immediate]

D/SubscriptionStatusPoll: scheduling poll after 1m or sooner if sign-in state changes
I/SubscriptionRepository: getActive:
retrofit2.HttpException: HTTP 401 
	at h9.u.b(Unknown Source)
	at o3.c.m(Unknown Source)
	at n8.j.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/SoundDownloadsRefreshWo: doWork: user doesn't have an active subscription
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=87b5e534-8061-4b4d-850f-7f5491ec1687, tags={ com.github.ashutoshgngwr.noice.worker.SoundDownloadsRefreshWorker } ]
D/ProfileInstaller: Installing profile for com.github.ashutoshgngwr.noice
```
