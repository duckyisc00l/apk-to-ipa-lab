SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.Context.bindService()
- bindService com.google.android.engage.BIND_APP_ENGAGE_SERVICE com.android.vending
- android.media.browse.MediaBrowser$ConnectionCallback.<init>
- android.media.browse.MediaBrowser.<init>
- android.media.browse.MediaBrowser.connect()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## App errors (first line of each)
- droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity: android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.g
- droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity (again, x2): android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invo

## Exploring (taps on the app's screens)
- tap 'android.view.InflateException:' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 2 ms, 0 over 16 ms
- full relayout: 0.0 ms, 9 views measured
- one-view relayout: 0.02 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 5.6 ms, worst 5.6 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- StoreKit observer added

## Log (last 200 lines)
```
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app au.com.shiftyjelly.pocketcasts
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#au.com.shiftyjelly.pocketcasts, may result in stale flags.
java.util.concurrent.ExecutionException: x4h: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at d1.r(Unknown Source)
	at e1.f(Unknown Source)
	at ca5.get(Unknown Source)
	at yk3.s(Unknown Source)
	at q0h.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: x4h: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at a5h.apply(Unknown Source)
	at i0.z(Unknown Source)
	at i0.run(Unknown Source)
	at oh3.execute(Unknown Source)
	at d1.q(Unknown Source)
	at d1.p(Unknown Source)
	at d1.w(Unknown Source)
	at qvg.o(Unknown Source)
	at ap5.a(Unknown Source)
	at ap5.run(Unknown Source)
	at oh3.execute(Unknown Source)
	at esg.a(Unknown Source)
	at fdh.f(Unknown Source)
	at xbh.n(Unknown Source)
	at ap5.run(Unknown Source)
	at oh3.execute(Unknown Source)
	at ikg.a(Unknown Source)
	at fdh.f(Unknown Source)
	at r1e.a(Unknown Source)
	at y1g.a(Unknown Source)
	at c1g.i(Unknown Source)
	at c1g.j(Unknown Source)
	at c1g.o(Unknown Source)
	at ap5.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)
Caused by: gz: 17: API: Phenotype.API is not available on this device. Connection failed with: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
	at qb1.o(Unknown Source)
	... 8 more

W/GmsClient: unable to connect to service: com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE on com.google.android.gms
I/AxMediaRouter: GlobalMediaRouter init for au.com.shiftyjelly.pocketcasts. MR2Provider enabled: true
I/AxMediaRouter: Found default route: MediaRouter.RouteInfo{ uniqueId=DEFAULT_ROUTE, name=Phone, description=null, iconUri=null, enabled=true, isSystemRoute=true, connectionState=0, canDisconnect=false, playbackType=0, playbackStream=3, deviceType=2, volumeHandling=1, volume=10, volumeMax=15, presentationDisplayId=-1, extras=null, settingsIntent=null, providerPackageName=android }
I/AxMediaRouter: Unselecting the current route because it is no longer selectable: null
W/GmsClient: unable to connect to service: com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
I/FA: Tag Manager is not found and thus will not be used
E/Sentry: Unable to get the frame timestamp from the choreographer: 
java.lang.NoSuchFieldException: mLastFrameTimeNanos
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at io.sentry.android.core.internal.util.p.<init>(Unknown Source)
	at io.sentry.android.core.h.c(Unknown Source)
	at io.sentry.a4.d(Unknown Source)
	at io.sentry.android.core.y0.b(Unknown Source)
	at c8c.a(Unknown Source)
	at vz4.a(Unknown Source)
	at au.com.shiftyjelly.pocketcasts.PocketCastsApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.boot(Droid.java:144)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)

D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID 7fd61a23-600e-44a7-850a-199eaf3be0b5 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1000
D/WM-SystemJobScheduler: Scheduling work ID 6f8149d2-268b-4da4-8c17-a697dc6e51b7 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1001
D/WM-SystemJobScheduler: Scheduling work ID 8b24c308-4719-4db1-8746-e8e5957f79fa (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1002
I/PlayCore: UID: [10042]  PID: [4242] AppEngageService : Initiate binding to the service.
droid-gms: bind com.google.android.engage.BIND_APP_ENGAGE_SERVICE (com.android.vending): not available
droid-missing: bindService com.google.android.engage.BIND_APP_ENGAGE_SERVICE com.android.vending
I/PlayCore: UID: [10042]  PID: [4242] AppEngageService : Failed to bind to the service.
W/AxMediaRouter: Ignoring attempt to select selected route: MediaRouter.RouteInfo{ uniqueId=DEFAULT_ROUTE, name=Phone, description=null, iconUri=null, enabled=true, isSystemRoute=true, connectionState=0, canDisconnect=false, playbackType=0, playbackStream=3, deviceType=2, volumeHandling=1, volume=10, volumeMax=15, presentationDisplayId=-1, extras=null, settingsIntent=null, providerPackageName=android }
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/DynamiteModule: Local module descriptor class for com.google.android.gms.cast.framework.dynamite not found.
I/DynamiteModule: Considering local module com.google.android.gms.cast.framework.dynamite:0 and remote module com.google.android.gms.cast.framework.dynamite:0
I/AxMediaRouter: setRouterParams: callingPackage=au.com.shiftyjelly.pocketcasts, dialogType=DEFAULT, mediaTransferReceiverEnabled=true, mediaTransferReceiverEnabledExplicitlySet=true, outputSwitcherEnabled=false, transferToLocalEnabled=false, mediaTransferRestrictedToSelfProviders=false, extras=Bundle[{}]
I/MediaRouterProxy: media transfer receiver in manifest = true, session transfer = not defined, media transfer = true, transfer to local = false, in-app output switcher = false
D/WM-SystemJobScheduler: Scheduling work ID d91869c0-32dd-46e5-81c8-e27368493ba1 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1003
droid-missing: android.media.browse.MediaBrowser$ConnectionCallback.<init>
droid-missing: android.media.browse.MediaBrowser.<init>
D/MediaBrowserCompat: Connecting to a MediaBrowserService.
droid-missing: android.media.browse.MediaBrowser.connect()
D/WM-SystemJobScheduler: Scheduling work ID f363fd5d-68ef-477a-af44-79af681b7e34 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1004
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 6b94a877-0286-40a2-9209-0744fc501ab8 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1005
D/WM-SystemJobScheduler: Scheduling work ID 3becd2b2-081a-4728-976e-56e2f71ede32 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1006
W/GmsClient: unable to connect to service: com.google.android.gms.wearable.BIND on com.google.android.gms
D/WM-SystemJobScheduler: Scheduling work ID a901ef27-dc42-4a2d-94f9-dad9f95c0a38 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1007
D/WM-SystemJobScheduler: Scheduling work ID 594cf68f-82cb-45b1-9ccb-7cd08a057c79 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1008
D/WM-SystemJobScheduler: Scheduling work ID 7d2431c8-2eff-4813-8d54-8c27a8fd1f6e (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1009
D/WM-SystemJobScheduler: Scheduling work ID dc960230-604f-498e-8afa-7c692570b775 (au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker), Job ID 1010
D/WM-GreedyScheduler: Starting work for dc960230-604f-498e-8afa-7c692570b775
D/WM-SystemJobScheduler: Scheduling work ID c574febb-8399-42a8-a2dd-fd478e51ea3b (au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker), Job ID 1011
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: []
D/WM-GreedyScheduler: Starting work for c574febb-8399-42a8-a2dd-fd478e51ea3b
D/WM-SystemJobScheduler: Scheduling work ID 21db163b-c74e-4272-9a98-f8aa3f904c87 (au.com.shiftyjelly.pocketcasts.engage.RecommendationsSyncWorker), Job ID 1012
D/WM-SystemJobScheduler: Scheduling work ID ba87cf8b-b768-43b8-8e79-2afdded9b809 (au.com.shiftyjelly.pocketcasts.engage.ContinuationSyncWorker), Job ID 1013
D/WM-SystemJobScheduler: Scheduling work ID dcccfc5b-07f2-47ee-9ff8-932eeed64a68 (au.com.shiftyjelly.pocketcasts.engage.FeaturedWorker), Job ID 1014
D/WM-SystemJobScheduler: Scheduling work ID f5dfa0fe-5cd8-4c0a-b470-05c31137004b (au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker), Job ID 1015
D/WM-GreedyScheduler: Starting work for f5dfa0fe-5cd8-4c0a-b470-05c31137004b
D/WM-SystemJobScheduler: Scheduling work ID bf7020e0-e620-4d30-8825-8326a006c053 (au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker), Job ID 1016
D/WM-GreedyScheduler: Starting work for bf7020e0-e620-4d30-8825-8326a006c053
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=dc960230-604f-498e-8afa-7c692570b775, generation=0)
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=c574febb-8399-42a8-a2dd-fd478e51ea3b, generation=0)
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=f5dfa0fe-5cd8-4c0a-b470-05c31137004b, generation=0)
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=bf7020e0-e620-4d30-8825-8326a006c053, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID d66ffb47-64af-49dc-aa0a-4f3622eef375 (androidx.glance.session.SessionWorker), Job ID 1017
D/WM-GreedyScheduler: Starting work for d66ffb47-64af-49dc-aa0a-4f3622eef375
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=d66ffb47-64af-49dc-aa0a-4f3622eef375, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID f415631c-6807-45c3-b780-84b41bc04d01 (androidx.glance.session.SessionWorker), Job ID 1018
droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity: android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at android.view.LayoutInflater.createView(LayoutInflater.java:276)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at au.com.shiftyjelly.pocketcasts.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:238)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:110)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:82)
	at au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	... 16 more
Caused by: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
	at au.com.shiftyjelly.pocketcasts.views.multiselect.MultiSelectToolbar.w(Unknown Source)
	at au.com.shiftyjelly.pocketcasts.player.view.PlayerContainerFragment.V(Unknown Source)
	at kj5.run(Unknown Source)
	at ow3.s(Unknown Source)
	at tj5.Y(Unknown Source)
	at hl5.j(Unknown Source)
	at hl5.k(Unknown Source)
	at dk5.onCreateView(Unknown Source)
	at wj5.onCreateView(Unknown Source)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:234)
	... 29 more

droid-gms: Play services API 93 (com.google.android.gms.measurement.START): not available on iPhone, the app's call fails cleanly
D/WM-SystemJobScheduler: Scheduling work ID 835d006e-5d92-4bbd-bec8-6aa7b2bdb000 (androidx.glance.session.SessionWorker), Job ID 1019
D/WM-GreedyScheduler: Starting work for 835d006e-5d92-4bbd-bec8-6aa7b2bdb000
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=835d006e-5d92-4bbd-bec8-6aa7b2bdb000, generation=0)
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/WM-GreedyScheduler: Starting work for 03ab3acc-625b-470d-a5dd-3e2642be0347
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=03ab3acc-625b-470d-a5dd-3e2642be0347, generation=0)
droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity (again, x2): android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
D/WM-ConstraintTracker: ds0: initial state = true
D/WM-BrdcstRcvrCnstrntTrc: ds0: registering receiver
D/WM-ConstraintTracker: ds0: initial state = false
D/WM-BrdcstRcvrCnstrntTrc: ds0: registering receiver
D/WM-GreedyScheduler: Starting work for d0264f8f-8c58-4c98-97f2-ad5cdda93a1d
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=d0264f8f-8c58-4c98-97f2-ad5cdda93a1d, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting work for f638331d-d0ea-4664-a819-67d6eb5ce8ed
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=f638331d-d0ea-4664-a819-67d6eb5ce8ed, generation=0)
D/WM-GreedyScheduler: Starting work for 680981b5-630d-435b-b54d-b8fb68a59f6e
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=680981b5-630d-435b-b54d-b8fb68a59f6e, generation=0)
D/WM-GreedyScheduler: Starting work for 9bc60022-a1b1-4a67-83e3-395fa981610f
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=9bc60022-a1b1-4a67-83e3-395fa981610f, generation=0)
D/WM-GreedyScheduler: Starting work for b18ec485-a671-4ba2-b391-23ca1ccf67ae
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=b18ec485-a671-4ba2-b391-23ca1ccf67ae, generation=0)
D/WM-GreedyScheduler: Starting work for 0f207e58-3deb-48db-a23a-55027e5ff0d2
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=0f207e58-3deb-48db-a23a-55027e5ff0d2, generation=0)
D/WM-GreedyScheduler: Starting work for 8420cb37-9efd-477c-ac95-9a3fe25a2905
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=8420cb37-9efd-477c-ac95-9a3fe25a2905, generation=0)
droid-gms: Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple
headless: StoreKit observer added
D/WM-GreedyScheduler: Starting work for b237c203-d471-49a3-9ee4-02e18457f6a3
D/WM-Processor: Processor cancelling 7d2431c8-2eff-4813-8d54-8c27a8fd1f6e
D/WM-Processor: WorkerWrapper could not be found for 7d2431c8-2eff-4813-8d54-8c27a8fd1f6e
D/WM-SystemJobScheduler: Cancelling work ID 7d2431c8-2eff-4813-8d54-8c27a8fd1f6e, Job ID 1009
D/WM-GreedyScheduler: Cancelling work ID 7d2431c8-2eff-4813-8d54-8c27a8fd1f6e
D/WM-SystemJobScheduler: Scheduling work ID b237c203-d471-49a3-9ee4-02e18457f6a3 (androidx.glance.session.SessionWorker), Job ID 1020
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=b237c203-d471-49a3-9ee4-02e18457f6a3, generation=0)
D/WM-GreedyScheduler: Starting work for 7bb2c022-c094-43f2-9bfe-064865f3356f
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=7bb2c022-c094-43f2-9bfe-064865f3356f, generation=0)
W/Firebase-Installations: Error when communicating with the Firebase Installations server API. HTTP response: [403 Forbidden: {
  "error": {
    "code": 403,
    "message": "Permission denied on the service.",
    "status": "PERMISSION_DENIED",
    "details": [
      {
        "@type": "type.googleapis.com/google.rpc.ErrorInfo",
        "reason": "ACCESS_DENIED",
        "domain": "googleapis.com",
        "metadata": {
          "service": "firebaseinstallations.googleapis.com"
        }
      },
      {
        "@type": "type.googleapis.com/google.rpc.LocalizedMessage",
        "locale": "en-US",
        "message": "Permission denied on the service."
      }
    ]
  }
}
]
W/Firebase-Installations: Firebase options used while communicating with Firebase server APIs: AIzaSyBReIVqKDDszMqVpsB5D4kFp1G-0j2bHU0, singular-vector-91401, 1:910146533958:android:ac03187ded31aade
E/Firebase-Installations: Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=dc960230-604f-498e-8afa-7c692570b775, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c574febb-8399-42a8-a2dd-fd478e51ea3b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f5dfa0fe-5cd8-4c0a-b470-05c31137004b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bf7020e0-e620-4d30-8825-8326a006c053, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d66ffb47-64af-49dc-aa0a-4f3622eef375, generation=0)
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=dc960230-604f-498e-8afa-7c692570b775, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=c574febb-8399-42a8-a2dd-fd478e51ea3b, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=f5dfa0fe-5cd8-4c0a-b470-05c31137004b, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=bf7020e0-e620-4d30-8825-8326a006c053, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=d66ffb47-64af-49dc-aa0a-4f3622eef375, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=835d006e-5d92-4bbd-bec8-6aa7b2bdb000, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=835d006e-5d92-4bbd-bec8-6aa7b2bdb000, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-gms: com.android.vending.billing.IInAppBillingService#2101 failed: java.lang.NullPointerException: Cannot invoke "android.os.Parcel.writeNoException()" because "<parameter3>" is null
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b237c203-d471-49a3-9ee4-02e18457f6a3, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=b237c203-d471-49a3-9ee4-02e18457f6a3, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=dc960230-604f-498e-8afa-7c692570b775, class=au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker, tags={ au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker } ]
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f5dfa0fe-5cd8-4c0a-b470-05c31137004b, class=au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker, tags={ au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker,playback_stats_sync_worker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bf7020e0-e620-4d30-8825-8326a006c053, class=au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker, tags={ au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker,playback_stats_sync_worker } ]
E/FA: Discarding data. Failed to send app launch
E/FA: Discarding data. Failed to set user property
E/FA: Discarding data. Failed to send event to service
E/FA: Failed to get app instance id
E/FA: Failed to send default event parameters to service
E/FA: Discarding data. Failed to send event to service
E/FA: Failed to send current screen to service
D/WM-Processor: nza dc960230-604f-498e-8afa-7c692570b775 executed; reschedule = false
D/WM-SystemJobService: dc960230-604f-498e-8afa-7c692570b775 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID dc960230-604f-498e-8afa-7c692570b775
D/WM-SystemJobScheduler: Scheduling work ID bf7020e0-e620-4d30-8825-8326a006c053 (au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker), Job ID 1016
D/WM-Processor: nza f5dfa0fe-5cd8-4c0a-b470-05c31137004b executed; reschedule = false
D/WM-SystemJobService: f5dfa0fe-5cd8-4c0a-b470-05c31137004b executed on JobScheduler
D/WM-Processor: nza bf7020e0-e620-4d30-8825-8326a006c053 executed; reschedule = false
D/WM-SystemJobService: bf7020e0-e620-4d30-8825-8326a006c053 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID f5dfa0fe-5cd8-4c0a-b470-05c31137004b
D/FirebaseRemoteConfig: Exception connecting to real-time RC backend. Retrying the connection...
java.io.IOException: v25: Firebase Installations failed to get installation auth token for config update listener connection.
	at cb.h(Unknown Source)
	at ap5.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at ep.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: v25: Firebase Installations failed to get installation auth token for config update listener connection.
	at si2.h(Unknown Source)
	at zkg.run(Unknown Source)
	... 4 more
Caused by: s25: Firebase Installations Service is unavailable. Please try again later.
	at q25.h(Unknown Source)
	at p25.run(Unknown Source)
	at atb.run(Unknown Source)
	at ap5.b(Unknown Source)
	at ap5.run(Unknown Source)
	... 4 more

I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c574febb-8399-42a8-a2dd-fd478e51ea3b, class=au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker, tags={ au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker,CuratedPodcastsSyncOneOffPeriodic } ]
D/WM-Processor: nza c574febb-8399-42a8-a2dd-fd478e51ea3b executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID c574febb-8399-42a8-a2dd-fd478e51ea3b
D/WM-SystemJobService: c574febb-8399-42a8-a2dd-fd478e51ea3b executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID c574febb-8399-42a8-a2dd-fd478e51ea3b (au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker), Job ID 1011
D/WM-StopWorkRunnable: StopWorkRunnable for c574febb-8399-42a8-a2dd-fd478e51ea3b; Processor.stopWork = false, reason: -512
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 54 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
W/ServiceBindIntentUtils: Dynamic intent resolution failed: android.os.RemoteException: Failed to acquire ContentProviderClient
W/ServiceBindIntentUtils: Dynamic lookup for intent failed for action: com.google.android.gms.common.telemetry.service.START
W/GmsClient: unable to connect to service: com.google.android.gms.common.telemetry.service.START on com.google.android.gms
D/ProfileInstaller: Installing profile for au.com.shiftyjelly.pocketcasts
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
```
