SUMMARY: PASS. launched, still running, crash reports 0, steps 21 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.antennapod (AntennaPod)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.antennapod: 35921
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
tapon "Confirm"
shot feed
ui feed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Restore | Subscribe | Lab Test Cast | Lab | Description | A local feed for testing playback. | Episodes preview | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20
tapon "Subscribe"
shot subscribed
ui subscribed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20 | Download | Home | Queue | Inbox | Subscriptions | More
trytap "Download": tapped
shot downloaded
ui downloaded: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | · | Dec 7 | 241 kB | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
trytap "Play" (at 339 279)
shot playing
ui playing: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone. Played | Dec 7 | · | 241 kB | Episode one: a tone | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
tapon "Home"
tapon "Subscriptions" (at 296 443)
tapon "More"
shot more
ui more: AntennaPod | Subscriptions | Back | Search | Horizontal scroll bar, 1 page | 0% | Add podcast | Home | Queue | Inbox | More | Episodes | Downloads | Playback history | Favorites | Statistics | Customize navigation | Settings | Vertical scroll bar, 1 page
tapon "Downloads"
shot downloads
tapon "More"
tapon "Settings"
shot settings
ui settings: AntennaPod | Settings | Navigate up | Search… | User interface | Appearance, subscriptions, lockscreen | Playback | Headphone controls, Skip intervals, Queue | Downloads | Update interval, Mobile data, Automatic download, Automatic  | Synchronization | Synchronize with other devices | Backup & restore | Move subscriptions and queue to another device | Notifications | Project | Documentation & support
swipe 50%,80% -> 50%,25%
swipe 50%,25% -> 50%,80%
fps: median 8, p10 3, best 23 over 15 seconds of motion (448 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x10 similar]
sim-console.log:127: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x42 similar]
sim-console.log:166: D/WM-Processor: WorkerWrapper could not be found for 3fa398c3-c7a2-4341-8017-9eeb1ab081bd   [x4 similar]
sim-console.log:483: W/Glide: Load failed for [] with dimensions [155x155]   [x24 similar]
sim-console.log:484: class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x24 similar]
sim-console.log:508: perf: image CheckableImageButton#7f0a0435 -> mtrl_ic_error.png   [x2 similar]
sim-console.log:594: W/Glide: Load failed for [null] with dimensions [0x0]   [x20 similar]
sim-console.log:595: class com.bumptech.glide.load.engine.GlideException: Received null model   [x20 similar]
sim-console.log:843: droid-missing: BitmapShader   [x2 similar]
sim-console.log:948: droid-missing: android.content.Context.registerDeviceIdChangeListener()   [x2 similar]
sim-console.log:949: droid-missing: android.media.audiofx.AudioEffect.queryEffects()   [x2 similar]
sim-console.log:956: droid-missing: android.graphics.Bitmap.asShared()   [x2 similar]
sim-console.log:958: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
sim-console.log:959: droid-missing: android.media.AudioManager.getDirectPlaybackSupport()   [x2 similar]
sim-console.log:983: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
sim-console.log:1085: droid-missing: android.os.SharedMemory.create()   [x2 similar]
sim-console.log:1087: W/BundleableByteArray: Failed to allocate shared memory for byte array, size=3292   [x22 similar]
sim-console.log:1088: java.lang.NullPointerException   [x22 similar]
sim-console.log:1239: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]
sim-console.log:1810: perf: image AppCompatImageView#7f0a018a -> ic_error.png   [x2 similar]
sim-applog.log:34: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:139: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
... and 17 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: slow draw 165 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first frame 30874 ms after launch, 2850 ms after main()
perf: stall 178 ms = app code (taps, posts) 109 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 9 ms), drawing 213 ms (9 views), other 0 ms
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
perf: main thread busy 787 ms, at: LinkedHashMap.get:251 < Res.styleItem0:280 < Res.styleItem:260 < TypedArray.fill:38 < TypedArray.defaults:60 < TypedArray.<init>:24 < Resources$Theme.obtainStyledAttributes:189 < Context.obtainStyledAttributes:59 < ThemeUtils.checkAppCompatTheme < AppCompatButton.<init> < MaterialButton.<init> < MaterialButton.<init> < MaterialComponentsViewInflater.createButton < AppCompatDelegateImpl.onCreateView < LayoutInflater$Merger.onCreateView:75 < LayoutInflater.createViewFromTag:232 < LayoutInflater.lab$childTimed:147 < LayoutInflater.lab$children:135 < LayoutInflater.lab$inflate:117 < LayoutInflater.inflate0:100 < LayoutInflater.inflate:88 < HomeSectionBinding.inflate < HomeSectionBinding.inflate < HomeSection.onCreateView < QueueSection.onCreateView < Fragment.performCreateView < FragmentStateManager.f < FragmentStateManager.k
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
2026-12-15 03:12:34.831 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
2026-12-15 03:12:34.838 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
2026-12-15 03:12:34.839 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a022b -> b6-2085164551095
2026-12-15 03:12:34.840 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a038d -> ic_delete.png
2026-12-15 03:12:35.388 AntennaPod[35921:94970] perf: 25 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 63.5 ms, runtime work 1693 us avg, 14702 us max | so far 79 s drawing, 251 stalls, 79 over 50 ms, longest 1880.6 ms, work max 749891 us
2026-12-15 03:13:05.823 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_feed.png
2026-12-15 03:13:05.826 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_download.png
2026-12-15 03:13:05.827 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_history.png
2026-12-15 03:13:05.828 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_star.png
2026-12-15 03:13:05.830 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_chart_box.png
2026-12-15 03:13:05.831 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_add.png
2026-12-15 03:13:05.832 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_pencil.png
2026-12-15 03:13:05.834 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_settings.png
2026-12-15 03:13:05.836 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_feed.png
2026-12-15 03:13:05.836 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_download.png
2026-12-15 03:13:05.837 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_history.png
2026-12-15 03:13:05.837 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_star.png
2026-12-15 03:13:05.837 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_chart_box.png
2026-12-15 03:13:05.838 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_add.png
2026-12-15 03:13:05.838 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_pencil.png
2026-12-15 03:13:05.838 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a0116 -> ic_settings.png
2026-12-15 03:13:05.855 AntennaPod[35921:94970] perf: tap to frame 33.3 ms (More)
2026-12-15 03:13:06.467 AntennaPod[35921:94970] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.6 ms, runtime work 1259 us avg, 1259 us max | so far 80 s drawing, 273 stalls, 81 over 50 ms, longest 1880.6 ms, work max 749891 us
2026-12-15 03:13:14.144 AntennaPod[35921:94970] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-15 03:13:14.149 AntennaPod[35921:94970] perf: image AppCompatImageButton#ffffffff -> abc_ic_ab_back_material.png
2026-12-15 03:13:14.185 AntennaPod[35921:94970] perf: image AppCompatImageView#ffffffff -> searchpreference_ic_search.png
2026-12-15 03:13:14.186 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a00ef -> searchpreference_ic_clear.png
2026-12-15 03:13:14.188 AntennaPod[35921:94970] perf: image AppCompatImageView#7f0a028a -> searchpreference_ic_more.png
2026-12-15 03:13:14.193 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_appearance.png
2026-12-15 03:13:14.198 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_play_24dp.png
2026-12-15 03:13:14.201 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_download.png
2026-12-15 03:13:14.206 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_cloud.png
2026-12-15 03:13:14.211 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_storage.png
2026-12-15 03:13:14.216 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_notifications.png
2026-12-15 03:13:14.224 AntennaPod[35921:94970] perf: image PreferenceImageView#1020006 -> ic_questionmark.png
2026-12-15 03:13:14.226 AntennaPod[35921:94970] perf: flat views 1697, turned real: children 53, touches 21, fade or turn 26, moving 6, overlap 7, used directly 0
2026-12-15 03:13:14.266 AntennaPod[35921:94970] perf: tap to frame 147.5 ms (Settings)
2026-12-15 03:13:14.486 AntennaPod[35921:94970] perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 143.7 ms, runtime work 377 us avg, 377 us max | so far 81 s drawing, 275 stalls, 82 over 50 ms, longest 1880.6 ms, work max 749891 us
2026-12-15 03:14:04.180 AntennaPod[35921:94970] perf: tap redrew nothing in the runtime within 300 ms (Notifications: a native control, or nothing to change)
2026-12-15 03:14:08.984 AntennaPod[35921:94970] perf: tap redrew nothing in the runtime within 300 ms (User interface: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-15 03:15:44.879 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:44.952 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:47.040 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:48.178 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:49.165 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:49.483 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:50.664 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:50.664 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:50.793 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:50.841 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:50.892 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:52.682 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:52.763 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:52.878 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:53.707 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:53.802 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:55.709 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:56.719 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:57.922 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:15:58.623 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:16:05.439 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:16:05.639 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:16:06.157 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:16:06.361 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 03:16:06.404 E  AntennaPod[35921:1d09b] [com.apple.coreaudio:AMCP] 145935          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+10s signed
+241s booted, home screen up
+279s installed
+309s launched
+374s watched 30s
+377s input tool ready
+790s steps done
+931s recording turned into GIF and contact sheet
+945s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+6s] AXe ready: v2.3.0-dirty
[+34s] Pillow ready
[+72s] frames.swift compiled
[+72s] all ready
