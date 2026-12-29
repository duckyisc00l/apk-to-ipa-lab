SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'AndBible: Bible Study' -> nothing changed
- tap 'There are no documents in your' -> nothing changed
- tap 'Advanced' -> the screen changed
- tap 'Easy' -> the screen changed
- tap 'Browse the online catalog' -> nothing changed
- tap 'cross-references for getting s' -> nothing changed
- tap 'Version 6.0.1297#addfb75b34 fd' -> nothing changed
- tap '13:13:20)' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 62.4 ms, worst 96.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
I/Base-StartupActivity: StartupActivity.onCreate
I/Base-StartupActivity: applyTheme: nightMode = false
I/Base-StartupActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Base-StartupActivity: onCreate: loading state: Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false, androidx.lifecycle.BundlableSavedStateRegistry.key=Bundle[{androidx.lifecycle.internal.SavedStateHandlesProvider=Bundle[{}], android:support:lifecycle=Bundle[{}], SaveableStateRegistry:-1=Bundle[{}]}]}]
I/Base-StartupActivity: onStart
I/Base-StartupActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: onDestroy
I/Base-StartupActivity: checkWebView: WebView version com.android.webview 130.0.6723.58
I/DbContainer: backupDatabaseIfNeeded
D/DocFacade: Getting bibles
D/DocFacade: Got bibles, Num=0
I/Base-StartupActivity: No bibles: the handoff opens the first-run welcome
I/CommonUtils: Language tag en, code en
D/DocFacade: Getting bibles
D/DocFacade: Got bibles, Num=0
D/DocFacade: Getting bibles
D/DocFacade: Got bibles, Num=0
D/DocFacade: Getting bibles
D/DocFacade: Got bibles, Num=0
I/Base-NavHostComposeActivity: applyTheme: nightMode = false
I/Base-NavHostComposeActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Base-NavHostComposeActivity: onCreate: loading state: null
I/BibleViewFactory: New BibleViewFactory 2098830440
I/Base-NavHostComposeActivity: onStart
I/Base-NavHostComposeActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: onPause: net.bible.android.activity.StartupActivity@6c575325
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false}]
I/Base-StartupActivity: onStop
I/Base-StartupActivity: onDestroy
droid: 6 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 140c6cb6-1150-41d4-88d3-2ea2cad6fcb2Job ID 0
D/WM-GreedyScheduler: Starting work for 140c6cb6-1150-41d4-88d3-2ea2cad6fcb2
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=140c6cb6-1150-41d4-88d3-2ea2cad6fcb2, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=140c6cb6-1150-41d4-88d3-2ea2cad6fcb2, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e0a0e47c-6120-43c3-aa4e-0d6ad564c76dJob ID 1
D/WM-Processor: Work WorkGenerationalId(workSpecId=140c6cb6-1150-41d4-88d3-2ea2cad6fcb2, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-SystemJobScheduler: Scheduling work ID f9a3fcbf-efc8-46c4-8b3b-a710904f0756Job ID 2
D/WM-GreedyScheduler: Starting work for f9a3fcbf-efc8-46c4-8b3b-a710904f0756
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f9a3fcbf-efc8-46c4-8b3b-a710904f0756, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f9a3fcbf-efc8-46c4-8b3b-a710904f0756, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: Work WorkGenerationalId(workSpecId=f9a3fcbf-efc8-46c4-8b3b-a710904f0756, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 30aaa803-ecdb-48ff-a3fa-5dcce395a349Job ID 3
D/WM-GreedyScheduler: Starting work for 30aaa803-ecdb-48ff-a3fa-5dcce395a349
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=30aaa803-ecdb-48ff-a3fa-5dcce395a349, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=30aaa803-ecdb-48ff-a3fa-5dcce395a349, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=30aaa803-ecdb-48ff-a3fa-5dcce395a349, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID db800257-9cf1-448b-bdd5-31995012e81cJob ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=db800257-9cf1-448b-bdd5-31995012e81c, generation=0)
D/WM-GreedyScheduler: Starting work for db800257-9cf1-448b-bdd5-31995012e81c
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=db800257-9cf1-448b-bdd5-31995012e81c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=db800257-9cf1-448b-bdd5-31995012e81c, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 951b679b-2071-46e8-acb4-8a0dc270340bJob ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=951b679b-2071-46e8-acb4-8a0dc270340b, generation=0)
D/WM-GreedyScheduler: Starting work for 951b679b-2071-46e8-acb4-8a0dc270340b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=951b679b-2071-46e8-acb4-8a0dc270340b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=951b679b-2071-46e8-acb4-8a0dc270340b, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID eb9cc2f7-ed47-4aa9-b82e-6e8147f42fabJob ID 6
D/WM-GreedyScheduler: Starting work for eb9cc2f7-ed47-4aa9-b82e-6e8147f42fab
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=eb9cc2f7-ed47-4aa9-b82e-6e8147f42fab, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=eb9cc2f7-ed47-4aa9-b82e-6e8147f42fab, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=eb9cc2f7-ed47-4aa9-b82e-6e8147f42fab, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID fcc3cbc1-a2f8-4c1f-8a59-01b48c13ecf3Job ID 7
D/WM-GreedyScheduler: Starting work for fcc3cbc1-a2f8-4c1f-8a59-01b48c13ecf3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=fcc3cbc1-a2f8-4c1f-8a59-01b48c13ecf3, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=fcc3cbc1-a2f8-4c1f-8a59-01b48c13ecf3, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=fcc3cbc1-a2f8-4c1f-8a59-01b48c13ecf3, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 8215540c-41ec-43dc-a873-7a3012f459e5Job ID 8
D/WM-GreedyScheduler: Starting work for 8215540c-41ec-43dc-a873-7a3012f459e5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8215540c-41ec-43dc-a873-7a3012f459e5, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8215540c-41ec-43dc-a873-7a3012f459e5, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=8215540c-41ec-43dc-a873-7a3012f459e5, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 3a5b7754-b6d7-410b-8a48-98eda2c7a5b2Job ID 9
D/WM-GreedyScheduler: Starting work for 3a5b7754-b6d7-410b-8a48-98eda2c7a5b2
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3a5b7754-b6d7-410b-8a48-98eda2c7a5b2, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3a5b7754-b6d7-410b-8a48-98eda2c7a5b2, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=3a5b7754-b6d7-410b-8a48-98eda2c7a5b2, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 8473a23c-50e7-46b0-8b90-f8a0f97a2f58Job ID 10
D/WM-GreedyScheduler: Starting work for 8473a23c-50e7-46b0-8b90-f8a0f97a2f58
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8473a23c-50e7-46b0-8b90-f8a0f97a2f58, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8473a23c-50e7-46b0-8b90-f8a0f97a2f58, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=8473a23c-50e7-46b0-8b90-f8a0f97a2f58, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 80f519b6-1dda-4cf7-b891-bca0f561d7eaJob ID 11
D/WM-GreedyScheduler: Starting work for 80f519b6-1dda-4cf7-b891-bca0f561d7ea
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=80f519b6-1dda-4cf7-b891-bca0f561d7ea, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=80f519b6-1dda-4cf7-b891-bca0f561d7ea, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=80f519b6-1dda-4cf7-b891-bca0f561d7ea, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID c3229ae6-dac2-4424-b2fe-86ac496318abJob ID 12
D/WM-GreedyScheduler: Starting work for c3229ae6-dac2-4424-b2fe-86ac496318ab
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c3229ae6-dac2-4424-b2fe-86ac496318ab, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c3229ae6-dac2-4424-b2fe-86ac496318ab, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c3229ae6-dac2-4424-b2fe-86ac496318ab, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID cb4a05fc-d38d-46fd-ba12-87e86206bde8Job ID 13
D/WM-GreedyScheduler: Starting work for cb4a05fc-d38d-46fd-ba12-87e86206bde8
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cb4a05fc-d38d-46fd-ba12-87e86206bde8, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cb4a05fc-d38d-46fd-ba12-87e86206bde8, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=cb4a05fc-d38d-46fd-ba12-87e86206bde8, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID f19f2bd7-198b-47cd-ae5a-438be0c78abfJob ID 14
D/WM-GreedyScheduler: Starting work for f19f2bd7-198b-47cd-ae5a-438be0c78abf
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f19f2bd7-198b-47cd-ae5a-438be0c78abf, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f19f2bd7-198b-47cd-ae5a-438be0c78abf, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f19f2bd7-198b-47cd-ae5a-438be0c78abf, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 5c5f64c8-c718-4881-b8d1-2cbe5de10f1cJob ID 15
D/WM-GreedyScheduler: Starting work for 5c5f64c8-c718-4881-b8d1-2cbe5de10f1c
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5c5f64c8-c718-4881-b8d1-2cbe5de10f1c, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5c5f64c8-c718-4881-b8d1-2cbe5de10f1c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=5c5f64c8-c718-4881-b8d1-2cbe5de10f1c, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID f0155a6b-71f0-4b40-8031-a2a879179a9dJob ID 16
D/WM-GreedyScheduler: Starting work for f0155a6b-71f0-4b40-8031-a2a879179a9d
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f0155a6b-71f0-4b40-8031-a2a879179a9d, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f0155a6b-71f0-4b40-8031-a2a879179a9d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f0155a6b-71f0-4b40-8031-a2a879179a9d, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 77cf7f77-0d92-452b-87d0-98e914e4c739Job ID 17
D/WM-GreedyScheduler: Starting work for 77cf7f77-0d92-452b-87d0-98e914e4c739
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=77cf7f77-0d92-452b-87d0-98e914e4c739, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=77cf7f77-0d92-452b-87d0-98e914e4c739, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=77cf7f77-0d92-452b-87d0-98e914e4c739, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID c2568dca-af64-4674-adf4-0ea4e792e4eaJob ID 18
D/WM-GreedyScheduler: Starting work for c2568dca-af64-4674-adf4-0ea4e792e4ea
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c2568dca-af64-4674-adf4-0ea4e792e4ea, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c2568dca-af64-4674-adf4-0ea4e792e4ea, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c2568dca-af64-4674-adf4-0ea4e792e4ea, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
W/CommonUtils: Logcat could not be run
I/Speak/TTSService: Initialize
I/MediaButtons: attach requested: enable_bluetooth_pref=true, existingHandler=false
I/CsvPromptBook: Scanning for CSV prompt packs in /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/prompts (exists=false)
I/MyDocumentBookManager: Registering all MyDocuments
I/DocumentBibleBooksFactory: Initialising DocumentBibleBooksFactory cache
I/MyDocumentBookManager: Registered 0 MyDocuments
I/WinRepository: clear false
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Commentaries
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Commentaries
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Commentaries
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Lexicons / Dictionaries
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Generic Books
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Maps
D/DocFacade: Got books, Num=0
I/WinRepository: createNewWindow source:null new:Window[d00de] first:true windowList after: [Window[d00de]]
I/WinRepository: Active window: Window[d00de]
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
droid: widget net_bible_android_activity_SpeakWidgetManager_LargeSpeakControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 34 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_LargeSpeakControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 46 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_MiddleSpeakControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_LargeSpeakControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget net_bible_android_view_widget_VerseWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_MiddleSpeakControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakTextControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SmallSpeakControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 48 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakTextControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SmallSpeakControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SmallSpeakControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_MiddleSpeakControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakTextControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget net_bible_android_view_widget_VerseWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget net_bible_android_view_widget_VerseWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
D/ProfileInstaller: Installing profile for net.bible.android.activity
```
