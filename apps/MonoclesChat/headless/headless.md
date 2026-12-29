SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 3 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.MediaScannerConnection.scanFile()

## App errors (first line of each)
- droid-crash: Handler: java.lang.NullPointerException
- droid-crash: uncaught on pool-13-thread-1: java.lang.NullPointerException

## Exploring (taps on the app's screens)
- tap 'monocles chat' -> the screen changed
- tap 'Chats' -> nothing changed
- tap 'Calls' -> opened CallsActivity
- tap 'Stories' -> opened StoriesActivity
- tap 'Blogs' -> opened PostsActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 62 views measured
- one-view relayout: 0.05 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 11.2 ms, worst 25.5 ms over 5 taps
- frame rate after taps: 59.9 fps (1 of 450 frames dropped)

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
D/org.minidns.AbstractDnsClient: Dec 29, 2026 11:39:52 AM org.minidns.DnsClient addDnsServerLookupMechanism
FINE: Not adding AndroidUsingExec as it is not available.

D/org.minidns.AbstractDnsClient: Dec 29, 2026 11:39:52 AM org.minidns.DnsClient addDnsServerLookupMechanism
FINE: Not adding AndroidUsingReflection as it is not available.

D/org.minidns.AbstractDnsClient: Dec 29, 2026 11:39:52 AM org.minidns.DnsClient addDnsServerLookupMechanism
FINE: Not adding AndroidUsingExecLowPriority as it is not available.

I/ervices.MemorizingTrustManager: Dec 29, 2026 11:39:52 AM eu.siacs.conversations.services.MemorizingTrustManager loadAppKeyStore
INFO: getAppKeyStore(/tmp/wide/MonoclesChat/out/headless/data/app_KeyStore/KeyStore.bks) - file does not exist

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
I/FloatingActionButton: Setting a custom background is not supported.
D/monocles chat: ConversationsOverviewFragment.onStart()
D/monocles chat: ConversationsOverviewFragment.onResume()
droid: Conscrypt replaced by the platform TLS
I/Argon2KeyDerivation: HMAC key created in StrongBox
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: relocated 0 file paths from cache to internal storage
D/monocles chat: restoring accounts...
D/monocles chat: UnifiedPushDistributor has been disabled
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: restoring conversations...
D/monocles chat: finished restoring conversations in 0ms
droid-crash: Handler: java.lang.NullPointerException
	at java.base/java.util.Objects.requireNonNull(Objects.java:209)
	at java.base/java.util.Arrays$ArrayList.<init>(Arrays.java:4137)
	at java.base/java.util.Arrays.asList(Arrays.java:4122)
	at eu.siacs.conversations.services.AbstractQuickConversationsService.hasDeclaredReadContacts(Unknown Source)
	at eu.siacs.conversations.services.AbstractQuickConversationsService.isContactListIntegration(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.continueAfterDbInit(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.lambda$initializeDatabaseInBackground$26(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.$r8$lambda$xvoMmz1ChzmoPZw7U3agT_HCpRU(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService$$ExternalSyntheticLambda6.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:78)

D/monocles chat: restoring roster...
D/monocles chat: restoring messages...
D/monocles chat: update unread count to 0
droid-crash: uncaught on pool-13-thread-1: java.lang.NullPointerException
	at java.base/java.util.Objects.requireNonNull(Objects.java:209)
	at java.base/java.util.Arrays$ArrayList.<init>(Arrays.java:4137)
	at java.base/java.util.Arrays.asList(Arrays.java:4122)
	at eu.siacs.conversations.services.AbstractQuickConversationsService.hasDeclaredReadContacts(Unknown Source)
	at eu.siacs.conversations.services.AbstractQuickConversationsService.isContactListIntegration(Unknown Source)
	at eu.siacs.conversations.android.JabberIdContact.load(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.lambda$loadPhoneContacts$45(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService.$r8$lambda$RKuPvsoYCpqoasgFfMI9rEGjkdg(Unknown Source)
	at eu.siacs.conversations.services.XmppConnectionService$$ExternalSyntheticLambda26.run(Unknown Source)
	at eu.siacs.conversations.utils.SerialSingleThreadExecutor$Runner.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/monocles chat: finished restoring messages in 1ms
D/monocles chat: restoring stories...
I/SQLiteConnection: Database keying operation returned:0
D/monocles chat: restored 0 stories from database
D/monocles chat: cleared the image disk cache
E/monocles chat: failed to initialize EmojiCompat
java.lang.RuntimeException: EmojiCompat font provider not available on this device.
	at androidx.media3.common.util.Util$$ExternalSyntheticLambda2.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ProfileInstaller: Installing profile for de.monocles.chat
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/monocles chat: action: null
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
I/FloatingActionButton: Setting a custom background is not supported.
D/monocles chat: ConversationsOverviewFragment.onStart()
D/monocles chat: ConversationsOverviewFragment.onResume()
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/monocles chat: action: null
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
I/FloatingActionButton: Setting a custom background is not supported.
D/monocles chat: ConversationsOverviewFragment.onStart()
D/monocles chat: ConversationsOverviewFragment.onResume()
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/monocles chat: action: null
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
I/FloatingActionButton: Setting a custom background is not supported.
D/monocles chat: ConversationsOverviewFragment.onStart()
D/monocles chat: ConversationsOverviewFragment.onResume()
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: app switched into background
D/monocles chat: looking for and sending scheduled messages
D/monocles chat: could not acquire WakeLock. PowerManager was null
```
