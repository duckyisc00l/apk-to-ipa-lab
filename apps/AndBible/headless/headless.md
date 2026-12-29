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
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 31.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
I/Base-StartupActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false}]
I/Base-StartupActivity: onPause: net.bible.android.activity.StartupActivity@3ad394e6
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=true, returningFromCalculator=false}]
I/Base-StartupActivity: onStop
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
I/BibleViewFactory: New BibleViewFactory 1715602761
I/Base-NavHostComposeActivity: onStart
I/Base-NavHostComposeActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: onPause: net.bible.android.activity.StartupActivity@ad9e63e
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false}]
I/Base-StartupActivity: onStop
I/Base-StartupActivity: onDestroy
droid: 6 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID e912703e-4bec-4f05-83bf-75d52ab3b376Job ID 0
D/WM-GreedyScheduler: Starting work for e912703e-4bec-4f05-83bf-75d52ab3b376
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e912703e-4bec-4f05-83bf-75d52ab3b376, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e912703e-4bec-4f05-83bf-75d52ab3b376, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ffb2aff9-fab6-4a47-8db7-54dec7c913eaJob ID 1
D/WM-Processor: Work WorkGenerationalId(workSpecId=e912703e-4bec-4f05-83bf-75d52ab3b376, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID dbafd448-da49-4d63-a7f7-bbff9efacb7eJob ID 2
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=dbafd448-da49-4d63-a7f7-bbff9efacb7e, generation=0)
D/WM-GreedyScheduler: Starting work for dbafd448-da49-4d63-a7f7-bbff9efacb7e
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=dbafd448-da49-4d63-a7f7-bbff9efacb7e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=dbafd448-da49-4d63-a7f7-bbff9efacb7e, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 6b684762-336c-47d4-bbff-2537a44ae185Job ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6b684762-336c-47d4-bbff-2537a44ae185, generation=0)
D/WM-GreedyScheduler: Starting work for 6b684762-336c-47d4-bbff-2537a44ae185
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6b684762-336c-47d4-bbff-2537a44ae185, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6b684762-336c-47d4-bbff-2537a44ae185, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 27f0e7af-b5a3-4db6-b550-b82cee9795f1Job ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=27f0e7af-b5a3-4db6-b550-b82cee9795f1, generation=0)
D/WM-GreedyScheduler: Starting work for 27f0e7af-b5a3-4db6-b550-b82cee9795f1
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=27f0e7af-b5a3-4db6-b550-b82cee9795f1, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=27f0e7af-b5a3-4db6-b550-b82cee9795f1, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 9c883281-e9cd-486a-89bf-18a9843a808dJob ID 5
D/WM-GreedyScheduler: Starting work for 9c883281-e9cd-486a-89bf-18a9843a808d
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9c883281-e9cd-486a-89bf-18a9843a808d, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9c883281-e9cd-486a-89bf-18a9843a808d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9c883281-e9cd-486a-89bf-18a9843a808d, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 7a1adbf9-6af8-4812-b296-1a0f8c1491cfJob ID 6
D/WM-GreedyScheduler: Starting work for 7a1adbf9-6af8-4812-b296-1a0f8c1491cf
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7a1adbf9-6af8-4812-b296-1a0f8c1491cf, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7a1adbf9-6af8-4812-b296-1a0f8c1491cf, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=7a1adbf9-6af8-4812-b296-1a0f8c1491cf, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 7e693fb9-6191-4f73-8bc2-cf4e93223356Job ID 7
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7e693fb9-6191-4f73-8bc2-cf4e93223356, generation=0)
D/WM-GreedyScheduler: Starting work for 7e693fb9-6191-4f73-8bc2-cf4e93223356
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7e693fb9-6191-4f73-8bc2-cf4e93223356, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=7e693fb9-6191-4f73-8bc2-cf4e93223356, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 5bb53019-155d-455b-b7b4-190c0ebad29eJob ID 8
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5bb53019-155d-455b-b7b4-190c0ebad29e, generation=0)
D/WM-GreedyScheduler: Starting work for 5bb53019-155d-455b-b7b4-190c0ebad29e
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5bb53019-155d-455b-b7b4-190c0ebad29e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=5bb53019-155d-455b-b7b4-190c0ebad29e, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID cfe05c78-1c75-4850-8817-8256b21f401bJob ID 9
D/WM-GreedyScheduler: Starting work for cfe05c78-1c75-4850-8817-8256b21f401b
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cfe05c78-1c75-4850-8817-8256b21f401b, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cfe05c78-1c75-4850-8817-8256b21f401b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=cfe05c78-1c75-4850-8817-8256b21f401b, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 58eea2f3-b957-497f-8036-f2956dec7ac1Job ID 10
D/WM-GreedyScheduler: Starting work for 58eea2f3-b957-497f-8036-f2956dec7ac1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=58eea2f3-b957-497f-8036-f2956dec7ac1, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=58eea2f3-b957-497f-8036-f2956dec7ac1, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=58eea2f3-b957-497f-8036-f2956dec7ac1, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 1a90cd99-6c59-415a-b069-39600607b576Job ID 11
D/WM-GreedyScheduler: Starting work for 1a90cd99-6c59-415a-b069-39600607b576
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1a90cd99-6c59-415a-b069-39600607b576, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1a90cd99-6c59-415a-b069-39600607b576, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 232faf95-f77d-43e2-a369-e9c32daeedf2Job ID 12
D/WM-GreedyScheduler: Starting work for 232faf95-f77d-43e2-a369-e9c32daeedf2
D/WM-Processor: Work WorkGenerationalId(workSpecId=1a90cd99-6c59-415a-b069-39600607b576, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=232faf95-f77d-43e2-a369-e9c32daeedf2, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=232faf95-f77d-43e2-a369-e9c32daeedf2, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=232faf95-f77d-43e2-a369-e9c32daeedf2, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 4231f211-1562-4394-9bf1-35b0af4aebbfJob ID 13
D/WM-GreedyScheduler: Starting work for 4231f211-1562-4394-9bf1-35b0af4aebbf
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4231f211-1562-4394-9bf1-35b0af4aebbf, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4231f211-1562-4394-9bf1-35b0af4aebbf, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=4231f211-1562-4394-9bf1-35b0af4aebbf, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID bcad68b1-b62f-4826-8c05-bde775e81a7eJob ID 14
D/WM-GreedyScheduler: Starting work for bcad68b1-b62f-4826-8c05-bde775e81a7e
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bcad68b1-b62f-4826-8c05-bde775e81a7e, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bcad68b1-b62f-4826-8c05-bde775e81a7e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=bcad68b1-b62f-4826-8c05-bde775e81a7e, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 81fc659b-0439-4b60-ab40-81938bb9256cJob ID 15
D/WM-GreedyScheduler: Starting work for 81fc659b-0439-4b60-ab40-81938bb9256c
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=81fc659b-0439-4b60-ab40-81938bb9256c, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=81fc659b-0439-4b60-ab40-81938bb9256c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=81fc659b-0439-4b60-ab40-81938bb9256c, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID d7c51f83-016d-48f0-8a8b-e54d98c9addbJob ID 16
D/WM-GreedyScheduler: Starting work for d7c51f83-016d-48f0-8a8b-e54d98c9addb
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d7c51f83-016d-48f0-8a8b-e54d98c9addb, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d7c51f83-016d-48f0-8a8b-e54d98c9addb, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=d7c51f83-016d-48f0-8a8b-e54d98c9addb, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID ac45b560-6fe1-42a6-a3ef-442ca86ce4a5Job ID 17
D/WM-GreedyScheduler: Starting work for ac45b560-6fe1-42a6-a3ef-442ca86ce4a5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ac45b560-6fe1-42a6-a3ef-442ca86ce4a5, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ac45b560-6fe1-42a6-a3ef-442ca86ce4a5, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=ac45b560-6fe1-42a6-a3ef-442ca86ce4a5, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID bbdc350f-75d0-41e3-ba5b-c173deeca69fJob ID 18
D/WM-GreedyScheduler: Starting work for bbdc350f-75d0-41e3-ba5b-c173deeca69f
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bbdc350f-75d0-41e3-ba5b-c173deeca69f, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bbdc350f-75d0-41e3-ba5b-c173deeca69f, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=bbdc350f-75d0-41e3-ba5b-c173deeca69f, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
W/CommonUtils: Logcat could not be run
I/Speak/TTSService: Initialize
I/MediaButtons: attach requested: enable_bluetooth_pref=true, existingHandler=false
I/CsvPromptBook: Scanning for CSV prompt packs in /tmp/wide/AndBible/out/headless/data/external/files/prompts (exists=false)
I/MyDocumentBookManager: Registering all MyDocuments
I/DocumentBibleBooksFactory: Initialising DocumentBibleBooksFactory cache
I/MyDocumentBookManager: Registered 0 MyDocuments
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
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
I/WinRepository: createNewWindow source:null new:Window[399bf] first:true windowList after: [Window[399bf]]
I/WinRepository: Active window: Window[399bf]
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
D/DocFacade: Getting books of type Biblical Texts
D/DocFacade: Got books, Num=0
droid: widget net_bible_android_activity_SpeakWidgetManager_LargeSpeakControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 71 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakTextControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget net_bible_android_view_widget_VerseWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_MiddleSpeakControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SmallSpeakControlWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SmallSpeakControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SmallSpeakControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_LargeSpeakControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_MiddleSpeakControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_LargeSpeakControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_MiddleSpeakControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakTextControlWidget-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakTextControlWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget net_bible_android_view_widget_VerseWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget net_bible_android_view_widget_VerseWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget net_bible_android_activity_SpeakWidgetManager_SpeakBookmarkWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
D/ProfileInstaller: Installing profile for net.bible.android.activity
```
