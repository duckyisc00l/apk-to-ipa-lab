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
- full relayout: 0.8 ms, 101 views measured
- one-view relayout: 0.27 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 8.2 ms, worst 42.2 ms over 8 taps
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
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid: 1 widget provider(s) drawing their iPhone widgets
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 58 ms
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.gesture.GestureOverlayView.<init>
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid-missing: android.gesture.GestureOverlayView.addOnGesturePerformedListener()
V/LoaderManager: initLoader in LoaderManager{578524c3 in StudyActivity{60cf80e7}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{61edc883 #0 : SettingLoader{758f4f03}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{578524c3 in StudyActivity{60cf80e7}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{27e0f2f5 #1 : CardTTSUtilLoader{3574e198}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: initLoader in LoaderManager{578524c3 in StudyActivity{60cf80e7}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{4eeea57d #10 : LearnQueueManagerLoader{780ec4a5}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Starting: LoaderInfo{61edc883 #0 : SettingLoader{758f4f03}}
V/LoaderManager:   Starting: LoaderInfo{27e0f2f5 #1 : CardTTSUtilLoader{3574e198}}
V/LoaderManager:   Starting: LoaderInfo{4eeea57d #10 : LearnQueueManagerLoader{780ec4a5}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LearnQueueManager: LearnQueue : card ids[]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 9
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 8
V/LoaderManager: onLoadComplete: LoaderInfo{61edc883 #0 : SettingLoader{758f4f03}}
V/LoaderManager:   onLoadFinished in SettingLoader{758f4f03 id=0}: Setting{3d3f761a}
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!en_US
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!fr
V/LoaderManager: onLoadComplete: LoaderInfo{27e0f2f5 #1 : CardTTSUtilLoader{3574e198}}
V/LoaderManager:   onLoadFinished in CardTTSUtilLoader{3574e198 id=1}: CardTTSUtil{579d011c}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 7
V/LearnQueueManager: LearnQueue : card ids[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 7
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
V/LoaderManager: onLoadComplete: LoaderInfo{4eeea57d #10 : LearnQueueManagerLoader{780ec4a5}}
V/LoaderManager:   onLoadFinished in LearnQueueManagerLoader{780ec4a5 id=10}: LearnQueueManager{452e26d0}
V/MultipleLoaderManager: Dismiss dialog
D/LearnQueueManager: Dequeue card: 1
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Stopping: LoaderInfo{4eeea57d #10 : LearnQueueManagerLoader{780ec4a5}}
V/LoaderManager:   Stopping: LoaderInfo{27e0f2f5 #1 : CardTTSUtilLoader{3574e198}}
V/LoaderManager:   Stopping: LoaderInfo{61edc883 #0 : SettingLoader{758f4f03}}
V/LoaderManager:   Destroying: LoaderInfo{61edc883 #0 : SettingLoader{758f4f03}}
V/LoaderManager:   Destroying: LoaderInfo{27e0f2f5 #1 : CardTTSUtilLoader{3574e198}}
V/LoaderManager:   Destroying: LoaderInfo{4eeea57d #10 : LearnQueueManagerLoader{780ec4a5}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager:   Starting: LoaderInfo{62c5bbdc #1 : RecentListFragment$RecentListLoaderCallbacks$1{7bdf6bb7}}
V/LoaderManager:   Starting: LoaderInfo{1bc53649 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{88d6f9b}}
V/LoaderManager: restartLoader in LoaderManager{182b435b in RecentListFragment{31000e60}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{62c5bbdc #1 : RecentListFragment$RecentListLoaderCallbacks$1{7bdf6bb7}}
V/LoaderManager:   Stopping: LoaderInfo{62c5bbdc #1 : RecentListFragment$RecentListLoaderCallbacks$1{7bdf6bb7}}
V/LoaderManager:   Created new loader LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
V/LoaderManager:   Starting: LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: restartLoader in LoaderManager{3704122f in RecentListFragment{31000e60}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{1bc53649 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{88d6f9b}}
V/LoaderManager:   Stopping: LoaderInfo{1bc53649 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{88d6f9b}}
V/LoaderManager:   Created new loader LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
V/LoaderManager:   Starting: LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager: onLoadComplete: LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9 id=1}: ArrayList{33a2499c}
V/LoaderManager: onLoadComplete: LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d id=2}: ArrayList{33c2bd}
V/LoaderManager:   Stopping: LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
V/LoaderManager:   Stopping: LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: initLoader in LoaderManager{6f6a7463 in StudyActivity{42deb43a}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{1bdaa23d #0 : SettingLoader{79f227a9}}
V/LoaderManager: restartLoader in LoaderManager{6f6a7463 in StudyActivity{42deb43a}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{50d68830 #1 : CardTTSUtilLoader{1e53135d}}
V/LoaderManager: initLoader in LoaderManager{6f6a7463 in StudyActivity{42deb43a}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{3a7704c #10 : LearnQueueManagerLoader{6754ef00}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LearnQueueManager: LearnQueue : card ids[]
Dirty cache: card ids[]

V/LoaderManager:   Starting: LoaderInfo{1bdaa23d #0 : SettingLoader{79f227a9}}
V/LoaderManager:   Starting: LoaderInfo{50d68830 #1 : CardTTSUtilLoader{1e53135d}}
V/LoaderManager:   Starting: LoaderInfo{3a7704c #10 : LearnQueueManagerLoader{6754ef00}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 9
V/LoaderManager: onLoadComplete: LoaderInfo{1bdaa23d #0 : SettingLoader{79f227a9}}
V/LoaderManager:   onLoadFinished in SettingLoader{79f227a9 id=0}: Setting{6e9c413e}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 8
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!en_US
V/org.liberty.android.fantastischmemo.tts.AnyMemoTTSPlatform: init!fr
V/LoaderManager: onLoadComplete: LoaderInfo{50d68830 #1 : CardTTSUtilLoader{1e53135d}}
V/LoaderManager:   onLoadFinished in CardTTSUtilLoader{1e53135d id=1}: CardTTSUtil{5af5def9}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 7
V/LearnQueueManager: LearnQueue : card ids[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, ]
Dirty cache: card ids[]

I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
V/LoaderManager: onLoadComplete: LoaderInfo{3a7704c #10 : LearnQueueManagerLoader{6754ef00}}
V/LoaderManager:   onLoadFinished in LearnQueueManagerLoader{6754ef00 id=10}: LearnQueueManager{36dce7ed}
V/MultipleLoaderManager: Dismiss dialog
D/LearnQueueManager: Dequeue card: 1
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Stopping: LoaderInfo{3a7704c #10 : LearnQueueManagerLoader{6754ef00}}
V/LoaderManager:   Stopping: LoaderInfo{50d68830 #1 : CardTTSUtilLoader{1e53135d}}
V/LoaderManager:   Stopping: LoaderInfo{1bdaa23d #0 : SettingLoader{79f227a9}}
V/LoaderManager:   Destroying: LoaderInfo{1bdaa23d #0 : SettingLoader{79f227a9}}
V/LoaderManager:   Destroying: LoaderInfo{50d68830 #1 : CardTTSUtilLoader{1e53135d}}
V/LoaderManager:   Destroying: LoaderInfo{3a7704c #10 : LearnQueueManagerLoader{6754ef00}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 6
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/LearnQueueManager: Flushing dirty cache. # of cards to flush: 0
I/LearnQueueManager: Flushing dirty cache done.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager:   Starting: LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
V/LoaderManager:   Starting: LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
V/LoaderManager: restartLoader in LoaderManager{25230246 in RecentListFragment{31000e60}}: args=null
V/LoaderManager:   Destroying: LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
V/LoaderManager:   Stopping: LoaderInfo{4d0402b #1 : RecentListFragment$RecentListLoaderCallbacks$1{2fa7ae9}}
V/LoaderManager:   Created new loader LoaderInfo{4fdf8f12 #1 : RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227}}
V/LoaderManager:   Starting: LoaderInfo{4fdf8f12 #1 : RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227}}
V/LoaderManager: restartLoader in LoaderManager{6979efad in RecentListFragment{31000e60}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Destroying: LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
V/LoaderManager:   Stopping: LoaderInfo{3153ddfc #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{60afd40d}}
V/LoaderManager:   Created new loader LoaderInfo{5a6d5a8f #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f}}
V/LoaderManager:   Starting: LoaderInfo{5a6d5a8f #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager: onLoadComplete: LoaderInfo{4fdf8f12 #1 : RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227 id=1}: ArrayList{38d5b107}
V/LoaderManager: onLoadComplete: LoaderInfo{5a6d5a8f #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f id=2}: ArrayList{44ea608c}
V/LoaderManager:   Stopping: LoaderInfo{5a6d5a8f #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f}}
V/LoaderManager:   Stopping: LoaderInfo{4fdf8f12 #1 : RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227}}
V/LoaderManager:   Destroying: LoaderInfo{4fdf8f12 #1 : RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListLoaderCallbacks$1{4a8b5227 id=1}
V/LoaderManager:   Destroying: LoaderInfo{5a6d5a8f #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListDetailLoaderCallbacks$1{4a67318f id=2}
V/LoaderManager: restartLoader in LoaderManager{3359c978 in RecentListFragment{2b50150}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{7ba63fe5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{73386d72}}
V/LoaderManager:   Starting: LoaderInfo{7ba63fe5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{73386d72}}
V/LoaderManager: restartLoader in LoaderManager{125c082e in RecentListFragment{2b50150}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Created new loader LoaderInfo{584f5497 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111}}
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager:   Starting: LoaderInfo{584f5497 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111}}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/LoaderManager: onLoadComplete: LoaderInfo{7ba63fe5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{73386d72}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListLoaderCallbacks$1{73386d72 id=1}: ArrayList{341a8659}
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 4
V/LoaderManager: onLoadComplete: LoaderInfo{584f5497 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111}}
V/LoaderManager:   onLoadFinished in RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111 id=2}: ArrayList{5eefa415}
V/LoaderManager:   Stopping: LoaderInfo{584f5497 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111}}
V/LoaderManager:   Stopping: LoaderInfo{7ba63fe5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{73386d72}}
V/LoaderManager:   Destroying: LoaderInfo{7ba63fe5 #1 : RecentListFragment$RecentListLoaderCallbacks$1{73386d72}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListLoaderCallbacks$1{73386d72 id=1}
V/LoaderManager:   Destroying: LoaderInfo{584f5497 #2 : RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111}}
V/LoaderManager:   Resetting: RecentListFragment$RecentListDetailLoaderCallbacks$1{68ace111 id=2}
```
