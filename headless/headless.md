SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to Session 👋' -> nothing changed
- tap 'Session is engineered to' -> nothing changed
- tap 'You don't even need a phone' -> nothing changed
- tap 'free, and anonymous 👇' -> nothing changed
- tap 'By using this service, you agr' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 13 views measured
- one-view relayout: 0.13 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 33.6 ms over 5 taps
- frame rate after taps: 59.9 fps (1 of 450 frames dropped)

## Notes (system actions)
- StoreKit observer added
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start network.loki.messenger density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
I/PartAndBlobProvider: onCreate()
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
I/ApplicationContext: Installed Conscrypt provider: 15
I/org.webrtc.Logging: NativeLibrary: Loading native library: jingle_peerconnection_so
I/org.webrtc.Logging: NativeLibrary: Loading library: jingle_peerconnection_so
I/org.webrtc.Logging: PeerConnectionFactory: PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/ScreenLockActionBarActivity: ScreenLockActionBarActivity.onCreate(null)
D/LoginStateRepository: Loaded initial state: null
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/ScreenLockActionBarActivity: routeApplicationState() - STATE_WELCOME_SCREEN
V/NetworkConnectivity: Network become available
D/DatabaseMigrationManager: Starting migration step: Migrate cipher settings
I/DatabaseMigrationManager: No database to migrate
D/DatabaseMigrationManager: Completed migration step: Migrate cipher settings, time taken = 2ms
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/KeyCachingService: onCreate()
D/KeyCachingService: onStartCommand, null
I/ApplicationContext: App is now visible.
D/CurrentActivityObserver: Current activity set to: LandingActivity
V/GroupPollerHandler: Network available: true, hasLogin: false
I/ScreenLockActionBarActivity: ScreenLockActionBarActivity.onDestroy()
D/LockManager: Wifi Activity Policy: -1
D/Loki: flipping network available to true
D/FirebaseTokenFetcher: Fetching Firebase token
W/SubscriptionCoordinator: Initialised subscription manager: org.thoughtcrime.securesms.pro.subscription.PlayStoreSubscriptionManager@177c41d7
W/DatabaseMigrationManager: Already completed or in progress
D/SnodeClock: Resync throttled (last sync 2s ago)
I/SQLiteConnection: Database keying operation returned:0
droid-gms: Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple
headless: StoreKit observer added
D/ProSubscription: onBillingSetupFinished with Response Code: OK, Debug Message: 
I/SQLiteConnection: Database keying operation returned:0
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
D/FirebaseTokenFetcher: New FCM token: 1abpu...
D/FirebasePushNotificationService: New FCM token
D/FirebaseTokenFetcher: New FCM token: 1abpu...
D/ProfileInstaller: Installing profile for network.loki.messenger
```
