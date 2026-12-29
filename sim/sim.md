SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.hexagonshooter (HexagonShooter)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.hexagonshooter: 6306
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-menu
tap 50% 75.8% (try 3)
shot 1-after-play
tap 50% 30%
tap 75% 50% (try 2)
tap 25% 62%
shot 2-tapped
shot 3-later
after the steps: still running
fps: median 3, p10 3, best 4 over 5 seconds of motion (374 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:6: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:7: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:26: lx: dlsym libiconv_open: not found
sim-console.log:27: lx: dlsym libiconv: not found
sim-console.log:28: lx: dlsym libiconv_close: not found
sim-console.log:29: lx: dlsym iconv_open: not found
sim-console.log:30: lx: dlsym iconv: not found
sim-console.log:31: lx: dlsym iconv_close: not found
sim-console.log:32: lx: dlsym bsd_iconv_open: not found
sim-console.log:33: lx: dlsym bsd_iconv: not found
sim-console.log:34: lx: dlsym bsd_iconv_close: not found
sim-console.log:35: lx: dlsym rpl_iconv_open: not found
sim-console.log:36: lx: dlsym rpl_iconv: not found
sim-console.log:37: lx: dlsym rpl_iconv_close: not found
sim-console.log:40: lx: dlsym locale_charset: not found
sim-console.log:274: objc[6306]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12e494310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:175: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:176: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:217: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:320: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:329: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5882 ms after launch, 637 ms after main()
perf: startup (ms after main): app delegate 85, didFinishLaunching 119, native libraries 146, droid start 343, Application made 344, providers 356, Application.onCreate 364, window 384, GodotApp resumed 609, GodotApp.onCreate 609, first frame 637
perf: stall 183 ms = app code (taps, posts) 145 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 46 ms (13 views), other 0 ms
perf: warmed the main font in 89 ms (background, from main())
perf: 48 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 183.7 ms, runtime work 81 us avg, 1107 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 183.7 ms, work max 1107 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 24 us avg, 39 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 183.7 ms, work max 1107 us
perf: text input warmed in 23 ms
perf: warmed fallback fonts in 1945 ms (background), each ms: 235 264 15 145 547 197 0 8 28 13 12 3 5 31 1 0 1 0
perf: startup at 15 s (ms after main): app delegate 85, didFinishLaunching 119, native libraries 146, droid start 343, Application made 344, providers 356, Application.onCreate 364, window 384, GodotApp resumed 609, GodotApp.onCreate 609, text input warmed 5413
perf: GL frames shown 1, first one (1206x2334, Metal)
perf: warmed 9 view classes in 17668 ms (background)
perf: GL frames shown 10, 0.7 fps since the first (1206x2334, Metal)
perf: GL frames shown 100, 6.9 fps since the first (1206x2334, Metal)
perf: GL frames shown 1000, 35.6 fps since the first (1206x2334, Metal)
perf: GL frames shown 2000, 25.1 fps since the first (1206x2334, Metal)
perf: GL frames shown 3000, 30.8 fps since the first (1206x2334, Metal)
perf: GL frames shown 4000, 32.8 fps since the first (1206x2334, Metal)
perf: GL frames shown 5000, 35.7 fps since the first (1206x2334, Metal)
perf: stall 257 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 257 ms
perf: stall 163 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 163 ms
perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: GL frames shown 6000, 37.5 fps since the first (1206x2334, Metal)
perf: GL frames shown 7000, 38.8 fps since the first (1206x2334, Metal)
perf: GL frames shown 8000, 39.7 fps since the first (1206x2334, Metal)
perf: GL frames shown 9000, 41.0 fps since the first (1206x2334, Metal)
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 103 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: GL frames shown 10000, 41.3 fps since the first (1206x2334, Metal)
perf: GL frames shown 11000, 41.7 fps since the first (1206x2334, Metal)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: GL frames shown 12000, 42.3 fps since the first (1206x2334, Metal)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: GL frames shown 13000, 43.1 fps since the first (1206x2334, Metal)
perf: GL frames shown 14000, 43.6 fps since the first (1206x2334, Metal)
perf: GL frames shown 15000, 43.7 fps since the first (1206x2334, Metal)
perf: GL frames shown 16000, 43.7 fps since the first (1206x2334, Metal)
perf: GL frames shown 17000, 43.8 fps since the first (1206x2334, Metal)
## last lines of the app's output
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:53:01.513 HexagonShooter[6306:24106] perf: GL frames shown 2000, 25.1 fps since the first (1206x2334, Metal)
2026-12-29 09:53:19.249 HexagonShooter[6306:24106] perf: GL frames shown 3000, 30.8 fps since the first (1206x2334, Metal)
2026-12-29 09:53:43.588 HexagonShooter[6306:24106] perf: GL frames shown 4000, 32.8 fps since the first (1206x2334, Metal)
2026-12-29 09:54:01.908 HexagonShooter[6306:24106] perf: GL frames shown 5000, 35.7 fps since the first (1206x2334, Metal)
2026-12-29 09:54:06.735 HexagonShooter[6306:24040] perf: stall 257 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 257 ms
2026-12-29 09:54:06.897 HexagonShooter[6306:24040] perf: stall 163 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 163 ms
objc[6306]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12e494310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x12e360398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-29 09:54:08.598 HexagonShooter[6306:24040] perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
2026-12-29 09:54:15.823 HexagonShooter[6306:24040] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-29 09:54:21.549 HexagonShooter[6306:24106] perf: GL frames shown 6000, 37.5 fps since the first (1206x2334, Metal)
2026-12-29 09:54:42.229 HexagonShooter[6306:24106] perf: GL frames shown 7000, 38.8 fps since the first (1206x2334, Metal)
2026-12-29 09:55:03.169 HexagonShooter[6306:24106] perf: GL frames shown 8000, 39.7 fps since the first (1206x2334, Metal)
2026-12-29 09:55:21.298 HexagonShooter[6306:24106] perf: GL frames shown 9000, 41.0 fps since the first (1206x2334, Metal)
2026-12-29 09:55:34.315 HexagonShooter[6306:24040] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_shouldDispatchInputToRenderThread
2026-12-29 09:55:41.464 HexagonShooter[6306:24040] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-29 09:55:41.470 HexagonShooter[6306:24040] perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 103 ms
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_dispatchTouchEvent
2026-12-29 09:55:41.775 HexagonShooter[6306:24040] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/60BB4D2A-D937-4E8C-A925-9A6581B81C08/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/d8feb72523750ca669bbdda01f449da01ecc44a168b80b262933100c8e3adc44/0dbbed6d938e24245d20bf391773fdfdd02016ed.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/60BB4D2A-D937-4E8C-A925-9A6581B81C08/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/d8feb72523750ca669bbdda01f449da01ecc44a168b80b262933100c8e3adc44/0dbbed6d938e24245d20bf391773fdfdd02016ed.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/60BB4D2A-D937-4E8C-A925-9A6581B81C08/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/d8feb72523750ca669bbdda01f449da01ecc44a168b80b262933100c8e3adc44/0dbbed6d938e24245d20bf391773fdfdd02016ed.cache: No such file or directory
2026-12-29 09:55:43.835 HexagonShooter[6306:24106] perf: GL frames shown 10000, 41.3 fps since the first (1206x2334, Metal)
2026-12-29 09:56:05.774 HexagonShooter[6306:24106] perf: GL frames shown 11000, 41.7 fps since the first (1206x2334, Metal)
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/60BB4D2A-D937-4E8C-A925-9A6581B81C08/Documents/droid-data/files/highscore.cfg: No such file or directory
2026-12-29 09:56:07.485 HexagonShooter[6306:24040] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-29 09:56:07.845 HexagonShooter[6306:24040] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-29 09:56:25.148 HexagonShooter[6306:24106] perf: GL frames shown 12000, 42.3 fps since the first (1206x2334, Metal)
2026-12-29 09:56:26.019 HexagonShooter[6306:24040] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-29 09:56:26.374 HexagonShooter[6306:24040] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-29 09:56:35.164 HexagonShooter[6306:24040] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-29 09:56:35.633 HexagonShooter[6306:24040] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-29 09:56:43.007 HexagonShooter[6306:24106] perf: GL frames shown 13000, 43.1 fps since the first (1206x2334, Metal)
2026-12-29 09:57:03.052 HexagonShooter[6306:24106] perf: GL frames shown 14000, 43.6 fps since the first (1206x2334, Metal)
2026-12-29 09:57:24.751 HexagonShooter[6306:24106] perf: GL frames shown 15000, 43.7 fps since the first (1206x2334, Metal)
2026-12-29 09:57:47.485 HexagonShooter[6306:24106] perf: GL frames shown 16000, 43.7 fps since the first (1206x2334, Metal)
2026-12-29 09:58:09.391 HexagonShooter[6306:24106] perf: GL frames shown 17000, 43.8 fps since the first (1206x2334, Metal)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 09:56:26.017 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10e988d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 09:56:26.017 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 09:56:26.017 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10ea28000>; contextId: 0x4C634B5F
2026-12-29 09:56:26.019 Df HexagonShooter[6306:5de8] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-29 09:56:26.073 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10e988d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 09:56:26.073 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 09:56:26.073 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10ea28000>; contextId: 0x4C634B5F
2026-12-29 09:56:26.086 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10e988d00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 09:56:26.374 Df HexagonShooter[6306:5de8] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-29 09:56:35.163 Df HexagonShooter[6306:5de8] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.hexagonshooter-default
2026-12-29 09:56:35.163 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10e988d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 09:56:35.164 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 09:56:35.164 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10ea28000>; contextId: 0x4C634B5F
2026-12-29 09:56:35.164 Df HexagonShooter[6306:5de8] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-29 09:56:35.246 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10e988d00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 09:56:35.332 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10e988d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 09:56:35.333 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 09:56:35.333 Df HexagonShooter[6306:5de8] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10ea28000>; contextId: 0x4C634B5F
2026-12-29 09:56:35.633 Df HexagonShooter[6306:5de8] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-29 09:56:43.007 Df HexagonShooter[6306:5e2a] perf: GL frames shown 13000, 43.1 fps since the first (1206x2334, Metal)
2026-12-29 09:57:03.052 Df HexagonShooter[6306:5e2a] perf: GL frames shown 14000, 43.6 fps since the first (1206x2334, Metal)
2026-12-29 09:57:24.751 Df HexagonShooter[6306:5e2a] perf: GL frames shown 15000, 43.7 fps since the first (1206x2334, Metal)
2026-12-29 09:57:47.485 Df HexagonShooter[6306:5e2a] perf: GL frames shown 16000, 43.7 fps since the first (1206x2334, Metal)
2026-12-29 09:58:08.501 Df HexagonShooter[6306:5e14] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
2026-12-29 09:58:09.391 Df HexagonShooter[6306:5e2a] perf: GL frames shown 17000, 43.8 fps since the first (1206x2334, Metal)
## where the time went
+0s start
+277s simulator booted by prep.sh
+298s signed
+298s booted, home screen up
+316s installed
+322s launched
+472s watched 45s
+472s input tool ready
+699s steps done
+781s recording turned into GIF and contact sheet
+789s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+11s] Pillow ready
[+24s] frames.swift compiled
[+28s] fps.swift compiled
[+123s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+289s] simulator booted
[+289s] all ready
