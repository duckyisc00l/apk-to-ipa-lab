SUMMARY: FAIL. launched, still running, crash reports 0, steps 0 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uepong (UEPong)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.uepong: 24357
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-start
sample early (5s), busiest stack tops:
          __psynch_cvwait  (in libsystem_kernel.dylib)        20125
          __workq_kernreturn  (in libsystem_kernel.dylib)        5684
          mach_msg2_trap  (in libsystem_kernel.dylib)        5621
          __semwait_signal  (in libsystem_kernel.dylib)        2875
          kevent  (in libsystem_kernel.dylib)        2875
          start_wqthread  (in libsystem_pthread.dylib)        34
          __bsdthread_ctl  (in libsystem_kernel.dylib)        17
          kevent_qos  (in libsystem_kernel.dylib)        13
          _kernelrpc_mach_port_extract_member_trap  (in libsystem_kernel.dylib)        11
          [J]java.util.concurrent.TimeUnit$3.toNanos(J)J  (in UEPong)        5
  Binary Images:
         0x100520000 -        0x108b5387f +com.duckyisc00l.uepong (1.6 - 9) <1CBFA657-B78E-367C-867F-B88CDF8C82C5> /Users/*/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/47255B81-9659-4186-A917-CAFF4A8F4F50/UEPong.app/UEPong
         0x10eef4000 -        0x10eefc3d3  libsystem_platform.dylib (375.120.2) <BF77EE79-A9D5-3EA9-AE07-7442B40F0EE9> /usr/lib/system/libsystem_platform.dylib
         0x10ef54000 -        0x10f007523  dyld (1.0.0 - 1387.2) <57F4E7E7-A497-38BB-A3D2-A459C622460B> /usr/lib/dyld
         0x10f0ac000 -        0x10f0e6ee7  libsystem_kernel.dylib (12377.161.15.701.48) <8FEA541A-C0CB-3E96-A6D0-19942C9B5C5D> /usr/lib/system/libsystem_kernel.dylib
         0x10f194000 -        0x10f1a010b  libsystem_pthread.dylib (539.100.4) <83AB28F7-C547-3BAC-841D-62F58D543A57> /usr/lib/system/libsystem_pthread.dylib
         0x10f1f0000 -        0x10f23ee9b +dyld_sim (1378) <BA544D9A-46AB-3C59-A00F-ABA1479D2079> /Volumes/*/dyld_sim
         0x10f3ac000 -        0x10f3aedff  com.apple.accessibility.SpeakTypingServices (1.0 - 1) <FCA9C32B-F9D0-392D-A442-65BCDC6521E0> /Volumes/*/SpeakTypingServices.framework/SpeakTypingServices
         0x10f3c8000 -        0x10f3d003f +libobjc-trampolines.dylib (951.7) <75FA6778-178F-394F-9C63-711780430596> /Volumes/*/libobjc-trampolines.dylib
         0x10f3dc000 -        0x10f3dcb99  com.apple.accessibility.AXAssetLoader (1.0 - 1) <F99C05FD-527C-3111-A9A3-211A079CD65A> /Volumes/*/AXGuestPassServices.framework/AXGuestPassServices
         0x10f3ec000 -        0x10f3f739f  com.apple.AXFrontBoardUtils (1.0 - 1) <95E7BFAD-DF50-32F1-9E64-1AF971F7B4A4> /Volumes/*/AXFrontBoardUtils.framework/AXFrontBoardUtils
         0x10f410000 -        0x10f413e5f  com.apple.SpeakThisServices (1.0 - 1) <3F7B53EF-0F58-39E9-92B9-00BC6C0F6666> /Volumes/*/SpeakThisServices.framework/SpeakThisServices
         0x10f430000 -        0x10f43949f  com.apple.accessibility.AccessibilityUI (1.0 - 1) <62D9FC79-3F71-3256-A479-4221C156C030> /Volumes/*/AccessibilityUI.framework/AccessibilityUI
         0x10f454000 -        0x10f45ab7f  com.apple.accessibility.AccessibilityUIShared (1.0 - 1) <C22EBBB2-7D2B-3377-B210-6F707509F76E> /Volumes/*/AccessibilityUIShared.framework/AccessibilityUIShared
         0x10f474000 -        0x10f48d27f  com.apple.AccessibilitySettingsLoader (1.0 - 1.0) <B2090025-27E4-3129-91FA-FA07DA8B138D> /Volumes/*/AccessibilitySettingsLoader.bundle/AccessibilitySettingsLoader
shot 1-later
sample later (5s), busiest stack tops:
          __psynch_cvwait  (in libsystem_kernel.dylib)        19754
          __workq_kernreturn  (in libsystem_kernel.dylib)        5550
          mach_msg2_trap  (in libsystem_kernel.dylib)        5483
          kevent  (in libsystem_kernel.dylib)        2822
          __semwait_signal  (in libsystem_kernel.dylib)        2821
          start_wqthread  (in libsystem_pthread.dylib)        36
          __bsdthread_ctl  (in libsystem_kernel.dylib)        31
          kevent_qos  (in libsystem_kernel.dylib)        18
          _kernelrpc_mach_port_extract_member_trap  (in libsystem_kernel.dylib)        12
          [j]java.lang.Runnable[checkcast]  (in UEPong)        6
          _CFAutoreleasePoolPush  (in CoreFoundation)        6
          [j]org.robovm.rt.bro.Struct[checkcast]  (in UEPong)        5
          _dispatch_source_invoke  (in libdispatch.dylib)        5
  Binary Images:
         0x100520000 -        0x108b5387f +com.duckyisc00l.uepong (1.6 - 9) <1CBFA657-B78E-367C-867F-B88CDF8C82C5> /Users/*/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/47255B81-9659-4186-A917-CAFF4A8F4F50/UEPong.app/UEPong
         0x10eef4000 -        0x10eefc3d3  libsystem_platform.dylib (375.120.2) <BF77EE79-A9D5-3EA9-AE07-7442B40F0EE9> /usr/lib/system/libsystem_platform.dylib
         0x10ef54000 -        0x10f007523  dyld (1.0.0 - 1387.2) <57F4E7E7-A497-38BB-A3D2-A459C622460B> /usr/lib/dyld
         0x10f0ac000 -        0x10f0e6ee7  libsystem_kernel.dylib (12377.161.15.701.48) <8FEA541A-C0CB-3E96-A6D0-19942C9B5C5D> /usr/lib/system/libsystem_kernel.dylib
         0x10f194000 -        0x10f1a010b  libsystem_pthread.dylib (539.100.4) <83AB28F7-C547-3BAC-841D-62F58D543A57> /usr/lib/system/libsystem_pthread.dylib
         0x10f1f0000 -        0x10f23ee9b +dyld_sim (1378) <BA544D9A-46AB-3C59-A00F-ABA1479D2079> /Volumes/*/dyld_sim
         0x10f3ac000 -        0x10f3aedff  com.apple.accessibility.SpeakTypingServices (1.0 - 1) <FCA9C32B-F9D0-392D-A442-65BCDC6521E0> /Volumes/*/SpeakTypingServices.framework/SpeakTypingServices
         0x10f3c8000 -        0x10f3d003f +libobjc-trampolines.dylib (951.7) <75FA6778-178F-394F-9C63-711780430596> /Volumes/*/libobjc-trampolines.dylib
         0x10f3dc000 -        0x10f3dcb99  com.apple.accessibility.AXAssetLoader (1.0 - 1) <F99C05FD-527C-3111-A9A3-211A079CD65A> /Volumes/*/AXGuestPassServices.framework/AXGuestPassServices
         0x10f3ec000 -        0x10f3f739f  com.apple.AXFrontBoardUtils (1.0 - 1) <95E7BFAD-DF50-32F1-9E64-1AF971F7B4A4> /Volumes/*/AXFrontBoardUtils.framework/AXFrontBoardUtils
         0x10f410000 -        0x10f413e5f  com.apple.SpeakThisServices (1.0 - 1) <3F7B53EF-0F58-39E9-92B9-00BC6C0F6666> /Volumes/*/SpeakThisServices.framework/SpeakThisServices
tap 50% 50% FAILED: Error: The point is outside the 874x402 screen. No input was sent.
shot 2-after-tap
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The point is outside the 874x402 screen. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: droid-missing: android.view.Window.takeSurface()   [x2 similar]
sim-console.log:33: objc[24357]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x117be4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:80: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:94: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:147: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:183: [com.apple.xpc:connection] [0x114331f40] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:184: [com.apple.xpc:connection] [0x114331f40] invalidated after a failed init   [x4 similar]
sim-applog.log:191: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init faile   [x3 similar]
sim-applog.log:192: [com.apple.CoreTelephony:Client] Synchronous remote object proxy returned error: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Conne   [x2 similar]
sim-applog.log:215: [com.apple.CoreTelephony:Client] Updating selectors after delegate addition failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidate
sim-applog.log:247: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: probe on
perf: stall 148 ms = app code (taps, posts) 6 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 27 ms (1 views), other 113 ms
perf: flat views 6, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 75 ms = app code (taps, posts) 32 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (6 views), other 42 ms
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 163 ms (background, from main())
perf: first frame 6440 ms after launch, 1466 ms after main()
perf: stall 140 ms = app code (taps, posts) 45 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 18 ms (25 views), other 75 ms
perf: stall 179 ms = app code (taps, posts) 128 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 173 ms
perf: 2 frames, main thread stalls 7 over 16.7 ms, 5 over 50 ms, longest 179.8 ms, runtime work 13 us avg, 13 us max | so far 1 s drawing, 7 stalls, 5 over 50 ms, longest 179.8 ms, work max 13 us
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: warmed 7 view classes in 7 ms (background)
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: main thread busy 727 ms, at: UIControl.$m$initWithFrame$ < UIControl.init < UIControl.<init>:62 < UITextField.<init>:89 < INode$3.run:263 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:105
perf: text input warmed in 922 ms
perf: stall 927 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 927 ms
perf: warmed fallback fonts in 1597 ms (background), each ms: 519 82 10 193 20 21 0 13 9 23 3 8 4 1 2 0 297 0
perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
## last lines of the app's output
lx: JNI_OnLoad libUE4.so -> 0x10006
lx: 2 translated libraries started
lx: libgnustl_shared.so code at 0x103a6c000, data at 0x10a1a8000
lx: libUE4.so code at 0x103b70000, data at 0x10a1c4000
2026-12-22 04:59:28.653 UEPong[24357:296966] droid: start br.com.nfsindustries.Pong density 3.0 screen 2250x1146
2026-12-22 04:59:28.659 UEPong[24357:296966] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-22 04:59:28.666 UEPong[24357:296966] droid: content frame 62,0 750x382 of 874x402 points
2026-12-22 04:59:28.918 UEPong[24357:297058] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-22 04:59:28.919 UEPong[24357:297058] netcheck: KeyStore BKS ok (0 entries)
2026-12-22 04:59:29.073 UEPong[24357:296966] perf: stall 148 ms = app code (taps, posts) 6 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 27 ms (1 views), other 113 ms
I/lx-jni: native first called: Java_com_epicgames_ue4_GameActivity_nativeIsShippingBuild
I/lx-jni: native first called: Java_com_epicgames_ue4_GameActivity_nativeSetGlobalActivity
I/lx-jni: native first called: Java_com_epicgames_ue4_GameActivity_nativeSetWindowInfo
I/lx-jni: native first called: Java_com_epicgames_ue4_GameActivity_nativeSetAndroidVersionInformation
I/lx-jni: native first called: Java_com_epicgames_ue4_GameActivity_nativeSetObbInfo
2026-12-22 04:59:29.103 UEPong[24357:296966] W/PopupManager: You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments
2026-12-22 04:59:29.105 UEPong[24357:296966] droid-missing: android.view.Window.takeSurface()
2026-12-22 04:59:29.148 UEPong[24357:296966] perf: flat views 6, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-22 04:59:29.148 UEPong[24357:296966] perf: stall 75 ms = app code (taps, posts) 32 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (6 views), other 42 ms
2026-12-22 04:59:29.193 UEPong[24357:296966] perf: first text measure on the main thread 0 ms
2026-12-22 04:59:29.232 UEPong[24357:297090] perf: warmed the main font in 163 ms (background, from main())
2026-12-22 04:59:29.289 UEPong[24357:296966] perf: first frame 6440 ms after launch, 1466 ms after main()
2026-12-22 04:59:29.289 UEPong[24357:296966] perf: stall 140 ms = app code (taps, posts) 45 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 18 ms (25 views), other 75 ms
2026-12-22 04:59:29.435 UEPong[24357:296966] D/LVLDL: Service Bound
2026-12-22 04:59:29.469 UEPong[24357:296966] perf: stall 179 ms = app code (taps, posts) 128 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-22 04:59:29.723 UEPong[24357:297058] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
objc[24357]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x117be4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x11590c398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-22 04:59:29.973 UEPong[24357:296966] perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 173 ms
2026-12-22 04:59:29.973 UEPong[24357:296966] perf: 2 frames, main thread stalls 7 over 16.7 ms, 5 over 50 ms, longest 179.8 ms, runtime work 13 us avg, 13 us max | so far 1 s drawing, 7 stalls, 5 over 50 ms, longest 179.8 ms, work max 13 us
2026-12-22 04:59:30.047 UEPong[24357:296966] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-22 04:59:30.894 UEPong[24357:297106] perf: warmed 7 view classes in 7 ms (background)
2026-12-22 04:59:31.052 UEPong[24357:296966] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
2026-12-22 04:59:31.175 UEPong[24357:296966] ax: check ok, 2 views hold painted text, 6 elements
2026-12-22 04:59:32.417 UEPong[24357:297096] perf: main thread busy 727 ms, at: UIControl.$m$initWithFrame$ < UIControl.init < UIControl.<init>:62 < UITextField.<init>:89 < INode$3.run:263 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-22 04:59:32.616 UEPong[24357:296966] perf: text input warmed in 922 ms
2026-12-22 04:59:32.616 UEPong[24357:296966] perf: stall 927 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 927 ms
2026-12-22 04:59:33.832 UEPong[24357:297090] perf: warmed fallback fonts in 1597 ms (background), each ms: 519 82 10 193 20 21 0 13 9 23 3 8 4 1 2 0 297 0
2026-12-22 05:00:18.386 UEPong[24357:296966] ax: first ask from accessibility, 3 elements
2026-12-22 05:00:44.694 UEPong[24357:296966] perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
2026-12-22 05:01:12.157 UEPong[24357:296966] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-22 04:59:29.129 Df UEPong[24357:48806] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [3CEF0389-A647-45CB-92E8-3D4D0ABC0C47] (global parent) (reporting strategy default) complete (reason success)>
2026-12-22 04:59:29.129 Df UEPong[24357:48806] [com.apple.network:activity] Unset the global parent activity
2026-12-22 04:59:29.129 Df UEPong[24357:48806] [com.apple.app_launch_measurement:ApplicationLaunch] alm_release_pageins_recording_assertion: releasing pageins recording assertion
2026-12-22 04:59:29.129 E  UEPong[24357:48868] [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
2026-12-22 04:59:29.285 Df UEPong[24357:48862] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-22 04:59:29.535 Df UEPong[24357:48806] perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 173 ms
2026-12-22 04:59:29.535 Df UEPong[24357:48806] perf: 2 frames, main thread stalls 7 over 16.7 ms, 5 over 50 ms, longest 179.8 ms, runtime work 13 us avg, 13 us max | so far 1 s drawing, 7 stalls, 5 over 50 ms, longest 179.8 ms, work max 13 us
2026-12-22 04:59:29.610 Df UEPong[24357:48806] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-22 04:59:30.090 Df UEPong[24357:48806] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x1101b0900; Main; mode: "402x874@3x 60Hz p3 SDR">
2026-12-22 04:59:30.455 Df UEPong[24357:48892] perf: warmed 7 view classes in 7 ms (background)
2026-12-22 04:59:30.614 Df UEPong[24357:48806] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
2026-12-22 04:59:30.737 Df UEPong[24357:48806] ax: check ok, 2 views hold painted text, 6 elements
2026-12-22 04:59:31.979 Df UEPong[24357:48888] perf: main thread busy 727 ms, at: UIControl.$m$initWithFrame$ < UIControl.init < UIControl.<init>:62 < UITextField.<init>:89 < INode$3.run:263 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-22 04:59:32.178 Df UEPong[24357:48806] perf: text input warmed in 922 ms
2026-12-22 04:59:32.178 Df UEPong[24357:48806] perf: stall 927 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 927 ms
2026-12-22 04:59:33.394 Df UEPong[24357:48882] perf: warmed fallback fonts in 1597 ms (background), each ms: 519 82 10 193 20 21 0 13 9 23 3 8 4 1 2 0 297 0
2026-12-22 05:00:17.948 Df UEPong[24357:48806] ax: first ask from accessibility, 3 elements
2026-12-22 05:00:44.256 Df UEPong[24357:48806] perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
2026-12-22 05:01:11.718 Df UEPong[24357:48806] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-22 05:01:39.431 A  UEPong[24357:4cf34] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 05:01:39.435 A  UEPong[24357:4cf34] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 05:01:39.439 A  UEPong[24357:4cf34] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 05:01:39.450 A  UEPong[24357:4cf34] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 05:01:39.479 A  UEPong[24357:4cf34] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 05:01:39.491 A  UEPong[24357:4cf34] (CoreFoundation) Loading Preferences From User Session CFPrefsD
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+10s installed
+14s launched
+64s watched 45s
+64s input tool ready
+171s steps done
+182s recording turned into GIF and contact sheet
+186s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+11s] Pillow ready
[+28s] frames.swift compiled
[+28s] all ready
