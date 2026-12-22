SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 4 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.gesture.GestureOverlayView.<init>
- android.gesture.GestureOverlayView.addOnGesturePerformedListener()

## Exploring (taps on the app's screens)
- tap 'AnyMemo' -> opened a dialog
- tap 'french-body-parts.db' -> opened StudyActivity
- tap 'Total:28 New:28 Rev:0' -> opened StudyActivity
- tap 'MORE' -> opened a dialog
- tap 'Recent' -> nothing changed
- tap 'Open' -> the screen changed
- tap '..' -> the screen changed
- tap 'Misc' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 101 views measured
- one-view relayout: 0.35 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 8.2 ms, worst 45.9 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.liberty.android.fantastischmemo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/AnyMemoDBOpenHelper: Old version2 new version: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid: 1 widget provider(s) drawing their iPhone widgets
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 69 ms
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 35 ms
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 56 ms
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.gesture.GestureOverlayView.<init>
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid-missing: android.gesture.GestureOverlayView.addOnGesturePerformedListener()
V/LoaderManager: initLoader in LoaderManager{2f4854d6 in StudyActivity{37eeec90}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{2e5c7f0b #0 : SettingLoader{21d5c1a0}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{2f4854d6 in StudyActivity{37eeec90}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{3ec11999 #1 : CardTTSUtilLoader{5c1bd44c}}
V/LoaderManager: initLoader in LoaderManager{2f4854d6 in StudyActivity{37eeec90}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{7df587ef #10 : LearnQueueManagerLoader{6e57e95e}}
V/LoaderManager:   Starting: LoaderInfo{2e5c7f0b #0 : SettingLoader{21d5c1a0}}
V/LoaderManager:   Starting: LoaderInfo{3ec11999 #1 : CardTTSUtilLoader{5c1bd44c}}
V/LoaderManager:   Starting: LoaderInfo{7df587ef #10 : LearnQueueManagerLoader{6e57e95e}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LearnQueueManager: LearnQueue : card ids[]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 9
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 8
V/LoaderManager: onLoadComplete: LoaderInfo{2e5c7f0b #0 : SettingLoader{21d5c1a0}}
V/LoaderManager:   onLoadFinished in SettingLoader{21d5c1a0 id=0}: Setting{1095f122}
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!en_US
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!fr
V/LoaderManager: onLoadComplete: LoaderInfo{3ec11999 #1 : CardTTSUtilLoader{5c1bd44c}}
V/LoaderManager:   onLoadFinished in CardTTSUtilLoader{5c1bd44c id=1}: CardTTSUtil{3d6300e8}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 7
V/LearnQueueManager: LearnQueue : card ids[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 7
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
V/LoaderManager: onLoadComplete: LoaderInfo{7df587ef #10 : LearnQueueManagerLoader{6e57e95e}}
V/LoaderManager:   onLoadFinished in LearnQueueManagerLoader{6e57e95e id=10}: LearnQueueManager{24a1c17f}
V/MultipleLoaderManager: Dismiss dialog
D/LearnQueueManager: Dequeue card: 1
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Stopping: LoaderInfo{7df587ef #10 : LearnQueueManagerLoader{6e57e95e}}
V/LoaderManager:   Stopping: LoaderInfo{3ec11999 #1 : CardTTSUtilLoader{5c1bd44c}}
V/LoaderManager:   Stopping: LoaderInfo{2e5c7f0b #0 : SettingLoader{21d5c1a0}}
V/LoaderManager:   Destroying: LoaderInfo{2e5c7f0b #0 : SettingLoader{21d5c1a0}}
V/LoaderManager:   Destroying: LoaderInfo{3ec11999 #1 : CardTTSUtilLoader{5c1bd44c}}
V/LoaderManager:   Destroying: LoaderInfo{7df587ef #10 : LearnQueueManagerLoader{6e57e95e}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager:   Starting: LoaderInfo{7048f722 #1 : RecentListFragment$RecentListLoaderCallbacks$1{c074c0c}}
V/LoaderManager:   Starting: LoaderInfo{58a55449 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{5949eba8}}
V/LoaderManager: restartLoader in LoaderManager{2d0566ba in RecentListFragment{67c2e933}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{7048f722 #1 : RecentListFragment$RecentListLoaderCallbacks$1{c074c0c}}
V/LoaderManager:   Stopping: LoaderInfo{7048f722 #1 : RecentListFragment$RecentListLoaderCallbacks$1{c074c0c}}
V/LoaderManager:   Created new loader LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
V/LoaderManager:   Starting: LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{5167268 in RecentListFragment{67c2e933}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{58a55449 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{5949eba8}}
V/LoaderManager:   Stopping: LoaderInfo{58a55449 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{5949eba8}}
V/LoaderManager:   Created new loader LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
V/LoaderManager:   Starting: LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager: onLoadComplete: LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{7728643a id=1}: ArrayList{4d157787}
V/LoaderManager: onLoadComplete: LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664 id=2}: ArrayList{6d1310f6}
V/LoaderManager:   Stopping: LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
V/LoaderManager:   Stopping: LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: initLoader in LoaderManager{e72dba7 in StudyActivity{28a2a3e7}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{33c2bd #0 : SettingLoader{1dfd5f51}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{e72dba7 in StudyActivity{28a2a3e7}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{24855019 #1 : CardTTSUtilLoader{3abd581e}}
V/LoaderManager: initLoader in LoaderManager{e72dba7 in StudyActivity{28a2a3e7}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{610db97e #10 : LearnQueueManagerLoader{6f0628de}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Starting: LoaderInfo{33c2bd #0 : SettingLoader{1dfd5f51}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LearnQueueManager: LearnQueue : card ids[]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 8
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Starting: LoaderInfo{24855019 #1 : CardTTSUtilLoader{3abd581e}}
V/LoaderManager:   Starting: LoaderInfo{610db97e #10 : LearnQueueManagerLoader{6f0628de}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 8
V/LoaderManager: onLoadComplete: LoaderInfo{33c2bd #0 : SettingLoader{1dfd5f51}}
V/LoaderManager:   onLoadFinished in SettingLoader{1dfd5f51 id=0}: Setting{6831d8fd}
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!en_US
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!fr
V/LoaderManager: onLoadComplete: LoaderInfo{24855019 #1 : CardTTSUtilLoader{3abd581e}}
V/LoaderManager:   onLoadFinished in CardTTSUtilLoader{3abd581e id=1}: CardTTSUtil{6b85300e}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 7
V/LearnQueueManager: LearnQueue : card ids[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
V/LoaderManager: onLoadComplete: LoaderInfo{610db97e #10 : LearnQueueManagerLoader{6f0628de}}
V/LoaderManager:   onLoadFinished in LearnQueueManagerLoader{6f0628de id=10}: LearnQueueManager{5cbf9e9f}
V/MultipleLoaderManager: Dismiss dialog
D/LearnQueueManager: Dequeue card: 1
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Stopping: LoaderInfo{610db97e #10 : LearnQueueManagerLoader{6f0628de}}
V/LoaderManager:   Stopping: LoaderInfo{24855019 #1 : CardTTSUtilLoader{3abd581e}}
V/LoaderManager:   Stopping: LoaderInfo{33c2bd #0 : SettingLoader{1dfd5f51}}
V/LoaderManager:   Destroying: LoaderInfo{33c2bd #0 : SettingLoader{1dfd5f51}}
V/LoaderManager:   Destroying: LoaderInfo{24855019 #1 : CardTTSUtilLoader{3abd581e}}
V/LoaderManager:   Destroying: LoaderInfo{610db97e #10 : LearnQueueManagerLoader{6f0628de}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager:   Starting: LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
V/LoaderManager:   Starting: LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
V/LoaderManager: restartLoader in LoaderManager{2bffa76d in RecentListFragment{67c2e933}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
V/LoaderManager:   Stopping: LoaderInfo{733037 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7728643a}}
V/LoaderManager:   Created new loader LoaderInfo{3b718392 #1 : RecentListFragment$RecentListLoaderCallbacks$1{6d2260db}}
V/LoaderManager:   Starting: LoaderInfo{3b718392 #1 : RecentListFragment$RecentListLoaderCallbacks$1{6d2260db}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{49bf29c6 in RecentListFragment{67c2e933}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
V/LoaderManager:   Stopping: LoaderInfo{1cfd1875 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28c0b664}}
V/LoaderManager:   Created new loader LoaderInfo{7ee55e70 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf}}
V/LoaderManager:   Starting: LoaderInfo{7ee55e70 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager: onLoadComplete: LoaderInfo{3b718392 #1 : RecentListFragment$RecentListLoaderCallbacks$1{6d2260db}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{6d2260db id=1}: ArrayList{5c371e13}
V/LoaderManager: onLoadComplete: LoaderInfo{7ee55e70 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf id=2}: ArrayList{1e34c607}
V/LoaderManager:   Stopping: LoaderInfo{7ee55e70 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf}}
V/LoaderManager:   Stopping: LoaderInfo{3b718392 #1 : RecentListFragment$RecentListLoaderCallbacks$1{6d2260db}}
V/LoaderManager:   Destroying: LoaderInfo{3b718392 #1 : RecentListFragment$RecentListLoaderCallbacks$1{6d2260db}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListLoaderCallbacks$1{6d2260db id=1}
V/LoaderManager:   Destroying: LoaderInfo{7ee55e70 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListDetailLoaderCallbacks$1{3fcdcf id=2}
V/LoaderManager: restartLoader in LoaderManager{5f574cc2 in RecentListFragment{53cdecf6}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{680bddf5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5}}
V/LoaderManager:   Starting: LoaderInfo{680bddf5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5}}
V/LoaderManager: restartLoader in LoaderManager{48d7ad8b in RecentListFragment{53cdecf6}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{7e053511 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8}}
V/LoaderManager:   Starting: LoaderInfo{7e053511 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager: onLoadComplete: LoaderInfo{680bddf5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5 id=1}: ArrayList{28b576a9}
V/LoaderManager: onLoadComplete: LoaderInfo{7e053511 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8 id=2}: ArrayList{2f6bbeb0}
V/LoaderManager:   Stopping: LoaderInfo{7e053511 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8}}
V/LoaderManager:   Stopping: LoaderInfo{680bddf5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5}}
V/LoaderManager:   Destroying: LoaderInfo{680bddf5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListLoaderCallbacks$1{7a9c84a5 id=1}
V/LoaderManager:   Destroying: LoaderInfo{7e053511 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListDetailLoaderCallbacks$1{60222fd8 id=2}
```
