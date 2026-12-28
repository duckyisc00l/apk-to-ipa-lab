SUMMARY: FAIL. launched, NOT running, crash reports 0

app: com.duckyisc00l.rhorus (rHorus)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rhorus: 95917
launched (try 1)
the app was gone within 5s of its launch: not watched further
RESULT: NOT running after 45s (crashed or quit)
how it ended: 2026-12-28 16:48:18.151 Df runningboardd[1712:3a207] [com.apple.runningboard:ttl] [app<com.duckyisc00l.rhorus((null))>:95917] termination reported by launchd (0, 0, 10)
how it ended: 2026-12-28 16:48:18.157 Df SpringBoard[1709:2100] [com.apple.SpringBoard:Workspace] Process exited: <FBApplicationProcess: 0x120036580; app<com.duckyisc00l.rhorus>:95917(v2EAF9)> -> <RBSProcessExitContext| specific, status:<RBSProcessExitStatus| domain:signal(2) code:SIGBUS(10)>>
## first distinct errors (app output, then system log)
sim-console.log:16: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:17: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:73: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:108: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:118: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:170: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalInputViewManager   [x2 similar]
sim-console.log:171: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class t50   [x2 similar]
sim-console.log:172: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalCanvasViewManager   [x2 similar]
sim-console.log:180: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:181: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:182: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:184: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:185: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:187: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:6: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:23: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:24: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:32: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
... and 28 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 5605 ms after launch, 654 ms after main()
perf: stall 128 ms = app code (taps, posts) 50 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 40 ms (8 views), other 37 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 88 ms (background, from main())
## last lines of the app's output
I/lx-jni: native first called: putNativeArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableNativeArray;)V
2026-12-28 16:48:18.433 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager
2026-12-28 16:48:18.434 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager
2026-12-28 16:48:18.436 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
I/lx-jni: native first called: enableViewRecyclingForScrollView()Z
2026-12-28 16:48:18.437 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
2026-12-28 16:48:18.439 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
I/lx-jni: native first called: useNestedScrollViewAndroid()Z
2026-12-28 16:48:18.440 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
I/lx-jni: native first called: enablePreparedTextLayout()Z
I/lx-jni: native first called: enableViewRecyclingForText()Z
I/lx-jni: native first called: enableViewRecycling()Z
2026-12-28 16:48:18.441 rHorus[95917:241385] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
lx: signal 10 outside translated code, address 0x50e834410, with translated code below it on the stack
lx:   at 0x105e071a0 (not translated code: rvmBoxInt+0x40 in rHorus)
lx:   called from 0x105e0acac (not translated code: getAnnotationValue+0x238 in rHorus)
lx:   from 0x105e0acac (not translated code: getAnnotationValue+0x238 in rHorus)
lx:   from 0x105e09a58 (not translated code: getRuntimeVisibleAnnotationsIterator+0x94 in rHorus)
lx:   from 0x105e09430 (not translated code: iterateAttributes+0x64 in rHorus)
lx:   from 0x105e09b40 (not translated code: rvmAttributeGetMethodRuntimeVisibleAnnotations+0x44 in rHorus)
lx:   from 0x104bfcd48 (not translated code: [J]java.lang.reflect.Method.getDeclaredAnnotations(J)[Ljava/lang/annotation/Annotation;+0x5c in rHorus)
lx:   from 0x104bfcca4 (not translated code: [J]java.lang.reflect.Method.getDeclaredAnnotations(Z)[Ljava/lang/annotation/Annotation;+0x48 in rHorus)
lx:   from 0x104bf30e0 (not translated code: [J]java.lang.reflect.AccessibleObject.getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;+0x34 in rHorus)
lx:   from 0x104ac1dc0 (not translated code: [J]eb1.d(Ljava/lang/Class;)Ljava/util/Map;+0x148 in rHorus)
lx:   from 0x104ac0cc0 (not translated code: [j]eb1.d(Ljava/lang/Class;)Ljava/util/Map;[clinit]+0x40 in rHorus)
lx:   from 0x105ceaca8 (not translated code: [J]sa1.<init>(Ljava/lang/Class;)V+0x34 in rHorus)
lx:   from 0x105d0b3d0 (not translated code: [J]ta1.c(Ljava/lang/Class;)Lsa1;+0x94 in rHorus)
lx:   from 0x105d0af90 (not translated code: [j]ta1.c(Ljava/lang/Class;)Lsa1;[clinit]+0x40 in rHorus)
lx:   from 0x104a01258 (not translated code: [J]com.facebook.react.uimanager.ViewManager.getNativeProps()Ljava/util/Map;+0x68 in rHorus)
lx:   from 0x104780154 (not translated code: [J]bv.q(Lcom/facebook/react/uimanager/ViewManager;Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;+0x210 in rHorus)
lx:   from 0x10477d3f8 (not translated code: [j]bv.q(Lcom/facebook/react/uimanager/ViewManager;Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;[clinit]+0x54 in rHorus)
lx:   from 0x104dc9524 (not translated code: [J]jn0.getConstantsForViewManager(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeMap;+0x2b4 in rHorus)
lx:   from 0x105e03f78 (not translated code: _call0+0x54 in rHorus)
lx:   from 0x105e0c838 (not translated code: callObjectMethod+0x6c in rHorus)
lx:   from 0x105e0c798 (not translated code: rvmCallObjectInstanceMethodA+0x13c in rHorus)
lx:   from 0x1043eb508 (not translated code: lxj_call_object_v+0xe4 in rHorus)
lx:   from libfbjni.so+0x178bc
lx:   from libreactnative.so+0x61cff8
lx:   from libreactnative.so+0x2e0538
lx:   from libhermesvm.so+0xd38d4
## app's system log (last lines, full in sim-applog.log)
2026-12-28 16:48:17.818 Df rHorus[95917:3aed5] perf: warmed the main font in 88 ms (background, from main())
2026-12-28 16:48:17.827 Df rHorus[95917:3ad9a] frames: display link silent, using timers at 60 Hz
2026-12-28 16:48:17.853 Df rHorus[95917:3ad9a] [com.apple.network:] <compose failure [shared UUID]>
2026-12-28 16:48:17.853 Df rHorus[95917:3ad9a] [com.apple.network:] <compose failure [shared UUID]>
2026-12-28 16:48:17.853 Df rHorus[95917:3ad9a] [com.apple.network:activity] <compose failure [shared UUID]>
2026-12-28 16:48:17.854 Df rHorus[95917:3ad9a] [com.apple.network:activity] <compose failure [shared UUID]>
2026-12-28 16:48:17.854 Df rHorus[95917:3ad9a] [com.apple.network:activity] <compose failure [shared UUID]>
2026-12-28 16:48:17.854 Df rHorus[95917:3ad9a] [com.apple.network:activity] <compose failure [shared UUID]>
2026-12-28 16:48:17.854 Df rHorus[95917:3ad9a] [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>
2026-12-28 16:48:17.868 Df rHorus[95917:3aee7] W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
2026-12-28 16:48:17.869 Df rHorus[95917:3aee7] W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): DevSupportManager.onNewReactContextCreated()
2026-12-28 16:48:17.869 Df rHorus[95917:3ad9a] W/unknown:BridgelessReact: ReactHost{0}.ReactContext.onHostResume()
2026-12-28 16:48:17.870 Df rHorus[95917:3ad9a] W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners
2026-12-28 16:48:17.870 Df rHorus[95917:3aee7] W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
2026-12-28 16:48:17.872 Df rHorus[95917:3aec6] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-28 16:48:17.918 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalInputViewManager
2026-12-28 16:48:17.919 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class t50
2026-12-28 16:48:17.920 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalCanvasViewManager
2026-12-28 16:48:17.923 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager
2026-12-28 16:48:17.924 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager
2026-12-28 16:48:17.926 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
2026-12-28 16:48:17.927 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
2026-12-28 16:48:17.928 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
2026-12-28 16:48:17.930 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
2026-12-28 16:48:17.931 Df rHorus[95917:3aee9] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
## where the time went
+0s start
+1s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+5s launched
+19s watched 5s
+123s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+301s] Pillow ready
[+308s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+373s] fps.swift compiled
[+373s] all ready
