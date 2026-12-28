SUMMARY: FAIL. launched, NOT running, crash reports 0

app: com.duckyisc00l.rpiggy (rPiggy)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rpiggy: 9186
launched (try 1)
the app was gone within 5s of its launch: not watched further
RESULT: NOT running after 45s (crashed or quit)
how it ended: 2026-12-28 17:32:16.600 Df runningboardd[1638:77cb] [com.apple.runningboard:ttl] [app<com.duckyisc00l.rpiggy((null))>:9186] termination reported by launchd (0, 0, 10)
how it ended: 2026-12-28 17:32:16.606 Df SpringBoard[1635:203f] [com.apple.SpringBoard:Workspace] Process exited: <FBApplicationProcess: 0x10ec7f300; app<com.duckyisc00l.rpiggy>:9186(v4953)> -> <RBSProcessExitContext| specific, status:<RBSProcessExitStatus| domain:signal(2) code:SIGBUS(10)>>
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:79: D/SoLoader: libfb.so not found on /Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Shared/AppGroup/95066A9C-1D71-4D6B-95E2-05F0056C3CC3/droid-data/lib-main   [x2 similar]
sim-console.log:86: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTGroupViewManager   [x2 similar]
sim-console.log:87: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTGroupShadowNode   [x2 similar]
sim-console.log:88: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTShapeViewManager   [x2 similar]
sim-console.log:89: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTShapeShadowNode   [x2 similar]
sim-console.log:90: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTTextViewManager   [x2 similar]
sim-console.log:91: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTTextShadowNode   [x2 similar]
sim-console.log:92: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.checkbox.ReactCheckBoxManager   [x2 similar]
sim-console.log:93: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.LayoutShadowNode   [x2 similar]
sim-console.log:94: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.picker.ReactDialogPickerManager   [x2 similar]
sim-console.log:95: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
sim-console.log:96: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.picker.ReactDropdownPickerManager   [x2 similar]
sim-console.log:97: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:98: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager   [x2 similar]
sim-console.log:99: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:100: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ProgressBarShadowNode   [x2 similar]
sim-console.log:101: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:102: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.slider.ReactSliderManager   [x2 similar]
sim-console.log:103: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.slider.ReactSliderManager$ReactSliderShadowNode   [x2 similar]
sim-console.log:104: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:105: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$ReactSwitchShadowNode   [x2 similar]
sim-console.log:106: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.toolbar.ReactToolbarManager   [x2 similar]
sim-console.log:107: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.webview.ReactWebViewManager   [x2 similar]
... and 56 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 8013 ms after launch, 995 ms after main()
perf: stall 107 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 58 ms (6 views), other 31 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 137 ms (background, from main())
## last lines of the app's output
2026-12-28 17:32:16.374 rPiggy[9186:35248] D/SoLoader: Not resolving dependencies for libfb.so
2026-12-28 17:32:16.375 rPiggy[9186:35248] D/SoLoader: Loaded: libfb.so
I/lx-jni: native first called: putString(Ljava/lang/String;Ljava/lang/String;)V
I/lx-jni: native first called: initHybrid(Lcom/facebook/react/bridge/ReadableNativeMap;)Lcom/facebook/jni/HybridData;
2026-12-28 17:32:16.378 rPiggy[9186:35248] D/ReactNative: ReactInstanceManager.createReactContext()
2026-12-28 17:32:16.390 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTGroupViewManager
2026-12-28 17:32:16.391 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTGroupShadowNode
2026-12-28 17:32:16.392 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTShapeViewManager
2026-12-28 17:32:16.392 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTShapeShadowNode
2026-12-28 17:32:16.392 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTTextViewManager
2026-12-28 17:32:16.392 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTTextShadowNode
2026-12-28 17:32:16.392 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.checkbox.ReactCheckBoxManager
2026-12-28 17:32:16.393 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.LayoutShadowNode
2026-12-28 17:32:16.393 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.picker.ReactDialogPickerManager
2026-12-28 17:32:16.394 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager
2026-12-28 17:32:16.395 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.picker.ReactDropdownPickerManager
2026-12-28 17:32:16.396 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
2026-12-28 17:32:16.397 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
2026-12-28 17:32:16.397 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
2026-12-28 17:32:16.397 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ProgressBarShadowNode
2026-12-28 17:32:16.397 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
2026-12-28 17:32:16.398 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.slider.ReactSliderManager
2026-12-28 17:32:16.398 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.slider.ReactSliderManager$ReactSliderShadowNode
2026-12-28 17:32:16.404 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
2026-12-28 17:32:16.404 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$ReactSwitchShadowNode
2026-12-28 17:32:16.405 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.toolbar.ReactToolbarManager
2026-12-28 17:32:16.406 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.webview.ReactWebViewManager
2026-12-28 17:32:16.407 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
2026-12-28 17:32:16.407 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTSurfaceViewManager
2026-12-28 17:32:16.407 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTSurfaceViewShadowNode
2026-12-28 17:32:16.408 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager
2026-12-28 17:32:16.408 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageShadowNode
2026-12-28 17:32:16.408 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
2026-12-28 17:32:16.408 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
2026-12-28 17:32:16.409 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ModalHostShadowNode
2026-12-28 17:32:16.409 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager
2026-12-28 17:32:16.409 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextShadowNode
2026-12-28 17:32:16.409 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
2026-12-28 17:32:16.426 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputShadowNode
2026-12-28 17:32:16.427 rPiggy[9186:35248] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
## app's system log (last lines, full in sim-applog.log)
2026-12-28 17:32:16.395 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.picker.ReactDropdownPickerManager
2026-12-28 17:32:16.395 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
2026-12-28 17:32:16.397 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
2026-12-28 17:32:16.397 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
2026-12-28 17:32:16.397 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ProgressBarShadowNode
2026-12-28 17:32:16.397 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
2026-12-28 17:32:16.398 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.slider.ReactSliderManager
2026-12-28 17:32:16.398 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.slider.ReactSliderManager$ReactSliderShadowNode
2026-12-28 17:32:16.398 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
2026-12-28 17:32:16.404 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager$ReactSwitchShadowNode
2026-12-28 17:32:16.405 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.toolbar.ReactToolbarManager
2026-12-28 17:32:16.405 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.webview.ReactWebViewManager
2026-12-28 17:32:16.407 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
2026-12-28 17:32:16.407 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTSurfaceViewManager
2026-12-28 17:32:16.407 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.art.ARTSurfaceViewShadowNode
2026-12-28 17:32:16.407 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager
2026-12-28 17:32:16.408 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageShadowNode
2026-12-28 17:32:16.408 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
2026-12-28 17:32:16.408 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
2026-12-28 17:32:16.409 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ModalHostShadowNode
2026-12-28 17:32:16.409 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager
2026-12-28 17:32:16.409 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextShadowNode
2026-12-28 17:32:16.409 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
2026-12-28 17:32:16.426 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputShadowNode
2026-12-28 17:32:16.427 Df rPiggy[9186:89b0] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
## where the time went
+0s start
+1s simulator booted by prep.sh
+10s signed
+10s booted, home screen up
+15s installed
+19s launched
+42s watched 5s
+159s logs read, done
### prep.sh (background, from job start)
[+4s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+4s] AXe ready: v2.4.1
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+308s] Pillow install failed
[+335s] simulator booted
[+399s] fps.swift compiled
[+399s] all ready
