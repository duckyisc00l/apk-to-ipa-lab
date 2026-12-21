SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.packagemanager (PackageManager)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.packagemanager: 41621
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:15: I/LicenseClient: Local install check failed due to wrong installer.   [x2 similar]
sim-console.log:24: droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending   [x2 similar]
sim-console.log:27: D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...   [x6 similar]
sim-console.log:54: droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)   [x2 similar]
sim-console.log:55: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:56: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:62: droid-missing: framework drawable @android:drawable/stat_notify_sync   [x2 similar]
sim-console.log:63: E/LicenseClient: Error while checking license: com.pairip.licensecheck.LicenseCheckException: Could not bind with the licensing service: com.android.vending.licensing.ILicensingService   [x2 similar]
sim-applog.log:34: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:162: [com.apple.xpc:connection] [0x11c414ae0] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:163: [com.apple.xpc:connection] [0x11c414ae0] invalidated after a failed init   [x4 similar]
sim-applog.log:170: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No su   [x3 similar]
sim-applog.log:171: [com.apple.CoreTelephony:Client] Synchronous remote object proxy returned error: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with   [x2 similar]
sim-applog.log:194: [com.apple.CoreTelephony:Client] Updating selectors after delegate addition failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at loo
sim-applog.log:340: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 295EDB2F-BA7E-4039-B0E6-86F01A1F25EB])
sim-applog.log:384: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:385: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:393: [com.apple.xpc:connection] [0x11c304280] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED   [x5 similar]
sim-applog.log:419: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:422: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:493: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
... and 3 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: image ImageView#ffffffff -> logo.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 257 ms (background, from main())
perf: first frame 14480 ms after launch, 1881 ms after main()
perf: stall 527 ms = app code (taps, posts) 61 ms (inflating 7 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 67 ms (1 views), other 398 ms
perf: flat views 4, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 187 ms = app code (taps, posts) 49 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 72 ms (6 views), other 66 ms
perf: stall 544 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 544 ms
perf: 2 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 544.2 ms, runtime work 5 us avg, 5 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 544.2 ms, work max 5 us
perf: stall 265 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 265 ms
perf: text input warmed in 48 ms
perf: warmed 75 view classes in 447 ms (background)
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: main thread busy 787 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 1494 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 2199 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: warmed fallback fonts in 2898 ms (background), each ms: 1601 132 42 10 32 48 0 2 1 43 5 21 6 5 1 0 564 0
perf: main thread busy 2905 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 3614 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 4323 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 15419 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 15419 ms
perf: stall 142 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 139 ms
perf: image AppCompatImageView#7f09012a -> packagelogo.png
perf: image AppCompatImageView#7f09012a -> androidicon.png
perf: image FloatingActionButton#7f0900b0 -> install_icon.png
perf: main thread busy 797 ms, at: Constructor.internalNewInstance < Constructor.newInstance:481 < ViewModelProvider$AndroidViewModelFactory.create < SavedStateViewModelFactory.create < ViewModelProvider.get < ViewModelProvider.get < MainActivity.onCreate < Activity.performCreate:82 < Droid$10.run:177 < Droid.guard:321 < Droid.create:161 < Droid$9.run:155 < IosBackend.guard:119 < IosBackend$1.run:44 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1019 ms = app code (taps, posts) 887 ms (inflating 313 ms, 5 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 26 ms (39 views), other 104 ms
perf:   by view class (own ms x calls): BottomNavigationView 113 ms (measure 0.0 x2, layout 0.0 x1, create 113.3 x1, attach 0.1 x1); ListView 88 ms (measure 0.0 x2, layout 0.1 x1, create 1.8 x2, attach 86.0 x2); Toolbar 31 ms (measure 0.1 x2, layout 0.0 x1, create 30.3 x1, attach 0.5 x1); ActionBarContextView 17 ms (create 16.9 x1, attach 0.3 x1); FloatingActionButton 14 ms (measure 0.2 x2, layout 0.0 x1, create 13.1 x1, attach 0.9 x1); SearchAutoComplete 6 ms (create 6.0 x1, attach 0.7 x1); AppCompatTextView 5 ms (measure 0.5 x10, layout 0.0 x5, create 2.1 x10, attach 2.8 x10); ActionBarContainer 5 ms (measure 0.0 x2, layout 0.0 x1, create 5.1 x1, attach 0.0 x1)
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 1019.5 ms, runtime work 0 us avg, 0 us max | so far 2 s drawing, 10 stalls, 8 over 50 ms, longest 1019.5 ms, work max 5 us
perf: flat views 27, turned real: children 4, touches 4, fade or turn 3, moving 0, overlap 0, used directly 1
perf: stall 303 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 0 ms (0 views), other 286 ms
perf: stall 367 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (10 views), other 365 ms
perf: stall 186 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 186 ms
perf: 3 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 367.1 ms, runtime work 6 us avg, 8 us max | so far 3 s drawing, 13 stalls, 11 over 50 ms, longest 1019.5 ms, work max 8 us
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 128 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: main thread busy 756 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1372 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1372 ms
perf: stall 145 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 145 ms
perf: stall 155 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 155 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 173 ms
perf: stall 203 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 203 ms
perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 142 ms
perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: stall 98 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 98 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
## last lines of the app's output
2026-12-21 20:41:30.143 PackageManager[41621:108220] perf: stall 1019 ms = app code (taps, posts) 887 ms (inflating 313 ms, 5 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 26 ms (39 views), other 104 ms
2026-12-21 20:41:30.147 PackageManager[41621:108220] perf:   by view class (own ms x calls): BottomNavigationView 113 ms (measure 0.0 x2, layout 0.0 x1, create 113.3 x1, attach 0.1 x1); ListView 88 ms (measure 0.0 x2, layout 0.1 x1, create 1.8 x2, attach 86.0 x2); Toolbar 31 ms (measure 0.1 x2, layout 0.0 x1, create 30.3 x1, attach 0.5 x1); ActionBarContextView 17 ms (create 16.9 x1, attach 0.3 x1); FloatingActionButton 14 ms (measure 0.2 x2, layout 0.0 x1, create 13.1 x1, attach 0.9 x1); SearchAutoComplete 6 ms (create 6.0 x1, attach 0.7 x1); AppCompatTextView 5 ms (measure 0.5 x10, layout 0.0 x5, create 2.1 x10, attach 2.8 x10); ActionBarContainer 5 ms (measure 0.0 x2, layout 0.0 x1, create 5.1 x1, attach 0.0 x1)
2026-12-21 20:41:30.149 PackageManager[41621:108220] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 1019.5 ms, runtime work 0 us avg, 0 us max | so far 2 s drawing, 10 stalls, 8 over 50 ms, longest 1019.5 ms, work max 5 us
2026-12-21 20:41:30.149 PackageManager[41621:108220] perf: flat views 27, turned real: children 4, touches 4, fade or turn 3, moving 0, overlap 0, used directly 1
2026-12-21 20:41:30.447 PackageManager[41621:108220] perf: stall 303 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 0 ms (0 views), other 286 ms
2026-12-21 20:41:30.814 PackageManager[41621:108220] perf: stall 367 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (10 views), other 365 ms
2026-12-21 20:41:31.001 PackageManager[41621:108220] perf: stall 186 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 186 ms
2026-12-21 20:41:31.147 PackageManager[41621:108220] perf: 3 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 367.1 ms, runtime work 6 us avg, 8 us max | so far 3 s drawing, 13 stalls, 11 over 50 ms, longest 1019.5 ms, work max 8 us
2026-12-21 20:41:32.056 PackageManager[41621:108220] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-21 20:41:32.187 PackageManager[41621:108220] perf: stall 128 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
2026-12-21 20:41:32.253 PackageManager[41621:108220] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-21 20:41:35.203 PackageManager[41621:108220] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-21 20:41:35.768 PackageManager[41621:108220] perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
2026-12-21 20:41:36.382 PackageManager[41621:108220] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 20:41:37.147 PackageManager[41621:108354] perf: main thread busy 756 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-21 20:41:37.895 PackageManager[41621:108220] perf: stall 1372 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1372 ms
2026-12-21 20:41:37.908 PackageManager[41621:108220] perf: stall 145 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 145 ms
2026-12-21 20:41:38.059 PackageManager[41621:108220] droid-ads: banner loaded (320x50)
2026-12-21 20:41:38.060 PackageManager[41621:108220] D/showAdmobBanner: onAdLoaded.
2026-12-21 20:41:38.063 PackageManager[41621:108220] droid-ads: interstitial loaded
2026-12-21 20:41:38.072 PackageManager[41621:108220] perf: stall 155 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 155 ms
2026-12-21 20:41:38.137 PackageManager[41621:108220] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-21 20:41:38.311 PackageManager[41621:108220] perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 173 ms
2026-12-21 20:41:39.382 PackageManager[41621:108220] droid-ads: appopen loaded
2026-12-21 20:41:39.387 PackageManager[41621:108220] D/AppOpenAdManager: App open ad loaded.
2026-12-21 20:41:39.578 PackageManager[41621:108220] perf: stall 203 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 203 ms
2026-12-21 20:41:39.792 PackageManager[41621:108220] perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 142 ms
2026-12-21 20:41:41.925 PackageManager[41621:108220] perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
2026-12-21 20:41:43.979 PackageManager[41621:108220] perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
2026-12-21 20:41:44.694 PackageManager[41621:108220] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-21 20:41:52.405 PackageManager[41621:108220] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-21 20:42:00.147 PackageManager[41621:108220] droid: the app asked to quit (System.exit(0)); an iPhone app can't quit itself, so it keeps running
2026-12-21 20:42:07.039 PackageManager[41621:108220] perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
2026-12-21 20:42:13.265 PackageManager[41621:108220] perf: stall 98 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 98 ms
2026-12-21 20:42:35.238 PackageManager[41621:108220] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 20:42:44.380 PackageManager[41621:108220] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-21 20:43:09.227 PackageManager[41621:108220] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-21 20:43:15.659 PackageManager[41621:108220] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
2026-12-21 20:43:16.681 PackageManager[41621:108220] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-21 20:43:18.881 PackageManager[41621:108220] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-21 20:43:10.332 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.531 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001690 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.532 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e30 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.533 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.533 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001690 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.534 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e30 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.535 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.731 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e60 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.732 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003ec0 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.733 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.733 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e60 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.733 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003ec0 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.733 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.931 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001690 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.931 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e30 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.931 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.932 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001690 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.932 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e30 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:10.932 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:11.131 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e60 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:11.131 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003ec0 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:11.131 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:11.132 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003e60 - [PID=42462, throttler=0x12600d100] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:11.132 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126003ec0 - [PID=42467, throttler=0x126016810] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 20:43:11.133 Df PackageManager[41621:1a6bc] [com.apple.WebKit:ProcessSuspension] 0x126001630 - [PID=42465, throttler=0x12600e390] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
## where the time went
+0s start
+10s signed
+476s booted, home screen up
+639s installed
+652s launched
+726s watched 30s
+791s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+16s] Pillow ready
[+37s] frames.swift compiled
[+37s] all ready
