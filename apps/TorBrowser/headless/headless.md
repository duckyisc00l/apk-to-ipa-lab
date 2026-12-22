SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: uncaught on Gecko: java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader
- droid-crash: start org.mozilla.fenix.HomeActivity: android.view.InflateException: Error inflating class androidx.fragment.app.FragmentContainerView: java.lang.UnsupportedOperationException: FragmentContainerView must be within a FragmentActivity to use android:name="androidx.navigation.fragment.NavH

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.torproject.torbrowser density 3.0 screen 1170x2289
W/FirebaseApp: Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.
I/FirebaseInitProvider: FirebaseApp initialization unsuccessful
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/glean/GleanCrashReporterService: No crashes to record, or file not found.
I/glean/Glean: Registering pings for org.mozilla.appservices.errorsupport.GleanMetrics.Pings
I/GeckoThread: preparing to run Gecko
E/ExceptionHandler: Uncaught exception handled: 
java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader is in unnamed module of loader 'app')
	at org.mozilla.gecko.mozglue.GeckoLoader.getLibraryPath(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.doLoadLibrary(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.loadMozGlue(Unknown Source)
	at org.mozilla.gecko.GeckoThread.run(Unknown Source)

droid-crash: uncaught on Gecko: java.lang.ClassCastException: class jdk.internal.loader.ClassLoaders$AppClassLoader cannot be cast to class dalvik.system.BaseDexClassLoader (jdk.internal.loader.ClassLoaders$AppClassLoader is in module java.base of loader 'bootstrap'; dalvik.system.BaseDexClassLoader is in unnamed module of loader 'app')
	at org.mozilla.gecko.mozglue.GeckoLoader.getLibraryPath(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.doLoadLibrary(Unknown Source)
	at org.mozilla.gecko.mozglue.GeckoLoader.loadMozGlue(Unknown Source)
	at org.mozilla.gecko.GeckoThread.run(Unknown Source)

droid: killProcess ignored (iPhone apps can't quit themselves)
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.InitAction
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.SearchAction$ApplicationSearchEnginesLoaded
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.DefaultDesktopModeAction$DesktopModeUpdated
I/DistributionProviderChecker: Default - Starting check...
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.UpdateDistribution
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.SearchAction$SetRegionAction
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.SearchAction$SetRegionAction
E/ExceptionHandler: Uncaught exception handled: 
java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/TorBrowser/out/work/rt-headless:/tmp/wide/TorBrowser/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at mozilla.telemetry.glean.internal.UniffiRustCallStatus.<init>(Unknown Source)
	at mozilla.telemetry.glean.internal.GleanKt.gleanUpdateDistribution(Unknown Source)
	at mozilla.telemetry.glean.GleanInternalAPI.updateDistribution(Unknown Source)
	at org.mozilla.fenix.distributions.DistributionIdManager.getDistributionId(Unknown Source)
	at org.mozilla.fenix.FenixApplication.setStartupMetrics$app_release(Unknown Source)
	at org.mozilla.fenix.FenixApplication$setupEarlyMain$3.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@13773066, Dispatchers.IO]

I/DefaultRemoteSettingsChecker: Register sync work for Remote Settings
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.DownloadAction$RestoreDownloadsStateAction
W/PushConfig: No firebase configuration found; cannot support push service.
I/BgSyncManager: Periodic syncing enabled: PeriodicSyncConfig(periodMinutes=240, initialDelayMinutes=5)
I/FirefoxAccountStateMachine: Sync is enabled
E/BundledSearchEnginesStorage: Could not load additional search engine with ID ddg-onion
java.lang.NullPointerException
	at mozilla.components.feature.search.storage.SearchEngineReader.loadStream(Unknown Source)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorageKt$loadSearchEnginesFromList$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/BundledSearchEnginesStorage: Could not load additional search engine with ID wikipedia
java.lang.NullPointerException
	at mozilla.components.feature.search.storage.SearchEngineReader.loadStream(Unknown Source)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorageKt$loadSearchEnginesFromList$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/BundledSearchEnginesStorage: Could not load additional search engine with ID ddg
java.lang.NullPointerException
	at mozilla.components.feature.search.storage.SearchEngineReader.loadStream(Unknown Source)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorageKt$loadSearchEnginesFromList$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/BundledSearchEnginesStorage: Could not load additional search engine with ID ddg
java.lang.NullPointerException
	at mozilla.components.feature.search.storage.SearchEngineReader.loadStream(Unknown Source)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorageKt$loadSearchEnginesFromList$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/BundledSearchEnginesStorage: Could not load additional search engine with ID wikipedia
java.lang.NullPointerException
	at mozilla.components.feature.search.storage.SearchEngineReader.loadStream(Unknown Source)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorageKt$loadSearchEnginesFromList$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/BundledSearchEnginesStorage: Could not load additional search engine with ID ddg-onion
java.lang.NullPointerException
	at mozilla.components.feature.search.storage.SearchEngineReader.loadStream(Unknown Source)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorageKt$loadSearchEnginesFromList$2$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/ExceptionHandler: Uncaught exception handled: 
java.lang.IllegalStateException: No default engine for configuration: locale=en, region=RegionState(home=XX, current=XX)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorage$load$2.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@15e3fc83, Dispatchers.IO]

E/ExceptionHandler: Uncaught exception handled: 
java.lang.IllegalStateException: No default engine for configuration: locale=en, region=RegionState(home=XX, current=XX)
	at mozilla.components.feature.search.storage.BundledSearchEnginesStorage$load$2.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@8dd9449, Dispatchers.IO]

I/IPPStore: mozilla.components.feature.ipprotection.store.IPProtectionAction$EligibilityChanged
I/IPPStore: mozilla.components.feature.ipprotection.store.InternalAction$AccountManagerStateChanged
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$SetupChecklistAction$Init
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$CrashActionWrapper
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$CrashActionWrapper
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$CrashActionWrapper
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$WallpaperAction$UpdateCurrentWallpaper
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.RestoreCompleteAction
I/FirefoxAccount: Registering persistence callback
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$BrowsingModeManagerModeChanged
I/LogMiddleware - AppStore: org.mozilla.fenix.components.appstate.AppAction$CrashActionWrapper
I/LogMiddleware - BrowserStore: mozilla.components.browser.state.action.RecentlyClosedAction$ReplaceTabsAction
droid-crash: start org.mozilla.fenix.HomeActivity: android.view.InflateException: Error inflating class androidx.fragment.app.FragmentContainerView: java.lang.UnsupportedOperationException: FragmentContainerView must be within a FragmentActivity to use android:name="androidx.navigation.fragment.NavHostFragment"
	at android.view.LayoutInflater.createView(LayoutInflater.java:276)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at org.mozilla.fenix.perf.PerformanceInflater.inflate(Unknown Source)
	at org.mozilla.fenix.HomeActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.UnsupportedOperationException: FragmentContainerView must be within a FragmentActivity to use android:name="androidx.navigation.fragment.NavHostFragment"
	at androidx.fragment.app.FragmentContainerView.<init>(Unknown Source)
	at androidx.fragment.app.FragmentContainerView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	... 15 more

I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=99327af2-3629-4d5d-957a-e8105d54bf63, tags={ mozilla.components.support.remotesettings.RemoteSettingsSyncWorker } ]
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_mozilla_gecko_search_SearchWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 48 ms
droid: widget org_mozilla_gecko_search_SearchWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 24 ms
droid: widget org_mozilla_gecko_search_SearchWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 48 ms
```
