SUMMARY: FAIL. launched, NOT running, crash reports 0

app: com.duckyisc00l.rsilverdict (rSilverDict)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rsilverdict: 14091
launched (try 1)
the app was gone within 10s of its launch: not watched further
input steps skipped: the app isn't running
RESULT: NOT running after 45s (crashed or quit)
how it ended: 2026-12-28 17:35:15.708 Df runningboardd[1638:afc1] [com.apple.runningboard:ttl] [app<com.duckyisc00l.rsilverdict((null))>:14091] termination reported by launchd (0, 0, 10)
how it ended: 2026-12-28 17:35:15.717 Df SpringBoard[1635:203f] [com.apple.SpringBoard:Workspace] Process exited: <FBApplicationProcess: 0x10ec7f000; app<com.duckyisc00l.rsilverdict>:14091(v6F43)> -> <RBSProcessExitContext| specific, status:<RBSProcessExitStatus| domain:signal(2) code:SIGBUS(10)>>
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:62: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:65: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:66: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:80: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
sim-console.log:89: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.q   [x2 similar]
sim-console.log:90: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:91: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager   [x2 similar]
sim-console.log:92: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:93: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.b   [x2 similar]
sim-console.log:94: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:95: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:96: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$b   [x2 similar]
sim-console.log:97: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:98: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager   [x2 similar]
sim-console.log:99: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a   [x2 similar]
sim-console.log:100: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:101: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager   [x2 similar]
sim-console.log:102: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.b   [x2 similar]
sim-console.log:103: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager   [x2 similar]
sim-console.log:104: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.h   [x2 similar]
sim-console.log:105: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:106: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.l0   [x2 similar]
sim-console.log:107: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
... and 37 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 270 ms (background, from main())
perf: first frame 10444 ms after launch, 1284 ms after main()
perf: stall 257 ms = app code (taps, posts) 74 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 66 ms (8 views), other 116 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
## last lines of the app's output
2026-12-28 17:35:15.519 rSilverDict[14091:48447] droid: resume com.gmail.blandilyte.silverdict.MainActivity
2026-12-28 17:35:15.541 rSilverDict[14091:49098] perf: warmed the main font in 270 ms (background, from main())
lx: JNI_OnLoad libreactnativejni.so -> 0x10006
I/lx-jni: native first called: initHybrid()Lcom/facebook/jni/HybridData;
I/lx-jni: native first called: initializeBridge(Lcom/facebook/react/bridge/CatalystInstanceImpl$InstanceCallback;Lcom/facebook/react/bridge/JavaScriptExecutor;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Ljava/util/Collection;Ljava/util/Collection;)V
I/lx-jni: native first called: run()V
2026-12-28 17:35:15.595 rSilverDict[14091:49070] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
I/lx-jni: native first called: getJavaScriptContext()J
I/lx-jni: native first called: getRuntimeScheduler()Lcom/facebook/react/bridge/RuntimeScheduler;
I/lx-jni: native first called: jniLoadScriptFromAssets(Landroid/content/res/AssetManager;Ljava/lang/String;Z)V
I/lx-jni: native first called: nativeLogMarker(Ljava/lang/String;J)V
I/lx-jni: native first called: initHybrid()Lcom/facebook/jni/HybridData;
2026-12-28 17:35:15.649 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager
2026-12-28 17:35:15.656 rSilverDict[14091:48447] perf: first frame 10444 ms after launch, 1284 ms after main()
2026-12-28 17:35:15.656 rSilverDict[14091:48447] perf: stall 257 ms = app code (taps, posts) 74 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 66 ms (8 views), other 116 ms
2026-12-28 17:35:15.657 rSilverDict[14091:48447] perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
I/lx-jni: native first called: initHybrid()Lcom/facebook/jni/HybridData;
I/lx-jni: native first called: putInt(Ljava/lang/String;I)V
I/lx-jni: native first called: putDouble(Ljava/lang/String;D)V
I/lx-jni: native first called: putNativeMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableNativeMap;)V
I/lx-jni: native first called: mergeNativeMap(Lcom/facebook/react/bridge/ReadableNativeMap;)V
2026-12-28 17:35:15.672 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.q
2026-12-28 17:35:15.675 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
2026-12-28 17:35:15.676 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
2026-12-28 17:35:15.676 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
2026-12-28 17:35:15.677 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.b
2026-12-28 17:35:15.677 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
2026-12-28 17:35:15.689 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
2026-12-28 17:35:15.692 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$b
2026-12-28 17:35:15.692 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
2026-12-28 17:35:15.693 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager
2026-12-28 17:35:15.693 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a
2026-12-28 17:35:15.693 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
2026-12-28 17:35:15.693 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
2026-12-28 17:35:15.694 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.b
2026-12-28 17:35:15.694 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager
2026-12-28 17:35:15.694 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.h
2026-12-28 17:35:15.694 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
2026-12-28 17:35:15.695 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.l0
2026-12-28 17:35:15.695 rSilverDict[14091:49126] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
## app's system log (last lines, full in sim-applog.log)
2026-12-28 17:35:15.672 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.q
2026-12-28 17:35:15.673 Df rSilverDict[14091:bd3f] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-28 17:35:15.674 Df rSilverDict[14091:bd3f] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-28 17:35:15.674 Df rSilverDict[14091:bd3f] [com.apple.UIKit:KeyboardSceneDelegate] <compose failure [shared UUID]>
2026-12-28 17:35:15.674 Df rSilverDict[14091:bd3f] [com.apple.UIKit:KeyboardSceneDelegate] <compose failure [shared UUID]>
2026-12-28 17:35:15.674 Df rSilverDict[14091:bd3f] [com.apple.UIKit:KeyboardSceneDelegate] <compose failure [shared UUID]>
2026-12-28 17:35:15.675 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
2026-12-28 17:35:15.675 Df rSilverDict[14091:bd3f] [com.apple.UIKit:KeyboardSceneDelegate] <compose failure [shared UUID]>
2026-12-28 17:35:15.676 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
2026-12-28 17:35:15.676 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
2026-12-28 17:35:15.677 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.b
2026-12-28 17:35:15.677 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
2026-12-28 17:35:15.688 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
2026-12-28 17:35:15.692 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$b
2026-12-28 17:35:15.692 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
2026-12-28 17:35:15.693 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager
2026-12-28 17:35:15.693 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a
2026-12-28 17:35:15.693 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
2026-12-28 17:35:15.693 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
2026-12-28 17:35:15.694 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.b
2026-12-28 17:35:15.694 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager
2026-12-28 17:35:15.694 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.h
2026-12-28 17:35:15.694 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
2026-12-28 17:35:15.695 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.l0
2026-12-28 17:35:15.695 Df rSilverDict[14091:bfe6] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
## where the time went
+0s start
+0s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+7s installed
+11s launched
+44s watched 10s
+162s logs read, done
### prep.sh (background, from job start)
[+4s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+4s] AXe ready: v2.4.1
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+308s] Pillow install failed
[+335s] simulator booted
[+399s] fps.swift compiled
[+399s] all ready
