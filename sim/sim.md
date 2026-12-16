SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.cpuinfo (CPUInfo)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.cpuinfo: 38869
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-cpu
shot 1-later
after the steps: still running
fps: no motion seen (4 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:17: I/cpuinfo-libs::: Error during initialization
sim-console.log:39: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:44: objc[38869]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x111dc0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:6: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:141: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:201: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 6 ms
perf: warmed the main font in 128 ms (background, from main())
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7121 ms after launch, 1436 ms after main()
perf: stall 259 ms = app code (taps, posts) 141 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 26 ms), drawing 72 ms (7 views), other 43 ms
perf: stall 54 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 61 ms = app code (taps, posts) 22 ms (inflating 0 ms, 0 layouts), frame pass 21 ms (measure+layout 11 ms), drawing 2 ms (1 views), other 14 ms
perf: stall 82 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 19 ms (measure+layout 19 ms), drawing 3 ms (2 views), other 39 ms
perf: stall 313 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 313 ms
perf: 13 frames, main thread stalls 8 over 16.7 ms, 5 over 50 ms, longest 313.9 ms, runtime work 3989 us avg, 21688 us max | so far 1 s drawing, 8 stalls, 5 over 50 ms, longest 313.9 ms, work max 21688 us
perf: stall 150 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 150 ms
perf: text input warmed in 110 ms
perf: stall 118 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 118 ms
perf: warmed fallback fonts in 939 ms (background), each ms: 282 103 15 10 4 31 0 16 10 39 1 2 6 3 4 3 2 0
## last lines of the app's output
2026-12-16 06:17:22.287 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:22.287 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:22.288 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:22.288 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:23.291 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:23.291 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:23.291 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:23.292 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:23.292 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:23.292 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:24.311 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:24.311 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:24.311 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:24.311 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:24.311 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:24.312 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:25.328 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:25.328 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:25.329 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:25.329 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:25.329 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:25.329 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:26.334 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:26.336 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:26.336 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:26.336 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:26.336 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:26.336 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:27.340 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:27.340 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:27.340 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:27.340 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:27.340 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:27.341 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:28.342 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:28.342 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:28.342 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:28.342 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:28.343 CPUInfo[38869:332970] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:28.343 CPUInfo[38869:332970] E/CpuInfo: getCurrentFreq() - cannot read file
## app's system log (last lines, full in sim-applog.log)
2026-12-16 06:17:21.281 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:22.286 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:22.287 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:22.287 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:22.287 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:22.287 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:22.288 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:23.291 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:23.291 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:23.291 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:23.291 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:23.292 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:23.292 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:24.308 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:24.311 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:24.311 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:24.311 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:24.311 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:24.312 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:25.328 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:25.328 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:25.329 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:25.329 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
2026-12-16 06:17:25.329 Df CPUInfo[38869:514aa] E/CpuInfo: getMinMaxFreq() - cannot read file
2026-12-16 06:17:25.329 Df CPUInfo[38869:514aa] E/CpuInfo: getCurrentFreq() - cannot read file
## where the time went
+0s start
+5s signed
+10s booted, home screen up
+12s installed
+16s launched
+67s watched 45s
+67s input tool ready
+101s steps done
+115s recording turned into GIF and contact sheet
+124s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+11s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
