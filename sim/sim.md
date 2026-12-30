SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybarad (CapybaraD)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
ci/sim/run.sh: line 23:  5285 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
launch refused (try 1)
com.duckyisc00l.capybarad: 16021
launched (try 2)
## input steps
input tool: axe v2.4.1
screen: 667x375 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (667x375 points), taps go as they are
landscape: AXe takes 375x667 points here, so taps go turned upright
area app: 667x375 points at 0,0
shot 0-start
after the steps: still running
fps: no motion seen (1226 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 4 min: 303 MB at the end, peak 435 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-applog.log:13: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:130: Loading class 'java.util.logging.ConsoleHandler' failed
sim-applog.log:131: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:161: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:277: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000370d200: associating with audio session (0x0), error -10879
sim-applog.log:305: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:359: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:375: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:377: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:378: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
sim-applog.log:561: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()
sim-applog.log:619: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()
sim-applog.log:699: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: D8B6F2DA-A458-4DCC-A6EA-8094BDF32951])
sim-applog.log:735: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:736: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:737: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:786: [com.apple.xpc:connection] [0x115672ad0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED   [x2 similar]
sim-applog.log:797: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:807: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:826: [com.apple.WebKit:ResourceLoadStatistics] WebContent[16365] Unable to filter tracking query parameters (missing data)
sim-applog.log:835: [com.apple.WebKit:ResourceLoadStatistics] WebContent[16365] Unable to hide query parameters from script (missing data)
sim-applog.log:840: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
... and 11 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 75 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 78322 ms after launch, 989 ms after main()
perf: startup (ms after main): app delegate 82, didFinishLaunching 111, native libraries 181, window 323, droid start 632, Application made 634, providers 634, Application.onCreate 748, UnityPlayerActivity resumed 956, UnityPlayerActivity.onCreate 956, first frame 989
perf: stall 135 ms = app code (taps, posts) 26 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 79 ms (7 views), other 29 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 517 ms (background, from main())
perf: stall 53 ms = app code (taps, posts) 51 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: 10 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 135.5 ms, runtime work 2239 us avg, 19879 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: audio session ready in 522 ms (off the main thread)
perf: text input warmed in 21 ms
perf: warmed fallback fonts in 2377 ms (background), each ms: 976 192 15 8 10 29 2 39 37 18 1 8 3 0 0 16 1 0
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 52 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 276 us avg, 10830 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.8 ms, runtime work 67 us avg, 228 us max | so far 3 s drawing, 6 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 62 us avg, 151 us max | so far 4 s drawing, 6 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: startup at 15 s (ms after main): app delegate 82, didFinishLaunching 111, native libraries 181, window 323, droid start 632, Application made 634, providers 634, Application.onCreate 748, UnityPlayerActivity resumed 956, UnityPlayerActivity.onCreate 956, text input warmed 5376
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 84 us avg, 813 us max | so far 5 s drawing, 6 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.4 ms, runtime work 67 us avg, 221 us max | so far 6 s drawing, 7 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 68 us avg, 231 us max | so far 7 s drawing, 7 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 70 us avg, 364 us max | so far 8 s drawing, 7 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 60 us avg, 125 us max | so far 9 s drawing, 7 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 93 us avg, 1912 us max | so far 10 s drawing, 7 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 42.9 ms, runtime work 86 us avg, 1014 us max | so far 11 s drawing, 8 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 51 us avg, 113 us max | so far 12 s drawing, 8 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 57 us avg, 159 us max | so far 13 s drawing, 8 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 63 us avg, 218 us max | so far 14 s drawing, 8 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 64 us avg, 219 us max | so far 15 s drawing, 9 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 63 us avg, 354 us max | so far 16 s drawing, 9 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 62 us avg, 508 us max | so far 17 s drawing, 9 stalls, 2 over 50 ms, longest 135.5 ms, work max 19879 us
perf: stall 498 ms = app code (taps, posts) 458 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 40 ms
perf: 41 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 498.2 ms, runtime work 54 us avg, 112 us max | so far 18 s drawing, 10 stalls, 3 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 52 us avg, 103 us max | so far 19 s drawing, 11 stalls, 3 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.1 ms, runtime work 52 us avg, 146 us max | so far 20 s drawing, 12 stalls, 3 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 49 us avg, 129 us max | so far 21 s drawing, 13 stalls, 3 over 50 ms, longest 498.2 ms, work max 19879 us
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 74.9 ms, runtime work 57 us avg, 314 us max | so far 22 s drawing, 14 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.8 ms, runtime work 58 us avg, 392 us max | so far 23 s drawing, 16 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 62 us avg, 448 us max | so far 24 s drawing, 16 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.3 ms, runtime work 50 us avg, 89 us max | so far 25 s drawing, 17 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 58 us avg, 245 us max | so far 26 s drawing, 17 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 53 us avg, 209 us max | so far 27 s drawing, 17 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 50 us avg, 276 us max | so far 28 s drawing, 17 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.3 ms, runtime work 66 us avg, 708 us max | so far 29 s drawing, 18 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 71 us avg, 340 us max | so far 30 s drawing, 18 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 53 us avg, 266 us max | so far 31 s drawing, 19 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 53 us avg, 325 us max | so far 32 s drawing, 19 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 50 us avg, 131 us max | so far 33 s drawing, 19 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.4 ms, runtime work 53 us avg, 110 us max | so far 34 s drawing, 20 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.9 ms, runtime work 52 us avg, 188 us max | so far 35 s drawing, 23 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 51 us avg, 203 us max | so far 36 s drawing, 24 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 59 us avg, 325 us max | so far 37 s drawing, 25 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.8 ms, runtime work 61 us avg, 202 us max | so far 38 s drawing, 27 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 50 us avg, 193 us max | so far 39 s drawing, 28 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.7 ms, runtime work 51 us avg, 231 us max | so far 40 s drawing, 30 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 47 us avg, 76 us max | so far 41 s drawing, 31 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 46 us avg, 124 us max | so far 42 s drawing, 31 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 51 us avg, 110 us max | so far 43 s drawing, 32 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 50 us avg, 108 us max | so far 44 s drawing, 32 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 21.0 ms, runtime work 54 us avg, 182 us max | so far 45 s drawing, 35 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 58 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 35.3 ms, runtime work 69 us avg, 936 us max | so far 46 s drawing, 39 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 46 us avg, 87 us max | so far 47 s drawing, 41 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 47 us avg, 124 us max | so far 48 s drawing, 44 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.8 ms, runtime work 73 us avg, 535 us max | so far 49 s drawing, 46 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 25.3 ms, runtime work 74 us avg, 742 us max | so far 50 s drawing, 50 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 53 us avg, 234 us max | so far 51 s drawing, 56 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 22.7 ms, runtime work 63 us avg, 431 us max | so far 52 s drawing, 62 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 26.8 ms, runtime work 65 us avg, 396 us max | so far 53 s drawing, 69 stalls, 4 over 50 ms, longest 498.2 ms, work max 19879 us
perf: stall 154 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 154 ms
perf: 50 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 154.9 ms, runtime work 48 us avg, 139 us max | so far 54 s drawing, 72 stalls, 5 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 60 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 46 us avg, 160 us max | so far 55 s drawing, 77 stalls, 5 over 50 ms, longest 498.2 ms, work max 19879 us
perf: stall 305 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 305 ms
perf: 41 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 305.7 ms, runtime work 62 us avg, 613 us max | so far 56 s drawing, 83 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 58 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 22.3 ms, runtime work 61 us avg, 918 us max | so far 57 s drawing, 87 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 60 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 49 us avg, 141 us max | so far 58 s drawing, 94 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 54 us avg, 254 us max | so far 59 s drawing, 98 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 60 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 28.1 ms, runtime work 57 us avg, 143 us max | so far 60 s drawing, 105 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 27.5 ms, runtime work 56 us avg, 146 us max | so far 61 s drawing, 112 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 21.5 ms, runtime work 50 us avg, 251 us max | so far 62 s drawing, 118 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 25.2 ms, runtime work 40 us avg, 79 us max | so far 63 s drawing, 125 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
perf: 58 frames, main thread stalls 9 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 51 us avg, 91 us max | so far 64 s drawing, 134 stalls, 6 over 50 ms, longest 498.2 ms, work max 19879 us
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-30 14:14:15.290 Df CapybaraD[16021:b8f3] perf: 39 frames, main thread stalls 11 over 16.7 ms, 6 over 50 ms, longest 417.8 ms, runtime work 64 us avg, 205 us max | so far 340 s drawing, 7206 stalls, 483 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:16.311 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 20 over 16.7 ms, 11 over 50 ms, longest 83.6 ms, runtime work 75 us avg, 712 us max | so far 341 s drawing, 7226 stalls, 494 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:17.337 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 24 over 16.7 ms, 2 over 50 ms, longest 60.4 ms, runtime work 53 us avg, 176 us max | so far 342 s drawing, 7250 stalls, 496 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:18.382 Df CapybaraD[16021:b8f3] perf: 67 frames, main thread stalls 21 over 16.7 ms, 8 over 50 ms, longest 69.1 ms, runtime work 54 us avg, 88 us max | so far 343 s drawing, 7271 stalls, 504 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:19.424 Df CapybaraD[16021:b8f3] perf: 66 frames, main thread stalls 21 over 16.7 ms, 8 over 50 ms, longest 77.4 ms, runtime work 50 us avg, 114 us max | so far 344 s drawing, 7292 stalls, 512 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:20.452 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 22 over 16.7 ms, 10 over 50 ms, longest 61.7 ms, runtime work 67 us avg, 541 us max | so far 345 s drawing, 7314 stalls, 522 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:21.465 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 78.6 ms, runtime work 54 us avg, 103 us max | so far 346 s drawing, 7335 stalls, 529 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:22.520 Df CapybaraD[16021:b8f3] perf: 67 frames, main thread stalls 21 over 16.7 ms, 10 over 50 ms, longest 69.4 ms, runtime work 52 us avg, 124 us max | so far 347 s drawing, 7356 stalls, 539 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:23.532 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 76.4 ms, runtime work 57 us avg, 108 us max | so far 348 s drawing, 7376 stalls, 549 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:24.569 Df CapybaraD[16021:b8f3] perf: 67 frames, main thread stalls 23 over 16.7 ms, 5 over 50 ms, longest 65.8 ms, runtime work 53 us avg, 165 us max | so far 349 s drawing, 7399 stalls, 554 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:25.612 Df CapybaraD[16021:b8f3] perf: 66 frames, main thread stalls 22 over 16.7 ms, 9 over 50 ms, longest 64.7 ms, runtime work 50 us avg, 102 us max | so far 350 s drawing, 7421 stalls, 563 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:26.615 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 71.7 ms, runtime work 51 us avg, 81 us max | so far 351 s drawing, 7441 stalls, 573 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:27.648 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 84.5 ms, runtime work 57 us avg, 283 us max | so far 352 s drawing, 7462 stalls, 580 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:28.669 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 19 over 16.7 ms, 12 over 50 ms, longest 72.4 ms, runtime work 58 us avg, 104 us max | so far 353 s drawing, 7481 stalls, 592 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:29.703 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 19 over 16.7 ms, 13 over 50 ms, longest 72.0 ms, runtime work 59 us avg, 337 us max | so far 354 s drawing, 7500 stalls, 605 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:30.720 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 19 over 16.7 ms, 12 over 50 ms, longest 70.6 ms, runtime work 55 us avg, 121 us max | so far 355 s drawing, 7519 stalls, 617 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:31.767 Df CapybaraD[16021:b8f3] perf: 66 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 68.9 ms, runtime work 54 us avg, 121 us max | so far 356 s drawing, 7539 stalls, 627 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:32.794 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 20 over 16.7 ms, 13 over 50 ms, longest 69.6 ms, runtime work 54 us avg, 116 us max | so far 357 s drawing, 7559 stalls, 640 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:33.797 Df CapybaraD[16021:b8f3] perf: 63 frames, main thread stalls 19 over 16.7 ms, 9 over 50 ms, longest 88.6 ms, runtime work 55 us avg, 102 us max | so far 358 s drawing, 7578 stalls, 649 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:34.816 Df CapybaraD[16021:b8f3] perf: 65 frames, main thread stalls 22 over 16.7 ms, 6 over 50 ms, longest 75.2 ms, runtime work 53 us avg, 126 us max | so far 359 s drawing, 7600 stalls, 655 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:35.841 Df CapybaraD[16021:b8f3] perf: 66 frames, main thread stalls 20 over 16.7 ms, 11 over 50 ms, longest 75.8 ms, runtime work 49 us avg, 99 us max | so far 360 s drawing, 7620 stalls, 666 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:36.878 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 21 over 16.7 ms, 10 over 50 ms, longest 71.1 ms, runtime work 54 us avg, 133 us max | so far 361 s drawing, 7641 stalls, 676 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:37.894 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 70.9 ms, runtime work 49 us avg, 118 us max | so far 362 s drawing, 7663 stalls, 683 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:38.928 Df CapybaraD[16021:b8f3] perf: 67 frames, main thread stalls 23 over 16.7 ms, 7 over 50 ms, longest 64.3 ms, runtime work 48 us avg, 104 us max | so far 363 s drawing, 7686 stalls, 690 over 50 ms, longest 506.5 ms, work max 19879 us
2026-12-30 14:14:39.932 Df CapybaraD[16021:b8f3] perf: 64 frames, main thread stalls 22 over 16.7 ms, 6 over 50 ms, longest 71.6 ms, runtime work 58 us avg, 880 us max | so far 364 s drawing, 7708 stalls, 696 over 50 ms, longest 506.5 ms, work max 19879 us
## where the time went
+0s start
+156s simulator booted by prep.sh
+162s signed
+170s booted, home screen up
+189s installed
+433s launched
+569s watched 45s
+569s input tool ready
+775s steps done
+879s recording turned into GIF and contact sheet
+886s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+13s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+35s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+172s] simulator booted
[+172s] all ready
