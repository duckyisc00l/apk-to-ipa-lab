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
- idle main thread: longest task 6 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 9.6 ms, worst 9.6 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- StoreKit observer added

## Log (last 200 lines)
```
W/GoogleApiManager: The service for u2h is not available: pj2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: au.com.shiftyjelly.pocketcasts requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for u2h is not available: pj2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app au.com.shiftyjelly.pocketcasts
droid-missing: android.content.Context.bindService()
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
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

I/FA: Tag Manager is not found and thus will not be used
W/GmsClient: unable to connect to service: com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE on com.google.android.gms
I/AxMediaRouter: GlobalMediaRouter init for au.com.shiftyjelly.pocketcasts. MR2Provider enabled: true
I/AxMediaRouter: Found default route: MediaRouter.RouteInfo{ uniqueId=DEFAULT_ROUTE, name=Phone, description=null, iconUri=null, enabled=true, isSystemRoute=true, connectionState=0, canDisconnect=false, playbackType=0, playbackStream=3, deviceType=2, volumeHandling=1, volume=10, volumeMax=15, presentationDisplayId=-1, extras=null, settingsIntent=null, providerPackageName=android }
I/AxMediaRouter: Unselecting the current route because it is no longer selectable: null
W/GmsClient: unable to connect to service: com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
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
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID 3cbfc86a-fcb5-449a-b27d-2ea4d68b2d06 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1000
D/WM-SystemJobScheduler: Scheduling work ID 1ba03734-a752-472c-b24c-c22fe778deb8 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1001
I/PlayCore: UID: [10042]  PID: [4242] AppEngageService : Initiate binding to the service.
W/AxMediaRouter: Ignoring attempt to select selected route: MediaRouter.RouteInfo{ uniqueId=DEFAULT_ROUTE, name=Phone, description=null, iconUri=null, enabled=true, isSystemRoute=true, connectionState=0, canDisconnect=false, playbackType=0, playbackStream=3, deviceType=2, volumeHandling=1, volume=10, volumeMax=15, presentationDisplayId=-1, extras=null, settingsIntent=null, providerPackageName=android }
droid-gms: bind com.google.android.engage.BIND_APP_ENGAGE_SERVICE (com.android.vending): not available
droid-missing: bindService com.google.android.engage.BIND_APP_ENGAGE_SERVICE com.android.vending
I/PlayCore: UID: [10042]  PID: [4242] AppEngageService : Failed to bind to the service.
D/WM-SystemJobScheduler: Scheduling work ID 550f0bb2-1d3a-4522-aa04-0c2459fee10a (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1002
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/DynamiteModule: Local module descriptor class for com.google.android.gms.cast.framework.dynamite not found.
I/DynamiteModule: Considering local module com.google.android.gms.cast.framework.dynamite:0 and remote module com.google.android.gms.cast.framework.dynamite:0
I/AxMediaRouter: setRouterParams: callingPackage=au.com.shiftyjelly.pocketcasts, dialogType=DEFAULT, mediaTransferReceiverEnabled=true, mediaTransferReceiverEnabledExplicitlySet=true, outputSwitcherEnabled=false, transferToLocalEnabled=false, mediaTransferRestrictedToSelfProviders=false, extras=Bundle[{}]
I/MediaRouterProxy: media transfer receiver in manifest = true, session transfer = not defined, media transfer = true, transfer to local = false, in-app output switcher = false
D/WM-SystemJobScheduler: Scheduling work ID f4e3d588-fe49-4b84-8ac7-dd1eda8a9d4b (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1003
droid-missing: android.media.browse.MediaBrowser$ConnectionCallback.<init>
D/WM-SystemJobScheduler: Scheduling work ID 08f235f9-6eb2-475b-9b16-6dfd2d8306dc (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1004
droid-missing: android.media.browse.MediaBrowser.<init>
D/MediaBrowserCompat: Connecting to a MediaBrowserService.
droid-missing: android.media.browse.MediaBrowser.connect()
D/WM-SystemJobScheduler: Scheduling work ID d045dad6-af07-4799-a698-35568bcf1dd4 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1005
D/WM-SystemJobScheduler: Scheduling work ID 7e8bb351-d1fb-4fcc-a298-c5e01b8a78b9 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1006
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 514e9f96-2996-44ae-85de-9de8a64f0d43 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1007
D/WM-SystemJobScheduler: Scheduling work ID 51b24eec-88cc-43f0-8cf8-febed5628251 (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1008
D/WM-SystemJobScheduler: Scheduling work ID c28d773e-4af7-48c9-bae8-966db41621dc (au.com.shiftyjelly.pocketcasts.repositories.notification.NotificationWorker), Job ID 1009
W/GmsClient: unable to connect to service: com.google.android.gms.wearable.BIND on com.google.android.gms
D/WM-SystemJobScheduler: Scheduling work ID b4188979-4de7-4d0f-9f8b-6c29670c0c13 (au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker), Job ID 1010
D/WM-GreedyScheduler: Starting work for b4188979-4de7-4d0f-9f8b-6c29670c0c13
D/WM-SystemJobScheduler: Scheduling work ID 876b080e-52de-4ffa-9af8-44c6cb1e8d69 (au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker), Job ID 1011
D/WM-GreedyScheduler: Starting work for 876b080e-52de-4ffa-9af8-44c6cb1e8d69
D/WM-SystemJobScheduler: Scheduling work ID e334b7e3-953a-402d-87d2-ac1ec851385c (au.com.shiftyjelly.pocketcasts.engage.RecommendationsSyncWorker), Job ID 1012
D/WM-SystemJobScheduler: Scheduling work ID f37f5230-87c6-41d9-936b-6aad8b8b0bac (au.com.shiftyjelly.pocketcasts.engage.ContinuationSyncWorker), Job ID 1013
D/WM-SystemJobScheduler: Scheduling work ID 7b13627c-5122-4f09-9184-0022ad50449e (au.com.shiftyjelly.pocketcasts.engage.FeaturedWorker), Job ID 1014
D/WM-SystemJobScheduler: Scheduling work ID cecb97a4-8bc2-46d5-9e70-45a9653ede73 (au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker), Job ID 1015
D/WM-GreedyScheduler: Starting work for cecb97a4-8bc2-46d5-9e70-45a9653ede73
D/WM-SystemJobScheduler: Scheduling work ID 3bd5f97e-930d-4a10-bf1c-4e6d1643abeb (au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker), Job ID 1016
D/WM-GreedyScheduler: Starting work for 3bd5f97e-930d-4a10-bf1c-4e6d1643abeb
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=b4188979-4de7-4d0f-9f8b-6c29670c0c13, generation=0)
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=876b080e-52de-4ffa-9af8-44c6cb1e8d69, generation=0)
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=cecb97a4-8bc2-46d5-9e70-45a9653ede73, generation=0)
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=3bd5f97e-930d-4a10-bf1c-4e6d1643abeb, generation=0)
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: []
D/WM-SystemJobScheduler: Scheduling work ID 6fdeaf63-ffd7-4c41-97e1-be2824445351 (androidx.glance.session.SessionWorker), Job ID 1017
D/WM-GreedyScheduler: Starting work for 6fdeaf63-ffd7-4c41-97e1-be2824445351
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=6fdeaf63-ffd7-4c41-97e1-be2824445351, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 05adac35-acaa-4742-848b-1a6b9bf11fb6 (androidx.glance.session.SessionWorker), Job ID 1018
D/WM-SystemJobScheduler: Scheduling work ID 587d4154-5108-4ffa-9e13-2ce1da89218c (androidx.glance.session.SessionWorker), Job ID 1019
D/WM-GreedyScheduler: Starting work for 587d4154-5108-4ffa-9e13-2ce1da89218c
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=587d4154-5108-4ffa-9e13-2ce1da89218c, generation=0)
D/WM-GreedyScheduler: Starting work for 738bb697-f394-4993-9dbb-42fcb8c315dc
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=738bb697-f394-4993-9dbb-42fcb8c315dc, generation=0)
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/WM-ConstraintTracker: ds0: initial state = false
D/WM-BrdcstRcvrCnstrntTrc: ds0: registering receiver
D/WM-ConstraintTracker: ds0: initial state = true
D/WM-BrdcstRcvrCnstrntTrc: ds0: registering receiver
D/WM-GreedyScheduler: Starting work for 66712442-208c-4eff-a4de-40d0a075fea2
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=66712442-208c-4eff-a4de-40d0a075fea2, generation=0)
D/WM-GreedyScheduler: Starting work for 50157a73-fd57-4aa6-815f-96134ee672e6
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=50157a73-fd57-4aa6-815f-96134ee672e6, generation=0)
D/WM-GreedyScheduler: Starting work for 26c109de-cc4b-459d-97fd-372335a140b3
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=26c109de-cc4b-459d-97fd-372335a140b3, generation=0)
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
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b4188979-4de7-4d0f-9f8b-6c29670c0c13, generation=0)
D/WM-GreedyScheduler: Starting work for d0f53b60-901e-498b-abdd-5e3aa3d57380
D/WM-Processor: Work WorkGenerationalId(workSpecId=b4188979-4de7-4d0f-9f8b-6c29670c0c13, generation=0) is already enqueued for processing
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=d0f53b60-901e-498b-abdd-5e3aa3d57380, generation=0)
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/WM-GreedyScheduler: Starting work for ac0bcb4c-e59c-4aea-af2a-c9af6502aed9
droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity (again, x2): android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local8>" is null
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=ac0bcb4c-e59c-4aea-af2a-c9af6502aed9, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting work for 13218a63-7e2c-4372-967a-40c2acd8dcf4
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=13218a63-7e2c-4372-967a-40c2acd8dcf4, generation=0)
D/WM-GreedyScheduler: Starting work for 9772a850-f1be-477f-b154-eaf7c28c7a8a
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=9772a850-f1be-477f-b154-eaf7c28c7a8a, generation=0)
D/WM-GreedyScheduler: Starting work for 45296422-9c2b-4cee-bd98-13c12a83204d
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=45296422-9c2b-4cee-bd98-13c12a83204d, generation=0)
D/WM-GreedyScheduler: Starting work for 7ed0de92-fb92-41f3-bf93-828ae397836b
D/WM-Processor: nza: processing WorkGenerationalId(workSpecId=7ed0de92-fb92-41f3-bf93-828ae397836b, generation=0)
droid-gms: Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple
headless: StoreKit observer added
D/WM-Processor: Processor cancelling c28d773e-4af7-48c9-bae8-966db41621dc
D/WM-Processor: WorkerWrapper could not be found for c28d773e-4af7-48c9-bae8-966db41621dc
D/WM-SystemJobScheduler: Cancelling work ID c28d773e-4af7-48c9-bae8-966db41621dc, Job ID 1009
D/WM-GreedyScheduler: Cancelling work ID c28d773e-4af7-48c9-bae8-966db41621dc
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=876b080e-52de-4ffa-9af8-44c6cb1e8d69, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cecb97a4-8bc2-46d5-9e70-45a9653ede73, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3bd5f97e-930d-4a10-bf1c-4e6d1643abeb, generation=0)
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=876b080e-52de-4ffa-9af8-44c6cb1e8d69, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6fdeaf63-ffd7-4c41-97e1-be2824445351, generation=0)
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker
D/WM-WorkerWrapper: Starting work for au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=cecb97a4-8bc2-46d5-9e70-45a9653ede73, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=587d4154-5108-4ffa-9e13-2ce1da89218c, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=3bd5f97e-930d-4a10-bf1c-4e6d1643abeb, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=6fdeaf63-ffd7-4c41-97e1-be2824445351, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=587d4154-5108-4ffa-9e13-2ce1da89218c, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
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
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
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

E/FA: Discarding data. Failed to send app launch
E/FA: Discarding data. Failed to set user property
E/FA: Discarding data. Failed to send event to service
E/FA: Failed to get app instance id
E/FA: Failed to send default event parameters to service
E/FA: Discarding data. Failed to send event to service
E/FA: Failed to send current screen to service
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3bd5f97e-930d-4a10-bf1c-4e6d1643abeb, class=au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker, tags={ au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker,playback_stats_sync_worker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cecb97a4-8bc2-46d5-9e70-45a9653ede73, class=au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker, tags={ au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker,playback_stats_sync_worker } ]
D/WM-Processor: nza 3bd5f97e-930d-4a10-bf1c-4e6d1643abeb executed; reschedule = false
D/WM-SystemJobService: 3bd5f97e-930d-4a10-bf1c-4e6d1643abeb executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b4188979-4de7-4d0f-9f8b-6c29670c0c13, class=au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker, tags={ au.com.shiftyjelly.pocketcasts.repositories.jobs.VersionMigrationsWorker } ]
D/WM-GreedyScheduler: Cancelling work ID 3bd5f97e-930d-4a10-bf1c-4e6d1643abeb
D/WM-Processor: nza cecb97a4-8bc2-46d5-9e70-45a9653ede73 executed; reschedule = false
D/WM-SystemJobService: cecb97a4-8bc2-46d5-9e70-45a9653ede73 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 3bd5f97e-930d-4a10-bf1c-4e6d1643abeb (au.com.shiftyjelly.pocketcasts.repositories.stats.PlaybackStatsSyncWorker), Job ID 1016
D/WM-GreedyScheduler: Cancelling work ID cecb97a4-8bc2-46d5-9e70-45a9653ede73
D/WM-Processor: nza b4188979-4de7-4d0f-9f8b-6c29670c0c13 executed; reschedule = false
D/WM-SystemJobService: b4188979-4de7-4d0f-9f8b-6c29670c0c13 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b4188979-4de7-4d0f-9f8b-6c29670c0c13
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=876b080e-52de-4ffa-9af8-44c6cb1e8d69, class=au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker, tags={ au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker,CuratedPodcastsSyncOneOffPeriodic } ]
D/WM-Processor: nza 876b080e-52de-4ffa-9af8-44c6cb1e8d69 executed; reschedule = false
D/WM-SystemJobService: 876b080e-52de-4ffa-9af8-44c6cb1e8d69 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 876b080e-52de-4ffa-9af8-44c6cb1e8d69
D/WM-SystemJobScheduler: Scheduling work ID 876b080e-52de-4ffa-9af8-44c6cb1e8d69 (au.com.shiftyjelly.pocketcasts.discover.worker.CuratedPodcastsSyncWorker), Job ID 1011
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 35 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 22 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 38 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_MediumPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget au_com_shiftyjelly_pocketcasts_core_ui_widget_PodcastWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_SmallPlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget au_com_shiftyjelly_pocketcasts_widget_LargePlayerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
W/ServiceBindIntentUtils: Dynamic intent resolution failed: android.os.RemoteException: Failed to acquire ContentProviderClient
W/ServiceBindIntentUtils: Dynamic lookup for intent failed for action: com.google.android.gms.common.telemetry.service.START
W/GmsClient: unable to connect to service: com.google.android.gms.common.telemetry.service.START on com.google.android.gms
D/ProfileInstaller: Installing profile for au.com.shiftyjelly.pocketcasts
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
```
