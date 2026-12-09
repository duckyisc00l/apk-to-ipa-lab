SUMMARY: PASS

## Steps
- `wait 4000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `wait 8000` -> ok
- `shot 02-main` -> saved 02-main.png
- `dump 02-main` -> saved 02-main.tree.txt
- `wait 5000` -> ok
- `shot 03-later` -> saved 03-later.png
- `dump 03-later` -> saved 03-later.tree.txt

## Missing Android features hit
- android.app.ActivityManager.getHistoricalProcessExitReasons()
- android.app.NotificationChannelGroup.setDescription()
- android.app.NotificationManager.createNotificationChannelGroups()
- android.os.ext.SdkExtensions.getExtensionVersion()
- android.view.View.setDefaultFocusHighlightEnabled()
- android.view.View.setKeyboardNavigationCluster()
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()
- android.provider.Settings$Global.getFloat()
- android.graphics.Paint.setFontVariationSettings()
- android.app.Notification$Builder.setTicker()
- android.app.Notification$Builder.setContentInfo()
- android.app.Notification$Action$Builder.<init>
- android.app.Notification$Action$Builder.setAllowGeneratedReplies()
- android.app.Notification$Action$Builder.setSemanticAction()
- android.app.Notification$Action$Builder.setContextual()
- android.app.Notification$Action$Builder.setAuthenticationRequired()
- android.app.Notification$Action$Builder.addExtras()
- android.app.Notification$Builder.setSortKey()
- android.app.Notification$Builder.setPublicVersion()
- android.app.Notification$Builder.setSound()
- android.app.Notification$Builder.setRemoteInputHistory()
- android.app.Notification$Builder.setBadgeIconType()
- android.app.Notification$Builder.setSettingsText()
- android.app.Notification$Builder.setShortcutId()
- android.app.Notification$Builder.setGroupAlertBehavior()
- android.app.Notification$Builder.setAllowSystemGeneratedContextualActions()
- android.app.Notification$Builder.setBubbleMetadata()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.danoeh.antennapod density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/UserPreferences: Creating new instance of UserPreferences
D/UserPreferences: .nomedia file created
droid: Conscrypt replaced by the platform TLS
droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()
D/SleepTimerPreferences: Creating new instance of SleepTimerPreferences
droid-missing: android.app.NotificationChannelGroup.setDescription()
droid-missing: android.app.NotificationManager.createNotificationChannelGroups()
D/UserPreferences: User data folder not writable or not set. Trying default.
droid-missing: android.os.ext.SdkExtensions.getExtensionVersion()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4Job ID 0
droid-missing: android.view.View.setDefaultFocusHighlightEnabled()
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
droid-missing: android.view.View.setKeyboardNavigationCluster()
D/WM-SystemJobScheduler: Scheduling work ID 22e06ecc-d160-4835-a267-38d2a727b809Job ID 1
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/WM-SystemJobScheduler: Scheduling work ID afdd6983-893c-42bd-b7fa-c84041e2584aJob ID 2
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>
droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()
droid-missing: android.provider.Settings$Global.getFloat()
D/DBReader: Extracting Feedlist
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/ExternalPlayerFragment: Loading media info
D/MainActivity: handleNavIntent()
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4, generation=0)
droid-missing: android.graphics.Paint.setFontVariationSettings()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=afdd6983-893c-42bd-b7fa-c84041e2584a, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=afdd6983-893c-42bd-b7fa-c84041e2584a, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
droid-missing: android.app.Notification$Builder.setTicker()
droid-missing: android.app.Notification$Builder.setContentInfo()
droid-missing: android.app.Notification$Action$Builder.<init>
droid-missing: android.app.Notification$Action$Builder.setAllowGeneratedReplies()
droid-missing: android.app.Notification$Action$Builder.setSemanticAction()
droid-missing: android.app.Notification$Action$Builder.setContextual()
droid-missing: android.app.Notification$Action$Builder.setAuthenticationRequired()
droid-missing: android.app.Notification$Action$Builder.addExtras()
droid-missing: android.app.Notification$Builder.setSortKey()
droid-missing: android.app.Notification$Builder.setPublicVersion()
droid-missing: android.app.Notification$Builder.setSound()
droid-missing: android.app.Notification$Builder.setRemoteInputHistory()
droid-missing: android.app.Notification$Builder.setBadgeIconType()
droid-missing: android.app.Notification$Builder.setSettingsText()
droid-missing: android.app.Notification$Builder.setShortcutId()
droid-missing: android.app.Notification$Builder.setGroupAlertBehavior()
droid-missing: android.app.Notification$Builder.setAllowSystemGeneratedContextualActions()
droid-missing: android.app.Notification$Builder.setBubbleMetadata()
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=afdd6983-893c-42bd-b7fa-c84041e2584a, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor cancelling 22e06ecc-d160-4835-a267-38d2a727b809
D/WM-Processor: WorkerWrapper could not be found for 22e06ecc-d160-4835-a267-38d2a727b809
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
D/WM-SystemJobScheduler: Scheduling work ID afdd6983-893c-42bd-b7fa-c84041e2584aJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID c0787b75-5a30-4011-8f1e-c0614b133526Job ID 3
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/WM-Processor: Processor afdd6983-893c-42bd-b7fa-c84041e2584a executed; reschedule = false
D/WM-SystemJobService: afdd6983-893c-42bd-b7fa-c84041e2584a executed on JobScheduler
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c0787b75-5a30-4011-8f1e-c0614b133526, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
D/WM-SystemJobScheduler: Scheduling work ID 9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4Job ID 0
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c0787b75-5a30-4011-8f1e-c0614b133526, generation=0)
D/WM-Processor: Processor 9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4 executed; reschedule = false
D/WM-SystemJobService: 9f1bdffd-e258-4b00-a4b0-c7aa146d2fa4 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c0787b75-5a30-4011-8f1e-c0614b133526, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor c0787b75-5a30-4011-8f1e-c0614b133526 executed; reschedule = false
D/WM-SystemJobService: c0787b75-5a30-4011-8f1e-c0614b133526 executed on JobScheduler
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
