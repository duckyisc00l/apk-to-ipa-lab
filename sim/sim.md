SUMMARY: FAIL. launched, still running, crash reports 0, steps 1 ok / 4 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.openhole (OpenHole)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.openhole: 41159
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 50% FAILED: Error: The input was refused. No input was sent.
shot 1-howto
tap 50% 93% FAILED: Error: The input was refused. No input was sent.
shot 2-menu
tap 50% 55% (input stopped part way: may have gone through)
shot 3-after-menu-tap
swipe 50%,60% -> 75%,50% FAILED: Error: The input was refused. No input was sent.
swipe 50%,60% -> 25%,70% FAILED: Error: The input was refused. No input was sent.
shot 4-dragged
after the steps: still running
fps: no motion seen (31 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
input: AXe restarted
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: lx: dlsym libiconv_open: not found
sim-console.log:25: lx: dlsym libiconv: not found
sim-console.log:26: lx: dlsym libiconv_close: not found
sim-console.log:27: lx: dlsym iconv_open: not found
sim-console.log:28: lx: dlsym iconv: not found
sim-console.log:29: lx: dlsym iconv_close: not found
sim-console.log:30: lx: dlsym bsd_iconv_open: not found
sim-console.log:31: lx: dlsym bsd_iconv: not found
sim-console.log:32: lx: dlsym bsd_iconv_close: not found
sim-console.log:33: lx: dlsym rpl_iconv_open: not found
sim-console.log:34: lx: dlsym rpl_iconv: not found
sim-console.log:35: lx: dlsym rpl_iconv_close: not found
sim-console.log:38: lx: dlsym locale_charset: not found
sim-console.log:88: objc[41159]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x119b00310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:141: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:275: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:285: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 143 ms (background, from main())
perf: first frame 4101 ms after launch, 1020 ms after main()
perf: stall 269 ms = app code (taps, posts) 185 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 100 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
perf: 13 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 269.3 ms, runtime work 44 us avg, 256 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 269.3 ms, work max 256 us
perf: warmed 9 view classes in 1 ms (background)
perf: text input warmed in 80 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: GL frames shown 1, first one (1206x2334)
perf: warmed fallback fonts in 969 ms (background), each ms: 223 112 39 20 25 27 0 41 11 24 4 5 0 5 16 2 1 1
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 82 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## last lines of the app's output
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_shouldDispatchInputToRenderThread
2026-12-28 18:36:53.836 OpenHole[41159:113426] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:36:53.839 OpenHole[41159:113426] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 82 ms
2026-12-28 18:36:54.146 OpenHole[41159:113426] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/316c9ede7a8ea270932a1f1d2d407f8855f5033e.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/316c9ede7a8ea270932a1f1d2d407f8855f5033e.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/316c9ede7a8ea270932a1f1d2d407f8855f5033e.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/8dd6008c9b96dfab8d780bdc4e20d7690d3cda08.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/8dd6008c9b96dfab8d780bdc4e20d7690d3cda08.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/8dd6008c9b96dfab8d780bdc4e20d7690d3cda08.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/c9896bece58ff5f6a12e9882a6068abe0aae4636.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/c9896bece58ff5f6a12e9882a6068abe0aae4636.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/c9896bece58ff5f6a12e9882a6068abe0aae4636.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/aafc0c2923126042a0686ca15c5c8333692f5b64.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/aafc0c2923126042a0686ca15c5c8333692f5b64.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/SceneShaderGLES3/e0035651aed114f69bc48f3aeb8826b38659393011875fb62fc74c20cc59b91f/aafc0c2923126042a0686ca15c5c8333692f5b64.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/40E90FCB-1545-4951-BB7A-24327AF94F78/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_dispatchTouchEvent
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:29:00.616 Df OpenHole[41159:1bbb8] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:36:00.164 E  OpenHole[41159:1bc37] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:36:53.800 Df OpenHole[41159:1bb12] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.openhole-default
2026-12-28 18:36:53.802 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11399cb00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:36:53.802 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:36:53.802 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a50400>; contextId: 0xFD54A924
2026-12-28 18:36:53.836 Df OpenHole[41159:1bb12] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:36:53.839 Df OpenHole[41159:1bb12] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 82 ms
2026-12-28 18:36:53.839 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11399cb00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:36:53.840 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:36:53.840 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a50400>; contextId: 0xFD54A924
2026-12-28 18:36:53.843 Df OpenHole[41159:1bb12] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11399cb00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 18:36:53.882 E  OpenHole[41159:1bc37] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:36:54.146 Df OpenHole[41159:1bb12] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-28 18:37:20.381 A  OpenHole[41159:1bb84] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-28 18:37:20.390 A  OpenHole[41159:1bb84] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-28 18:39:22.012 E  OpenHole[41159:1bc37] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+0s simulator booted by prep.sh
+3s signed
+3s booted, home screen up
+5s installed
+8s launched
+79s watched 45s
+79s input tool ready
+822s steps done
+832s recording turned into GIF and contact sheet
+835s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+53s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+232s] simulator booted
[+232s] all ready
