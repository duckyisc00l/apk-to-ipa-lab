SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.ultrastarplay (UltraStarPlay)
simulator: iPhone SE 8D5449CF-92D0-4211-A0C8-55CFF17BD35E
Mach-O 64-bit executable x86_64
com.duckyisc00l.ultrastarplay: 7818
launched (try 1)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:77: Settings file not found. Creating default settings at /Users/runner/Library/Developer/CoreSimulator/Devices/8D5449CF-92D0-4211-A0C8-55CFF17BD35E/data/Containers/Data/Application/11030EE7-A856-48C9-8C5F-2CA4608E94BE/Documents/Settings.json.
sim-console.log:87: Failed to create initial recording device profile.
sim-console.log:98: System.NullReferenceException: Object reference not set to an instance of an object.
sim-console.log:191: Finished song-scan-thread after 103 ms. Loaded 0 songs. Errors: 0, Warnings: 0.
sim-console.log:252: Getting version file from 'https://raw.githubusercontent.com/UltraStar-Deluxe/Play/v1.7.1-beta1/UltraStar%20Play/Assets/VERSION.txt' has result ProtocolError.
sim-console.log:253: HTTP/1.1 404 Not Found
sim-applog.log:37: [com.apple.os_debug_log:] assertion failed: 24G830 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:169: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:188: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:189: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
sim-applog.log:199: (libMobileGestalt.dylib) Failed to copyDeviceTreeProperty(IODeviceTree:/arm-io soc-generation)
sim-applog.log:200: (libMobileGestalt.dylib) Failed to get current SOC Generation string
sim-applog.log:214: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:215: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## last lines of the app's output
UniInject.SceneInjectionManager:CreateBindings()
UniInject.SceneInjectionManager:DoSceneInjection()

SceneInjectionManager - Injecting scripts took 3 ms
UniInject.SceneInjectionManager:StopAndLogTime(Stopwatch, String)
UniInject.SceneInjectionManager:InjectScriptsThatNeedInjection()
UniInject.SceneInjectionManager:DoSceneInjection()

SceneInjectionManager - Analyzing, binding and injecting scene took 11 ms
UniInject.SceneInjectionManager:StopAndLogTime(Stopwatch, String)
UniInject.SceneInjectionManager:DoSceneInjection()

Updated 1 ITranslator instances in scene took 6 ms
ApplyTranslationsOnSceneInjectionFinished:UpdateTranslatorsInScene()
UniInject.SceneInjectionManager:DoSceneInjection()

Changing scenes took 0 ms
<>c__DisplayClass14_0:<StartSingleton>b__1(SceneChangedEvent)
UniRx.InternalUtil.ListObserver`1:OnNext(T)

Getting tags from: https://api.github.com/repos/UltraStar-Deluxe/Play/tags
NewVersionChecker:StartGetTagsRequest(String)

Unloading 5 unused Assets / (0 B). Loaded Objects now: 2334.
Memory consumption went from 94.8 MB to 94.8 MB.
Total: 31.248216 ms (FindLiveObjects: 0.724582 ms CreateObjectMapping: 0.124327 ms MarkObjects: 30.325208 ms  DeleteObjects: 0.072847 ms)

Getting version file from: https://raw.githubusercontent.com/UltraStar-Deluxe/Play/v1.7.1-beta1/UltraStar%20Play/Assets/VERSION.txt
NewVersionChecker:StartGetRemoteVersionFileRequest(String)
UniRx.Operators.FromCoroutine:OnNext(T)
UniRx.<AsObservableCore>d__2`1:MoveNext()
UnityEngine.SetupCoroutine:InvokeMoveNext(IEnumerator, IntPtr)

Getting version file from 'https://raw.githubusercontent.com/UltraStar-Deluxe/Play/v1.7.1-beta1/UltraStar%20Play/Assets/VERSION.txt' has result ProtocolError.
HTTP/1.1 404 Not Found
NewVersionChecker:UpdateGetRemoteVersionFileRequest(UnityWebRequest)
UniRx.Operators.FromCoroutine:OnNext(T)
UniRx.<AsObservableCore>d__2`1:MoveNext()
UnityEngine.SetupCoroutine:InvokeMoveNext(IEnumerator, IntPtr)

## app's system log (last lines, full in sim-applog.log)
2026-12-08 21:54:27.233 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:28.768 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:28.905 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:29.059 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:29.375 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:29.379 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:29.611 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:29.656 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:30.008 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:30.094 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:36.820 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:46.174 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:47.424 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:47.425 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:57.210 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:57.210 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:57.211 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:57.214 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:54:57.224 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:55:04.492 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:55:05.076 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:55:05.642 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:55:10.541 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:55:12.979 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:55:13.038 E  UltraStarPlay[7818:6b2f] [com.apple.coreaudio:AMCP]  68611          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+232s simulator booted by prep.sh
+256s signed
+256s booted, home screen up
+282s installed
+290s launched
+400s watched 60s
+478s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.2.0-dirty
[+16s] simulator 8D5449CF-92D0-4211-A0C8-55CFF17BD35E: booting
[+91s] Pillow ready
[+261s] simulator booted
[+270s] frames.swift compiled
[+270s] all ready
