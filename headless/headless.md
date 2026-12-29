SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.MediaScannerConnection.scanFile()
- bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain

## Exploring (taps on the app's screens)
- tap 'Welcome to monocles chat' -> nothing changed
- tap 'How the XMPP network works' -> nothing changed
- tap 'username@monocles.eu' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Set preferences' -> nothing changed
- tap 'Typing notifications' -> nothing changed
- tap 'Explain: Typing notifications' -> opened a dialog
- tap 'Last seen' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 53 views measured
- one-view relayout: 0.10 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 8.5 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.monocles.chat density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/monocles chat: action: null
D/monocles chat: creating incoming call channel with id incoming_calls_channel#0
W/monocles chat: unable to build filtered CA store, using platform default
java.security.KeyStoreException: system CA store is empty
	at eu.siacs.conversations.crypto.TrustManagers.getFilteredKeyStore(Unknown Source)
	at eu.siacs.conversations.crypto.TrustManagers.createDefaultTrustManager(Unknown Source)
	at eu.siacs.conversations.http.HttpConnectionManager.okHttpClient(Unknown Source)
	at eu.siacs.conversations.services.ChannelDiscoveryService.initializeMuclumbusService(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$2.run(Services.java:41)
	at lab.droid.Droid.runOnMain(Droid.java:387)
	at lab.droid.Services.start(Services.java:40)
	at android.content.Context.startService(Context.java:229)
	at eu.siacs.conversations.ui.XmppActivity.connectToBackend(Unknown Source)
	at eu.siacs.conversations.ui.XmppActivity.onStart(Unknown Source)
	at eu.siacs.conversations.ui.ConversationsActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:118)
	at android.app.Activity.performResume(Activity.java:124)
	at android.app.Activity.performCreate(Activity.java:111)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/monocles chat: ForegroundService: on, notification: 4194304
droid: Conscrypt replaced by the platform TLS
D/org.minidns.AbstractDnsClient: Dec 29, 2026 10:37:34 AM org.minidns.DnsClient addDnsServerLookupMechanism
FINE: Not adding AndroidUsingExec as it is not available.

D/org.minidns.AbstractDnsClient: Dec 29, 2026 10:37:34 AM org.minidns.DnsClient addDnsServerLookupMechanism
FINE: Not adding AndroidUsingReflection as it is not available.

D/org.minidns.AbstractDnsClient: Dec 29, 2026 10:37:34 AM org.minidns.DnsClient addDnsServerLookupMechanism
FINE: Not adding AndroidUsingExecLowPriority as it is not available.

I/ervices.MemorizingTrustManager: Dec 29, 2026 10:37:34 AM eu.siacs.conversations.services.MemorizingTrustManager loadAppKeyStore
INFO: getAppKeyStore(/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_KeyStore/KeyStore.bks) - file does not exist

W/monocles chat: unable to build filtered CA store, using platform default
java.security.KeyStoreException: system CA store is empty
	at eu.siacs.conversations.crypto.TrustManagers.getFilteredKeyStore(Unknown Source)
	at eu.siacs.conversations.crypto.TrustManagers.createDefaultTrustManager(Unknown Source)
	at eu.siacs.conversations.services.MemorizingTrustManager.<init>(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.updateMemorizingTrustManager(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$2.run(Services.java:41)
	at lab.droid.Droid.runOnMain(Droid.java:387)
	at lab.droid.Services.start(Services.java:40)
	at android.content.Context.startService(Context.java:229)
	at eu.siacs.conversations.ui.XmppActivity.connectToBackend(Unknown Source)
	at eu.siacs.conversations.ui.XmppActivity.onStart(Unknown Source)
	at eu.siacs.conversations.ui.ConversationsActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:118)
	at android.app.Activity.performResume(Activity.java:124)
	at android.app.Activity.performCreate(Activity.java:111)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/monocles chat: starting database initialization in background...
droid-missing: android.media.MediaScannerConnection.scanFile()
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
droid: Conscrypt replaced by the platform TLS
I/FloatingActionButton: Setting a custom background is not supported.
I/Argon2KeyDerivation: HMAC key created in StrongBox
D/monocles chat: ConversationsOverviewFragment.onStart()
D/monocles chat: ConversationsOverviewFragment.onResume()
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: relocated 0 file paths from cache to internal storage
D/monocles chat: restoring accounts...
D/monocles chat: UnifiedPushDistributor has been disabled
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: restoring conversations...
D/monocles chat: finished restoring conversations in 1ms
D/monocles chat: restoring roster...
D/monocles chat: restoring messages...
D/monocles chat: update unread count to 0
D/monocles chat: starting file observer
D/monocles chat: start merging phone contacts with roster
D/monocles chat: finished merging phone contacts
droid-missing: bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain
E/monocles chat: could not bind to OpenKeyChain
java.lang.Exception: bindService() returned false!
	at eu.siacs.conversations.services.XmppConnectionService.continueAfterDbInit(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.lambda$initializeDatabaseInBackground$26(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.$r8$lambda$xvoMmz1ChzmoPZw7U3agT_HCpRU(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService$$ExternalSyntheticLambda6.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:78)

D/monocles chat: finished restoring messages in 2ms
D/monocles chat: restoring stories...
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: ForegroundService: on, notification: 4194304
D/monocles chat: ForegroundService: off, notification: 0
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: restored 0 stories from database
D/monocles chat: updated dynamic shortcuts
D/monocles chat: found 0 changed files on start up. total=0. (6ms)
D/monocles chat: app switched into foreground
D/monocles chat: cleared the image disk cache
D/monocles chat: preference 'recordings_migrated_to_internal' has changed
D/monocles chat: preference 'glide_disk_cache_purged_v2' has changed
D/monocles chat: preference 'last_activity_timestamp' has changed
D/monocles chat: app switched into background
D/monocles chat: preference 'pstn_gateways' has changed
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID a1f05e24-d381-4dd1-899a-87e9c7f48a38 (eu.siacs.conversations.worker.MediaEncryptionWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for a1f05e24-d381-4dd1-899a-87e9c7f48a38
D/WM-ConstraintTracker: BatteryNotLowTracker: initial state = true
D/WM-BrdcstRcvrCnstrntTrc: BatteryNotLowTracker: registering receiver
D/WM-ConstraintTracker: BatteryNotLowTracker: initial state = true
D/WM-BrdcstRcvrCnstrntTrc: BatteryNotLowTracker: registering receiver
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=a1f05e24-d381-4dd1-899a-87e9c7f48a38, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a1f05e24-d381-4dd1-899a-87e9c7f48a38, generation=0)
D/monocles chat: looking for and sending scheduled messages
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a1f05e24-d381-4dd1-899a-87e9c7f48a38, generation=0)
D/WM-WorkerWrapper: Starting work for eu.siacs.conversations.worker.MediaEncryptionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=a1f05e24-d381-4dd1-899a-87e9c7f48a38, generation=0) is already enqueued for processing
E/SVGAndroidRenderer: Fill reference '#paint0_linear' not found
E/SVGAndroidRenderer: Fill reference '#paint1_linear' not found
droid: Conscrypt replaced by the platform TLS
E/SVGAndroidRenderer: Fill reference '#SVGID_1_' not found
E/SVGAndroidRenderer: Fill reference '#SVGID_2_' not found
D/monocles chat: app switched into foreground
E/SVGAndroidRenderer: Marker reference '#Arrow1Mstart' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mend' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mstart-2' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mend-9' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mstart-2-6' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mend-9-2' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mstart-2-1' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mend-9-4' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mstart-2-6-1' not found
E/SVGAndroidRenderer: Marker reference '#Arrow1Mend-9-2-6' not found
D/monocles chat: created media encryption keyset
D/monocles chat: encrypted 0 stored attachments in 10.10 μs
E/monocles chat: failed to initialize EmojiCompat
java.lang.RuntimeException: EmojiCompat font provider not available on this device.
	at androidx.media3.common.util.Util$$ExternalSyntheticLambda2.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=a1f05e24-d381-4dd1-899a-87e9c7f48a38, class=eu.siacs.conversations.worker.MediaEncryptionWorker, tags={ eu.siacs.conversations.worker.MediaEncryptionWorker } ]
D/WM-Processor: Processor a1f05e24-d381-4dd1-899a-87e9c7f48a38 executed; reschedule = false
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=a1f05e24-d381-4dd1-899a-87e9c7f48a38, generation=0)
D/WM-GreedyScheduler: Cancelling work ID a1f05e24-d381-4dd1-899a-87e9c7f48a38
D/WM-SystemJobService: a1f05e24-d381-4dd1-899a-87e9c7f48a38 executed on JobScheduler
D/WM-BrdcstRcvrCnstrntTrc: BatteryNotLowTracker: unregistering receiver
D/WM-BrdcstRcvrCnstrntTrc: BatteryNotLowTracker: unregistering receiver
D/ProfileInstaller: Installing profile for de.monocles.chat
D/monocles chat: preference 'load_providers_list_external' has changed
D/monocles chat: preference 'allow_screenshots' has changed
D/monocles chat: preference 'show_link_previews' has changed
D/monocles chat: preference 'show_maps_inside' has changed
D/monocles chat: preference 'chat_states' has changed
D/monocles chat: preference 'confirm_messages' has changed
D/monocles chat: preference 'last_activity' has changed
D/monocles chat: preference 'btbv' has changed
D/monocles chat: preference 'enforce_dane' has changed
D/monocles chat: preference 'require_tls_v1_3' has changed
D/monocles chat: preference 'require_pq_tls' has changed
D/monocles chat: preference 'default_store_media_securely' has changed
D/monocles chat: preference 'send_crash_reports' has changed
D/monocles chat: STRING value Typing notifications
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
