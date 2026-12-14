SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.iconcheck (IconCheck)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.iconcheck: 42171
launched (try 1)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:15: droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()   [x2 similar]
sim-console.log:20: droid-missing: android.app.NotificationChannelGroup.setDescription()   [x2 similar]
sim-console.log:21: droid-missing: android.app.NotificationManager.createNotificationChannelGroups()   [x2 similar]
sim-console.log:23: droid-missing: android.os.ext.SdkExtensions.getExtensionVersion()   [x2 similar]
sim-console.log:25: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:26: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:29: droid-missing: android.view.View.setDefaultFocusHighlightEnabled()   [x2 similar]
sim-console.log:50: droid-missing: android.view.View.setKeyboardNavigationCluster()   [x2 similar]
sim-console.log:74: perf: main thread busy 737 ms, at: UIImage.$m$imageWithContentsOfFile$ < UIImage.getImageWithContentsOfFile < UIImage.getImage:659 < IosBackend.image:160 < IosBackend.imageSize:164 < Drawables.fromEntry:45 < Drawables.from:30 < Resources.getDrawable:59 < Context.getDrawable:33 < ResourceManagerInternal.e < ResourceManagerInternal.getDrawable < ExceptionsKt.getDrawable < TintTypedArray.getDrawable    [x2 similar]
sim-console.log:81: droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>   [x2 similar]
sim-console.log:82: droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()   [x2 similar]
sim-console.log:84: droid-missing: android.provider.Settings$Global.getFloat()   [x2 similar]
sim-console.log:128: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:155: droid-missing: android.graphics.Paint.setFontVariationSettings()   [x2 similar]
sim-console.log:164: droid-missing: android.app.Notification$Builder.setTicker()   [x2 similar]
sim-console.log:165: droid-missing: android.app.Notification$Builder.setContentInfo()   [x2 similar]
sim-console.log:166: droid-missing: android.app.Notification$Action$Builder.<init>   [x2 similar]
sim-console.log:167: droid-missing: android.app.Notification$Action$Builder.setAllowGeneratedReplies()   [x2 similar]
sim-console.log:168: droid-missing: android.app.Notification$Action$Builder.setSemanticAction()   [x2 similar]
sim-console.log:169: droid-missing: android.app.Notification$Action$Builder.setContextual()   [x2 similar]
sim-console.log:170: droid-missing: android.app.Notification$Action$Builder.setAuthenticationRequired()   [x2 similar]
sim-console.log:171: droid-missing: android.app.Notification$Action$Builder.addExtras()   [x2 similar]
sim-console.log:172: droid-missing: android.app.Notification$Builder.setSortKey()   [x2 similar]
... and 15 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a02b7 -> dots_vertical.png
perf: image AppCompatImageView#7f0a006e -> ic_curved_arrow.png
perf: image AppCompatImageView#7f0a006d -> ic_curved_arrow.png
perf: image AppCompatImageView#7f0a0222 -> ic_launcher_background.png
perf: image AppCompatImageView#7f0a00f9 -> ic_cancel.png
perf: image AppCompatImageView#ffffffff -> ic_arrow_right_white.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageView#ffffffff -> ic_settings.png
perf: main thread busy 737 ms, at: UIImage.$m$imageWithContentsOfFile$ < UIImage.getImageWithContentsOfFile < UIImage.getImage:659 < IosBackend.image:160 < IosBackend.imageSize:164 < Drawables.fromEntry:45 < Drawables.from:30 < Resources.getDrawable:59 < Context.getDrawable:33 < ResourceManagerInternal.e < ResourceManagerInternal.getDrawable < ExceptionsKt.getDrawable < TintTypedArray.getDrawable < Toolbar.<init> < MaterialToolbar.<init> < MaterialToolbar.<init> < Constructor.internalNewInstance < Constructor.newInstance:481 < LayoutInflater.createView:258 < LayoutInflater.createViewFromTag:221 < LayoutInflater.lab$childTimed:133 < LayoutInflater.lab$children:121 < LayoutInflater.lab$childTimed:135 < LayoutInflater.lab$children:121 < LayoutInflater.lab$inflate:103 < LayoutInflater.inflate0:86 < LayoutInflater.inflate:74 < AudioPlayerFragment.onCreateView
perf: image AppCompatImageButton#ffffffff -> ic_arrow_down.png
perf: image PlayButton#7f0a00bc -> ic_play_48dp.png
perf: image AppCompatImageButton#7f0a00c2 -> ic_fast_rewind.png
perf: image AppCompatImageButton#7f0a00be -> ic_playback_speed.png
perf: image AppCompatImageButton#7f0a00b6 -> ic_fast_forward.png
perf: image AppCompatImageButton#7f0a00c6 -> ic_skip_48dp.png
perf: image PlayButton#7f0a00bc -> ic_play_48dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image image -> ic_search.png
perf: main thread busy 1462 ms, at: UIView.$m$super$setFrame$ < UIView.setFrame < INode.onFrame:43 < Node.setFrame:38 < View.lab$pushFrame:500 < View.layout:488 < Toolbar.onLayout < MaterialToolbar.onLayout < View.layout:491 < LinearLayout.onLayout:216 < AppBarLayout.onLayout < View.layout:491 < LinearLayout.onLayout:216 < View.layout:491 < FrameLayout.onLayout:87 < View.layout:491 < CoordinatorLayout.onLayoutChild < CoordinatorLayout.onLayout < View.layout:491 < DrawerLayout.onLayout < View.layout:491 < LinearLayout.onLayout:216 < View.layout:491 < FrameLayout.onLayout:87 < View.layout:491 < FrameLayout.onLayout:87 < View.layout:491 < FrameLayout.onLayout:87
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_home.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_inbox.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_feed.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_download.png
## last lines of the app's output
2026-12-14 16:55:14.924 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setRemoteInputHistory()
2026-12-14 16:55:14.925 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setBadgeIconType()
2026-12-14 16:55:14.926 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setSettingsText()
2026-12-14 16:55:14.928 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setShortcutId()
2026-12-14 16:55:14.929 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setGroupAlertBehavior()
2026-12-14 16:55:14.931 IconCheck[42171:112142] D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
2026-12-14 16:55:14.932 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setAllowSystemGeneratedContextualActions()
2026-12-14 16:55:14.933 IconCheck[42171:115503] droid-missing: android.app.Notification$Builder.setBubbleMetadata()
2026-12-14 16:55:14.935 IconCheck[42171:115503] D/DBReader: Extracting Feedlist
2026-12-14 16:55:14.936 IconCheck[42171:115507] D/ProfileInstaller: Installing profile for de.danoeh.antennapod
2026-12-14 16:55:14.937 IconCheck[42171:115503] D/AutoDownloadManager: autodownloadUndownloadedItems
2026-12-14 16:55:14.951 IconCheck[42171:114166] D/WM-Processor: Processor cancelling 41def2ac-626a-42ba-a44b-3b6ed649011e
2026-12-14 16:55:14.952 IconCheck[42171:114166] D/WM-Processor: WorkerWrapper could not be found for 41def2ac-626a-42ba-a44b-3b6ed649011e
2026-12-14 16:55:14.952 IconCheck[42171:114166] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:14.960 IconCheck[42171:112142] perf: stall 59 ms = app code (taps, posts) 32 ms (inflating 0 ms, 0 layouts), frame pass 25 ms (measure+layout 25 ms), drawing 4 ms (56 views), other 0 ms
2026-12-14 16:55:14.967 IconCheck[42171:114166] D/WM-SystemJobScheduler: Scheduling work ID 19c43090-c58d-4980-9ed5-9309ab6fa5cdJob ID 3
2026-12-14 16:55:14.969 IconCheck[42171:114166] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:14.972 IconCheck[42171:114166] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=caf27d74-86ab-47f2-9a44-50b1c044a402, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
2026-12-14 16:55:14.973 IconCheck[42171:114166] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=24ff9484-180f-4de9-97ba-9f3c16f92673, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
2026-12-14 16:55:15.706 IconCheck[42171:112142] perf: stall 746 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 746 ms
2026-12-14 16:55:15.707 IconCheck[42171:112142] D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=19c43090-c58d-4980-9ed5-9309ab6fa5cd, generation=0)
2026-12-14 16:55:15.707 IconCheck[42171:112142] D/WM-Processor: Processor caf27d74-86ab-47f2-9a44-50b1c044a402 executed; reschedule = false
2026-12-14 16:55:15.708 IconCheck[42171:112142] D/WM-SystemJobService: caf27d74-86ab-47f2-9a44-50b1c044a402 executed on JobScheduler
2026-12-14 16:55:15.708 IconCheck[42171:112142] D/WM-Processor: Processor 24ff9484-180f-4de9-97ba-9f3c16f92673 executed; reschedule = false
2026-12-14 16:55:15.709 IconCheck[42171:112142] D/WM-SystemJobService: 24ff9484-180f-4de9-97ba-9f3c16f92673 executed on JobScheduler
2026-12-14 16:55:15.711 IconCheck[42171:113838] D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=19c43090-c58d-4980-9ed5-9309ab6fa5cd, generation=0)
2026-12-14 16:55:15.712 IconCheck[42171:113838] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:15.717 IconCheck[42171:113838] D/WM-SystemJobScheduler: Scheduling work ID caf27d74-86ab-47f2-9a44-50b1c044a402Job ID 2
2026-12-14 16:55:15.719 IconCheck[42171:113838] D/WM-SystemJobScheduler: Scheduling work ID 24ff9484-180f-4de9-97ba-9f3c16f92673Job ID 0
2026-12-14 16:55:15.720 IconCheck[42171:113838] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:15.720 IconCheck[42171:113838] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:15.723 IconCheck[42171:113838] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:15.725 IconCheck[42171:112142] D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
2026-12-14 16:55:15.730 IconCheck[42171:113838] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=19c43090-c58d-4980-9ed5-9309ab6fa5cd, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
2026-12-14 16:55:15.732 IconCheck[42171:112142] D/WM-Processor: Processor 19c43090-c58d-4980-9ed5-9309ab6fa5cd executed; reschedule = false
2026-12-14 16:55:15.733 IconCheck[42171:112142] D/WM-SystemJobService: 19c43090-c58d-4980-9ed5-9309ab6fa5cd executed on JobScheduler
2026-12-14 16:55:15.734 IconCheck[42171:113838] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:15.737 IconCheck[42171:113838] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:15.902 IconCheck[42171:112142] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 746.6 ms, runtime work 25441 us avg, 25441 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 1862.7 ms, work max 813277 us
2026-12-14 16:56:02.734 IconCheck[42171:113846] perf: warmed fallback fonts in 62489 ms (background), each ms: 62121 156 37 11 10 34 3 0 1 12 10 5 4 4 4 3 63 3
## app's system log (last lines, full in sim-applog.log)
2026-12-14 16:55:15.706 Df IconCheck[42171:1b60e] perf: stall 746 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 746 ms
2026-12-14 16:55:15.707 Df IconCheck[42171:1b60e] D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=19c43090-c58d-4980-9ed5-9309ab6fa5cd, generation=0)
2026-12-14 16:55:15.707 Df IconCheck[42171:1b60e] D/WM-Processor: Processor caf27d74-86ab-47f2-9a44-50b1c044a402 executed; reschedule = false
2026-12-14 16:55:15.708 Df IconCheck[42171:1b60e] D/WM-SystemJobService: caf27d74-86ab-47f2-9a44-50b1c044a402 executed on JobScheduler
2026-12-14 16:55:15.708 Df IconCheck[42171:1b60e] D/WM-Processor: Processor 24ff9484-180f-4de9-97ba-9f3c16f92673 executed; reschedule = false
2026-12-14 16:55:15.709 Df IconCheck[42171:1b60e] D/WM-SystemJobService: 24ff9484-180f-4de9-97ba-9f3c16f92673 executed on JobScheduler
2026-12-14 16:55:15.711 Df IconCheck[42171:1bcae] D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=19c43090-c58d-4980-9ed5-9309ab6fa5cd, generation=0)
2026-12-14 16:55:15.712 Df IconCheck[42171:1bcae] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:15.717 Df IconCheck[42171:1bcae] D/WM-SystemJobScheduler: Scheduling work ID caf27d74-86ab-47f2-9a44-50b1c044a402Job ID 2
2026-12-14 16:55:15.719 Df IconCheck[42171:1bcae] D/WM-SystemJobScheduler: Scheduling work ID 24ff9484-180f-4de9-97ba-9f3c16f92673Job ID 0
2026-12-14 16:55:15.719 Df IconCheck[42171:1bcae] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:15.720 Df IconCheck[42171:1bcae] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:15.723 Df IconCheck[42171:1bcae] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:15.725 Df IconCheck[42171:1b60e] D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
2026-12-14 16:55:15.730 Df IconCheck[42171:1bcae] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=19c43090-c58d-4980-9ed5-9309ab6fa5cd, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
2026-12-14 16:55:15.732 Df IconCheck[42171:1b60e] D/WM-Processor: Processor 19c43090-c58d-4980-9ed5-9309ab6fa5cd executed; reschedule = false
2026-12-14 16:55:15.733 Df IconCheck[42171:1b60e] D/WM-SystemJobService: 19c43090-c58d-4980-9ed5-9309ab6fa5cd executed on JobScheduler
2026-12-14 16:55:15.734 Df IconCheck[42171:1bcae] I/WM-GreedyScheduler: Ignoring schedule request in non-main process
2026-12-14 16:55:15.737 Df IconCheck[42171:1bcae] I/WM-GreedyScheduler: Ignoring schedule request in a secondary process
2026-12-14 16:55:15.748 Df IconCheck[42171:1b60e] [com.apple.network:activity] <nw_activity 50:1 [F3CC8D8E-F7AB-4573-A3F4-B7F4EF2F70C3] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 91613ms
2026-12-14 16:55:15.748 Df IconCheck[42171:1b60e] [com.apple.network:activity] <nw_activity 50:2 [9D4902D6-E65F-4443-9670-D34962E8805A] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 91613ms
2026-12-14 16:55:15.749 Df IconCheck[42171:1b60e] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [F3CC8D8E-F7AB-4573-A3F4-B7F4EF2F70C3] (global parent) (reporting strategy default) complete (reason success)>
2026-12-14 16:55:15.749 Df IconCheck[42171:1b60e] [com.apple.network:activity] Unset the global parent activity
2026-12-14 16:55:15.749 E  IconCheck[42171:1bbae] [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
2026-12-14 16:55:15.902 Df IconCheck[42171:1b60e] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 746.6 ms, runtime work 25441 us avg, 25441 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 1862.7 ms, work max 813277 us
## where the time went
+0s start
+11s signed
+394s booted, home screen up
+430s installed
+528s launched
+563s watched 20s
+632s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+19s] Pillow ready
[+57s] frames.swift compiled
[+57s] all ready
