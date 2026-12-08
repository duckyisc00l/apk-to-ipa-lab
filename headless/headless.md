SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `push lab_check=hello;n=1` -> ok
- `wait 15000` -> ok
- `shot 01-checks` -> saved 01-checks.png
- `dump 01-checks` -> saved 01-checks.tree.txt
- `expectnot text:FAIL` -> PASS
- `expect text:PASS Play services available` -> PASS
- `expect text:PASS location permission` -> PASS
- `expect text:PASS location current` -> PASS
- `expect text:PASS location updates` -> PASS
- `expect text:PASS location settings` -> PASS
- `expect text:PASS push register` -> PASS
- `expect text:PASS push message` -> PASS
- `expect text:PASS install referrer` -> PASS
- `expect text:PASS open link` -> PASS
- `expect text:PASS share sheet` -> PASS
- `expect text:PASS sign in` -> PASS
- `expect text:PASS last signed in` -> PASS
- `expect text:PASS silent sign in` -> PASS
- `expect text:PASS billing connect` -> PASS
- `expect text:PASS billing products subs` -> PASS
- `expect text:PASS billing products inapp` -> PASS
- `expect text:PASS billing buy` -> PASS
- `expect text:PASS billing consume` -> PASS
- `expect text:PASS billing owned after consume` -> PASS
- `expect text:PASS GL shaders` -> PASS
- `expect text:PASS GL frame` -> PASS
- `expect text:PASS map ready` -> PASS
- `expect text:PASS map camera` -> PASS
- `expect text:PASS map marker` -> PASS
- `expect text:PASS map shapes` -> PASS
- `expect text:PASS map projection` -> PASS
- `expect text:PASS map animate` -> PASS
- `expect text:PASS review flow` -> PASS
- `wait 6000` -> ok
- `expect text:DONE all checks` -> PASS

## Missing Android features hit

## Notes (system actions)
- GL context ES 2
- GL surface in GLSurfaceView (depth 16, stencil 0)
- location updates started (accuracy 0 m, every 1000 ms)
- push: asked for notifications (allowed), APNs token issued
- Sign in with Apple shown (email true, name true), test user signed in
- GL surface released after 27 frames
- geocode 10 Downing Street, London
- GL context ES 2
- GL surface in GLSurfaceView (depth 16, stencil 0)
- location updates stopped
- GL surface released after 6 frames
- StoreKit observer added
- StoreKit products asked [lab.coins]
- StoreKit products asked [lab.premium.month]
- StoreKit purchase sheet for lab.coins x1 (test bench buys it)
- StoreKit transaction finished 20000001000
- GL context ES 2
- StoreKit restore
- GL surface in GLSurfaceView (depth 16, stencil 0)
- open https://example.org/
- share sheet text=Hello from Ext Check

## Log (last 200 lines)
```
droid: start lab.extcheck density 3.0 screen 1170x2289
W/FirebaseApp: Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.
I/FirebaseInitProvider: FirebaseApp initialization unsuccessful
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/MapsInitializer: preferredRenderer: null
D/zzcc: preferredRenderer: null
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/zzcc: Making Creator dynamically
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/DynamiteModule: Local module descriptor class for com.google.android.gms.maps_core_dynamite not found.
I/DynamiteModule: Considering local module com.google.android.gms.maps_core_dynamite:0 and remote module com.google.android.gms.maps_core_dynamite:0
D/zzcc: Attempting to load maps_dynamite again.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/DynamiteModule: Local module descriptor class for com.google.android.gms.maps_dynamite not found.
I/DynamiteModule: Considering local module com.google.android.gms.maps_dynamite:0 and remote module com.google.android.gms.maps_dynamite:0
E/zzcc: Failed to load maps module, use pre-Chimera
com.google.android.gms.dynamite.DynamiteModule$LoadingException: No acceptable module com.google.android.gms.maps_dynamite found. Local version is 0 and remote version is 0.
	at com.google.android.gms.dynamite.DynamiteModule.load(Unknown Source)
	at com.google.android.gms.maps.internal.zzcc.zzc(Unknown Source)
	at com.google.android.gms.maps.internal.zzcc.zzd(Unknown Source)
	at com.google.android.gms.maps.internal.zzcc.zza(Unknown Source)
	at com.google.android.gms.maps.MapsInitializer.initialize(Unknown Source)
	at com.google.android.gms.maps.MapsInitializer.initialize(Unknown Source)
	at com.google.android.gms.maps.zzai.zzb(Unknown Source)
	at com.google.android.gms.maps.zzai.createDelegate(Unknown Source)
	at com.google.android.gms.dynamic.DeferredLifecycleHelper.zaf(Unknown Source)
	at com.google.android.gms.dynamic.DeferredLifecycleHelper.onCreate(Unknown Source)
	at com.google.android.gms.maps.MapView.onCreate(Unknown Source)
	at lab.extcheck.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$7.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:204)
	at lab.droid.Droid.launch(Droid.java:127)
	at lab.droid.Droid.start(Droid.java:63)
	at lab.droid.headless.Main.main(Main.java:23)

droid-gms: Google Maps drawn with Apple Maps (MapKit): no Google Maps API key or Maps billing needed
D/MapsInitializer: loadedRenderer: LATEST
D/zzcc: preferredRenderer: null
headless: GL context ES 2
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
E/FirebaseMessaging: error configuring notification delegate for package lab.extcheck
E/FirebaseMessaging: error configuring notification delegate for package lab.extcheck
E/FirebaseMessaging: error retrieving notification delegate for package lab.extcheck
I/ExtCheck: PASS Play services available: code 0
headless: GL surface in GLSurfaceView (depth 16, stencil 0)
I/ExtCheck: PASS GL shaders: linked
I/ExtCheck: INFO GL bridge cost: 110 ns a call (10,000 glIsEnabled calls)
E/FirebaseMessaging: error configuring notification delegate for package lab.extcheck
E/FirebaseMessaging: error retrieving notification delegate for package lab.extcheck
I/ExtCheck: PASS GL frame: OpenGL ES 3.0 Headless
headless: GL frame 1 (505 GL calls so far)
droid-headless: map tiles loaded (1170x420)
I/ExtCheck: PASS location permission: granted
headless: location updates started (accuracy 0 m, every 1000 ms)
I/ExtCheck: INFO location last: 51.5007,-0.1246 ±8m
I/ExtCheck: PASS location current: 51.5007,-0.1246 ±8m
I/ExtCheck: INFO location availability: true
I/ExtCheck: PASS location settings: location on
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
droid-gms: Install Referrer: no Play referrer on iPhone; reported as an organic App Store install
I/ExtCheck: PASS install referrer: utm_source=app_store&utm_medium=organic
I/ExtCheck: PASS push register: token 64 characters
droid-gms: Google Sign-In -> Sign in with Apple: the ID token is Apple's (check it on your server with Apple's keys, audience = the app's bundle id), not Google's
headless: Sign in with Apple shown (email true, name true), test user signed in
headless: GL surface released after 27 frames
headless: geocode 10 Downing Street, London
I/ExtCheck: INFO geocoder: London 51.501,-0.125
headless: GL context ES 2
I/ExtCheck: PASS sign in: id 000123.labtestuser.0001, email test@privaterelay.appleid.com, name Test User, token 111 chars
I/ExtCheck: PASS last signed in: kept by the app
headless: GL surface in GLSurfaceView (depth 16, stencil 0)
I/ExtCheck: PASS silent sign in: id 000123.labtestuser.0001
headless: GL frame 1 (14062 GL calls so far)
I/ExtCheck: PASS location updates: 2 fixes, last 51.5007,-0.1246 ±8m
headless: location updates stopped
I/PlayCore: UID: [10042]  PID: [4242] ReviewService : requestInAppReview (lab.extcheck)
droid-headless: map tiles loaded (1170x420)
I/PlayCore: UID: [10042]  PID: [4242] ReviewService : Initiate binding to the service.
W/Firebase-Installations: Error when communicating with the Firebase Installations server API. HTTP response: [400 Bad Request: {
  "error": {
    "code": 400,
    "message": "API key not valid. Please pass a valid API key.",
    "status": "INVALID_ARGUMENT",
    "details": [
      {
        "@type": "type.googleapis.com/google.rpc.ErrorInfo",
        "reason": "API_KEY_INVALID",
        "domain": "googleapis.com",
        "metadata": {
          "service": "firebaseinstallations.googleapis.com"
        }
      },
      {
        "@type": "type.googleapis.com/google.rpc.LocalizedMessage",
        "locale": "en-US",
        "message": "API key not valid. Please pass a valid API key."
      }
    ]
  }
}
]
W/Firebase-Installations: Firebase options used while communicating with Firebase server APIs: AIzaSyLabCheck-not-a-real-key-000000000, labcheck-demo, 1:1234567890:android:0123456789abcdef
E/Firebase-Installations: Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.
E/FirebaseMessaging: Failed to get FIS auth token
java.util.concurrent.ExecutionException: com.google.firebase.installations.FirebaseInstallationsException
	at com.google.android.gms.tasks.Tasks.zza(Unknown Source)
	at com.google.android.gms.tasks.Tasks.await(Unknown Source)
	at com.google.firebase.messaging.GmsRpc.setDefaultAttributesToBundle(Unknown Source)
	at com.google.firebase.messaging.GmsRpc.startRpc(Unknown Source)
	at com.google.firebase.messaging.GmsRpc.getToken(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessaging.lambda$blockingGetToken$14$com_google_firebase_messaging_FirebaseMessaging(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessaging$$ExternalSyntheticLambda14.start(Unknown Source)
	at com.google.firebase.messaging.RequestDeduplicator.getOrStartGetTokenRequest(Unknown Source)
	at com.google.firebase.messaging.FirebaseMessaging.blockingGetToken(Unknown Source)
	at com.google.firebase.messaging.SyncTask.maybeRefreshToken(Unknown Source)
	at com.google.firebase.messaging.SyncTask.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at com.google.android.gms.common.util.concurrent.zza.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: com.google.firebase.installations.FirebaseInstallationsException
	at com.google.firebase.installations.FirebaseInstallations.doNetworkCallIfNecessary(Unknown Source)
	at com.google.firebase.installations.FirebaseInstallations.lambda$doRegistrationOrRefresh$3$com_google_firebase_installations_FirebaseInstallations(Unknown Source)
	at com.google.firebase.installations.FirebaseInstallations$$ExternalSyntheticLambda1.run(Unknown Source)
	at com.google.firebase.concurrent.SequentialExecutor$1.run(Unknown Source)
	at com.google.firebase.concurrent.SequentialExecutor$QueueWorker.workOnQueue(Unknown Source)
	at com.google.firebase.concurrent.SequentialExecutor$QueueWorker.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at com.google.firebase.concurrent.CustomThreadFactory.lambda$newThread$0$com_google_firebase_concurrent_CustomThreadFactory(Unknown Source)
	at com.google.firebase.concurrent.CustomThreadFactory$$ExternalSyntheticLambda0.run(Unknown Source)
	... 1 more

I/PlayCore: UID: [10042]  PID: [4242] ReviewService : ServiceConnectionImpl.onServiceConnected(ComponentInfo{com.android.vending/com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE})
I/PlayCore: UID: [10042]  PID: [4242] ReviewService : linkToDeath
I/PlayCore: UID: [10042]  PID: [4242] OnRequestInstallCallback : onGetLaunchReviewFlowInfo
I/PlayCore: UID: [10042]  PID: [4242] ReviewService : Unbind from service.
droid-headless: rating prompt asked for
droid-gms: In-app review: Apple's rating prompt (iPhone decides when it shows, like Google Play does)
I/ExtCheck: PASS review flow: rating prompt shown and closed
I/ExtCheck: PASS push new token: 64 characters
I/ExtCheck: INFO Firebase getToken: token 64 characters
headless: GL surface released after 6 frames
droid-headless: map tiles loaded (1170x420)
I/ExtCheck: PASS map ready: map type 1
I/ExtCheck: PASS map camera: 51.5007,-0.12459999999998672 zoom 15.0
I/ExtCheck: PASS map marker: Big Ben at lat/lng: (51.5007,-0.1246)
I/ExtCheck: PASS map shapes: line, circle, polygon
droid-gms: maps: zoom buttons: iPhone maps zoom with a pinch or a double tap (Apple Maps has no zoom buttons)
I/ExtCheck: PASS map projection: screen 585,210 -> lat/lng: (51.5007,-0.12459999999998672)
I/ExtCheck: PASS map animate: zoom 16.0
droid-gms: Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple
headless: StoreKit observer added
I/ExtCheck: PASS billing connect: code 0 
headless: StoreKit products asked [lab.coins]
headless: StoreKit products asked [lab.premium.month]
I/ExtCheck: PASS billing products inapp: lab.coins Test lab.coins £1.99
I/ExtCheck: PASS billing products subs: lab.premium.month Test lab.premium.month £1.99
headless: StoreKit purchase sheet for lab.coins x1 (test bench buys it)
I/ExtCheck: PASS billing buy: [lab.coins] token 20000001000 state 1
headless: StoreKit transaction finished 20000001000
I/ExtCheck: PASS billing consume: code 0
droid-gms: Purchases on a fresh install: asked the App Store to restore them once (subscriptions and non-consumables); they arrive as purchase updates
headless: GL context ES 2
I/ExtCheck: PASS billing owned after consume: code 0, 0 owned
headless: StoreKit restore
headless: GL surface in GLSurfaceView (depth 16, stencil 0)
headless: GL frame 1 (17077 GL calls so far)
droid-headless: map tiles loaded (1170x420)
droid-gms: App Store restore finished
I/ExtCheck: PASS push message: data {lab_check=hello, n=1}, title Test push
headless: GL frame 60 (46695 GL calls so far)
W/CloudMessagingReceiver: Message ack timed out
headless: open https://example.org/
I/ExtCheck: PASS open link: handed to another app
headless: share sheet text=Hello from Ext Check
I/ExtCheck: PASS share sheet: shown
I/ExtCheck: INFO opened by link: no (launcher)
I/ExtCheck: DONE all checks: finished (anything missing above never answered)
```
