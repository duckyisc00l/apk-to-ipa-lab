SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.supertuxkart (SuperTuxKart)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.supertuxkart: 51266
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-controls
tap 50% 77%
shot 1-addons
tap 65% 75%
shot 2-menu
tap 60% 68%
shot 3-no-tutorial
tap 32% 65%
shot 4-single
tap 95% 85%
shot 5-after-kart
shot 6-later
after the steps: still running
fps: median 4, p10 3, best 4 over 2 seconds of motion (376 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:2055: [0;;mobjc[51266]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114280310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profile
sim-console.log:5992: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/cartoon/error.png file
sim-console.log:5994: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/cartoon/error_red_with_orange_bg.png file
sim-console.log:5996: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/cartoon/error_white_with_red_bg.png file
sim-console.log:6096: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/coal/error.png file
sim-console.log:6252: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/forest/error.png file
sim-console.log:6318: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/ocean/error.png file
sim-console.log:6384: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/peach/error.png file
sim-console.log:6454: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/ruby/error.png file
sim-console.log:12279: [0;;m[2;37mD/SuperTuxKart: [verbose  ] main: Error messages and other text output will be logged to /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/home/supertuxkart/config-0.10/stdout.log.
sim-console.log:12281: [0;;m[0mI/SuperTuxKart: [info   ] UserConfig: Could not read user config file '/Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/home/supertuxkart/config-0.10/config.xml'.  A new file will be created.
sim-console.log:12333: [0;;m[0mI/SuperTuxKart: [info   ] ServerConfig: Could not read server config file '/Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/home/supertuxkart/config-0.10/server_config.xml'. A new file will be created.
sim-console.log:12467: [ALSOFT] (WW) Failed to readlink /proc/curproc/file: No such file or directory
sim-console.log:12468: W/openal: [ALSOFT] (WW) Failed to readlink /proc/curproc/file: No such file or directory
sim-console.log:12472: D/openal: [ALSOFT] (II) Key disable-cpu-exts not found
sim-console.log:12476: D/openal: [ALSOFT] (II) Key rt-prio not found
sim-console.log:12478: D/openal: [ALSOFT] (II) Key rt-time-limit not found
sim-console.log:12480: D/openal: [ALSOFT] (II) Key game_compat/reverse-x not found
sim-console.log:12482: D/openal: [ALSOFT] (II) Key game_compat/reverse-y not found
sim-console.log:12484: D/openal: [ALSOFT] (II) Key game_compat/reverse-z not found
sim-console.log:12486: D/openal: [ALSOFT] (II) Key resampler not found
sim-console.log:12488: D/openal: [ALSOFT] (II) Key trap-al-error not found
sim-console.log:12490: D/openal: [ALSOFT] (II) Key trap-alc-error not found
... and 32 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 79 ms (background, from main())
perf: first frame 4880 ms after launch, 1144 ms after main()
perf: stall 160 ms = app code (taps, posts) 116 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 36 ms), drawing 48 ms (7 views), other 0 ms
perf:   by view class (own ms x calls): RelativeLayout 35 ms (measure 0.0 x2, layout 35.9 x1)
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: first text measure on the main thread 0 ms
perf: main thread busy 777 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1073 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1073 ms
perf: 3 frames, main thread stalls 9 over 16.7 ms, 3 over 50 ms, longest 1073.6 ms, runtime work 434 us avg, 868 us max | so far 1 s drawing, 9 stalls, 3 over 50 ms, longest 1073.6 ms, work max 868 us
perf: stall 270 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 270 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 71 ms
perf: text input warmed in 171 ms
perf: stall 176 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 176 ms
perf: warmed fallback fonts in 712 ms (background), each ms: 130 86 13 7 3 18 0 13 11 10 3 5 9 2 4 1 3 0
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 46.9 ms, runtime work 662 us avg, 662 us max | so far 2 s drawing, 17 stalls, 6 over 50 ms, longest 1073.6 ms, work max 868 us
perf: 13 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.7 ms, runtime work 854 us avg, 9103 us max | so far 3 s drawing, 18 stalls, 6 over 50 ms, longest 1073.6 ms, work max 9103 us
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
perf: touch on org.libsdl.app.SDLSurface, which took it
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 47 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on org.libsdl.app.SDLSurface, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on org.libsdl.app.SDLSurface, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on org.libsdl.app.SDLSurface, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on org.libsdl.app.SDLSurface, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
I/lx-jni: native first called: Java_org_libsdl_app_SDLActivity_onNativeTouch
2026-12-16 05:47:29.782 SuperTuxKart[51266:130672] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-16 05:47:29.790 SuperTuxKart[51266:130672] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 47 ms
[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m2026-12-16 05:47:30.097 SuperTuxKart[51266:130672] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:47:42.297 SuperTuxKart[51266:130672] perf: touch on org.libsdl.app.SDLSurface, which took it
[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m2026-12-16 05:47:42.599 SuperTuxKart[51266:130672] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:47:56.170 SuperTuxKart[51266:130672] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-16 05:47:56.484 SuperTuxKart[51266:130672] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:48:06.786 SuperTuxKart[51266:130672] perf: touch on org.libsdl.app.SDLSurface, which took it
[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/simple_particle.vert

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/simple_particle.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/alphatest_particle.vert

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/alphatest_particle.frag

[0;;m2026-12-16 05:48:07.111 SuperTuxKart[51266:130672] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/degraded_ibl.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/sunlight.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/pointlight.vert

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/pointlight.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/combine_diffuse_color.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/77210E79-CE6A-47EB-AE45-3E8AD4597539/Documents/droid-data/external/files/supertuxkart/data/shaders/tonemap.frag

[0;;m2026-12-16 05:48:25.879 SuperTuxKart[51266:130672] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-16 05:48:26.196 SuperTuxKart[51266:130672] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-16 05:47:56.483 Df SuperTuxKart[51266:1fe70] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:48:06.778 Df SuperTuxKart[51266:1fe70] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.supertuxkart-default
2026-12-16 05:48:06.783 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c9d0c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-16 05:48:06.783 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-16 05:48:06.783 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10caa8400>; contextId: 0xB2F368AF
2026-12-16 05:48:06.786 Df SuperTuxKart[51266:1fe70] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-16 05:48:06.803 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c9d0c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-16 05:48:06.804 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-16 05:48:06.804 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10caa8400>; contextId: 0xB2F368AF
2026-12-16 05:48:06.816 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c9d0c00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-16 05:48:07.110 Df SuperTuxKart[51266:1fe70] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:48:08.454 E  SuperTuxKart[51266:204ec] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-16 05:48:20.575 E  SuperTuxKart[51266:204ec] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-16 05:48:21.591 E  SuperTuxKart[51266:204ec] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-16 05:48:25.870 Df SuperTuxKart[51266:1fe70] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.supertuxkart-default
2026-12-16 05:48:25.872 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c9d0c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-16 05:48:25.873 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-16 05:48:25.873 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10caa8400>; contextId: 0xB2F368AF
2026-12-16 05:48:25.879 Df SuperTuxKart[51266:1fe70] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-16 05:48:25.892 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c9d0c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-16 05:48:25.892 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-16 05:48:25.892 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10caa8400>; contextId: 0xB2F368AF
2026-12-16 05:48:25.897 Df SuperTuxKart[51266:1fe70] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c9d0c00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-16 05:48:26.196 Df SuperTuxKart[51266:1fe70] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:48:45.521 E  SuperTuxKart[51266:204ec] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+19s signed
+21s booted, home screen up
+26s installed
+28s launched
+90s watched 45s
+92s input tool ready
+210s steps done
+272s recording turned into GIF and contact sheet
+286s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+11s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
