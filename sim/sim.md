SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.6apkpure (6APKPure)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.6apkpure: 59654
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:17: I/LicenseClient: Local install check failed due to wrong installer.   [x2 similar]
sim-console.log:29: droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending   [x2 similar]
sim-console.log:32: D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...   [x6 similar]
sim-console.log:53: droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)   [x2 similar]
sim-console.log:54: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:55: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:67: droid-missing: framework drawable @android:drawable/stat_notify_sync   [x2 similar]
sim-console.log:78: E/LicenseClient: Error while checking license: com.pairip.licensecheck.LicenseCheckException: Could not bind with the licensing service: com.android.vending.licensing.ILicensingService   [x2 similar]
sim-console.log:164: droid-ads: appopen failed: Request Error: The Google ad request was unable to be fulfilled before a timeout occurred. (com.google.admob 5)   [x2 similar]
sim-console.log:165: D/AppOpenAdManager: App open ad failed to load with error: Request Error: The Google ad request was unable to be fulfilled before a timeout occurred. (com.google.admob 5)   [x2 similar]
sim-console.log:166: droid-ads: interstitial failed: Request Error: The Google ad request was unable to be fulfilled before a timeout occurred. (com.google.admob 5)   [x3 similar]
sim-console.log:168: droid-ads: banner failed: Request Error: The Google ad request was unable to be fulfilled before a timeout occurred. (com.google.admob 5)   [x2 similar]
sim-console.log:169: D/showAdmobBanner: onAdFailedToLoad.   [x2 similar]
sim-applog.log:29: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:176: [com.apple.xpc:connection] [0x114a27c70] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:177: [com.apple.xpc:connection] [0x114a27c70] invalidated after a failed init   [x4 similar]
sim-applog.log:184: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No su   [x3 similar]
sim-applog.log:185: [com.apple.CoreTelephony:Client] Synchronous remote object proxy returned error: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with   [x2 similar]
sim-applog.log:208: [com.apple.CoreTelephony:Client] Updating selectors after delegate addition failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at loo
sim-applog.log:405: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:406: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
... and 2 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: image ImageView#ffffffff -> logo.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 466 ms (background, from main())
perf: main thread busy 798 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: first frame 80320 ms after launch, 2759 ms after main()
perf: stall 1093 ms = app code (taps, posts) 45 ms (inflating 17 ms, 1 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 141 ms (7 views), other 906 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1093.7 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1093.7 ms, work max 0 us
perf: flat views 4, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 174 ms = app code (taps, posts) 28 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 145 ms
perf: warmed 75 view classes in 36 ms (background)
perf: main thread busy 754 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 1463 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2180 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2964 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 3735 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 5380 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 11400 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 11397 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 11400.6 ms, runtime work 1646 us avg, 1646 us max | so far 2 s drawing, 3 stalls, 3 over 50 ms, longest 11400.6 ms, work max 1646 us
perf: text input warmed in 80 ms
perf: stall 104 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
perf: image AppCompatImageView#7f09012a -> packagelogo.png
perf: image AppCompatImageView#7f09012a -> androidicon.png
perf: main thread busy 716 ms, at: Class.getClassCache:140 < Class.getName:726 < FragmentLayoutInflaterFactory.onCreateView < FragmentController.onCreateView < FragmentActivity.dispatchFragmentsOnCreateView < FragmentActivity.onCreateView < LayoutInflater.createViewFromTag:234 < LayoutInflater.lab$childTimed:147 < LayoutInflater.lab$children:135 < LayoutInflater.lab$childTimed:149 < LayoutInflater.lab$children:135 < LayoutInflater.lab$inflate:117 < LayoutInflater.inflate0:100 < LayoutInflater.inflate:88 < LayoutInflater.inflate:82 < AppCompatDelegateImpl.setContentView < AppCompatActivity.setContentView < MainActivity.onCreate < Activity.performCreate:104 < Droid$11.run:226 < Droid.guard:372 < Droid.create:210 < Droid$10.run:204 < IosBackend.guard:137 < IosBackend$3.run:62 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442
perf: image FloatingActionButton#7f0900b0 -> install_icon.png
perf: image AppCompatImageView#7f090172 -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f090175 -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f090173 -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090179 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f090176 -> abc_ic_search_api_material.png
perf: slow draw 265 ms in com.google.android.material.bottomnavigation.BottomNavigationItemView#7f090129 337x112
perf: stall 1167 ms = app code (taps, posts) 814 ms (inflating 449 ms, 5 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 280 ms (39 views), other 72 ms
perf:   by view class (own ms x calls): BottomNavigationView 331 ms (measure 0.0 x2, layout 0.0 x1, create 327.8 x1, attach 3.6 x1); ListView 57 ms (measure 0.0 x2, layout 0.1 x1, create 4.7 x2, attach 52.8 x2); Toolbar 11 ms (measure 0.1 x2, layout 0.0 x1, create 9.9 x1, attach 1.2 x1); FloatingActionButton 8 ms (measure 0.1 x2, layout 0.0 x1, create 7.4 x1, attach 0.8 x1); TextView 6 ms (measure 2.0 x6, layout 0.0 x3, create 4.0 x2, attach 0.7 x2); SearchAutoComplete 6 ms (create 5.7 x1, attach 0.3 x1); AdView 5 ms (measure 0.0 x2, layout 0.0 x1, create 3.0 x1, attach 2.4 x1); AppCompatTextView 5 ms (measure 0.7 x10, layout 0.0 x5, create 2.7 x10, attach 1.6 x10)
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 1167.5 ms, runtime work 0 us avg, 0 us max | so far 3 s drawing, 5 stalls, 5 over 50 ms, longest 11400.6 ms, work max 1646 us
perf: flat views 27, turned real: children 4, touches 4, fade or turn 3, moving 0, overlap 0, used directly 1
perf: 2 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.0 ms, runtime work 543 us avg, 572 us max | so far 4 s drawing, 7 stalls, 5 over 50 ms, longest 11400.6 ms, work max 1646 us
perf: flat views 30, turned real: children 5, touches 4, fade or turn 3, moving 0, overlap 0, used directly 1
perf: 11 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 23.0 ms, runtime work 91 us avg, 504 us max | so far 5 s drawing, 10 stalls, 5 over 50 ms, longest 11400.6 ms, work max 1646 us
perf: warmed fallback fonts in 14154 ms (background), each ms: 11929 1012 427 122 47 97 0 6 4 14 15 6 8 12 4 10 25 0
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: main thread busy 769 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 1475 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2179 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2887 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 3594 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 4301 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 33048 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 33048 ms
perf: stall 577 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 577 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 304 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304 ms
perf: stall 255 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 255 ms
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 111 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 111 ms
perf: stall 213 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 213 ms
perf: stall 399 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 399 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1037)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1097)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
    at java.lang.Thread.run(Thread.java:837)
2026-12-28 07:36:26.615 6APKPure[59654:156631] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
2026-12-28 07:36:26.615 6APKPure[59654:156631] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:131)
    at java.lang.Thread.run(Thread.java:837)
2026-12-28 07:36:26.616 6APKPure[59654:156631] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:401)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:102)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:837)
2026-12-28 07:36:35.131 6APKPure[59654:152875] perf: stall 33048 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 33048 ms
2026-12-28 07:36:35.133 6APKPure[59654:152875] droid-ads: interstitial failed: Request Error: The Google ad request was unable to be fulfilled before a timeout occurred. (com.google.admob 5)
2026-12-28 07:36:35.134 6APKPure[59654:152875] droid-ads: interstitial ca-app-pub-9692336508752320/6752760504 -> ca-app-pub-3940256099942544/4411468910
2026-12-28 07:36:35.137 6APKPure[59654:152875] droid: the app asked to quit (System.exit(0)); an iPhone app can't quit itself, so it keeps running
2026-12-28 07:36:36.233 6APKPure[59654:152875] perf: stall 577 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 577 ms
2026-12-28 07:36:36.517 6APKPure[59654:152875] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-28 07:36:37.555 6APKPure[59654:152875] perf: stall 304 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304 ms
2026-12-28 07:36:37.857 6APKPure[59654:152875] perf: stall 255 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 255 ms
2026-12-28 07:36:38.110 6APKPure[59654:152875] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
2026-12-28 07:36:39.799 6APKPure[59654:152875] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-28 07:36:41.931 6APKPure[59654:152875] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-28 07:36:43.483 6APKPure[59654:152875] droid-ads: interstitial loaded
2026-12-28 07:36:43.487 6APKPure[59654:152875] perf: stall 111 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 111 ms
2026-12-28 07:36:43.701 6APKPure[59654:152875] perf: stall 213 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 213 ms
2026-12-28 07:36:44.695 6APKPure[59654:152875] perf: stall 399 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 399 ms
2026-12-28 07:36:45.609 6APKPure[59654:152875] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-28 07:36:02.097 Df 6APKPure[59654:25f5d] [com.apple.xpc:connection] [0x600003d28780] activating connection: mach=true listener=false peer=false name=com.apple.Safari.SafeBrowsing.Service
2026-12-28 07:36:02.101 Df 6APKPure[59654:2552b] [com.apple.WebKit:AppSSO] 0x11e000610 - SOAuthorizationCoordinator::tryAuthorize
2026-12-28 07:36:02.119 A  6APKPure[59654:2552b] (AppSSO) canPerformAuthorizationWithURL
2026-12-28 07:36:02.120 A  6APKPure[59654:2552b] (AppSSOCore) canPerformAuthorizationWithURL
2026-12-28 07:36:02.122 A  6APKPure[59654:2552b] (AppSSOCore) canPerformAuthorizationWithURL
2026-12-28 07:36:02.122 A  6APKPure[59654:2552b] (AppSSOCore) canPerformAuthorizationWithURL
2026-12-28 07:36:02.130 Df 6APKPure[59654:2552b] [com.apple.authkit:siwa] Should process URL called
2026-12-28 07:36:02.132 Df 6APKPure[59654:2552b] [com.apple.authkit:siwa] Fetching native takeover URLs
2026-12-28 07:36:02.142 Df 6APKPure[59654:2552b] [com.apple.xpc:connection] [0x114817df0] activating connection: mach=true listener=false peer=false name=com.apple.ak.authorizationservices.xpc
2026-12-28 07:36:02.853 Df 6APKPure[59654:263d4] perf: main thread busy 769 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-28 07:36:03.558 Df 6APKPure[59654:263d4] perf: main thread busy 1475 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-28 07:36:04.263 Df 6APKPure[59654:263d4] perf: main thread busy 2179 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-28 07:36:04.971 Df 6APKPure[59654:263d4] perf: main thread busy 2887 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-28 07:36:05.677 Df 6APKPure[59654:263d4] perf: main thread busy 3594 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-28 07:36:06.385 Df 6APKPure[59654:263d4] perf: main thread busy 4301 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-28 07:36:22.825 Df 6APKPure[59654:2552b] [com.apple.authkit:siwa] Native takeover URLs fetched
2026-12-28 07:36:22.826 Df 6APKPure[59654:2552b] [com.apple.authkit:siwa] URL shouldn't be processed
2026-12-28 07:36:22.829 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOConfigurationClient] -[SOConfigurationClient init]  on <SOConfigurationClient: 0x6000002983a0>
2026-12-28 07:36:22.830 Df 6APKPure[59654:2552b] [com.apple.xpc:connection] [0x114a2deb0] activating connection: mach=true listener=false peer=false name=com.apple.AppSSO.service-xpc
2026-12-28 07:36:22.831 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOServiceConnection] <SOServiceConnection: 0x600000298340>: new XPC connection
2026-12-28 07:36:22.831 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOServiceConnection] <SOServiceConnection: 0x600000298340>: new XPC connection
2026-12-28 07:36:22.832 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOConfigurationClient] -[SOConfigurationClient _reloadConfig]  on <SOConfigurationClient: 0x6000002983a0>
2026-12-28 07:36:22.832 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOConfigurationClient] -[SOConfigurationClient _reloadConfig]  on <SOConfigurationClient: 0x6000002983a0>
2026-12-28 07:36:22.833 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOClient] -[SOClient configurationWithCompletion:]  on <SOClient: 0x6000000098e0>
2026-12-28 07:36:22.833 Df 6APKPure[59654:2552b] [com.apple.AppSSO:SOClient] -[SOClient configurationWithCompletion:]  on <SOClient: 0x6000000098e0>
## where the time went
+0s start
+20s signed
+326s booted, home screen up
+547s installed
+592s launched
+657s watched 30s
+705s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.4.1-dirty
[+19s] Pillow ready
[+42s] frames.swift compiled
[+46s] fps.swift compiled
[+46s] all ready
