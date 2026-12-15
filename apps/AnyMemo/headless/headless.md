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
- one-view relayout: 0.39 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/AnyMemoDBOpenHelper: Old version2 new version: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.gesture.GestureOverlayView.<init>
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid-missing: android.gesture.GestureOverlayView.addOnGesturePerformedListener()
V/LoaderManager: initLoader in LoaderManager{1b0a7baf in StudyActivity{770d4269}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{59fc684e #0 : SettingLoader{5ae81e1}}
V/LoaderManager: restartLoader in LoaderManager{1b0a7baf in StudyActivity{770d4269}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{54709809 #1 : CardTTSUtilLoader{2a2da905}}
V/LoaderManager: initLoader in LoaderManager{1b0a7baf in StudyActivity{770d4269}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{54107f42 #10 : LearnQueueManagerLoader{1b11ef33}}
V/LoaderManager:   Starting: LoaderInfo{59fc684e #0 : SettingLoader{5ae81e1}}
V/LoaderManager:   Starting: LoaderInfo{54709809 #1 : CardTTSUtilLoader{2a2da905}}
V/LoaderManager:   Starting: LoaderInfo{54107f42 #10 : LearnQueueManagerLoader{1b11ef33}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
V/LearnQueueManager: LearnQueue : card ids[]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!en_US
V/LoaderManager: onLoadComplete: LoaderInfo{59fc684e #0 : SettingLoader{5ae81e1}}
V/LoaderManager:   onLoadFinished in SettingLoader{5ae81e1 id=0}: Setting{2e77b8cf}
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!fr
V/LoaderManager: onLoadComplete: LoaderInfo{54709809 #1 : CardTTSUtilLoader{2a2da905}}
V/LoaderManager:   onLoadFinished in CardTTSUtilLoader{2a2da905 id=1}: CardTTSUtil{67ef029}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LearnQueueManager: LearnQueue : card ids[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 3
V/LoaderManager: onLoadComplete: LoaderInfo{54107f42 #10 : LearnQueueManagerLoader{1b11ef33}}
V/LoaderManager:   onLoadFinished in LearnQueueManagerLoader{1b11ef33 id=10}: LearnQueueManager{6e57e95e}
V/MultipleLoaderManager: Dismiss dialog
D/LearnQueueManager: Dequeue card: 1
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Stopping: LoaderInfo{54107f42 #10 : LearnQueueManagerLoader{1b11ef33}}
V/LoaderManager:   Stopping: LoaderInfo{54709809 #1 : CardTTSUtilLoader{2a2da905}}
V/LoaderManager:   Stopping: LoaderInfo{59fc684e #0 : SettingLoader{5ae81e1}}
V/LoaderManager:   Destroying: LoaderInfo{59fc684e #0 : SettingLoader{5ae81e1}}
V/LoaderManager:   Destroying: LoaderInfo{54709809 #1 : CardTTSUtilLoader{2a2da905}}
V/LoaderManager:   Destroying: LoaderInfo{54107f42 #10 : LearnQueueManagerLoader{1b11ef33}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 3
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager:   Starting: LoaderInfo{3dddbe65 #1 : RecentListFragment$RecentListLoaderCallbacks$1{49a64d82}}
V/LoaderManager:   Starting: LoaderInfo{344561e0 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{66d23e4a}}
V/LoaderManager: restartLoader in LoaderManager{77b21474 in RecentListFragment{3016fd5e}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{3dddbe65 #1 : RecentListFragment$RecentListLoaderCallbacks$1{49a64d82}}
V/LoaderManager:   Stopping: LoaderInfo{3dddbe65 #1 : RecentListFragment$RecentListLoaderCallbacks$1{49a64d82}}
V/LoaderManager:   Created new loader LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
V/LoaderManager:   Starting: LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
V/LoaderManager: restartLoader in LoaderManager{781e7326 in RecentListFragment{3016fd5e}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager:   Destroying: LoaderInfo{344561e0 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{66d23e4a}}
V/LoaderManager:   Stopping: LoaderInfo{344561e0 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{66d23e4a}}
V/LoaderManager:   Created new loader LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
V/LoaderManager:   Starting: LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager: onLoadComplete: LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{41c07648 id=1}: ArrayList{433ffad1}
V/LoaderManager: onLoadComplete: LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61 id=2}: ArrayList{2575f671}
V/LoaderManager:   Stopping: LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
V/LoaderManager:   Stopping: LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager: initLoader in LoaderManager{7048f722 in StudyActivity{588ab592}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{c074c0c #0 : SettingLoader{58a55449}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{7048f722 in StudyActivity{588ab592}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{6e0ff644 #1 : CardTTSUtilLoader{58dea0a5}}
V/LoaderManager: initLoader in LoaderManager{7048f722 in StudyActivity{588ab592}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{3c291aad #10 : LearnQueueManagerLoader{2d0566ba}}
V/LoaderManager:   Starting: LoaderInfo{c074c0c #0 : SettingLoader{58a55449}}
V/LoaderManager:   Starting: LoaderInfo{6e0ff644 #1 : CardTTSUtilLoader{58dea0a5}}
V/LoaderManager:   Starting: LoaderInfo{3c291aad #10 : LearnQueueManagerLoader{2d0566ba}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: onLoadComplete: LoaderInfo{c074c0c #0 : SettingLoader{58a55449}}
V/LoaderManager:   onLoadFinished in SettingLoader{58a55449 id=0}: Setting{6ebd78d1}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
V/LearnQueueManager: LearnQueue : card ids[]
Dirty cache: card ids[]

V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!en_US
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!fr
V/LoaderManager: onLoadComplete: LoaderInfo{6e0ff644 #1 : CardTTSUtilLoader{58dea0a5}}
V/LoaderManager:   onLoadFinished in CardTTSUtilLoader{58dea0a5 id=1}: CardTTSUtil{4d157787}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LearnQueueManager: LearnQueue : card ids[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 3
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 3
V/LoaderManager: onLoadComplete: LoaderInfo{3c291aad #10 : LearnQueueManagerLoader{2d0566ba}}
V/LoaderManager:   onLoadFinished in LearnQueueManagerLoader{2d0566ba id=10}: LearnQueueManager{6d1310f6}
V/MultipleLoaderManager: Dismiss dialog
D/LearnQueueManager: Dequeue card: 1
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Stopping: LoaderInfo{3c291aad #10 : LearnQueueManagerLoader{2d0566ba}}
V/LoaderManager:   Stopping: LoaderInfo{6e0ff644 #1 : CardTTSUtilLoader{58dea0a5}}
V/LoaderManager:   Stopping: LoaderInfo{c074c0c #0 : SettingLoader{58a55449}}
V/LoaderManager:   Destroying: LoaderInfo{c074c0c #0 : SettingLoader{58a55449}}
V/LoaderManager:   Destroying: LoaderInfo{6e0ff644 #1 : CardTTSUtilLoader{58dea0a5}}
V/LoaderManager:   Destroying: LoaderInfo{3c291aad #10 : LearnQueueManagerLoader{2d0566ba}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 3
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager:   Starting: LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
V/LoaderManager:   Starting: LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
V/LoaderManager: restartLoader in LoaderManager{3be8821f in RecentListFragment{3016fd5e}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
V/LoaderManager:   Stopping: LoaderInfo{52d10fb8 #1 : RecentListFragment$RecentListLoaderCallbacks$1{41c07648}}
V/LoaderManager:   Created new loader LoaderInfo{64b31700 #1 : RecentListFragment$RecentListLoaderCallbacks$1{3b65e559}}
V/LoaderManager:   Starting: LoaderInfo{64b31700 #1 : RecentListFragment$RecentListLoaderCallbacks$1{3b65e559}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager: restartLoader in LoaderManager{74a9c4b0 in RecentListFragment{3016fd5e}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
V/LoaderManager:   Stopping: LoaderInfo{22680f52 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60d84f61}}
V/LoaderManager:   Created new loader LoaderInfo{85ec632 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d}}
V/LoaderManager:   Starting: LoaderInfo{85ec632 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager: onLoadComplete: LoaderInfo{64b31700 #1 : RecentListFragment$RecentListLoaderCallbacks$1{3b65e559}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{3b65e559 id=1}: ArrayList{e362c57}
V/LoaderManager: onLoadComplete: LoaderInfo{85ec632 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d id=2}: ArrayList{79c4715d}
V/LoaderManager:   Stopping: LoaderInfo{85ec632 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d}}
V/LoaderManager:   Stopping: LoaderInfo{64b31700 #1 : RecentListFragment$RecentListLoaderCallbacks$1{3b65e559}}
V/LoaderManager:   Destroying: LoaderInfo{64b31700 #1 : RecentListFragment$RecentListLoaderCallbacks$1{3b65e559}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListLoaderCallbacks$1{3b65e559 id=1}
V/LoaderManager:   Destroying: LoaderInfo{85ec632 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListDetailLoaderCallbacks$1{1c05a54d id=2}
V/LoaderManager: restartLoader in LoaderManager{62b3df3a in RecentListFragment{76b0ae1b}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{420745d7 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d}}
V/LoaderManager:   Starting: LoaderInfo{420745d7 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d}}
V/LoaderManager: restartLoader in LoaderManager{2392212b in RecentListFragment{76b0ae1b}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager:   Created new loader LoaderInfo{5b43e173 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165}}
V/LoaderManager:   Starting: LoaderInfo{5b43e173 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
V/LoaderManager: onLoadComplete: LoaderInfo{420745d7 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d id=1}: ArrayList{6594402a}
V/LoaderManager: onLoadComplete: LoaderInfo{5b43e173 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165 id=2}: ArrayList{405325cf}
V/LoaderManager:   Stopping: LoaderInfo{5b43e173 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165}}
V/LoaderManager:   Stopping: LoaderInfo{420745d7 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d}}
V/LoaderManager:   Destroying: LoaderInfo{420745d7 #1 : RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListLoaderCallbacks$1{7e11ab3d id=1}
V/LoaderManager:   Destroying: LoaderInfo{5b43e173 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListDetailLoaderCallbacks$1{28f8e165 id=2}
```
