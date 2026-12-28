SUMMARY: FAIL. launched, still running, crash reports 0, steps 20 ok / 3 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.antennapodl (AntennaPodL)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.antennapodl: 6195
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
serve fixtures/podcast on port 8765
trytap "Allow": not there
shot home
expect "Subscriptions": PASS
tapon "Queue" (at 120 808) (input stopped part way: may have gone through)
tapon "Inbox" (at 201 808) (input stopped part way: may have gone through)
tapon "Subscriptions" (at 281 808) FAILED: Error: The input was refused. No input was sent.
shot subscriptions
tapon "Home"
tapon "Queue" (at 120 808) (input stopped part way: may have gone through)
tapon "Inbox" (at 201 808) (try 8)
tapon "Subscriptions" (at 281 808)
tapon "Add podcast" (at 358 732) (try 2)
ui add: AntennaPod | Add podcast | Back | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More
tapon "Add podcast by RSS address" (at 201 579) (try 3)
ui rss: AntennaPod | Add podcast | Back | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More | RSS address | Cancel | Confirm
trytap "RSS address" (at 201 419) (input stopped part way: may have gone through)
type "http://127.0.0.1:8765/feed.xml"
tapon "Confirm"
shot feed
ui feed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Restore | Subscribe | Lab Test Cast | Lab | Description | A local feed for testing playback. | Episodes preview | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20
tapon "Subscribe"
shot subscribed
ui subscribed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20 | Download | Home | Queue | Inbox | Subscriptions | More
trytap "Download" (at 366 321) (try 7)
shot downloaded
ui downloaded: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | · | Dec 7 | 241 kB | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
trytap "Play" (at 366 321) (input stopped part way: may have gone through)
shot playing
ui playing: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone. Played | Dec 7 | · | 241 kB | Episode one: a tone | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
tapon "Home" (at 40 808) (try 6)
tapon "Subscriptions" (at 323 485)
tapon "More" (at 361 808) (input stopped part way: may have gone through)
shot more
ui more: AntennaPod | Subscriptions | Back | Search | Horizontal scroll bar, 1 page | 0% | Add podcast | Home | Queue | Inbox | More | Episodes | Downloads | Playback history | Favorites | Statistics | Customize navigation | Settings | Vertical scroll bar, 1 page
tapon "Downloads" (at 263 458) FAILED: Error: The input was refused. No input was sent.
shot downloads
tapon "More" (at 361 808) (try 3)
tapon "Settings" FAILED: not on screen. On screen: 5:30 PM | Dynamic Island, Empty | 100% battery power | Not charging | Add podcast | Home | Queue | Subscriptions | More
shot settings
ui settings: AntennaPod | Subscriptions | Back | Search | Horizontal scroll bar, 1 page | 0% | Add podcast | Home | Queue | Inbox | More
swipe 50%,80% -> 50%,25% (try 2)
swipe 50%,25% -> 50%,80%
after the steps: still running
fps: median 14, p10 4, best 23 over 11 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (361.0, 808.0) completed successfully
Error: No accessibility element matched --label 'Settings'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: The input was refused. No input was sent.
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:45: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:46: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x8 similar]
sim-console.log:106: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:146: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x42 similar]
sim-console.log:187: D/WM-Processor: WorkerWrapper could not be found for e6357595-46d5-49dc-ba4c-60ae6a58b32b   [x8 similar]
sim-console.log:583: objc[6195]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12a2b4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-console.log:846: W/Glide: Load failed for [] with dimensions [253x253]   [x24 similar]
sim-console.log:847: class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x24 similar]
sim-console.log:873: perf: image CheckableImageButton#7f0a0435 -> mtrl_ic_error.png   [x2 similar]
sim-console.log:958: W/Glide: Load failed for [null] with dimensions [0x0]   [x14 similar]
sim-console.log:959: class com.bumptech.glide.load.engine.GlideException: Received null model   [x14 similar]
sim-console.log:1175: droid-missing: BitmapShader   [x2 similar]
sim-console.log:1301: droid-missing: android.content.Context.registerDeviceIdChangeListener()   [x2 similar]
sim-console.log:1302: droid-missing: audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet   [x2 similar]
sim-console.log:1311: droid-missing: android.graphics.Bitmap.asShared()   [x2 similar]
sim-console.log:1312: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
sim-console.log:1314: droid-missing: android.media.AudioManager.getDirectPlaybackSupport()   [x2 similar]
sim-console.log:1377: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
sim-console.log:1749: droid-missing: android.os.SharedMemory.create()   [x2 similar]
sim-console.log:1750: W/BundleableByteArray: Failed to allocate shared memory for byte array, size=7488   [x8 similar]
sim-console.log:1751: java.lang.NullPointerException   [x8 similar]
sim-console.log:2238: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]
sim-console.log:2401: perf: image AppCompatImageView#7f0a018a -> ic_error.png   [x2 similar]
... and 27 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 4954 ms after launch, 911 ms after main()
perf: startup (ms after main): app delegate 90, didFinishLaunching 173, native libraries 283, droid start 593, Application made 594, providers 655, Application.onCreate 701, window 735, SplashActivity resumed 903, SplashActivity.onCreate 903, first frame 911
perf: warmed the main font in 207 ms (background, from main())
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
perf: image AppCompatImageView#7f0a00f9 -> ic_cancel.png
perf: image AppCompatImageView#ffffffff -> ic_arrow_right_white.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageView#ffffffff -> ic_settings.png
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
## last lines of the app's output
2026-12-28 17:30:38.339 AntennaPodL[6195:24389] D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
2026-12-28 17:30:38.343 AntennaPodL[6195:24511] D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
2026-12-28 17:30:38.351 AntennaPodL[6195:24511] D/WM-NetworkStateTracker: Registering network callback
2026-12-28 17:30:38.358 AntennaPodL[6195:24389] D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@4292fe10
2026-12-28 17:30:38.362 AntennaPodL[6195:24581] D/DBReader: Extracting Feedlist
2026-12-28 17:30:38.371 AntennaPodL[6195:24389] perf: flat views 1758, turned real: children 48, touches 20, fade or turn 26, moving 6, overlap 31, used directly 0
2026-12-28 17:30:38.382 AntennaPodL[6195:24511] D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=03d049ba-ac75-4865-8f82-762198052b35, generation=0)
2026-12-28 17:30:38.384 AntennaPodL[6195:24511] D/WM-Processor: Work WorkGenerationalId(workSpecId=03d049ba-ac75-4865-8f82-762198052b35, generation=0) is already enqueued for processing
2026-12-28 17:30:38.408 AntennaPodL[6195:124121] D/UserPreferences: User data folder not writable or not set. Trying default.
2026-12-28 17:30:38.413 AntennaPodL[6195:124121] D/DownloadRequestCreat: Requesting download of url Http://127.0.0.1:8765/feed.xml
2026-12-28 17:30:38.429 AntennaPodL[6195:124121] D/HttpDownloader: addHeader("If-Modified-Since", "Mon, 28 Dec 2026 17:12:01 GMT")
2026-12-28 17:30:38.540 AntennaPodL[6195:124121] D/HttpDownloader: Response code is 304
2026-12-28 17:30:38.540 AntennaPodL[6195:124121] D/HttpDownloader: Feed 'Http://127.0.0.1:8765/feed.xml' not modified since last update, Download canceled
2026-12-28 17:30:38.541 AntennaPodL[6195:124121] D/HttpDownloader: Download was cancelled
2026-12-28 17:30:38.542 AntennaPodL[6195:24581] D/DBReader: Extracting Feedlist
2026-12-28 17:30:38.547 AntennaPodL[6195:24581] D/AutoDownloadManager: autodownloadUndownloadedItems
2026-12-28 17:30:38.548 AntennaPodL[6195:24584] D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
2026-12-28 17:30:38.572 AntennaPodL[6195:24516] D/WM-SystemJobScheduler: Scheduling work ID e4b79264-6004-430b-875e-b88d7d325610Job ID 13
2026-12-28 17:30:38.573 AntennaPodL[6195:24389] D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e4b79264-6004-430b-875e-b88d7d325610, generation=0)
2026-12-28 17:30:38.573 AntennaPodL[6195:24516] D/WM-GreedyScheduler: Starting tracking for e4b79264-6004-430b-875e-b88d7d325610
2026-12-28 17:30:38.574 AntennaPodL[6195:24516] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=03d049ba-ac75-4865-8f82-762198052b35, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker,feedUpdate } ]
2026-12-28 17:30:38.574 AntennaPodL[6195:24389] D/WM-Processor: Processor 03d049ba-ac75-4865-8f82-762198052b35 executed; reschedule = false
2026-12-28 17:30:38.574 AntennaPodL[6195:24389] D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=03d049ba-ac75-4865-8f82-762198052b35, generation=0)
2026-12-28 17:30:38.577 AntennaPodL[6195:24389] D/WM-SystemJobService: 03d049ba-ac75-4865-8f82-762198052b35 executed on JobScheduler
2026-12-28 17:30:38.578 AntennaPodL[6195:24516] D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e4b79264-6004-430b-875e-b88d7d325610, generation=0)
2026-12-28 17:30:38.578 AntennaPodL[6195:24516] D/WM-GreedyScheduler: Cancelling work ID 03d049ba-ac75-4865-8f82-762198052b35
2026-12-28 17:30:38.582 AntennaPodL[6195:24584] I/APNullCleanupAlgorithm: performCleanup: Not removing anything
2026-12-28 17:30:38.583 AntennaPodL[6195:24516] D/WM-GreedyScheduler: Starting tracking for e4b79264-6004-430b-875e-b88d7d325610
2026-12-28 17:30:38.587 AntennaPodL[6195:24516] D/WM-NetworkStateTracker: Unregistering network callback
2026-12-28 17:30:38.590 AntennaPodL[6195:24389] D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
2026-12-28 17:30:38.605 AntennaPodL[6195:24516] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e4b79264-6004-430b-875e-b88d7d325610, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
2026-12-28 17:30:38.605 AntennaPodL[6195:24389] D/WM-Processor: Processor e4b79264-6004-430b-875e-b88d7d325610 executed; reschedule = false
2026-12-28 17:30:38.606 AntennaPodL[6195:24389] D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=e4b79264-6004-430b-875e-b88d7d325610, generation=0)
2026-12-28 17:30:38.606 AntennaPodL[6195:24389] D/WM-SystemJobService: e4b79264-6004-430b-875e-b88d7d325610 executed on JobScheduler
2026-12-28 17:30:38.607 AntennaPodL[6195:24516] D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
2026-12-28 17:30:38.607 AntennaPodL[6195:24516] D/WM-NetworkStateTracker: Registering network callback
2026-12-28 17:30:38.607 AntennaPodL[6195:24389] D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@40dd7e40
2026-12-28 17:30:38.608 AntennaPodL[6195:24516] D/WM-NetworkStateTracker: Unregistering network callback
2026-12-28 17:30:38.614 AntennaPodL[6195:24516] D/WM-GreedyScheduler: Cancelling work ID e4b79264-6004-430b-875e-b88d7d325610
2026-12-28 17:30:38.954 AntennaPodL[6195:24389] perf: 46 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.7 ms, runtime work 1159 us avg, 32599 us max | so far 54 s drawing, 212 stalls, 139 over 50 ms, longest 799.3 ms, work max 668814 us
## app's system log (last lines, full in sim-applog.log)
    "31E3-1553"
)
2026-12-28 17:30:38.572 Df AntennaPodL[6195:5fc4] D/WM-SystemJobScheduler: Scheduling work ID e4b79264-6004-430b-875e-b88d7d325610Job ID 13
2026-12-28 17:30:38.572 Df AntennaPodL[6195:5f45] D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e4b79264-6004-430b-875e-b88d7d325610, generation=0)
2026-12-28 17:30:38.573 Df AntennaPodL[6195:5fc4] D/WM-GreedyScheduler: Starting tracking for e4b79264-6004-430b-875e-b88d7d325610
2026-12-28 17:30:38.574 Df AntennaPodL[6195:5fc4] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=03d049ba-ac75-4865-8f82-762198052b35, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker,feedUpdate } ]
2026-12-28 17:30:38.574 Df AntennaPodL[6195:5f45] D/WM-Processor: Processor 03d049ba-ac75-4865-8f82-762198052b35 executed; reschedule = false
2026-12-28 17:30:38.574 Df AntennaPodL[6195:5f45] D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=03d049ba-ac75-4865-8f82-762198052b35, generation=0)
2026-12-28 17:30:38.577 Df AntennaPodL[6195:5f45] D/WM-SystemJobService: 03d049ba-ac75-4865-8f82-762198052b35 executed on JobScheduler
2026-12-28 17:30:38.577 Df AntennaPodL[6195:5fc4] D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e4b79264-6004-430b-875e-b88d7d325610, generation=0)
2026-12-28 17:30:38.578 Df AntennaPodL[6195:5fc4] D/WM-GreedyScheduler: Cancelling work ID 03d049ba-ac75-4865-8f82-762198052b35
2026-12-28 17:30:38.581 Df AntennaPodL[6195:6008] I/APNullCleanupAlgorithm: performCleanup: Not removing anything
2026-12-28 17:30:38.583 Df AntennaPodL[6195:5fc4] D/WM-GreedyScheduler: Starting tracking for e4b79264-6004-430b-875e-b88d7d325610
2026-12-28 17:30:38.587 Df AntennaPodL[6195:5fc4] D/WM-NetworkStateTracker: Unregistering network callback
2026-12-28 17:30:38.590 Df AntennaPodL[6195:5f45] D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
2026-12-28 17:30:38.605 Df AntennaPodL[6195:5fc4] I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e4b79264-6004-430b-875e-b88d7d325610, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
2026-12-28 17:30:38.605 Df AntennaPodL[6195:5f45] D/WM-Processor: Processor e4b79264-6004-430b-875e-b88d7d325610 executed; reschedule = false
2026-12-28 17:30:38.606 Df AntennaPodL[6195:5f45] D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=e4b79264-6004-430b-875e-b88d7d325610, generation=0)
2026-12-28 17:30:38.606 Df AntennaPodL[6195:5f45] D/WM-SystemJobService: e4b79264-6004-430b-875e-b88d7d325610 executed on JobScheduler
2026-12-28 17:30:38.607 Df AntennaPodL[6195:5fc4] D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
2026-12-28 17:30:38.607 Df AntennaPodL[6195:5fc4] D/WM-NetworkStateTracker: Registering network callback
2026-12-28 17:30:38.607 Df AntennaPodL[6195:5f45] D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@40dd7e40
2026-12-28 17:30:38.608 Df AntennaPodL[6195:5fc4] D/WM-NetworkStateTracker: Unregistering network callback
2026-12-28 17:30:38.614 Df AntennaPodL[6195:5fc4] D/WM-GreedyScheduler: Cancelling work ID e4b79264-6004-430b-875e-b88d7d325610
2026-12-28 17:30:38.954 Df AntennaPodL[6195:5f45] perf: 46 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.7 ms, runtime work 1159 us avg, 32599 us max | so far 54 s drawing, 212 stalls, 139 over 50 ms, longest 799.3 ms, work max 668814 us
## where the time went
+0s start
+272s simulator booted by prep.sh
+278s signed
+287s booted, home screen up
+307s installed
+316s launched
+361s watched 30s
+361s input tool ready
+1105s steps done
+1151s recording turned into GIF and contact sheet
+1157s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+26s] frames.swift compiled
[+28s] fps.swift compiled
[+44s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+287s] simulator booted
[+287s] all ready
