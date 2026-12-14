SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.NotificationChannelGroup.setDescription()
- android.app.NotificationManager.createNotificationChannelGroups()
- android.os.ext.SdkExtensions.getExtensionVersion()
- android.app.ActivityManager.getHistoricalProcessExitReasons()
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
D/SleepTimerPreferences: Creating new instance of SleepTimerPreferences
droid-missing: android.app.NotificationChannelGroup.setDescription()
droid-missing: android.app.NotificationManager.createNotificationChannelGroups()
D/UserPreferences: User data folder not writable or not set. Trying default.
droid-missing: android.os.ext.SdkExtensions.getExtensionVersion()
droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.View.setDefaultFocusHighlightEnabled()
D/WM-SystemJobScheduler: Scheduling work ID 350b911b-0de0-472d-b359-679f5f104dc8Job ID 0
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
droid-missing: android.view.View.setKeyboardNavigationCluster()
D/WM-SystemJobScheduler: Scheduling work ID c75f9265-5a78-45d7-bf4e-0b60aa0c519cJob ID 1
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/WM-SystemJobScheduler: Scheduling work ID d0823124-c017-41dc-98fe-c62ac756d0f8Job ID 2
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
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=350b911b-0de0-472d-b359-679f5f104dc8, generation=0)
D/DBReader: Extracting Feedlist
droid-missing: android.graphics.Paint.setFontVariationSettings()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d0823124-c017-41dc-98fe-c62ac756d0f8, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=350b911b-0de0-472d-b359-679f5f104dc8, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d0823124-c017-41dc-98fe-c62ac756d0f8, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d0823124-c017-41dc-98fe-c62ac756d0f8, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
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
D/WM-Processor: Processor cancelling c75f9265-5a78-45d7-bf4e-0b60aa0c519c
D/WM-Processor: WorkerWrapper could not be found for c75f9265-5a78-45d7-bf4e-0b60aa0c519c
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
D/WM-Processor: Processor d0823124-c017-41dc-98fe-c62ac756d0f8 executed; reschedule = false
D/WM-SystemJobService: d0823124-c017-41dc-98fe-c62ac756d0f8 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID d0823124-c017-41dc-98fe-c62ac756d0f8Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 05a6157c-aa17-4c2b-a103-68d1038aeca6Job ID 3
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=05a6157c-aa17-4c2b-a103-68d1038aeca6, generation=0)
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=350b911b-0de0-472d-b359-679f5f104dc8, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=05a6157c-aa17-4c2b-a103-68d1038aeca6, generation=0)
D/WM-Processor: Processor 350b911b-0de0-472d-b359-679f5f104dc8 executed; reschedule = false
D/WM-SystemJobService: 350b911b-0de0-472d-b359-679f5f104dc8 executed on JobScheduler
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-SystemJobScheduler: Scheduling work ID 350b911b-0de0-472d-b359-679f5f104dc8Job ID 0
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=05a6157c-aa17-4c2b-a103-68d1038aeca6, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 05a6157c-aa17-4c2b-a103-68d1038aeca6 executed; reschedule = false
D/WM-SystemJobService: 05a6157c-aa17-4c2b-a103-68d1038aeca6 executed on JobScheduler
I/WM-GreedyScheduler: Ignoring schedule request in non-main process
I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
