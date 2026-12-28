SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.diceroller (DiceRoller)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.diceroller: 3654
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot home
sample idle (8s), busiest stack tops:
          __psynch_cvwait  (in libsystem_kernel.dylib)        46679
          __workq_kernreturn  (in libsystem_kernel.dylib)        15466
          semaphore_wait_trap  (in libsystem_kernel.dylib)        11669
          mach_msg2_trap  (in libsystem_kernel.dylib)        11554
          powf  (in libsystem_m.dylib)        293
          _platform_memset  (in libsystem_platform.dylib)        122
          start_wqthread  (in libsystem_pthread.dylib)        34
          __ulock_wait  (in libsystem_kernel.dylib)        33
          _platform_memmove  (in libsystem_platform.dylib)        22
          exp2f  (in libsystem_m.dylib)        19
          __bsdthread_ctl  (in libsystem_kernel.dylib)        12
          void glgConvertTo_32<GLGConverter_ABGR8_ARGB8, (GLGMemory)2>(GLGOperationRec const*, GLDPixelModeRec const*)  (in libGLImage.dylib)        12
          ???  (in <unknown binary>)  [0x139afcd84]        11
          ???  (in <unknown binary>)  [0x12d3e9158]        10
          ???  (in <unknown binary>)  [0x12d3e9954]        9
          kevent_qos  (in libsystem_kernel.dylib)        8
          gldBlitFramebufferData  (in GLRendererFloat)        7
          ???  (in <unknown binary>)  [0x11e297b74]        5
          ???  (in <unknown binary>)  [0x11e2dbfec]        5
          ???  (in <unknown binary>)  [0x11e2f0024]        5
          ???  (in <unknown binary>)  [0x12d3d336c]        5
          ???  (in <unknown binary>)  [0x12d3d34dc]        5
          ???  (in <unknown binary>)  [0x12d3d4a00]        5
          ???  (in <unknown binary>)  [0x12d3e90f0]        5
          ???  (in <unknown binary>)  [0x12d3e9aa0]        5
tap 8% 24%
shot rolling
sample rolling (8s), busiest stack tops:
          __psynch_cvwait  (in libsystem_kernel.dylib)        31473
          __workq_kernreturn  (in libsystem_kernel.dylib)        10425
          semaphore_wait_trap  (in libsystem_kernel.dylib)        7869
          mach_msg2_trap  (in libsystem_kernel.dylib)        7826
          powf  (in libsystem_m.dylib)        201
          _platform_memset  (in libsystem_platform.dylib)        78
          start_wqthread  (in libsystem_pthread.dylib)        40
          __ulock_wait  (in libsystem_kernel.dylib)        22
          exp2f  (in libsystem_m.dylib)        22
          ???  (in <unknown binary>)  [0x139afcd84]        8
          __bsdthread_ctl  (in libsystem_kernel.dylib)        8
          _platform_memmove  (in libsystem_platform.dylib)        7
          ???  (in <unknown binary>)  [0x12d3e4740]        6
          gldBlitFramebufferData  (in GLRendererFloat)        6
          void glgConvertTo_32<GLGConverter_ABGR8_ARGB8, (GLGMemory)2>(GLGOperationRec const*, GLDPixelModeRec const*)  (in libGLImage.dylib)        6
          ???  (in <unknown binary>)  [0x12d3d336c]        5
          ???  (in <unknown binary>)  [0x139ae5358]        5
          ???  (in <unknown binary>)  [0x139ae7fa0]        5
  Binary Images:
         0x102174000 -        0x10939e8df +com.duckyisc00l.diceroller (1.5.3 - 10503) <4C4C4454-5555-3144-A105-FF3BCB18100B> /Users/*/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/EEEC806B-1C62-4EC9-BEAF-8DC8850B9A0D/DiceRoller.app/DiceRoller
         0x10fabc000 -        0x10fb6f523  dyld (1.0.0 - 1387.2) <57F4E7E7-A497-38BB-A3D2-A459C622460B> /usr/lib/dyld
         0x10fc14000 -        0x10fc4eee7  libsystem_kernel.dylib (12377.161.15.701.48) <8FEA541A-C0CB-3E96-A6D0-19942C9B5C5D> /usr/lib/system/libsystem_kernel.dylib
         0x10fc94000 -        0x10fc9c3d3  libsystem_platform.dylib (375.120.2) <BF77EE79-A9D5-3EA9-AE07-7442B40F0EE9> /usr/lib/system/libsystem_platform.dylib
         0x10fd58000 -        0x10fda6e9b +dyld_sim (1378) <BA544D9A-46AB-3C59-A00F-ABA1479D2079> /Volumes/*/dyld_sim
         0x10fe14000 -        0x10fe2010b  libsystem_pthread.dylib (539.100.4) <83AB28F7-C547-3BAC-841D-62F58D543A57> /usr/lib/system/libsystem_pthread.dylib
shot rolled
tap 8% 57%
shot quick-roll
after the steps: still running
fps: no motion seen (62 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:6: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:7: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:91: E/godot: ERROR: Couldn't open directory at path "user://dicesets_v1/".
sim-console.log:220: objc[3654]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x126f9c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:16: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:141: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:217: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:289: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:302: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 120 ms (background, from main())
perf: first frame 3759 ms after launch, 998 ms after main()
perf: stall 358 ms = app code (taps, posts) 324 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 78 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 39 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 358.6 ms, runtime work 68 us avg, 468 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 358.6 ms, work max 468 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 9 us avg, 10 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 358.6 ms, work max 468 us
perf: GL frames shown 1, first one (2250x1146)
perf: GL frames shown 1, first one (1206x2334)
perf: text input warmed in 129 ms
perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
perf: warmed fallback fonts in 920 ms (background), each ms: 159 120 11 8 6 35 0 4 9 17 64 3 57 2 0 0 0 0
perf: warmed 9 view classes in 32969 ms (background)
perf: stall 229 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 229 ms
perf: stall 166 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 166 ms
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: main thread busy 799 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 4352 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 7591 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 12131 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 12845 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 13562 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: GL frames shown 10, 0.0 fps since the first (1206x2334)
perf: stall 17816 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 17816 ms
perf: main thread busy 733 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 14651 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 16144 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 17451 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 18190 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 18970 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: stall 20087 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 20087 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: stall 235 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 235 ms
perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 186 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (1 views), other 179 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## last lines of the app's output
2026-12-28 18:13:26.878 DiceRoller[3654:17716] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 18:13:27.429 DiceRoller[3654:17722] perf: warmed 9 view classes in 32969 ms (background)
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/AC0C1569-BC5A-4BB7-A8A1-505BB2FF978D/Documents/droid-data/files/shader_cache/SceneShaderGLES3/4c1c2e3098b4085d3d6a8203edbb70d9419a27c034f0caf3fcdf53a6af42350c/5a7b41bdc1dcd15bd9eadcebdfca663f51de0b1f.cache: No such file or directory
lx: open /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/AC0C1569-BC5A-4BB7-A8A1-505BB2FF978D/Documents/droid-data/files/shader_cache/SceneShaderGLES3/4c1c2e3098b4085d3d6a8203edbb70d9419a27c034f0caf3fcdf53a6af42350c/5a7b41bdc1dcd15bd9eadcebdfca663f51de0b1f.cache: No such file or directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/AC0C1569-BC5A-4BB7-A8A1-505BB2FF978D/Documents/droid-data/files/shader_cache/SceneShaderGLES3/4c1c2e3098b4085d3d6a8203edbb70d9419a27c034f0caf3fcdf53a6af42350c/5a7b41bdc1dcd15bd9eadcebdfca663f51de0b1f.cache: No such file or directory
2026-12-28 18:13:47.795 DiceRoller[3654:17612] perf: stall 229 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 229 ms
2026-12-28 18:13:47.958 DiceRoller[3654:17612] perf: stall 166 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 166 ms
objc[3654]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x126f9c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x125780398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-28 18:13:49.245 DiceRoller[3654:17612] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
2026-12-28 18:13:49.332 DiceRoller[3654:17612] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-28 18:15:02.971 DiceRoller[3654:17612] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-28 18:15:03.158 DiceRoller[3654:17612] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-28 18:15:42.289 DiceRoller[3654:17713] perf: main thread busy 799 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:15:45.529 DiceRoller[3654:17713] perf: main thread busy 4352 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:15:50.066 DiceRoller[3654:17713] perf: main thread busy 7591 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:15:50.171 DiceRoller[3654:17713] perf: main thread busy 12131 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:15:50.886 DiceRoller[3654:17713] perf: main thread busy 12845 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:15:51.603 DiceRoller[3654:17713] perf: main thread busy 13562 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:15:52.543 DiceRoller[3654:17731] perf: GL frames shown 10, 0.0 fps since the first (1206x2334)
2026-12-28 18:15:55.857 DiceRoller[3654:17612] perf: stall 17816 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 17816 ms
2026-12-28 18:16:10.901 DiceRoller[3654:17713] perf: main thread busy 733 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:16:12.389 DiceRoller[3654:17713] perf: main thread busy 14651 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:16:13.705 DiceRoller[3654:17713] perf: main thread busy 16144 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:16:14.236 DiceRoller[3654:17713] perf: main thread busy 17451 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:16:15.020 DiceRoller[3654:17713] perf: main thread busy 18190 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:16:15.435 DiceRoller[3654:17713] perf: main thread busy 18970 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-28 18:16:16.442 DiceRoller[3654:17612] perf: stall 20087 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 20087 ms
2026-12-28 18:16:42.978 DiceRoller[3654:17612] perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
2026-12-28 18:17:30.467 DiceRoller[3654:17612] perf: stall 235 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 235 ms
2026-12-28 18:17:30.578 DiceRoller[3654:17612] perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_shouldDispatchInputToRenderThread
2026-12-28 18:17:48.376 DiceRoller[3654:17612] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:17:48.388 DiceRoller[3654:17612] perf: stall 186 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (1 views), other 179 ms
2026-12-28 18:17:48.696 DiceRoller[3654:17612] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_dispatchTouchEvent
2026-12-28 18:18:17.020 DiceRoller[3654:17612] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:18:17.326 DiceRoller[3654:17612] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-28 18:17:48.389 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110e30000>; contextId: 0xF796B6DE
2026-12-28 18:17:48.696 Df DiceRoller[3654:44cc] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-28 18:17:48.755 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110d8ca00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 18:17:53.686 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:53.782 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:53.852 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:57.391 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:57.543 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:58.769 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:59.399 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:17:59.888 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:18:00.417 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:18:02.162 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:18:02.625 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:18:04.818 E  DiceRoller[3654:4572] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 18:18:17.010 Df DiceRoller[3654:44cc] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.diceroller-default
2026-12-28 18:18:17.012 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110d8ca00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:18:17.012 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:18:17.012 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110e30000>; contextId: 0xF796B6DE
2026-12-28 18:18:17.019 Df DiceRoller[3654:44cc] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 18:18:17.023 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110d8ca00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:18:17.023 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:18:17.023 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110e30000>; contextId: 0xF796B6DE
2026-12-28 18:18:17.037 Df DiceRoller[3654:44cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110d8ca00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 18:18:17.326 Df DiceRoller[3654:44cc] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## where the time went
+0s start
+217s simulator booted by prep.sh
+227s signed
+230s booted, home screen up
+247s installed
+251s launched
+355s watched 45s
+357s input tool ready
+636s steps done
+645s recording turned into GIF and contact sheet
+654s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+53s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+232s] simulator booted
[+232s] all ready
