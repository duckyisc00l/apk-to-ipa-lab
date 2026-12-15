SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 40 views measured
- one-view relayout: 0.08 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.siacs.conversations density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/conversations: fetching accounts from database in 87.60 ms
D/conversations: setup state: None[]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/conversations: creating incoming call channel with id incoming_calls_channel#0
D/conversations: ForegroundService: on, notification: 4194304
D/conversations: initializing database...
D/conversations: restoring accounts...
D/conversations: UnifiedPushDistributor has been disabled
D/conversations: restoring conversations...
D/conversations: finished restoring conversations in 4ms
D/conversations: starting file observer
D/conversations: restoring roster...
D/conversations: restoring messages...
droid-missing: bindService org.openintents.openpgp.IOpenPgpService2 org.sufficientlysecure.keychain
D/conversations: update unread count to 0
D/conversations: start merging phone contacts with roster
D/conversations: finished merging phone contacts
E/conversations: could not bind to OpenKeyChain
java.lang.Exception: bindService() returned false!
	at eu.siacs.conversations.services.XmppConnectionService.onCreate(Unknown Source)
	at lab.droid.Services$1.run(Services.java:29)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Services.get(Services.java:29)
	at lab.droid.Services$2.run(Services.java:41)
	at lab.droid.Droid.runOnMain(Droid.java:317)
	at lab.droid.Services.start(Services.java:40)
	at android.content.Context.startService(Context.java:229)
	at eu.siacs.conversations.ui.XmppActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:96)
	at android.app.Activity.performResume(Activity.java:102)
	at android.app.Activity.performCreate(Activity.java:89)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/conversations: ForegroundService: on, notification: 4194304
D/conversations: found 0 modified files on start up. total=0. (2ms)
D/conversations: finished restoring messages in 10ms
D/conversations: updated dynamic shortcuts
D/conversations: ForegroundService: off, notification: 0
E/ShortcutInfoCompatSaver: Failed to load saved values from file /tmp/wide/Conversations/out/headless/data/files/ShortcutInfoCompatSaver_share_targets/targets.xml. Old state removed, new added
java.io.FileNotFoundException: /tmp/wide/Conversations/out/headless/data/files/ShortcutInfoCompatSaver_share_targets/targets.xml (No such file or directory)
	at java.base/java.io.FileInputStream.open0(Native Method)
	at java.base/java.io.FileInputStream.open(FileInputStream.java:216)
	at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
	at androidx.sharetarget.ShareTargetXmlParser.loadFromXml(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

E/ShortcutInfoCompatSaver: Failed to write to file /tmp/wide/Conversations/out/headless/data/files/ShortcutInfoCompatSaver_share_targets/targets.xml
java.io.UnsupportedEncodingException: UTF_8
	at java.base/sun.nio.cs.StreamEncoder.forOutputStreamWriter(StreamEncoder.java:67)
	at java.base/java.io.OutputStreamWriter.<init>(OutputStreamWriter.java:99)
	at lab.droid.XmlWriter.setOutput(XmlWriter.java:21)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

E/ShortcutInfoCompatSaver: Failed to write to file /tmp/wide/Conversations/out/headless/data/files/ShortcutInfoCompatSaver_share_targets/targets.xml
java.io.UnsupportedEncodingException: UTF_8
	at java.base/sun.nio.cs.StreamEncoder.forOutputStreamWriter(StreamEncoder.java:67)
	at java.base/java.io.OutputStreamWriter.<init>(OutputStreamWriter.java:99)
	at lab.droid.XmlWriter.setOutput(XmlWriter.java:21)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

E/conversations: failed to initialize EmojiCompat
java.lang.RuntimeException: EmojiCompat font provider not available on this device.
	at androidx.work.WorkerKt$$ExternalSyntheticLambda2.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ProfileInstaller: Installing profile for eu.siacs.conversations
```
