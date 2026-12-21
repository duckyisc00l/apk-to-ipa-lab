SUMMARY: PASS. launched, still running, crash reports 0, steps 9 ok / 0 failed, expects 2 passed / 0 failed

app: com.duckyisc00l.homecheck (HomeCheck)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.homecheck: 26422
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot app
groupfiles start: 3 widget picture(s) from Containers/Shared/AppGroup/8D0F73EF-3155-4E4C-8823-186EB08EC1DC; {"id":12,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.3750,"y":0.5497,"w":0.2500,"h":0.0812}]}{"id":11,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.3750,"y":0.6118,"w":0.2500,"h":0.1824}]}{"id":10,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.2324,"y":0.6118,"w":0.5353,"h":0.1824}]}
open com.duckyisc00l.homecheck://lab-widget?id=10&n=1
  answered Open (at 255 364)
open com.duckyisc00l.homecheck://lab-widget?id=10&n=0
shot after-widget-taps
expect "Count: 1": PASS
groupfiles after: 3 widget picture(s) from Containers/Shared/AppGroup/8D0F73EF-3155-4E4C-8823-186EB08EC1DC; {"id":12,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.3750,"y":0.5497,"w":0.2500,"h":0.0812}]}{"id":11,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.3750,"y":0.6118,"w":0.2500,"h":0.1824}]}{"id":10,"places":[{"n":0,"x":0.0000,"y":0.0000,"w":1.0000,"h":1.0000},{"n":1,"x":0.2324,"y":0.6118,"w":0.5353,"h":0.1824}]}
memory app:
  pid 26422 2F634543-1F7B-4E45-861E-CD335CE30EA6/HomeCheck.app/HomeCheck : HomeCheck [26422]: 64-bit Footprint: 71 MB (4096 bytes per page)
serve fixtures/keyboard on port 8766
open http://127.0.0.1:8766/share.html
shot page
ui page: (no text in the accessibility tree: a game view, or not loaded yet)
sheet "Share": up (try 2)
shot share-sheet
ui share-sheet: Safari | dismiss popup | PopoverDismissRegion | SafariWindow?View=Narrow&BarsKeptMinimized=false&UUID=5BE021 | TabDocument?IsLoadedUsingDesktopUserAgent=false&InReaderMode | WebView | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | CapsuleViewController | capsule_with_toolbar_shadow | CapsuleNavigationBar?isSelected=true&isDistractionControlOve | Page Menu | PageFormatMenuButton | Address | ‎127.0.0.1 | TabBarItemTitle | refresh | ReloadButton | Toolbar | BottomBrowserToolbar | Back | BackButton | Forward | ForwardButton | Share | ShareButton | Show Bookmarks | SidebarButton | Tabs | TabOverviewButton | ActivityListView | ShareSheet.RemoteContainerView
tap 58% 73%
tap 58% 73%
shot share-entry
ui share-entry: Safari | dismiss popup | PopoverDismissRegion | SafariWindow?View=Narrow&BarsKeptMinimized=false&UUID=5BE021 | TabDocument?IsLoadedUsingDesktopUserAgent=false&InReaderMode | WebView | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | CapsuleViewController | capsule_with_toolbar_shadow | CapsuleNavigationBar?isSelected=true&isDistractionControlOve | Page Menu | PageFormatMenuButton | Address | ‎127.0.0.1 | TabBarItemTitle | refresh | ReloadButton | Toolbar | BottomBrowserToolbar | Back | BackButton | Forward | ForwardButton | Share | ShareButton | Show Bookmarks | SidebarButton | Tabs | TabOverviewButton | ActivityListView | ShareSheet.RemoteContainerView | RemoteViewBridge
memory share:
  pid 26422 2F634543-1F7B-4E45-861E-CD335CE30EA6/HomeCheck.app/HomeCheck : HomeCheck [26422]: 64-bit Footprint: 67 MB (4096 bytes per page)
  pid 39834 2F634543-1F7B-4E45-861E-CD335CE30EA6/HomeCheck.app/PlugIns/Share.appex/Hom : HomeCheck [39834]: 64-bit Footprint: 56 MB (4096 bytes per page)
extlog: 23 lines (ext-log.txt); keyboard lines:
  2026-12-21 22:40:26.252 Df HomeCheck[39834:1a05a] droid: extension com.duckyisc00l.homecheck.share starting
tap 15% 31%
shot after-share
open com.duckyisc00l.homecheck://lab-widget?id=10&n=0
expect "Shared:": PASS
shot app-after-share
extlog: 26 lines (ext-log.txt); keyboard lines:
  2026-12-21 22:40:26.252 Df HomeCheck[39834:1a05a] droid: extension com.duckyisc00l.homecheck.share starting
after the steps: still running
fps: median 8, p10 3, best 9 over 10 seconds of motion (278 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 10s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:130: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x2 similar]
sim-applog.log:131: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x2 similar]
sim-applog.log:436: [com.apple.extensionkit:NSExtension] in _willPerformHostCallback: block ( UUID: 600033CD-784B-404C-988E-1ED65812B75F error: (null) )
sim-applog.log:439: [com.apple.coremedia:] -AVSystemController- +[AVSystemController sharedInstance]: Failed to allocate AVSystemController, numberOfAttempts=1   [x3 similar]
sim-applog.log:442: (UIKitCore) Failed to inherit CoreMedia permissions from 32950: (null)
sim-applog.log:482: NSError,
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 202 ms (background, from main())
perf: flat views 8, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 13045 ms after launch, 736 ms after main()
perf: stall 70 ms = app code (taps, posts) 20 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 65 ms (12 views), other 0 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 70.7 ms, runtime work 3 us avg, 3 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 70.7 ms, work max 3 us
perf: stall 66 ms = app code (taps, posts) 63 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 2 ms
perf: warmed 3 view classes in 1 ms (background)
perf: stall 99 ms = app code (taps, posts) 93 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 5 ms
perf: text input warmed in 42 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: main thread busy 738 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 1476 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2188 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2945 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 5069 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 5866 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 6060 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 6060 ms
perf: stall 396 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 396 ms
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: stall 248 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 248 ms
perf: warmed fallback fonts in 23627 ms (background), each ms: 22280 599 61 164 39 41 0 2 3 21 6 4 8 3 5 0 7 0
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 93 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 93 ms
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 110 ms
perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
perf: flat views 25, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 57 ms = app code (taps, posts) 50 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 6 ms
perf: stall 58 ms = app code (taps, posts) 55 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 2 ms
perf: 3 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 58.4 ms, runtime work 162 us avg, 322 us max | so far 2 s drawing, 113 stalls, 26 over 50 ms, longest 70.7 ms, work max 322 us
perf: stall 165 ms = app code (taps, posts) 162 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 2 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 88 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 89 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 89 ms
perf: main thread busy 765 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 1491 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 1590 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1590 ms
perf: main thread busy 26924 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 26938 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 26938 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 304136 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304136 ms
perf: main thread busy 304136 ms, at: AbstractStringBuilder.enlargeBuffer:94 < AbstractStringBuilder.append0:145 < StringBuilder.append:216 < IosPerf.check:117 < IosPerf.beat:95 < IosPerf.access$000:18 < IosPerf$1.run:28 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:113
perf: flat views 42, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 3 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.8 ms, runtime work 437 us avg, 873 us max | so far 3 s drawing, 206 stalls, 40 over 50 ms, longest 70.7 ms, work max 873 us
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 118 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 118 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 90 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
## last lines of the app's output
2026-12-21 22:35:47.851 HomeCheck[26422:72530] perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
2026-12-21 22:35:58.386 HomeCheck[26422:72530] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-21 22:35:59.059 HomeCheck[26422:72530] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-21 22:36:11.318 HomeCheck[26422:72530] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-21 22:36:15.039 HomeCheck[26422:72530] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-21 22:36:15.079 HomeCheck[26422:72530] perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 88 ms
2026-12-21 22:36:15.360 HomeCheck[26422:72530] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-21 22:36:16.785 HomeCheck[26422:72530] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-21 22:36:20.158 HomeCheck[26422:72530] perf: stall 89 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 89 ms
2026-12-21 22:36:53.608 HomeCheck[26422:72623] perf: main thread busy 765 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-21 22:36:54.321 HomeCheck[26422:72623] perf: main thread busy 1491 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-21 22:36:54.419 HomeCheck[26422:72530] perf: stall 1590 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1590 ms
2026-12-21 22:37:21.973 HomeCheck[26422:72623] perf: main thread busy 26924 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-21 22:37:21.974 HomeCheck[26422:72530] perf: stall 26938 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 26938 ms
2026-12-21 22:37:32.063 HomeCheck[26422:72530] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-21 22:42:42.919 HomeCheck[26422:72530] perf: stall 304136 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304136 ms
2026-12-21 22:42:42.923 HomeCheck[26422:72623] perf: main thread busy 304136 ms, at: AbstractStringBuilder.enlargeBuffer:94 < AbstractStringBuilder.append0:145 < StringBuilder.append:216 < IosPerf.check:117 < IosPerf.beat:95 < IosPerf.access$000:18 < IosPerf$1.run:28 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-21 22:42:42.938 HomeCheck[26422:72530] droid: widget tap 10 place 0
2026-12-21 22:42:42.964 HomeCheck[26422:72530] perf: flat views 42, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-21 22:42:43.919 HomeCheck[26422:72530] perf: 3 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.8 ms, runtime work 437 us avg, 873 us max | so far 3 s drawing, 206 stalls, 40 over 50 ms, longest 70.7 ms, work max 873 us
2026-12-21 22:43:18.806 HomeCheck[26422:72530] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:43:35.121 HomeCheck[26422:72530] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-21 22:43:58.106 HomeCheck[26422:72530] perf: stall 118 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 118 ms
2026-12-21 22:43:58.176 HomeCheck[26422:72530] perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
2026-12-21 22:45:20.883 HomeCheck[26422:72530] perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
2026-12-21 22:45:22.041 HomeCheck[26422:72530] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:45:23.301 HomeCheck[26422:72530] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-21 22:45:25.515 HomeCheck[26422:72530] perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 90 ms
2026-12-21 22:45:27.360 HomeCheck[26422:72530] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-21 22:45:30.725 HomeCheck[26422:72530] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 22:45:35.856 HomeCheck[26422:72530] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 22:45:43.495 HomeCheck[26422:72530] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-21 22:45:43.518 HomeCheck[26422:72530] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-21 22:45:47.022 HomeCheck[26422:72530] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:45:50.726 HomeCheck[26422:72530] perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
2026-12-21 22:45:51.155 HomeCheck[26422:72530] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-21 22:45:51.447 HomeCheck[26422:72530] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-21 22:45:54.797 HomeCheck[26422:72530] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:46:18.729 HomeCheck[26422:72530] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-21 22:46:19.233 HomeCheck[26422:72530] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-21 22:42:43.356 Df HomeCheck[26422:11b52] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.homecheck-default  persistentID: A301878D-BD39-4C38-BFF1-4925690CA453
2026-12-21 22:42:43.359 Df HomeCheck[26422:11b52] [com.apple.UIKit:Application] Deactivation reason removed: 12; deactivation reasons: 4128 -> 32; animating application lifecycle event: 1
2026-12-21 22:42:43.359 Df HomeCheck[26422:11b52] [com.apple.KeyboardArbiter:Client] Send setDeactivating: N (-DeactivationReason:SuspendedEventsOnly)
2026-12-21 22:42:43.360 Df HomeCheck[26422:11b52] [com.apple.UIKit:Application] Deactivation reason removed: 5; deactivation reasons: 32 -> 0; animating application lifecycle event: 0
2026-12-21 22:42:43.919 Df HomeCheck[26422:11b52] perf: 3 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.8 ms, runtime work 437 us avg, 873 us max | so far 3 s drawing, 206 stalls, 40 over 50 ms, longest 70.7 ms, work max 873 us
2026-12-21 22:43:18.800 Df HomeCheck[26422:11b52] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:43:35.121 Df HomeCheck[26422:11b52] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-21 22:43:58.106 Df HomeCheck[26422:11b52] perf: stall 118 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 118 ms
2026-12-21 22:43:58.176 Df HomeCheck[26422:11b52] perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
2026-12-21 22:45:20.883 Df HomeCheck[26422:11b52] perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
2026-12-21 22:45:22.041 Df HomeCheck[26422:11b52] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:45:23.300 Df HomeCheck[26422:11b52] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-21 22:45:25.514 Df HomeCheck[26422:11b52] perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 90 ms
2026-12-21 22:45:27.360 Df HomeCheck[26422:11b52] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-21 22:45:30.725 Df HomeCheck[26422:11b52] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 22:45:35.849 Df HomeCheck[26422:11b52] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 22:45:43.467 Df HomeCheck[26422:11b52] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-21 22:45:43.516 Df HomeCheck[26422:11b52] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-21 22:45:47.022 Df HomeCheck[26422:11b52] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:45:50.725 Df HomeCheck[26422:11b52] perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
2026-12-21 22:45:51.147 Df HomeCheck[26422:11b52] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-21 22:45:51.447 Df HomeCheck[26422:11b52] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-21 22:45:54.797 Df HomeCheck[26422:11b52] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 22:46:18.729 Df HomeCheck[26422:11b52] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-21 22:46:19.230 Df HomeCheck[26422:11b52] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
## where the time went
+0s start
+106s signed
+455s booted, home screen up
+531s installed
+544s launched
+562s watched 10s
+562s input tool ready
+1167s steps done
+1297s recording turned into GIF and contact sheet
+1303s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+5s] AXe ready: v2.3.0-dirty
[+23s] Pillow ready
[+49s] frames.swift compiled
[+49s] all ready
