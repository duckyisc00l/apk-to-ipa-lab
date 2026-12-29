SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wreadme (wReadMe)
simulator: iPhone SE FAEF6A23-0D55-4EAC-ACE3-5FE0CA27273A
Mach-O 64-bit executable arm64
com.duckyisc00l.wreadme: 10175
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:74: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:75: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:85: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:94: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:99: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:139: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:141: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:194: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:209: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 12 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 54 ms (background, from main())
perf: first frame 2587 ms after launch, 663 ms after main()
perf: startup (ms after main): app delegate 93, didFinishLaunching 329, native libraries 340, droid start 443, Application made 445, providers 481, Application.onCreate 494, window 499, MainActivity resumed 629, MainActivity.onCreate 629, first frame 663
perf: stall 63 ms = app code (taps, posts) 31 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 53 ms (9 views), other 0 ms
perf: stall 154 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 154 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: 38 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 154.2 ms, runtime work 768 us avg, 21324 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: warmed 38 view classes in 1 ms (background)
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 35.7 ms, runtime work 77 us avg, 145 us max | so far 2 s drawing, 7 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 74 us avg, 135 us max | so far 3 s drawing, 7 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: warmed fallback fonts in 560 ms (background), each ms: 70 36 9 7 2 10 0 5 7 5 1 0 1 0 3 0 1 0
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 122 us max | so far 4 s drawing, 7 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: text input warmed in 38 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 44.4 ms, runtime work 74 us avg, 144 us max | so far 5 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 198 us max | so far 6 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 111 us avg, 353 us max | so far 7 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 78 us avg, 200 us max | so far 8 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 77 us avg, 556 us max | so far 9 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 80 us avg, 223 us max | so far 10 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 91 us avg, 617 us max | so far 11 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 73 us avg, 250 us max | so far 12 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 298 us max | so far 13 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 74 us avg, 220 us max | so far 14 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: startup at 15 s (ms after main): app delegate 93, didFinishLaunching 329, native libraries 340, droid start 443, Application made 445, providers 481, Application.onCreate 494, window 499, MainActivity resumed 629, MainActivity.onCreate 629, text input warmed 5547
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 91 us avg, 215 us max | so far 15 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 241 us max | so far 16 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 167 us max | so far 17 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 112 us avg, 1362 us max | so far 18 s drawing, 8 stalls, 3 over 50 ms, longest 154.2 ms, work max 21324 us
perf: stall 135 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 135 ms
perf: stall 640 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 640 ms
perf: 36 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 640.5 ms, runtime work 100 us avg, 456 us max | so far 19 s drawing, 10 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 87 us avg, 226 us max | so far 20 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 154 us max | so far 21 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 231 us max | so far 22 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 644 us max | so far 23 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 247 us max | so far 24 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 64 us avg, 150 us max | so far 25 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 140 us max | so far 26 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 81 us avg, 176 us max | so far 27 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 81 us avg, 234 us max | so far 28 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 88 us avg, 216 us max | so far 29 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 72 us avg, 151 us max | so far 30 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 150 us max | so far 31 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
## last lines of the app's output
2026-12-29 13:17:13.797 wReadMe[10175:33410] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at yj.run(Unknown Source)
2026-12-29 13:17:13.797 wReadMe[10175:33410] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:17:13.797 wReadMe[10175:33410] droid-thread: mqt_v_native WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:2717)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:6644)
    at android.os.Looper.loop(Looper.java:65579)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:17:13.797 wReadMe[10175:33410] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 13:17:14.290 wReadMe[10175:33280] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 87 us avg, 226 us max | so far 20 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:15.292 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 154 us max | so far 21 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:16.296 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 231 us max | so far 22 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:17.302 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 644 us max | so far 23 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:18.305 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 247 us max | so far 24 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:19.307 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 64 us avg, 150 us max | so far 25 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:20.309 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 140 us max | so far 26 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:21.310 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 81 us avg, 176 us max | so far 27 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:22.315 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 81 us avg, 234 us max | so far 28 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:23.321 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 88 us avg, 216 us max | so far 29 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:24.325 wReadMe[10175:33280] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 72 us avg, 151 us max | so far 30 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:25.330 wReadMe[10175:33280] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 150 us max | so far 31 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:6644)
    at android.os.Looper.loop(Looper.java:65579)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:17:13.653 Df wReadMe[10175:8282] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 13:17:14.145 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 87 us avg, 226 us max | so far 20 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:15.147 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 154 us max | so far 21 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:16.150 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 231 us max | so far 22 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:17.155 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 644 us max | so far 23 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:18.158 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 247 us max | so far 24 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:19.160 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 64 us avg, 150 us max | so far 25 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:20.161 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 140 us max | so far 26 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:21.162 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 81 us avg, 176 us max | so far 27 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:22.166 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 81 us avg, 234 us max | so far 28 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:23.171 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 88 us avg, 216 us max | so far 29 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:24.175 Df wReadMe[10175:8200] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 72 us avg, 151 us max | so far 30 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
2026-12-29 13:17:25.179 Df wReadMe[10175:8200] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 150 us max | so far 31 s drawing, 11 stalls, 5 over 50 ms, longest 640.5 ms, work max 21324 us
## where the time went
+0s start
+12s signed
+16s booted, home screen up
+18s installed
+20s launched
+39s watched 15s
+39s input tool ready
+51s steps done
+70s recording turned into GIF and contact sheet
+73s logs read, done
