SUMMARY: FAIL. launched, still running, crash reports 0, steps 0 ok / 3 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.bounceecho (BounceEcho)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.bounceecho: 74305
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-menu
tap 50% 71% FAILED: Error: The input was refused. No input was sent.
shot 1-after-play
hold 85% 80% 1.5s FAILED: Error: The input was refused. No input was sent.
hold 15% 80% 1.0s FAILED: Error: The input was refused. No input was sent.
shot 2-moved
after the steps: still running
fps: no motion seen (22 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
input: AXe restarted
Error: The input was refused. No input was sent.
Error: Device input is quarantined; nothing was sent. Check the simulator, then delete /var/folders/td/609dj45d7gl546wl1mn7dsbh0000gn/T/axe-hid-501/e39a8e72c16a28c-c8f1808a8cb74f3d-v3.sock.quarantine.json to allow input again.
Error: The input was refused. No input was sent.
Error: Display enumeration timed out. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym libiconv_open: not found
sim-console.log:28: lx: dlsym libiconv: not found
sim-console.log:29: lx: dlsym libiconv_close: not found
sim-console.log:30: lx: dlsym iconv_open: not found
sim-console.log:31: lx: dlsym iconv: not found
sim-console.log:32: lx: dlsym iconv_close: not found
sim-console.log:33: lx: dlsym bsd_iconv_open: not found
sim-console.log:34: lx: dlsym bsd_iconv: not found
sim-console.log:35: lx: dlsym bsd_iconv_close: not found
sim-console.log:36: lx: dlsym rpl_iconv_open: not found
sim-console.log:37: lx: dlsym rpl_iconv: not found
sim-console.log:38: lx: dlsym rpl_iconv_close: not found
sim-console.log:41: lx: dlsym locale_charset: not found
sim-console.log:90: objc[74305]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1142a4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:279: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:289: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 212 ms (background, from main())
perf: first frame 6393 ms after launch, 2780 ms after main()
perf: stall 386 ms = app code (taps, posts) 299 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 85 ms (13 views), other 1 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 141 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 141 ms
perf: 10 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 386.8 ms, runtime work 116 us avg, 807 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 386.8 ms, work max 807 us
perf: stall 275 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 275 ms
perf: warmed 9 view classes in 1 ms (background)
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: text input warmed in 126 ms
perf: stall 131 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 131 ms
perf: GL frames shown 1, first one (2250x1146)
perf: warmed fallback fonts in 822 ms (background), each ms: 173 58 32 10 4 14 1 45 26 13 3 4 0 0 3 0 0 0
perf: GL frames shown 10, 0.0 fps since the first (2250x1146)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 221 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 220 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## last lines of the app's output
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/eeb8f594d8e23364039365d4a8181f8b9b2cdb73.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/eeb8f594d8e23364039365d4a8181f8b9b2cdb73.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/eeb8f594d8e23364039365d4a8181f8b9b2cdb73.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/4e65cf59bcc4e2289e905042fc52c5ee3fbe8f34.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/4e65cf59bcc4e2289e905042fc52c5ee3fbe8f34.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/4e65cf59bcc4e2289e905042fc52c5ee3fbe8f34.cache: No such file or directory
E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

E/godot: WARNING: Image format RGBAFloat not supported by hardware, converting to RGBAHalf.

E/godot:    at: _get_gl_image_and_format (drivers/gles3/storage/texture_storage.cpp:734)

lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/GlowShaderGLES3/4f89ab6ce07f5be37657f15b358bab0088cc3cbcf897b2b1d6166c0023f01933/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/GlowShaderGLES3/4f89ab6ce07f5be37657f15b358bab0088cc3cbcf897b2b1d6166c0023f01933/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/GlowShaderGLES3/4f89ab6ce07f5be37657f15b358bab0088cc3cbcf897b2b1d6166c0023f01933/fa7b62523470356194bdf709eb2639ab149a07cc.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/37f0d06fe94447db821f2d2c515b2737fca8b251.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/37f0d06fe94447db821f2d2c515b2737fca8b251.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/37f0d06fe94447db821f2d2c515b2737fca8b251.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/76ccc9b45fbe6037d6c94c148c531674a4e90767.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/76ccc9b45fbe6037d6c94c148c531674a4e90767.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/CE4951FA-7ACB-4064-A5C2-08CC2737EA95/Documents/droid-data/files/shader_cache/CanvasShaderGLES3/9fd373027ff88c4cc643c9ca4e7b84a922d8d6bb8e275bf0665e6af005208e9c/76ccc9b45fbe6037d6c94c148c531674a4e90767.cache: No such file or directory
2026-12-28 18:51:33.562 BounceEcho[74305:193769] perf: GL frames shown 10, 0.0 fps since the first (2250x1146)
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_shouldDispatchInputToRenderThread
2026-12-28 18:52:27.658 BounceEcho[74305:193563] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:52:27.668 BounceEcho[74305:193563] perf: stall 221 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 220 ms
2026-12-28 18:52:28.899 BounceEcho[74305:193563] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_dispatchTouchEvent
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:43:18.606 Df BounceEcho[74305:2f485] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 18:43:18.606 Df BounceEcho[74305:2f485] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:14136)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:45:01.569 E  BounceEcho[74305:2f56c] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:47:09.793 E  BounceEcho[74305:2f56c] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:51:33.561 Df BounceEcho[74305:2f4e9] perf: GL frames shown 10, 0.0 fps since the first (2250x1146)
2026-12-28 18:52:27.566 Df BounceEcho[74305:2f41b] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.bounceecho-default
2026-12-28 18:52:27.573 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f9d0b00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:52:27.573 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:52:27.575 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11388c400>; contextId: 0xC859C723
2026-12-28 18:52:27.658 Df BounceEcho[74305:2f41b] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:52:27.667 Df BounceEcho[74305:2f41b] perf: stall 221 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 220 ms
2026-12-28 18:52:27.722 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f9d0b00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 18:52:28.595 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f9d0b00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:52:28.595 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:52:28.595 Df BounceEcho[74305:2f41b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11388c400>; contextId: 0xC859C723
2026-12-28 18:52:28.898 Df BounceEcho[74305:2f41b] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+8s installed
+10s launched
+74s watched 45s
+74s input tool ready
+669s steps done
+680s recording turned into GIF and contact sheet
+686s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+53s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+232s] simulator booted
[+232s] all ready
