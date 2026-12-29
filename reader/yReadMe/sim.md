SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yreadme (yReadMe)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yreadme: 31939
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: no motion seen (5 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:78: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:109: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:118: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:119: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:130: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:143: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:149: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:194: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:195: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:207: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:209: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 50 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 4.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 6594 ms after launch, 1147 ms after main()
perf: startup (ms after main): app delegate 65, didFinishLaunching 470, native libraries 520, droid start 714, Application made 717, providers 792, Application.onCreate 829, window 883, MainActivity resumed 1070, MainActivity.onCreate 1070, first frame 1147
perf: stall 138 ms = app code (taps, posts) 62 ms (inflating 8 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 51 ms (8 views), other 23 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 760 ms (background, from main())
perf: stall 114 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 4 ms (measure+layout 4 ms), drawing 0 ms (1 views), other 104 ms
perf: stall 129 ms = app code (taps, posts) 76 ms (inflating 0 ms, 0 layouts), frame pass 76 ms (measure+layout 0 ms), drawing 3 ms (7 views), other 0 ms
perf: 36 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 138.8 ms, runtime work 2992 us avg, 76252 us max | so far 1 s drawing, 7 stalls, 3 over 50 ms, longest 138.8 ms, work max 76252 us
perf: warmed 38 view classes in 1 ms (background)
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 98 us avg, 406 us max | so far 2 s drawing, 7 stalls, 3 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.4 ms, runtime work 107 us avg, 771 us max | so far 3 s drawing, 8 stalls, 3 over 50 ms, longest 138.8 ms, work max 76252 us
perf: warmed fallback fonts in 680 ms (background), each ms: 67 76 18 12 5 19 9 5 5 18 19 4 1 2 2 0 2 0
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 86 us avg, 216 us max | so far 4 s drawing, 10 stalls, 3 over 50 ms, longest 138.8 ms, work max 76252 us
perf: text input warmed in 118 ms
perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 122.3 ms, runtime work 87 us avg, 155 us max | so far 5 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 79 us avg, 153 us max | so far 6 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 105 us avg, 287 us max | so far 7 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 97 us avg, 943 us max | so far 8 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 80 us avg, 133 us max | so far 9 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 82 us avg, 751 us max | so far 10 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 140 us max | so far 11 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 77 us avg, 268 us max | so far 12 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 181 us avg, 4504 us max | so far 13 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: startup at 15 s (ms after main): app delegate 65, didFinishLaunching 470, native libraries 520, droid start 714, Application made 717, providers 792, Application.onCreate 829, window 883, MainActivity resumed 1070, MainActivity.onCreate 1070, text input warmed 6014
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 98 us avg, 379 us max | so far 14 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 113 us avg, 647 us max | so far 15 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 214 us max | so far 16 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 88 us avg, 226 us max | so far 17 s drawing, 11 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.8 ms, runtime work 173 us avg, 5163 us max | so far 18 s drawing, 12 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 77 us avg, 126 us max | so far 19 s drawing, 12 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 90 us avg, 283 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.6 ms, runtime work 79 us avg, 163 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 106 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 131 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 82 us avg, 224 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 95 us avg, 273 us max | so far 25 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 90 us avg, 726 us max | so far 26 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 143 us max | so far 27 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 80 us avg, 156 us max | so far 28 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 90 us avg, 206 us max | so far 29 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 75 us avg, 110 us max | so far 30 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 83 us avg, 142 us max | so far 31 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 75 us avg, 226 us max | so far 32 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 400 us max | so far 33 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
## last lines of the app's output
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:1)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:09:28.706 yReadMe[31939:93625] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 12:09:28.706 yReadMe[31939:93625] droid-thread: mqt_v_js WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:09:28.919 yReadMe[31939:93081] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 90 us avg, 283 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:28.988 yReadMe[31939:93081] ax: first ask from accessibility, 3 elements
2026-12-29 12:09:29.923 yReadMe[31939:93081] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.6 ms, runtime work 79 us avg, 163 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:30.926 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 106 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:31.926 yReadMe[31939:93081] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 131 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:32.928 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 82 us avg, 224 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:33.930 yReadMe[31939:93081] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 95 us avg, 273 us max | so far 25 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:34.930 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 90 us avg, 726 us max | so far 26 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:35.932 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 143 us max | so far 27 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:36.936 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 80 us avg, 156 us max | so far 28 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:37.941 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 90 us avg, 206 us max | so far 29 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:38.945 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 75 us avg, 110 us max | so far 30 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:39.947 yReadMe[31939:93081] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 83 us avg, 142 us max | so far 31 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:40.952 yReadMe[31939:93081] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 75 us avg, 226 us max | so far 32 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:41.956 yReadMe[31939:93081] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 400 us max | so far 33 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:09:28.602 Df yReadMe[31939:16b99] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 90 us avg, 283 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:28.672 Df yReadMe[31939:16b99] ax: first ask from accessibility, 3 elements
2026-12-29 12:09:29.607 Df yReadMe[31939:16b99] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.6 ms, runtime work 79 us avg, 163 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:30.609 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 106 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:31.609 Df yReadMe[31939:16b99] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 131 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:32.611 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 82 us avg, 224 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:33.613 Df yReadMe[31939:16b99] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 95 us avg, 273 us max | so far 25 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:34.613 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 90 us avg, 726 us max | so far 26 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:35.616 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 143 us max | so far 27 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:36.619 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 80 us avg, 156 us max | so far 28 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:37.624 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 90 us avg, 206 us max | so far 29 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:38.628 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 75 us avg, 110 us max | so far 30 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:39.630 Df yReadMe[31939:16b99] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 83 us avg, 142 us max | so far 31 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:40.636 Df yReadMe[31939:16b99] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 75 us avg, 226 us max | so far 32 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
2026-12-29 12:09:41.639 Df yReadMe[31939:16b99] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 400 us max | so far 33 s drawing, 13 stalls, 4 over 50 ms, longest 138.8 ms, work max 76252 us
## where the time went
+0s start
+4s signed
+12s booted, home screen up
+15s installed
+17s launched
+40s watched 15s
+40s input tool ready
+52s steps done
+79s recording turned into GIF and contact sheet
+83s logs read, done
