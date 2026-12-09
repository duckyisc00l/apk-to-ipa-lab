SUMMARY: PASS. launched, still running, crash reports 0, steps 20 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.antennapod (AntennaPod)
simulator: iPhone SE 8D5449CF-92D0-4211-A0C8-55CFF17BD35E
Mach-O 64-bit executable x86_64
com.duckyisc00l.antennapod: 19419
launched (try 1)
## input steps
input tool: axe v2.2.0-dirty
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
ui add: AntennaPod | Back | Add podcast | Search podcast…
tapon "Add podcast by RSS address"
ui rss: AntennaPod | Back | Add podcast | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More | RSS address | Cancel | Confirm
trytap "RSS address": tapped
type "http://127.0.0.1:8765/feed.xml"
tapon "Confirm"
shot feed
ui feed: AntennaPod | Back | Subscribe | Lab Test Cast | Lab | Description | A local feed for testing playback. | Episodes preview | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20
tapon "Subscribe"
shot subscribed
ui subscribed: AntennaPod | Back | Search | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20 | Download | Home | Queue | Inbox | Subscriptions | More
trytap "Download": tapped
shot downloaded
ui downloaded: AntennaPod | Back | Search | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | In the queue | · | Dec 7 | 241 kB | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
trytap "Play": tapped
shot playing
ui playing: AntennaPod | Back | Search | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | In the queue | · | Dec 7 | 241 kB | 00:00:13 | 00:00:20 | Pause | Lab Test Cast ・ Dec 7 | swipe up to read shownotes | Shownotes | Twenty seconds of A440. | Vertical scroll bar, 1 page | 0% | 361 | 00:00:14 | Playback speed | Rewind | Fast-forward | Skip episode | 1.00 | 10 | 30 | Home | Queue | Inbox | Subscriptions | More
tapon "Home"
tapon "Subscriptions" (at 297 443)
tapon "More"
shot more
ui more: AntennaPod | Back | Search | Subscriptions | Lab Test Cast | Add podcast | Home | Queue | Inbox | More | Episodes | Downloads | Playback history | Favorites | Statistics | Customize navigation | Settings | Vertical scroll bar, 1 page | 0%
tapon "Downloads"
shot downloads
tapon "More"
tapon "Settings"
shot settings
ui settings: AntennaPod | Navigate up | Settings | Search… | User interface | Appearance, subscriptions, lockscreen | Playback | Headphone controls, Skip intervals, Queue | Downloads | Update interval, Mobile data, Automatic download, Automatic  | Synchronization | Synchronize with other devices | Backup & restore | Move subscriptions and queue to another device | Notifications | Project | Documentation & support
swipe 50%,80% -> 50%,25%
swipe 50%,25% -> 50%,80%
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:19: droid-missing: android.app.NotificationChannelGroup.setDescription()   [x2 similar]
sim-console.log:20: droid-missing: android.app.NotificationManager.createNotificationChannelGroups()   [x2 similar]
sim-console.log:22: droid-missing: android.os.ext.SdkExtensions.getExtensionVersion()   [x2 similar]
sim-console.log:23: droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()   [x2 similar]
sim-console.log:26: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x10 similar]
sim-console.log:30: droid-missing: android.view.View.setDefaultFocusHighlightEnabled()   [x2 similar]
sim-console.log:48: droid-missing: android.view.View.setKeyboardNavigationCluster()   [x2 similar]
sim-console.log:80: droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.<init>   [x2 similar]
sim-console.log:81: droid-missing: android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.getId()   [x2 similar]
sim-console.log:83: droid-missing: android.provider.Settings$Global.getFloat()   [x2 similar]
sim-console.log:127: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x42 similar]
sim-console.log:154: droid-missing: android.graphics.Paint.setFontVariationSettings()   [x2 similar]
sim-console.log:159: droid-missing: android.app.Notification$Builder.setTicker()   [x2 similar]
sim-console.log:160: droid-missing: android.app.Notification$Builder.setContentInfo()   [x2 similar]
sim-console.log:161: droid-missing: android.app.Notification$Action$Builder.<init>   [x2 similar]
sim-console.log:162: droid-missing: android.app.Notification$Action$Builder.setAllowGeneratedReplies()   [x2 similar]
sim-console.log:163: droid-missing: android.app.Notification$Action$Builder.setSemanticAction()   [x2 similar]
sim-console.log:164: droid-missing: android.app.Notification$Action$Builder.setContextual()   [x2 similar]
sim-console.log:165: droid-missing: android.app.Notification$Action$Builder.setAuthenticationRequired()   [x2 similar]
sim-console.log:166: droid-missing: android.app.Notification$Action$Builder.addExtras()   [x2 similar]
sim-console.log:167: droid-missing: android.app.Notification$Builder.setSortKey()   [x2 similar]
sim-console.log:168: droid-missing: android.app.Notification$Builder.setPublicVersion()   [x2 similar]
... and 125 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: slow draw 139 ms in android.widget.TextView#ffffffff 0x0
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
perf: main thread busy 769 ms, at: TimeZone.<clinit>:85 < GregorianCalendar.<init>:231 < Calendar.getInstance:960 < EchoConfig.isCurrentlyVisible < HomeFragment.populateSectionList < HomeFragment.onCreateView < Fragment.performCreateView < FragmentStateManager.f < FragmentStateManager.k < FragmentManager.K < FragmentManager.u < FragmentActivity.onStart < AppCompatActivity.onStart < MainActivity.onStart < Activity.performResume:94 < Activity.performCreate:86 < Droid$7.run:140 < Droid.guard:246 < Droid.launch:127 < Activity.startActivityForResult:235 < Activity.startActivity:233 < SplashActivity.lambda$onCreate$2 < SplashActivity.d < u.run < CallbackCompletableObserver.onComplete < CompletableObserveOn$ObserveOnCompletableObserver.run < HandlerScheduler$ScheduledRunnable.run < Handler.dispatchMessage:76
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
perf: main thread busy 1503 ms, at: ObjCObject.getPeerObject:182 < ObjCObject$ObjectOwnershipHelper.retainObject:499 < ObjCObject$ObjectOwnershipHelper.retain:507 < $M.objc_msgSendSuper_object < $M.objc_msgSend_object_instance:468 < UIView.addSubview < INode.onChildAdded:47 < Node.add:40 < ViewGroup.lab$addViewInner:89 < ViewGroup.addView:79 < ViewGroup.addView:78 < LayoutInflater.lab$childTimed:140 < LayoutInflater.lab$children:121 < LayoutInflater.lab$childTimed:135 < LayoutInflater.lab$children:121 < LayoutInflater.lab$childTimed:135 < LayoutInflater.lab$children:121 < LayoutInflater.lab$childTimed:135 < LayoutInflater.lab$children:121 < LayoutInflater.lab$inflate:103 < LayoutInflater.inflate0:86 < LayoutInflater.inflate:74 < EpisodeItemViewHolder.<init> < EpisodeItemListAdapter.onCreateViewHolder < EpisodeItemListAdapter.onCreateViewHolder < RecyclerView$Adapter.createViewHolder < RecyclerView$Recycler.i < RecyclerView$Recycler.getViewForPosition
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
perf: image AppCompatImageView#7f0a022b -> ic_download.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
## last lines of the app's output
    Cause (2 of 4): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ByteArrayInputStream->GifDrawable->Drawable}
    Cause (3 of 4): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ByteArrayInputStream->Bitmap->BitmapDrawable}
    Cause (4 of 4): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ByteArrayInputStream->BitmapDrawable->Drawable}
2026-12-09 19:13:21.111 AntennaPod[19419:57603] perf: 30 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 100.1 ms, runtime work 3957 us avg, 68277 us max | so far 191 s drawing, 422 stalls, 119 over 50 ms, longest 5956.6 ms, work max 522176 us
2026-12-09 19:13:33.401 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_feed.png
2026-12-09 19:13:33.404 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_download.png
2026-12-09 19:13:33.405 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_history.png
2026-12-09 19:13:33.406 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_star.png
2026-12-09 19:13:33.408 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_chart_box.png
2026-12-09 19:13:33.413 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_add.png
2026-12-09 19:13:33.415 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_pencil.png
2026-12-09 19:13:33.416 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_settings.png
2026-12-09 19:13:33.418 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_feed.png
2026-12-09 19:13:33.418 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_download.png
2026-12-09 19:13:33.419 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_history.png
2026-12-09 19:13:33.419 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_star.png
2026-12-09 19:13:33.419 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_chart_box.png
2026-12-09 19:13:33.420 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_add.png
2026-12-09 19:13:33.420 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_pencil.png
2026-12-09 19:13:33.420 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a0116 -> ic_settings.png
2026-12-09 19:13:33.440 AntennaPod[19419:57603] perf: tap to frame 40.5 ms (More)
2026-12-09 19:13:34.146 AntennaPod[19419:57603] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 33.8 ms, runtime work 1402 us avg, 1402 us max | so far 192 s drawing, 423 stalls, 119 over 50 ms, longest 5956.6 ms, work max 522176 us
2026-12-09 19:13:40.378 AntennaPod[19419:57603] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-09 19:13:40.383 AntennaPod[19419:57603] perf: image AppCompatImageButton#ffffffff -> abc_ic_ab_back_material.png
2026-12-09 19:13:40.402 AntennaPod[19419:57603] droid-missing: android.view.View.setAccessibilityPaneTitle()
2026-12-09 19:13:40.428 AntennaPod[19419:57603] perf: image AppCompatImageView#ffffffff -> searchpreference_ic_search.png
2026-12-09 19:13:40.438 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a00ef -> searchpreference_ic_clear.png
2026-12-09 19:13:40.443 AntennaPod[19419:57603] perf: image AppCompatImageView#7f0a028a -> searchpreference_ic_more.png
2026-12-09 19:13:40.454 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_appearance.png
2026-12-09 19:13:40.459 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_play_24dp.png
2026-12-09 19:13:40.464 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_download.png
2026-12-09 19:13:40.474 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_cloud.png
2026-12-09 19:13:40.482 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_storage.png
2026-12-09 19:13:40.488 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_notifications.png
2026-12-09 19:13:40.494 AntennaPod[19419:57603] droid-missing: android.view.View.setAccessibilityHeading()
2026-12-09 19:13:40.503 AntennaPod[19419:57603] perf: image PreferenceImageView#1020006 -> ic_questionmark.png
2026-12-09 19:13:40.535 AntennaPod[19419:57603] perf: tap to frame 187.2 ms (Settings)
2026-12-09 19:13:41.159 AntennaPod[19419:57603] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 124.6 ms, runtime work 94192 us avg, 94192 us max | so far 193 s drawing, 430 stalls, 121 over 50 ms, longest 5956.6 ms, work max 522176 us
2026-12-09 19:13:55.806 AntennaPod[19419:57603] perf: tap redrew nothing in the runtime within 300 ms (Notifications: a native control, or nothing to change)
2026-12-09 19:14:01.405 AntennaPod[19419:57603] perf: tap redrew nothing in the runtime within 300 ms (User interface: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-09 19:15:54.068 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:15:54.122 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:15:59.032 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:15:59.176 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:15:59.332 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:01.307 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:01.549 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:01.686 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:01.686 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:04.460 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:04.561 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:04.798 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:04.879 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:05.159 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:07.187 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:09.215 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:17.385 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:17.628 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:19.950 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:37.761 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:37.761 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:54.440 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:16:54.482 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:17:00.194 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:17:00.529 E  AntennaPod[19419:15a87] [com.apple.coreaudio:AMCP] 211723          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+72s signed
+378s booted, home screen up
+421s installed
+458s launched
+577s watched 40s
+577s input tool ready
+1069s steps done
+1298s recording turned into GIF and contact sheet
+1319s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+7s] AXe ready: v2.2.0-dirty
[+24s] Pillow ready
[+62s] frames.swift compiled
[+62s] all ready
