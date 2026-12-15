SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.plutonic (Plutonic)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.plutonic: 31586
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:18: droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: Couldn't load godot_android from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Bundle/Application/9B17A338-AEBD-49DB-9CEE-D6376934FA92/Plutonic.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A   [x2 similar]
sim-console.log:51: objc[31586]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x110c48310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:139: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:140: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: slow draw 259 ms in android.widget.TextView#ffffffff 0x0
perf: stall 325 ms = app code (taps, posts) 48 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 310 ms (11 views), other 0 ms
perf: first frame 8370 ms after launch, 1651 ms after main()
perf: 1 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 325.7 ms, runtime work 4782 us avg, 4782 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 325.7 ms, work max 4782 us
perf: warmed 9 view classes in 0 ms (background)
perf: stall 279 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 279 ms
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
perf: stall 205 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 205 ms
perf: text input warmed in 104 ms
perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
## last lines of the app's output
	at java.lang.Runtime.loadLibrary(Runtime.java:397)
	at java.lang.System.loadLibrary(System.java:708)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.godotengine.godot.GodotLib.<clinit>(Unknown Source)
	at org.godotengine.godot.Godot.initEngine(Unknown Source)
	at org.godotengine.godot.GodotFragment.performEngineInitialization(Unknown Source)
	at org.godotengine.godot.GodotFragment.onCreate(Unknown Source)
	at androidx.fragment.app.Fragment.performCreate(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.create(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.BackStackRecord.commitNowAllowingStateLoss(Unknown Source)
	at org.godotengine.godot.GodotActivity.onCreate(Unknown Source)
	at com.godot.game.GodotApp.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:81)
	at lab.droid.Droid$10.run(Droid.java:169)
	at lab.droid.Droid.guard(Droid.java:301)
	at lab.droid.Droid.create(Droid.java:156)
	at lab.droid.Droid$9.run(Droid.java:151)
	at lab.droid.ios.IosBackend.guard(IosBackend.java:114)
	at lab.droid.ios.IosBackend$1.run(IosBackend.java:39)
	at org.robovm.objc.RunnableAsObjCBlockMarshaler.invoked(RunnableAsObjCBlockMarshaler.java:136)
	at org.robovm.apple.uikit.UIApplication.main(Native Method)
	at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
	at lab.droid.ios.Main.main(Main.java:105)
2026-12-15 00:21:53.973 Plutonic[31586:313122] frames: display link silent, using timers at 60 Hz
2026-12-15 00:21:54.233 Plutonic[31586:313122] perf: slow draw 259 ms in android.widget.TextView#ffffffff 0x0
2026-12-15 00:21:54.250 Plutonic[31586:313122] perf: stall 325 ms = app code (taps, posts) 48 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 310 ms (11 views), other 0 ms
2026-12-15 00:21:54.285 Plutonic[31586:313122] perf: first frame 8370 ms after launch, 1651 ms after main()
2026-12-15 00:21:54.929 Plutonic[31586:313122] perf: 1 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 325.7 ms, runtime work 4782 us avg, 4782 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 325.7 ms, work max 4782 us
objc[31586]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x110c48310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x110cd0398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-15 00:21:55.461 Plutonic[31586:313224] perf: warmed 9 view classes in 0 ms (background)
2026-12-15 00:21:55.484 Plutonic[31586:313122] perf: stall 279 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 279 ms
2026-12-15 00:21:55.592 Plutonic[31586:313122] perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
2026-12-15 00:21:55.968 Plutonic[31586:313122] perf: stall 205 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 205 ms
2026-12-15 00:21:56.784 Plutonic[31586:313122] perf: text input warmed in 104 ms
2026-12-15 00:21:56.786 Plutonic[31586:313122] perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
2026-12-15 00:22:00.112 Plutonic[31586:313851] D/ProfileInstaller: Installing profile for com.game.plutonic
## app's system log (last lines, full in sim-applog.log)
2026-12-15 00:21:54.124 Df Plutonic[31586:4c722] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.plutonic-default  persistentID: 5F7E7EBB-7B47-466C-A16E-38FF48C4E4E6
2026-12-15 00:21:54.124 Df Plutonic[31586:4c722] [com.apple.UIKit:Application] Deactivation reason removed: 12; deactivation reasons: 4128 -> 32; animating application lifecycle event: 1
2026-12-15 00:21:54.124 Df Plutonic[31586:4c722] [com.apple.KeyboardArbiter:Client] Send setDeactivating: N (-DeactivationReason:SuspendedEventsOnly)
2026-12-15 00:21:54.125 Df Plutonic[31586:4c722] [com.apple.UIKit:Application] Deactivation reason removed: 5; deactivation reasons: 32 -> 0; animating application lifecycle event: 0
2026-12-15 00:21:54.132 Df Plutonic[31586:4c722] perf: stall 325 ms = app code (taps, posts) 48 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 310 ms (11 views), other 0 ms
2026-12-15 00:21:54.166 Df Plutonic[31586:4c722] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-15 00:21:54.166 Df Plutonic[31586:4c722] perf: first frame 8370 ms after launch, 1651 ms after main()
2026-12-15 00:21:54.167 Df Plutonic[31586:4c722] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-15 00:21:54.176 Df Plutonic[31586:4c722] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-15 00:21:54.176 Df Plutonic[31586:4c722] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for key-window scene responder: <(null): 0x0; > force:Y
2026-12-15 00:21:54.180 Df Plutonic[31586:4c722] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-15 00:21:54.269 Df Plutonic[31586:4c722] [com.apple.network:activity] <nw_activity 50:1 [D3ED64B0-A39E-4124-8AE4-907F8EF102D7] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 5906ms
2026-12-15 00:21:54.270 Df Plutonic[31586:4c722] [com.apple.network:activity] <nw_activity 50:2 [2CD33A0E-3411-4B21-8DEA-3F7555472677] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 5906ms
2026-12-15 00:21:54.270 Df Plutonic[31586:4c722] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [D3ED64B0-A39E-4124-8AE4-907F8EF102D7] (global parent) (reporting strategy default) complete (reason success)>
2026-12-15 00:21:54.270 Df Plutonic[31586:4c722] [com.apple.network:activity] Unset the global parent activity
2026-12-15 00:21:54.270 Df Plutonic[31586:4c722] [com.apple.app_launch_measurement:ApplicationLaunch] alm_release_pageins_recording_assertion: releasing pageins recording assertion
2026-12-15 00:21:54.811 Df Plutonic[31586:4c722] perf: 1 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 325.7 ms, runtime work 4782 us avg, 4782 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 325.7 ms, work max 4782 us
2026-12-15 00:21:55.336 Df Plutonic[31586:4c788] perf: warmed 9 view classes in 0 ms (background)
2026-12-15 00:21:55.366 Df Plutonic[31586:4c722] perf: stall 279 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 279 ms
2026-12-15 00:21:55.474 Df Plutonic[31586:4c722] perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
2026-12-15 00:21:55.849 Df Plutonic[31586:4c722] perf: stall 205 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 205 ms
2026-12-15 00:21:56.139 Df Plutonic[31586:4c722] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x10b9f8900; Main; mode: "402x874@3x 60Hz p3 SDR">
2026-12-15 00:21:56.666 Df Plutonic[31586:4c722] perf: text input warmed in 104 ms
2026-12-15 00:21:56.667 Df Plutonic[31586:4c722] perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
2026-12-15 00:21:59.993 Df Plutonic[31586:4c9fb] D/ProfileInstaller: Installing profile for com.game.plutonic
## where the time went
+0s start
+6s signed
+12s booted, home screen up
+15s installed
+19s launched
+71s watched 45s
+76s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+9s] Pillow ready
[+23s] frames.swift compiled
[+23s] all ready
