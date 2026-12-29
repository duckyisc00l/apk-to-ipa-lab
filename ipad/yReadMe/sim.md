SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yreadme (yReadMe)
simulator: iPad Pro 11-inch 1EEB425B-5A57-400D-A945-61577C0AC32F
Mach-O 64-bit executable arm64
com.duckyisc00l.yreadme: 45540
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 556x806 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:79: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:110: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:123: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:125: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:126: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:135: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:144: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:201: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:202: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:214: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:222: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:223: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:224: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:225: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:226: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 71 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 4.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 108 ms in android.widget.FrameLayout#ffffffff 0x0
perf: warmed the main font in 74 ms (background, from main())
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5365 ms after launch, 784 ms after main()
perf: startup (ms after main): app delegate 36, didFinishLaunching 303, native libraries 338, droid start 455, Application made 456, providers 491, Application.onCreate 508, window 521, MainActivity resumed 701, MainActivity.onCreate 701, first frame 784
perf: stall 107 ms = app code (taps, posts) 24 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 112 ms (8 views), other 0 ms
perf: first text measure on the main thread 0 ms
perf: stall 83 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 18 ms (1 views), other 59 ms
perf: stall 71 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 3 ms (measure+layout 3 ms), drawing 0 ms (1 views), other 63 ms
perf: stall 92 ms = app code (taps, posts) 34 ms (inflating 0 ms, 0 layouts), frame pass 34 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 22 ms
perf: 38 frames, main thread stalls 8 over 16.7 ms, 4 over 50 ms, longest 107.3 ms, runtime work 1460 us avg, 34594 us max | so far 1 s drawing, 8 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 77 us avg, 136 us max | so far 2 s drawing, 9 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: warmed 38 view classes in 1 ms (background)
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 82 us avg, 257 us max | so far 3 s drawing, 9 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: warmed fallback fonts in 436 ms (background), each ms: 27 1 1 0 0 1 0 0 1 3 0 0 2 0 2 0 0 0
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 85 us avg, 649 us max | so far 4 s drawing, 10 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: text input warmed in 13 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.0 ms, runtime work 82 us avg, 152 us max | so far 5 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 86 us avg, 422 us max | so far 6 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 82 us avg, 283 us max | so far 7 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 98 us avg, 447 us max | so far 8 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 66 us avg, 127 us max | so far 9 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 65 us avg, 109 us max | so far 10 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 64 us avg, 138 us max | so far 11 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 75 us avg, 159 us max | so far 12 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 123 us avg, 565 us max | so far 13 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 88 us avg, 205 us max | so far 14 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: startup at 15 s (ms after main): app delegate 36, didFinishLaunching 303, native libraries 338, droid start 455, Application made 456, providers 491, Application.onCreate 508, window 521, MainActivity resumed 701, MainActivity.onCreate 701, text input warmed 5543
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 78 us avg, 211 us max | so far 15 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 84 us avg, 215 us max | so far 16 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 85 us avg, 236 us max | so far 17 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 96 us avg, 435 us max | so far 18 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 97 us avg, 493 us max | so far 19 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 78 us avg, 193 us max | so far 20 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 81 us avg, 140 us max | so far 21 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 97 us avg, 600 us max | so far 22 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 81 us avg, 171 us max | so far 23 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 80 us avg, 177 us max | so far 24 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 76 us avg, 157 us max | so far 25 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 194 us max | so far 26 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 68 us avg, 116 us max | so far 27 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 94 us avg, 534 us max | so far 28 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 194 us max | so far 29 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 93 us avg, 232 us max | so far 30 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 100 us avg, 461 us max | so far 31 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 260 us avg, 9909 us max | so far 32 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
## last lines of the app's output
2026-12-29 12:56:13.005 yReadMe[45540:380543] droid-thread: mqt_v_js WAITING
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
2026-12-29 12:56:13.005 yReadMe[45540:380543] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:8292)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:56:13.005 yReadMe[45540:380543] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:1)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:56:13.180 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 78 us avg, 193 us max | so far 20 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:14.185 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 81 us avg, 140 us max | so far 21 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:15.187 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 97 us avg, 600 us max | so far 22 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:16.192 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 81 us avg, 171 us max | so far 23 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:17.192 yReadMe[45540:380427] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 80 us avg, 177 us max | so far 24 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:18.194 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 76 us avg, 157 us max | so far 25 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:19.194 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 194 us max | so far 26 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:20.196 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 68 us avg, 116 us max | so far 27 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:21.198 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 94 us avg, 534 us max | so far 28 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:22.203 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 194 us max | so far 29 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:23.205 yReadMe[45540:380427] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 93 us avg, 232 us max | so far 30 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:24.210 yReadMe[45540:380427] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 100 us avg, 461 us max | so far 31 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:25.210 yReadMe[45540:380427] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 260 us avg, 9909 us max | so far 32 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:8292)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:56:13.005 Df yReadMe[45540:5ce7f] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:1)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:56:13.180 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 78 us avg, 193 us max | so far 20 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:14.185 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 81 us avg, 140 us max | so far 21 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:15.187 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 97 us avg, 600 us max | so far 22 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:16.192 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 81 us avg, 171 us max | so far 23 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:17.192 Df yReadMe[45540:5ce0b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 80 us avg, 177 us max | so far 24 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:18.194 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 76 us avg, 157 us max | so far 25 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:19.194 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 194 us max | so far 26 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:20.196 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 68 us avg, 116 us max | so far 27 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:21.198 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 94 us avg, 534 us max | so far 28 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:22.203 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 82 us avg, 194 us max | so far 29 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:23.205 Df yReadMe[45540:5ce0b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 93 us avg, 232 us max | so far 30 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:24.210 Df yReadMe[45540:5ce0b] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 100 us avg, 461 us max | so far 31 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
2026-12-29 12:56:25.210 Df yReadMe[45540:5ce0b] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 260 us avg, 9909 us max | so far 32 s drawing, 11 stalls, 4 over 50 ms, longest 107.3 ms, work max 34594 us
## where the time went
+0s start
+5s signed
+13s booted, home screen up
+15s installed
+17s launched
+39s watched 15s
+39s input tool ready
+51s steps done
+67s recording turned into GIF and contact sheet
+69s logs read, done
