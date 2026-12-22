SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.supertuxkart (SuperTuxKart)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.supertuxkart: 63438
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
tap 96% 72%
shot 5-after-kart
shot 6-later
after the steps: still running
fps: median 3, p10 3, best 3 over 1 seconds of motion (375 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:1647: [0;;mobjc[63438]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x113fe4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profile
sim-console.log:5994: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/cartoon/error.png file
sim-console.log:5996: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/cartoon/error_red_with_orange_bg.png file
sim-console.log:5998: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/cartoon/error_white_with_red_bg.png file
sim-console.log:6098: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/coal/error.png file
sim-console.log:6254: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/forest/error.png file
sim-console.log:6320: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/ocean/error.png file
sim-console.log:6386: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/peach/error.png file
sim-console.log:6456: [0;;m[0mI/SuperTuxKart: [info   ] AssetsAndroid: Extracting data/skins/ruby/error.png file
sim-console.log:12280: [0;;m[2;37mD/SuperTuxKart: [verbose  ] main: Error messages and other text output will be logged to /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/home/supertuxkart/config-0.10/stdout.log.
sim-console.log:12282: [0;;m[0mI/SuperTuxKart: [info   ] UserConfig: Could not read user config file '/Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/home/supertuxkart/config-0.10/config.xml'.  A new file will be created.
sim-console.log:12332: [0;;m[0mI/SuperTuxKart: [info   ] ServerConfig: Could not read server config file '/Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/home/supertuxkart/config-0.10/server_config.xml'. A new file will be created.
sim-console.log:12466: [ALSOFT] (WW) Failed to readlink /proc/curproc/file: No such file or directory
sim-console.log:12467: W/openal: [ALSOFT] (WW) Failed to readlink /proc/curproc/file: No such file or directory
sim-console.log:12471: D/openal: [ALSOFT] (II) Key disable-cpu-exts not found
sim-console.log:12475: D/openal: [ALSOFT] (II) Key rt-prio not found
sim-console.log:12477: D/openal: [ALSOFT] (II) Key rt-time-limit not found
sim-console.log:12479: D/openal: [ALSOFT] (II) Key game_compat/reverse-x not found
sim-console.log:12481: D/openal: [ALSOFT] (II) Key game_compat/reverse-y not found
sim-console.log:12483: D/openal: [ALSOFT] (II) Key game_compat/reverse-z not found
sim-console.log:12485: D/openal: [ALSOFT] (II) Key resampler not found
sim-console.log:12487: D/openal: [ALSOFT] (II) Key trap-al-error not found
sim-console.log:12489: D/openal: [ALSOFT] (II) Key trap-alc-error not found
... and 30 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 112 ms (background, from main())
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8540 ms after launch, 1386 ms after main()
perf: stall 430 ms = app code (taps, posts) 372 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 66 ms), drawing 53 ms (7 views), other 3 ms
perf:   by view class (own ms x calls): RelativeLayout 66 ms (measure 0.0 x2, layout 66.1 x1)
perf: first text measure on the main thread 0 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: 2 frames, main thread stalls 8 over 16.7 ms, 2 over 50 ms, longest 430.1 ms, runtime work 2290 us avg, 2290 us max | so far 1 s drawing, 8 stalls, 2 over 50 ms, longest 430.1 ms, work max 2290 us
perf: stall 188 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 188 ms
perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 87 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: text input warmed in 81 ms
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: warmed fallback fonts in 976 ms (background), each ms: 210 179 23 22 7 17 0 20 20 36 8 3 6 7 3 0 1 0
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 1002 us avg, 1002 us max | so far 2 s drawing, 15 stalls, 6 over 50 ms, longest 430.1 ms, work max 2290 us
perf: stall 53 ms = app code (taps, posts) 53 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 14 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.6 ms, runtime work 237 us avg, 1339 us max | so far 3 s drawing, 17 stalls, 7 over 50 ms, longest 430.1 ms, work max 2290 us
perf: touch on org.libsdl.app.SDLSurface, which took it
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
I/lx: EGL: frame 300 shown (2250x1146), middle pixel 212,212,212,183
I/lx-jni: native first called: Java_org_libsdl_app_SDLActivity_onNativeTouch
2026-12-22 00:21:50.026 SuperTuxKart[63438:157373] perf: touch on org.libsdl.app.SDLSurface, which took it
[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m2026-12-22 00:21:50.332 SuperTuxKart[63438:157373] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:22:01.983 SuperTuxKart[63438:157373] perf: touch on org.libsdl.app.SDLSurface, which took it
[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m2026-12-22 00:22:02.308 SuperTuxKart[63438:157373] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:22:14.788 SuperTuxKart[63438:157373] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-22 00:22:15.101 SuperTuxKart[63438:157373] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:22:22.691 SuperTuxKart[63438:157373] perf: touch on org.libsdl.app.SDLSurface, which took it
[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m[2;31mW/SuperTuxKart: [warn   ] LayoutManager: Statically sized widgets took all the place!!

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/simple_particle.vert

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/simple_particle.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/alphatest_particle.vert

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/alphatest_particle.frag

[0;;m2026-12-22 00:22:23.007 SuperTuxKart[63438:157373] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/degraded_ibl.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/sunlight.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/pointlight.vert

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/pointlight.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/combine_diffuse_color.frag

[0;;m[0mI/SuperTuxKart: [info   ] ShaderFilesManager: Compiling shader: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/393F7289-A7E7-4B46-9018-A1B3DC6E5BBE/Documents/droid-data/external/files/supertuxkart/data/shaders/tonemap.frag

[0;;m2026-12-22 00:22:34.431 SuperTuxKart[63438:157373] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-22 00:22:34.750 SuperTuxKart[63438:157373] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-22 00:22:14.797 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10c664400>; contextId: 0x6EF216B7
2026-12-22 00:22:14.809 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-22 00:22:15.101 Df SuperTuxKart[63438:266bd] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:22:18.670 E  SuperTuxKart[63438:26b48] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 00:22:18.699 E  SuperTuxKart[63438:26b48] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 00:22:22.691 Df SuperTuxKart[63438:266bd] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.supertuxkart-default
2026-12-22 00:22:22.691 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 00:22:22.691 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 00:22:22.691 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10c664400>; contextId: 0x6EF216B7
2026-12-22 00:22:22.691 Df SuperTuxKart[63438:266bd] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-22 00:22:22.704 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 00:22:22.704 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 00:22:22.704 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10c664400>; contextId: 0x6EF216B7
2026-12-22 00:22:22.721 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-22 00:22:23.007 Df SuperTuxKart[63438:266bd] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:22:34.421 Df SuperTuxKart[63438:266bd] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.supertuxkart-default
2026-12-22 00:22:34.423 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 00:22:34.423 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 00:22:34.423 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10c664400>; contextId: 0x6EF216B7
2026-12-22 00:22:34.431 Df SuperTuxKart[63438:266bd] perf: touch on org.libsdl.app.SDLSurface, which took it
2026-12-22 00:22:34.446 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 00:22:34.446 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 00:22:34.446 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10c664400>; contextId: 0x6EF216B7
2026-12-22 00:22:34.456 Df SuperTuxKart[63438:266bd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10c580c00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-22 00:22:34.750 Df SuperTuxKart[63438:266bd] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+8s signed
+11s booted, home screen up
+14s installed
+20s launched
+78s watched 45s
+79s input tool ready
+186s steps done
+216s recording turned into GIF and contact sheet
+224s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0
[+8s] Pillow ready
[+19s] frames.swift compiled
[+19s] all ready
