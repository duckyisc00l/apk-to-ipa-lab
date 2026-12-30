SUMMARY: FAIL. launched, still running, crash reports 0, steps 28 ok / 1 failed, expects 24 passed / 4 failed

app: com.duckyisc00l.lifecheck (LifeCheck)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
env for the app: LAB_LEAKS=1
com.duckyisc00l.lifecheck: 8596
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
no screen recording (# norecord)
shot start
expect "Launch 1": PASS
expect "Saved data: first launch": PASS
expect "Life order: ok": PASS
tapon "Ask notifications" (at 201 383) (try 3)
shot notification-prompt
ui notification-prompt: SBSwitcherWindow:Main | AppSwitcherContentView | Life Check | card:com.duckyisc00l.lifecheck:sceneID:com.duckyisc00l.lifec | 11:55 PM | Cellular | No signal | SSID, 3 of 3 Wi-Fi bars | 3 of 3 Wi-Fi bars | 100% battery power | Not charging | “Life Check” Would Like to Send You Notifications | Notifications may include alerts, sounds, and icon badges. T | Vertical scroll bar, 2 pages | 0% | Horizontal scroll bar, 1 page | Don’t Allow | Allow | Vertical scroll bar, 1 page
trytap "Allow" (at 275 518) (input stopped part way: may have gone through)
trytap "Allow": not there
expect "Notifications permission: granted": PASS
logexpect "notifications prompt answered: allowed": PASS
tapon "Ask camera"
shot camera-prompt
trytap "t Allow" (at 127 552) (try 2)
trytap "t Allow": not there
expect "Camera permission: not granted": PASS
logexpect "camera prompt answered: not allowed": PASS
expect "Life order: ok": PASS
away (Settings to the front)
back
  back: the same process (8596), not restarted
shot back
expect "Life order: ok": PASS
expect "restarted 1": PASS
expect "Trim memory: 1 times, last level 20": PASS
logexpect "life: stopped": PASS
logexpect "life: restarted": PASS
tapon "Notify" (at 201 479)
shot banner-inapp
tap 50% 10% FAILED: Error: The input was refused. No input was sent.
logexpect ": tap -> activity": FAIL (not in sim-console.log)
expect "Opened from notification: yes, 1 time": FAIL. On screen: Return to Settings | breadcrumb | Saved data: first launch | Life: created 1, started 2, resumed 4, paused 3, stopped 1,  | Dynamic Island, Empty | Trim memory: 1 times, last level 20 | Camera permission: not granted | Churn: not started | Ask notifications | Ask camera | 100% battery power | Not charging | Notify | Notify soon | Start churn | Life Check
tapon "Notify soon" (at 201 527) (try 2)
away (Settings to the front)
shot banner
tap 50% 10% (try 2)
tap 50% 10%
shot opened
expect "Opened from notification: yes, 2 times": FAIL. On screen: Return to Life Check | breadcrumb | Settings | Apple Account, Sign in to access your iCloud data, the App S | com.apple.settings.primaryAppleAccount | apple.id | Apple Account | Sign in to access your iCloud data, the App Store, Apple ser | chevron.forward | Dynamic Island, Empty | Ready for Apple Intelligence | com.apple.settings.followUpItem.com.apple.icloud.gm | General | com.apple.settings.general | 100% battery power | Not charging | Accessibility | com.apple.settings.accessibility | Action Button | com.apple.settings.actionButton | Apple Intelligence & Siri | com.apple.settings.siri | Camera | com.apple.settings.camera | Home Screen & App Library | com.apple.settings.homeScreen | Search | com.apple.settings.search | StandBy | com.apple.settings.standBy | Dictate | magnifyingglass
logexpect ": tap -> activity": FAIL (not in sim-console.log)
relaunch
shot relaunched
expect "Launch 2": PASS
expect "Saved data: ok": PASS
expect "Notifications permission: granted": PASS
expect "Camera permission: not granted": PASS
update (version 1.0.1 installed over the running app)
  update: data folder MOVED: 94C3822A-A0F4-4CF7-945E-711DF0C9F4C8 -> 0C0C534F-EB97-4FF0-97A3-11924B025C60
start after the update
shot updated
expect "Launch 3": PASS
expect "Saved data: ok": PASS
expect "Life order: ok": PASS
memory before-churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 81 MB (16384 bytes per page)
tapon "Start churn" (at 201 575) (try 8)
memory churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 185 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (35034), not restarted
memory churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 186 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (35034), not restarted
memory churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 187 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (35034), not restarted
memory churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 189 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (35034), not restarted
memory churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 189 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (35034), not restarted
memory churn:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 188 MB (16384 bytes per page)
away (Settings to the front)
back
  back: the same process (35034), not restarted
shot after-churn
ui after-churn: (no text in the accessibility tree: a game view, or not loaded yet)
expect "Churn:": PASS
expect "Life order: ok": PASS
memory end:
  pid 35034 D2F0A914-F08A-4E8A-AD25-33524D04B9B7/LifeCheck.app/LifeCheck : LifeCheck [35034]: 64-bit Footprint: 189 MB (16384 bytes per page)
relaunch
expect "Launch 4": PASS
expect "Saved data: ok": PASS
after the steps: still running
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 14 from screenshots)
## input errors (last lines)
com.apple.Preferences: 17548
com.duckyisc00l.lifecheck: 35034
com.apple.Preferences: 17548
com.duckyisc00l.lifecheck: 35034
com.apple.Preferences: 17548
com.duckyisc00l.lifecheck: 35034
ci/sim/run.sh: line 23: 66642 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
com.duckyisc00l.lifecheck: 67729
RESULT: still running after 20s
memory over 39 min: 300 MB at the start, 128 MB after start-up, 298 MB at the end, peak 368 MB; growth +53.1 MB per 10 min after start-up (GROWING)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x7 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x7 similar]
sim-console.log:87: objc[8596]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11a6f4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti   [x4 similar]
sim-console.log:1525: droid-mem: finalizers ran for 0 of 2 sentinels; Activity 5 alive of 52; Bitmap 1 alive of 205; View 2482 alive of 31293; iPhone view 2483 alive of 31294; finished screens still in memory 4 of 51 {PageActivity=4}; oldest held: nodes 613, views still in a superview 0, views MobiVM keeps 0, released 613, scroll delegates kept 0, its top view in nothing, top node has parent false, releases 30269, rebu   [x44 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices   [x3 similar]
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc   [x3 similar]
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.   [x3 similar]
sim-applog.log:154: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric   [x2 similar]
sim-applog.log:160: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x3 similar]
sim-applog.log:161: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x3 similar]
sim-applog.log:234: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics   [x2 similar]
sim-applog.log:380: [com.apple.UserNotifications:Connections] [com.duckyisc00l.lifecheck] Requested authorization [ didGrant: 1 hasError: 0 hasCompletionHandler: 1 ]
sim-applog.log:686: [com.apple.UserNotifications:Connections] [com.duckyisc00l.lifecheck] Added notification request: [ hasError: 0 hasCompletionHandler: 1 ]   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 0.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 85 ms (background, from main())
perf: first frame 4287 ms after launch, 441 ms after main()
perf: startup (ms after main): app delegate 84, didFinishLaunching 118, native libraries 185, droid start 244, Application made 244, providers 244, Application.onCreate 279, window 296, MainActivity resumed 389, MainActivity.onCreate 390, first frame 441
perf: stall 111 ms = app code (taps, posts) 46 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 14 ms (16 views), other 50 ms
perf: flat views 15, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 5 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 111.3 ms, runtime work 58 us avg, 191 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 111.3 ms, work max 191 us
perf: warmed fallback fonts in 587 ms (background), each ms: 75 52 7 7 2 8 1 8 5 13 1 1 4 3 2 0 0 0
perf: text input warmed in 14 ms
perf: startup at 15 s (ms after main): app delegate 84, didFinishLaunching 118, native libraries 185, droid start 244, Application made 244, providers 244, Application.onCreate 279, window 296, MainActivity resumed 389, MainActivity.onCreate 390, text input warmed 5320
perf: stall 110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 110 ms
perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 105 ms
perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
perf: stall 279 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 279 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: touch on android.widget.Button, which has no touch handler
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 18 ms (1 views), other 49 ms
perf: tap redrew nothing in the runtime within 300 ms (Ask notifications: a native control, or nothing to change)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 7999 us avg, 7999 us max | so far 2 s drawing, 9 stalls, 7 over 50 ms, longest 111.3 ms, work max 7999 us
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 45.2 ms, runtime work 6018 us avg, 6018 us max | so far 3 s drawing, 10 stalls, 7 over 50 ms, longest 111.3 ms, work max 7999 us
perf: 10 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.7 ms, runtime work 84 us avg, 447 us max | so far 4 s drawing, 11 stalls, 7 over 50 ms, longest 111.3 ms, work max 7999 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Ask camera: a native control, or nothing to change)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 171 us avg, 171 us max | so far 5 s drawing, 11 stalls, 7 over 50 ms, longest 111.3 ms, work max 7999 us
perf: 10 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 95 us avg, 567 us max | so far 6 s drawing, 11 stalls, 7 over 50 ms, longest 111.3 ms, work max 7999 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 200 us avg, 200 us max | so far 7 s drawing, 11 stalls, 7 over 50 ms, longest 111.3 ms, work max 7999 us
perf: stall 509 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 506 ms
perf: stall 526 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 524 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 526.6 ms, runtime work 865 us avg, 865 us max | so far 8 s drawing, 13 stalls, 9 over 50 ms, longest 526.6 ms, work max 7999 us
perf: stall 132 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 132 ms
perf: stall 3146 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3146 ms
perf: stall 1402 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1402 ms
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
perf: stall 154 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 154 ms
perf: stall 218 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 218 ms
perf: stall 372 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 372 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 179 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 179 ms
perf: stall 199 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 199 ms
perf: stall 186 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 186 ms
perf: stall 195 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 195 ms
perf: stall 271 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 271 ms
perf: stall 1040 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1040 ms
perf: main thread busy 3142 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:118
perf: stall 87 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 3 ms (measure+layout 3 ms), drawing 9 ms (9 views), other 70 ms
perf: 11 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 87.5 ms, runtime work 442 us avg, 3820 us max | so far 9 s drawing, 39 stalls, 26 over 50 ms, longest 526.6 ms, work max 7999 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Notify: a native control, or nothing to change)
perf: touch on android.widget.Button, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Notify soon: a native control, or nothing to change)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 4355 us avg, 4355 us max | so far 10 s drawing, 43 stalls, 26 over 50 ms, longest 526.6 ms, work max 7999 us
perf: stall 195 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 194 ms
perf: stall 207 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 207 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: 1 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 207.0 ms, runtime work 229 us avg, 229 us max | so far 11 s drawing, 47 stalls, 29 over 50 ms, longest 526.6 ms, work max 7999 us
perf: stall 223 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 223 ms
perf: stall 494 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 494 ms
perf: stall 210 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 210 ms
perf: stall 203 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 203 ms
perf: stall 201 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 201 ms
perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 322 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 322 ms
perf: stall 226 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 226 ms
perf: stall 211 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 211 ms
perf: stall 317 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 317 ms
perf: stall 194 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 194 ms
perf: stall 321 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 321 ms
perf: stall 263 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 263 ms
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 211 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 211 ms
perf: stall 210 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 210 ms
perf: stall 526 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 526 ms
perf: stall 857 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 857 ms
perf: main thread busy 784 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:118
perf: stall 334 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 334 ms
perf: stall 243 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 243 ms
## last lines of the app's output
2026-12-30 00:35:57.656 LifeCheck[67729:387861] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 00:35:57.658 LifeCheck[67729:387861] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@7340540)
2026-12-30 00:35:57.658 LifeCheck[67729:387861] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@7340120)
2026-12-30 00:35:57.695 LifeCheck[67729:387861] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 00:35:57.696 LifeCheck[67729:387861] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 00:35:57.986 LifeCheck[67729:387814] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-30 00:35:58.128 LifeCheck[67729:387861] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-30 00:35:58.139 LifeCheck[67729:387814] droid: data in this app's own folder
2026-12-30 00:35:58.152 LifeCheck[67729:387814] droid: locale en_US
2026-12-30 00:35:58.153 LifeCheck[67729:387814] droid: start lab.lifecheck density 3.0 screen 1206x2334
2026-12-30 00:35:58.201 LifeCheck[67729:387814] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-30 00:35:58.207 LifeCheck[67729:387814] droid-check: Locale methods: toLanguageTag | of 19 | toLanguageTag() = en-US
2026-12-30 00:35:58.207 LifeCheck[67729:387814] droid-check: reflection stack arguments ok
2026-12-30 00:35:58.209 LifeCheck[67729:387814] droid: content frame 0,62 402x778 of 402x874 points
2026-12-30 00:35:58.458 LifeCheck[67729:387814] droid: game controller 10 connected: Gamepad (player 1)
2026-12-30 00:35:58.461 LifeCheck[67729:387814] I/lifecheck: life: created
2026-12-30 00:35:58.461 LifeCheck[67729:387814] lifecheck: life: created
2026-12-30 00:35:58.474 LifeCheck[67729:387814] I/lifecheck: launch 4; saved data ok (settings 3, file 3, database 3, external file 3, colour teal)
2026-12-30 00:35:58.474 LifeCheck[67729:387814] lifecheck: launch 4; saved data ok (settings 3, file 3, database 3, external file 3, colour teal)
2026-12-30 00:35:58.495 LifeCheck[67729:387814] I/lifecheck: life: started
2026-12-30 00:35:58.495 LifeCheck[67729:387814] lifecheck: life: started
2026-12-30 00:35:58.495 LifeCheck[67729:387814] droid: resume lab.lifecheck.MainActivity
2026-12-30 00:35:58.495 LifeCheck[67729:387814] I/lifecheck: life: resumed
2026-12-30 00:35:58.495 LifeCheck[67729:387814] lifecheck: life: resumed
2026-12-30 00:35:58.499 LifeCheck[67729:387814] perf: first text measure on the main thread 0 ms
2026-12-30 00:35:58.505 LifeCheck[67729:387875] perf: warmed the main font in 174 ms (background, from main())
2026-12-30 00:35:58.586 LifeCheck[67729:387814] droid: app resume (lab.lifecheck.MainActivity)
2026-12-30 00:35:58.590 LifeCheck[67729:387814] perf: first frame 2481499 ms after launch, 1077 ms after main()
2026-12-30 00:35:58.590 LifeCheck[67729:387814] perf: startup (ms after main): app delegate 265, didFinishLaunching 475, native libraries 563, droid start 641, Application made 642, providers 642, Application.onCreate 694, window 714, MainActivity resumed 983, MainActivity.onCreate 985, first frame 1077
2026-12-30 00:35:58.590 LifeCheck[67729:387814] perf: stall 154 ms = app code (taps, posts) 40 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 21 ms (16 views), other 92 ms
2026-12-30 00:35:58.590 LifeCheck[67729:387814] perf: flat views 15, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-30 00:35:58.687 LifeCheck[67729:387814] droid: window focus -> android.app.Activity$1
objc[67729]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x10d908310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x10d134398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-30 00:35:59.069 LifeCheck[67729:387880] droid-mem: weak check: removed weak-map entry 200 of 200 still alive, dropped holding reference 200 of 200 still alive, cleared holding reference 200 of 200 still alive, plain weak reference 1 of 200 still alive
2026-12-30 00:35:59.122 LifeCheck[67729:387814] perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
2026-12-30 00:35:59.437 LifeCheck[67729:387814] perf: 4 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 154.4 ms, runtime work 94 us avg, 259 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 154.4 ms, work max 259 us
2026-12-30 00:36:00.713 LifeCheck[67729:387814] ax: check ok, 2 views hold painted text, 17 elements
2026-12-30 00:36:02.222 LifeCheck[67729:387875] perf: warmed fallback fonts in 714 ms (background), each ms: 106 52 11 6 4 9 0 14 5 7 1 0 1 58 0 0 0 0
2026-12-30 00:36:03.258 LifeCheck[67729:387814] perf: text input warmed in 17 ms
2026-12-30 00:36:06.334 LifeCheck[67729:387814] ax: first ask from accessibility, 3 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-30 00:17:26.032 Df LifeCheck[35034:1814e] I/lifecheck: life: restarted
2026-12-30 00:17:26.032 Df LifeCheck[35034:1814e] lifecheck: life: restarted
2026-12-30 00:17:26.033 Df LifeCheck[35034:1814e] I/lifecheck: life: started
2026-12-30 00:17:26.033 Df LifeCheck[35034:1814e] lifecheck: life: started
2026-12-30 00:17:26.033 Df LifeCheck[35034:1814e] droid: resume lab.lifecheck.MainActivity
2026-12-30 00:17:26.033 Df LifeCheck[35034:1814e] I/lifecheck: life: resumed
2026-12-30 00:17:26.033 Df LifeCheck[35034:1814e] lifecheck: life: resumed
2026-12-30 00:17:26.033 A  LifeCheck[35034:1814e] (TCC) TCCAccessRequest() IPC
2026-12-30 00:17:26.033 Df LifeCheck[35034:1814e] perf: flat views 345075, turned real: children 853, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-30 00:17:26.128 Df LifeCheck[35034:1814e] perf: 17 frames, main thread stalls 12 over 16.7 ms, 1 over 50 ms, longest 90.8 ms, runtime work 59 us avg, 380 us max | so far 860 s drawing, 5023 stalls, 724 over 50 ms, longest 1386.1 ms, work max 11678 us
2026-12-30 00:17:26.193 Df LifeCheck[35034:1814e] droid: window focus -> android.app.Activity$1
2026-12-30 00:17:26.683 Df LifeCheck[35034:1814e] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-30 00:17:26.683 Df LifeCheck[35034:1814e] I/lifecheck: life: paused
2026-12-30 00:17:26.683 Df LifeCheck[35034:1814e] lifecheck: life: paused
2026-12-30 00:17:26.684 Df LifeCheck[35034:1814e] I/lifecheck: life: state saved
2026-12-30 00:17:26.684 Df LifeCheck[35034:1814e] lifecheck: life: state saved
2026-12-30 00:17:26.684 Df LifeCheck[35034:1814e] I/lifecheck: life: stopped
2026-12-30 00:17:26.684 Df LifeCheck[35034:1814e] lifecheck: life: stopped
2026-12-30 00:17:26.696 Df LifeCheck[35034:1814e] droid: resume lab.lifecheck.PageActivity
2026-12-30 00:17:26.861 Df LifeCheck[35034:1814e] droid: window focus -> android.app.Activity$1
2026-12-30 00:17:27.004 Df LifeCheck[35034:1814e] droid: pause lab.lifecheck.PageActivity (focus off)
2026-12-30 00:17:27.006 Df LifeCheck[35034:1814e] I/lifecheck: life: restarted
2026-12-30 00:17:27.006 Df LifeCheck[35034:1814e] lifecheck: life: restarted
2026-12-30 00:17:27.006 Df LifeCheck[35034:1814e] I/lifecheck: life: started
2026-12-30 00:17:27.006 Df LifeCheck[35034:1814e] lifecheck: life: started
## where the time went
+0s start
+1s simulator booted by prep.sh
+3s signed
+3s booted, home screen up
+14s installed
+20s launched
+43s watched 20s
+43s input tool ready
+2506s steps done
+2508s recording turned into GIF and contact sheet
+2516s logs read, done
### prep.sh (background, from job start)
[+4s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+4s] AXe ready: v2.4.1
[+73s] simulator booted
[+73s] Pillow ready
[+92s] frames.swift compiled
[+94s] fps.swift compiled
[+94s] all ready
