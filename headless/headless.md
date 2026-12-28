SUMMARY: FAIL (app errors logged)

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: doFrame: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local3>" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.11 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.scariflabs.horus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/SoLoader: Initializing SoLoader: 0
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
I/SoLoader: init finish: 4 SO sources prepared
W/SoLoader: SoLoader initialized: 8
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Schedule
W/unknown:BridgelessReact: ReactHost{0}.attachSurface(surfaceId = 0)
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Start
W/unknown:BridgelessReact: ReactHost{0}.getJSBundleLoader()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating BridgelessReactContext
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating ReactInstance
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactHost{0}.ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): DevSupportManager.onNewReactContextCreated()
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
W/unknown:BridgelessReact: ReactHost{0}.ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalCanvasViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class t50
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.scariflabs.horus.terminal.TerminalInputViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.view.ReactViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.SelectableTextViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager
E/unknown:FabricUIManager: Exception thrown when executing UIFrameGuarded
java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local3>" is null
	at com.facebook.react.views.image.ReactImageManager.createViewInstance(Unknown Source)
	at com.facebook.react.views.image.ReactImageManager.createViewInstance(Unknown Source)
	at com.facebook.react.uimanager.ViewManager.createViewInstance(Unknown Source)
	at com.facebook.react.uimanager.ViewManager.createView(Unknown Source)
	at cz0.b(Unknown Source)
	at wh0.execute(Unknown Source)
	at ic0.d(Unknown Source)
	at hc0.a(Unknown Source)
	at com.facebook.react.internal.tracing.PerformanceTracer.a(Unknown Source)
	at ic0.c(Unknown Source)
	at lr.a(Unknown Source)
	at jw.doFrame(Unknown Source)
	at ti0.doFrame(Unknown Source)
	at android.view.Choreographer$Entry.run(Choreographer.java:45)
	at lab.droid.Frames.frame(Frames.java:58)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:130)
	at lab.droid.headless.Main.main(Main.java:66)

W/unknown:BridgelessReact: ReactHost{0}.handleHostException(message = "Cannot invoke "Object.getClass()" because "<local3>" is null")
droid-crash: doFrame: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local3>" is null
	at com.facebook.react.views.image.ReactImageManager.createViewInstance(Unknown Source)
	at com.facebook.react.views.image.ReactImageManager.createViewInstance(Unknown Source)
	at com.facebook.react.uimanager.ViewManager.createViewInstance(Unknown Source)
	at com.facebook.react.uimanager.ViewManager.createView(Unknown Source)
	at cz0.b(Unknown Source)
	at wh0.execute(Unknown Source)
	at ic0.d(Unknown Source)
	at hc0.a(Unknown Source)
	at com.facebook.react.internal.tracing.PerformanceTracer.a(Unknown Source)
	at ic0.c(Unknown Source)
	at lr.a(Unknown Source)
	at jw.doFrame(Unknown Source)
	at ti0.doFrame(Unknown Source)
	at android.view.Choreographer$Entry.run(Choreographer.java:45)
	at lab.droid.Frames.frame(Frames.java:58)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:130)
	at lab.droid.headless.Main.main(Main.java:66)

W/unknown:FabricUIManager: Not flushing pending UI operations: exception was previously thrown
I/HorusTerminal: runtime_status_complete duration_ms=5
D/ProfileInstaller: Installing profile for com.scariflabs.horus
```
