SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.simplekeyboard (SimpleKeyboard)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.simplekeyboard: 64049
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot app
keyboard add: com.duckyisc00l.simplekeyboard.keyboard
  keyboard extensions iOS knows:  com.duckyisc00l.simplekeyboard.keyboard(6.9) 
serve fixtures/keyboard on port 8766
open http://127.0.0.1:8766/index.html
shot page
tap 50% 22%
shot keyboard-up
ui keyboard-up: Safari | SafariWindow?View=Narrow&BarsKeptMinimized=false&UUID=8D225B | TabDocument?IsLoadedUsingDesktopUserAgent=false&InReaderMode | WebView | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | CapsuleViewController | CapsuleNavigationBar?isSelected=true&isDistractionControlOve | Address | ‎127.0.0.1 | TabBarItemTitle | Toolbar | Previous | Next | Done | Paste | paste | doc.on.clipboard | AutoFill | SystemInputAssistantView | CenterPageView | Typing Predictions | I | The | I’m | UIKeyboardLayoutStar Preview | Q | W | E | R | T | Y | U | O | P | A | S | D | F | G | H | J | K | L | shift | Z | X | C | V | B | N | M | delete | numbers | more | Next keyboard | Simple Keyboard | emoji | Dictate | dictation | space | return | Return
trytap "Next keyboard": tapped
shot keyboard-ours
ui keyboard-ours: Safari | SafariWindow?View=Narrow&BarsKeptMinimized=false&UUID=8D225B | TabDocument?IsLoadedUsingDesktopUserAgent=false&InReaderMode | WebView | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | CapsuleViewController | CapsuleNavigationBar?isSelected=true&isDistractionControlOve | Toolbar | Previous | Next | Done | Paste | paste | doc.on.clipboard | AutoFill | RemoteViewBridge
memory keyboard-ours:
  pid 64049 D4F178E6-5BF0-4B91-ACCC-490E9508BE42/SimpleKeyboard.app/SimpleKeyboard : SimpleKeyboard [64049]: 64-bit Footprint: 71 MB (4096 bytes per page)
  pid 68195 D4F178E6-5BF0-4B91-ACCC-490E9508BE42/SimpleKeyboard.app/PlugIns/Keyboard.a : SimpleKeyboard [68195]: 64-bit Footprint: 68 MB (4096 bytes per page)
extlog: 17 lines (ext-log.txt); keyboard lines:
  2026-12-22 04:21:03.166 Df SimpleKeyboard[64049:26b40] droid: data in the app group group.com.duckyisc00l.simplekeyboard
  2026-12-22 04:21:03.242 Df SimpleKeyboard[64049:26b40] droid: start rkr.simplekeyboard.inputmethod density 2.0 screen 750x1294
  2026-12-22 04:22:58.057 Df SimpleKeyboard[68195:2968c] droid: extension com.duckyisc00l.simplekeyboard.keyboard starting
  2026-12-22 04:22:59.553 Df SimpleKeyboard[68195:2968c] droid: data in the app group group.com.duckyisc00l.simplekeyboard
  2026-12-22 04:22:59.627 Df SimpleKeyboard[68195:2968c] droid: start rkr.simplekeyboard.inputmethod density 2.0 screen 750x1334
  2026-12-22 04:22:59.713 Df SimpleKeyboard[68195:2968c] droid: keyboard rkr.simplekeyboard.inputmethod.latin.LatinIME started
  2026-12-22 04:22:59.923 Df SimpleKeyboard[68195:2968c] droid: keyboard height 232 points
  2026-12-22 04:23:35.388 Df SimpleKeyboard[68195:2968c] droid: keyboard back in a new keyboard view
  2026-12-22 04:23:35.392 Df SimpleKeyboard[68195:2968c] droid: keyboard height 232 points
kbtap: the keyboard is 232 points tall
kbtap 60% 37%
kbtap 75% 11%
shot typed
typed "Hi": PASS
memory after-typing:
  pid 64049 D4F178E6-5BF0-4B91-ACCC-490E9508BE42/SimpleKeyboard.app/SimpleKeyboard : SimpleKeyboard [64049]: 64-bit Footprint: 71 MB (4096 bytes per page)
  pid 68195 D4F178E6-5BF0-4B91-ACCC-490E9508BE42/SimpleKeyboard.app/PlugIns/Keyboard.a : SimpleKeyboard [68195]: 64-bit Footprint: 68 MB (4096 bytes per page)
extlog: 18 lines (ext-log.txt); keyboard lines:
  2026-12-22 04:21:03.166 Df SimpleKeyboard[64049:26b40] droid: data in the app group group.com.duckyisc00l.simplekeyboard
  2026-12-22 04:21:03.242 Df SimpleKeyboard[64049:26b40] droid: start rkr.simplekeyboard.inputmethod density 2.0 screen 750x1294
  2026-12-22 04:22:58.057 Df SimpleKeyboard[68195:2968c] droid: extension com.duckyisc00l.simplekeyboard.keyboard starting
  2026-12-22 04:22:59.553 Df SimpleKeyboard[68195:2968c] droid: data in the app group group.com.duckyisc00l.simplekeyboard
  2026-12-22 04:22:59.627 Df SimpleKeyboard[68195:2968c] droid: start rkr.simplekeyboard.inputmethod density 2.0 screen 750x1334
  2026-12-22 04:22:59.713 Df SimpleKeyboard[68195:2968c] droid: keyboard rkr.simplekeyboard.inputmethod.latin.LatinIME started
  2026-12-22 04:22:59.923 Df SimpleKeyboard[68195:2968c] droid: keyboard height 232 points
  2026-12-22 04:23:35.388 Df SimpleKeyboard[68195:2968c] droid: keyboard back in a new keyboard view
  2026-12-22 04:23:35.392 Df SimpleKeyboard[68195:2968c] droid: keyboard height 232 points
groupfiles keyboard: 0 widget picture(s) from Containers/Data/Application/C8055456-AEC5-4F2D-8848-0CDCB0309ACC/Documents/..; 
after the steps: still running
fps: median 6, p10 3, best 10 over 15 seconds of motion (280 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:29: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d   [x3 similar]
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x2 similar]
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x2 similar]
sim-applog.log:339: [com.apple.extensionkit:NSExtension] in _willPerformHostCallback: block ( UUID: D2733D03-8A0B-413C-834D-E8CC597687B1 error: (null) )   [x2 similar]
sim-applog.log:346: [com.apple.coremedia:] -AVSystemController- +[AVSystemController sharedInstance]: Failed to allocate AVSystemController, numberOfAttempts=1   [x6 similar]
sim-applog.log:349: (UIKitCore) Failed to inherit CoreMedia permissions from 67487: (null)   [x2 similar]
sim-applog.log:409: [com.apple.xpc:connection] [0x1153094b0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 1 ms
perf: warmed the main font in 201 ms (background, from main())
perf: flat views 8, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 10662 ms after launch, 789 ms after main()
perf: stall 129 ms = app code (taps, posts) 66 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 61 ms (20 views), other 1 ms
perf: stall 263 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 13 ms (21 views), other 229 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: 3 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 263.5 ms, runtime work 734 us avg, 1415 us max | so far 1 s drawing, 7 stalls, 3 over 50 ms, longest 263.5 ms, work max 1415 us
perf: text input warmed in 60 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: warmed fallback fonts in 2023 ms (background), each ms: 1129 337 25 11 5 19 0 9 0 6 3 2 16 5 3 19 35 1
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: stall 635 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 635 ms
perf: stall 184 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 184 ms
perf: stall 208 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 208 ms
perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 99 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: main thread busy 789 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 976 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 976 ms
perf: main thread busy 5523 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 5525 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5525 ms
perf: stall 19692 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 19692 ms
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
## last lines of the app's output
2026-12-22 04:21:02.849 SimpleKeyboard[64049:158627] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-22 04:21:02.853 SimpleKeyboard[64049:158627] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@10ba28d0)
2026-12-22 04:21:02.853 SimpleKeyboard[64049:158627] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@10ba24b0)
2026-12-22 04:21:02.911 SimpleKeyboard[64049:158528] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-22 04:21:03.009 SimpleKeyboard[64049:158627] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-22 04:21:03.011 SimpleKeyboard[64049:158627] netcheck: KeyStore BKS ok (0 entries)
2026-12-22 04:21:03.166 SimpleKeyboard[64049:158528] droid: data in the app group group.com.duckyisc00l.simplekeyboard
2026-12-22 04:21:03.242 SimpleKeyboard[64049:158528] droid: start rkr.simplekeyboard.inputmethod density 2.0 screen 750x1294
2026-12-22 04:21:03.246 SimpleKeyboard[64049:158528] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-22 04:21:03.257 SimpleKeyboard[64049:158528] droid: content frame 0,20 375x647 of 375x667 points
2026-12-22 04:21:03.288 SimpleKeyboard[64049:158627] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-22 04:21:03.396 SimpleKeyboard[64049:158528] perf: first text measure on the main thread 1 ms
2026-12-22 04:21:03.423 SimpleKeyboard[64049:158640] perf: warmed the main font in 201 ms (background, from main())
2026-12-22 04:21:03.461 SimpleKeyboard[64049:158528] perf: flat views 8, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-22 04:21:03.461 SimpleKeyboard[64049:158528] perf: first frame 10662 ms after launch, 789 ms after main()
2026-12-22 04:21:03.462 SimpleKeyboard[64049:158528] perf: stall 129 ms = app code (taps, posts) 66 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 61 ms (20 views), other 1 ms
2026-12-22 04:21:03.464 SimpleKeyboard[64049:158528] I/p2: Loading subtypes: 
2026-12-22 04:21:03.725 SimpleKeyboard[64049:158528] perf: stall 263 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 13 ms (21 views), other 229 ms
2026-12-22 04:21:03.799 SimpleKeyboard[64049:158528] perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
2026-12-22 04:21:03.800 SimpleKeyboard[64049:158528] frames: display link silent, using timers at 60 Hz
2026-12-22 04:21:04.337 SimpleKeyboard[64049:158528] perf: 3 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 263.5 ms, runtime work 734 us avg, 1415 us max | so far 1 s drawing, 7 stalls, 3 over 50 ms, longest 263.5 ms, work max 1415 us
2026-12-22 04:21:05.798 SimpleKeyboard[64049:158528] ax: check ok, 7 views hold painted text, 10 elements
2026-12-22 04:21:06.329 SimpleKeyboard[64049:158528] perf: text input warmed in 60 ms
2026-12-22 04:21:06.334 SimpleKeyboard[64049:158528] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
2026-12-22 04:21:08.450 SimpleKeyboard[64049:158640] perf: warmed fallback fonts in 2023 ms (background), each ms: 1129 337 25 11 5 19 0 9 0 6 3 2 16 5 3 19 35 1
2026-12-22 04:21:22.085 SimpleKeyboard[64049:158528] perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
2026-12-22 04:21:38.335 SimpleKeyboard[64049:158528] perf: stall 635 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 635 ms
2026-12-22 04:21:38.519 SimpleKeyboard[64049:158528] perf: stall 184 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 184 ms
2026-12-22 04:21:39.855 SimpleKeyboard[64049:158528] perf: stall 208 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 208 ms
2026-12-22 04:21:40.294 SimpleKeyboard[64049:158528] perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
2026-12-22 04:21:41.887 SimpleKeyboard[64049:158528] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-22 04:21:55.702 SimpleKeyboard[64049:158528] perf: stall 99 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
2026-12-22 04:22:18.154 SimpleKeyboard[64049:158528] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-22 04:22:27.545 SimpleKeyboard[64049:158642] perf: main thread busy 789 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-22 04:22:27.731 SimpleKeyboard[64049:158528] perf: stall 976 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 976 ms
2026-12-22 04:22:35.315 SimpleKeyboard[64049:158642] perf: main thread busy 5523 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-22 04:22:36.634 SimpleKeyboard[64049:158528] perf: stall 5525 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5525 ms
2026-12-22 04:22:52.987 SimpleKeyboard[64049:158528] perf: stall 19692 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 19692 ms
2026-12-22 04:22:56.230 SimpleKeyboard[64049:158528] perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
2026-12-22 04:22:56.819 SimpleKeyboard[64049:158528] perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-22 04:23:35.441 Df SimpleKeyboard[68195:2968c] [com.apple.runningboard:process] Hit the server for a process handle 1c9b423d00010a63 that resolved to: [xpcservice<com.duckyisc00l.simplekeyboard.keyboard(no host)>{vt hash: 0}:68195]
2026-12-22 04:23:35.475 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:ViewServiceSessionActivityTracking] Activity: viewControllerAppearance; appearState: appeared; window: <_UIHostedWindow: 0x114f1ee80>; provider: <_UIViewServiceViewControllerOperator: 0x11680d000>; session: 0D3BC882-1801-4088-8535-21EC49F6D034
2026-12-22 04:23:58.670 Df SimpleKeyboard[68195:2968c] ax: check ok, 0 views hold painted text, 0 elements
2026-12-22 04:24:59.537 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b01960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 04:24:59.537 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 04:24:59.537 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <_UIHostedWindow: 0x114f1ee80>; contextId: 0xD17AC479
2026-12-22 04:24:59.538 A  SimpleKeyboard[68195:2968c] (UIKitCore) send gesture actions
2026-12-22 04:24:59.538 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:ViewServiceSessionActivityTracking] Activity: userInteraction; window: <_UIHostedWindow: 0x114f1ee80>; provider: <_UIViewServiceViewControllerOperator: 0x11680d000>; session: 0D3BC882-1801-4088-8535-21EC49F6D034
2026-12-22 04:24:59.563 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b01960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 04:24:59.563 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 04:24:59.563 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <_UIHostedWindow: 0x114f1ee80>; contextId: 0xD17AC479
2026-12-22 04:24:59.569 Df SimpleKeyboard[68195:2968c] perf: keyboard edit 26.6 ms after the touch
2026-12-22 04:24:59.571 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b01960; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-22 04:24:59.581 Df SimpleKeyboard[68195:2968c] I/LatinIME: Update Selection. Cursor position = 1,1
2026-12-22 04:25:03.345 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b01960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 04:25:03.345 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 04:25:03.346 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <_UIHostedWindow: 0x114f1ee80>; contextId: 0xD17AC479
2026-12-22 04:25:03.346 A  SimpleKeyboard[68195:2968c] (UIKitCore) send gesture actions
2026-12-22 04:25:03.346 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:ViewServiceSessionActivityTracking] Activity: userInteraction; window: <_UIHostedWindow: 0x114f1ee80>; provider: <_UIViewServiceViewControllerOperator: 0x11680d000>; session: 0D3BC882-1801-4088-8535-21EC49F6D034
2026-12-22 04:25:03.354 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b01960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 04:25:03.355 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 04:25:03.355 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <_UIHostedWindow: 0x114f1ee80>; contextId: 0xD17AC479
2026-12-22 04:25:03.355 Df SimpleKeyboard[68195:2968c] perf: keyboard edit 9.2 ms after the touch
2026-12-22 04:25:03.362 Df SimpleKeyboard[68195:2968c] I/LatinIME: Update Selection. Cursor position = 2,2
2026-12-22 04:25:03.370 Df SimpleKeyboard[68195:2968c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b01960; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
## where the time went
+0s start
+14s signed
+354s booted, home screen up
+469s installed
+480s launched
+516s watched 20s
+516s input tool ready
+812s steps done
+925s recording turned into GIF and contact sheet
+932s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+18s] Pillow ready
[+45s] frames.swift compiled
[+45s] all ready
