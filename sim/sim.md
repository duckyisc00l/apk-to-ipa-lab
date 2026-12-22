SUMMARY: FAIL. launched, still running, crash reports 0, steps 19 ok / 1 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.antennapod (AntennaPod)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.antennapod: 42507
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
serve fixtures/podcast on port 8765
trytap "Allow": not there
shot home
expect "Subscriptions": PASS
tapon "Queue"
tapon "Inbox"
tapon "Subscriptions"
shot subscriptions
tapon "Home"
tapon "Queue"
tapon "Inbox"
tapon "Subscriptions"
tapon "Add podcast"
ui add: AntennaPod | Add podcast | Back | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More
tapon "Add podcast by RSS address"
ui rss: AntennaPod | Add podcast | Back | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More | RSS address | Cancel | Confirm
trytap "RSS address": tapped
type "http://127.0.0.1:8765/feed.xml"
tapon "Confirm" FAILED: not on screen. On screen: Subscribe | Lab Test Cast | Description | Episode one: a tone
shot feed
ui feed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Restore | Subscribe | Lab Test Cast | Lab | Description | A local feed for testing playback. | Episodes preview | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20
tapon "Subscribe"
shot subscribed
ui subscribed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20 | Download | Home | Queue | Inbox | Subscriptions | More
trytap "Download": tapped
shot downloaded
ui downloaded: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | · | Dec 7 | 241 kB | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
trytap "Play": tapped
shot playing
ui playing: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone. Played | Dec 7 | · | 241 kB | Episode one: a tone | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
tapon "Home"
tapon "Subscriptions" (at 296 443)
tapon "More"
shot more
ui more: AntennaPod | Subscriptions | Back | Search | Horizontal scroll bar, 1 page | 0% | Lab Test Cast | Add podcast | Home | Queue | Inbox | More | Episodes | Downloads | Playback history | Favorites | Statistics | Customize navigation | Settings | Vertical scroll bar, 1 page
tapon "Downloads"
shot downloads
tapon "More" (at 337 635)
tapon "Settings"
shot settings
ui settings: AntennaPod | Settings | Navigate up | Search… | User interface | Appearance, subscriptions, lockscreen | Playback | Headphone controls, Skip intervals, Queue | Downloads | Update interval, Mobile data, Automatic download, Automatic  | Synchronization | Synchronize with other devices | Backup & restore | Move subscriptions and queue to another device | Notifications | Project | Documentation & support
swipe 50%,80% -> 50%,25%
swipe 50%,25% -> 50%,80%
after the steps: still running
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
✓ Tap at resolved tap point at (37.5, 635.0) completed successfully
Error: Multiple (2) accessibility elements matched --label 'Subscriptions', and none of the matches expose AXUniqueId on this screen. Use coordinates for this step (tap -x/-y) or target a more specific screen/state. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
✓ Tap at (296.0, 443.0) completed successfully
✓ Tap at resolved tap point at (337.5, 635.0) completed successfully
✓ Tap at resolved tap point at (236.75, 287.0) completed successfully
ci/sim/run.sh: line 16: 63697 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
✓ Tap at (337.0, 635.0) completed successfully
✓ Tap at resolved tap point at (226.25, 578.0) completed successfully
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:42: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:47: D/WM-Processor: WorkerWrapper could not be found for 2165811d-8825-4a97-818c-73879a7b313d   [x6 similar]
sim-console.log:57: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x10 similar]
sim-console.log:122: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:161: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x42 similar]
sim-console.log:907: W/Glide: Load failed for [] with dimensions [155x155]   [x24 similar]
sim-console.log:908: class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x24 similar]
sim-console.log:934: perf: image CheckableImageButton#7f0a0435 -> mtrl_ic_error.png   [x2 similar]
sim-console.log:1028: W/Glide: Load failed for [null] with dimensions [0x0]   [x398 similar]
sim-console.log:1029: class com.bumptech.glide.load.engine.GlideException: Received null model   [x398 similar]
sim-console.log:1456: droid-missing: android.content.Context.registerDeviceIdChangeListener()   [x2 similar]
sim-console.log:1457: droid-missing: audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet   [x2 similar]
sim-console.log:1479: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
sim-console.log:1480: droid-missing: android.media.AudioManager.getDirectPlaybackSupport()   [x2 similar]
sim-console.log:1494: E/WidgetUpdater: Error loading the media icon for the widget   [x156 similar]
sim-console.log:1495: java.util.concurrent.ExecutionException: com.bumptech.glide.load.engine.GlideException: Received null model   [x156 similar]
sim-console.log:1512: Caused by: com.bumptech.glide.load.engine.GlideException: Received null model   [x78 similar]
sim-console.log:1613: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
sim-console.log:4012: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]
sim-console.log:4324: perf: image AppCompatImageView#7f0a018a -> ic_error.png   [x2 similar]
sim-applog.log:31: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:146: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
... and 16 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: slow draw 293 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 3621 ms (background, from main())
perf: main thread busy 761 ms, at: $M.objc_msgSend_object < $M.objc_msgSend_object_instance:470 < UIView.addSubview < INode$3.run:276 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:113
perf: text input warmed in 6934 ms
perf: first frame 79219 ms after launch, 36421 ms after main()
perf: stall 6984 ms = app code (taps, posts) 24 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 293 ms (1 views), other 6666 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 6984.9 ms, runtime work 10 us avg, 10 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 6984.9 ms, work max 10 us
perf: main thread busy 759 ms, at: ViewPagerBottomSheetBehavior.<init> < LockableBottomSheetBehavior.<init> < Constructor.internalNewInstance < Constructor.newInstance:481 < CoordinatorLayout$LayoutParams.<init> < CoordinatorLayout.generateLayoutParams < LayoutInflater.lab$childTimed:152 < LayoutInflater.lab$children:135 < LayoutInflater.lab$childTimed:149 < LayoutInflater.lab$children:135 < LayoutInflater.lab$childTimed:149 < LayoutInflater.lab$children:135 < LayoutInflater.lab$inflate:117 < LayoutInflater.inflate0:100 < LayoutInflater.inflate:88 < LayoutInflater.inflate:82 < AppCompatDelegateImpl.setContentView < AppCompatActivity.setContentView < MainActivity.onCreate < Activity.performCreate:82 < Droid$11.run:209 < Droid.guard:355 < Droid.create:193 < Droid$10.run:187 < IosBackend.guard:130 < IosBackend$1.run:55 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main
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
perf: main thread busy 1554 ms, at: Posix.stat < ForwardingOs.stat:131 < File.isDirectory:529 < TzDataRoboVM.readIndexMulti:178 < TzDataRoboVM.readIndex:144 < TzDataRoboVM.<clinit>:115 < ZoneInfoDB.<clinit>:52 < TimeZone.getDefault:142 < GregorianCalendar.<init>:231 < Calendar.getInstance:960 < EchoConfig.isCurrentlyVisible < HomeFragment.populateSectionList < HomeFragment.onCreateView < Fragment.performCreateView < FragmentStateManager.f < FragmentStateManager.k < FragmentManager.K < FragmentManager.u < FragmentActivity.onStart < AppCompatActivity.onStart < MainActivity.onStart < Activity.lab$start:96 < Activity.performResume:102 < Activity.performCreate:89 < Droid$11.run:209 < Droid.guard:355 < Droid.create:193 < Droid$10.run:187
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
## last lines of the app's output
2026-12-22 10:13:05.643 AntennaPod[42507:110927] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 62.0 ms, runtime work 121 us avg, 283 us max | so far 505 s drawing, 1260 stalls, 516 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:06.646 AntennaPod[42507:110927] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 67.8 ms, runtime work 109 us avg, 202 us max | so far 506 s drawing, 1261 stalls, 517 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:07.648 AntennaPod[42507:110927] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 108 us avg, 195 us max | so far 507 s drawing, 1261 stalls, 517 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:08.649 AntennaPod[42507:110927] perf: 51 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 93.2 ms, runtime work 116 us avg, 279 us max | so far 508 s drawing, 1263 stalls, 519 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:09.649 AntennaPod[42507:110927] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 113 us avg, 520 us max | so far 509 s drawing, 1263 stalls, 519 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:10.652 AntennaPod[42507:110927] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 65.6 ms, runtime work 1167 us avg, 60646 us max | so far 510 s drawing, 1264 stalls, 520 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:11.654 AntennaPod[42507:110927] perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 121.0 ms, runtime work 100 us avg, 161 us max | so far 511 s drawing, 1265 stalls, 521 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:12.654 AntennaPod[42507:110927] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.9 ms, runtime work 111 us avg, 532 us max | so far 512 s drawing, 1266 stalls, 522 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:13.657 AntennaPod[42507:110927] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 87.7 ms, runtime work 131 us avg, 326 us max | so far 513 s drawing, 1267 stalls, 523 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:14.657 AntennaPod[42507:110927] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 78.2 ms, runtime work 124 us avg, 504 us max | so far 514 s drawing, 1268 stalls, 524 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:15.658 AntennaPod[42507:110927] perf: 47 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 236.2 ms, runtime work 108 us avg, 355 us max | so far 515 s drawing, 1269 stalls, 525 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:16.659 AntennaPod[42507:110927] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 71.5 ms, runtime work 112 us avg, 289 us max | so far 516 s drawing, 1270 stalls, 526 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:17.663 AntennaPod[42507:110927] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 80.7 ms, runtime work 142 us avg, 2367 us max | so far 517 s drawing, 1271 stalls, 527 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:18.665 AntennaPod[42507:110927] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 74.8 ms, runtime work 1374 us avg, 70471 us max | so far 518 s drawing, 1272 stalls, 528 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:19.666 AntennaPod[42507:110927] perf: 58 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.1 ms, runtime work 1077 us avg, 55779 us max | so far 519 s drawing, 1273 stalls, 529 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:20.672 AntennaPod[42507:110927] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 110 us avg, 288 us max | so far 520 s drawing, 1273 stalls, 529 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:20.757 AntennaPod[42507:110927] perf: touch on android.widget.FrameLayout, which has no touch handler
2026-12-22 10:13:20.762 AntennaPod[42507:110927] perf: tap to frame 3.2 ms (Settings)
2026-12-22 10:13:20.763 AntennaPod[42507:110927] droid: pause de.danoeh.antennapod.activity.MainActivity (focus off)
2026-12-22 10:13:20.841 AntennaPod[42507:110927] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-22 10:13:20.848 AntennaPod[42507:110927] perf: image AppCompatImageButton#ffffffff -> abc_ic_ab_back_material.png
2026-12-22 10:13:20.886 AntennaPod[42507:110927] droid: resume de.danoeh.antennapod.ui.screen.preferences.PreferenceActivity
2026-12-22 10:13:20.901 AntennaPod[42507:110927] droid: window focus -> android.app.Activity$1
2026-12-22 10:13:20.904 AntennaPod[42507:110927] perf: image AppCompatImageView#ffffffff -> searchpreference_ic_search.png
2026-12-22 10:13:20.905 AntennaPod[42507:110927] perf: image AppCompatImageView#7f0a00ef -> searchpreference_ic_clear.png
2026-12-22 10:13:20.906 AntennaPod[42507:110927] perf: image AppCompatImageView#7f0a028a -> searchpreference_ic_more.png
2026-12-22 10:13:20.911 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_appearance.png
2026-12-22 10:13:20.916 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_play_24dp.png
2026-12-22 10:13:20.920 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_download.png
2026-12-22 10:13:20.924 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_cloud.png
2026-12-22 10:13:20.927 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_storage.png
2026-12-22 10:13:20.934 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_notifications.png
2026-12-22 10:13:20.941 AntennaPod[42507:110927] perf: image PreferenceImageView#1020006 -> ic_questionmark.png
2026-12-22 10:13:20.996 AntennaPod[42507:110927] perf: flat views 1874, turned real: children 53, touches 21, fade or turn 29, moving 6, overlap 7, used directly 0
2026-12-22 10:13:21.673 AntennaPod[42507:110927] perf: 8 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 233.8 ms, runtime work 94 us avg, 179 us max | so far 521 s drawing, 1276 stalls, 530 over 50 ms, longest 17841.5 ms, work max 891094 us
2026-12-22 10:13:42.359 AntennaPod[42507:110927] perf: touch on android.widget.LinearLayout, which has no touch handler
2026-12-22 10:13:43.460 AntennaPod[42507:110927] perf: tap redrew nothing in the runtime within 300 ms (Notifications: a native control, or nothing to change)
2026-12-22 10:13:46.006 AntennaPod[42507:110927] perf: touch on android.widget.LinearLayout, which has no touch handler
2026-12-22 10:13:47.311 AntennaPod[42507:110927] perf: tap redrew nothing in the runtime within 300 ms (User interface: a native control, or nothing to change)
2026-12-22 10:19:37.763 AntennaPod[42507:112788] perf: main thread busy 15549 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
## app's system log (last lines, full in sim-applog.log)
2026-12-22 10:22:02.630 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:04.136 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:05.542 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:07.179 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:08.616 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:10.111 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:11.540 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:12.766 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:14.085 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:15.274 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:16.576 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:18.037 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:19.475 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:21.210 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:22.455 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:23.861 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:24.993 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:26.150 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:27.587 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:28.748 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:29.222 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:29.478 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:29.578 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:29.871 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 10:22:29.872 E  AntennaPod[42507:244d6] [com.apple.coreaudio:AMCP] 150535          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+1s start
+21s signed
+306s booted, home screen up
+348s installed
+385s launched
+492s watched 30s
+492s input tool ready
+1267s steps done
+1764s recording turned into GIF and contact sheet
+1807s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+23s] Pillow ready
[+53s] frames.swift compiled
[+53s] all ready
