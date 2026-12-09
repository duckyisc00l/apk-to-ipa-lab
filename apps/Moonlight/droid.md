# Android-lite: Moonlight

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 3276 classes
ctorfix: 547 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 547 constructors put back in 508 classes
app classes: 3362 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 32
compat: 4 missing methods rewritten, 5 without helper, 76 classes absent from the rt
java resources: 24 files from the APK added to app.jar
coverage: 93.3% (4528 of 4851 framework uses), 29 missing classes, 53 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceFragment (41)
- android.preference.ListPreference (32)
- android.preference.Preference (17)
- android.preference.PreferenceGroup (14)
- android.view.InputDevice$MotionRange (12)
- android.hardware.input.InputManager (10)
- android.preference.DialogPreference (10)
- android.net.nsd.NsdServiceInfo (9)
- android.media.tv.TvContract (8)
- android.net.nsd.NsdManager (6)
- android.security.NetworkSecurityPolicy (6)
- android.os.CombinedVibration$ParallelCombination (4)
- android.content.pm.ConfigurationInfo (3)
- android.hardware.BatteryState (3)
- android.hardware.lights.LightState$Builder (3)
- android.hardware.lights.LightsManager (3)
- android.hardware.lights.LightsRequest$Builder (3)
- android.app.GameManager (2)
- android.app.GameState (2)
- android.hardware.lights.Light (2)
- android.hardware.lights.LightsManager$LightsSession (2)
- android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint (2)
autostub: 38 classes generated (22 overrides inherited from the runtime), 52 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 5 views measured

## Notes (system actions)
- GL context ES 1
- GL surface in GLSurfaceView (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start com.limelight density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
headless: GL context ES 1
headless: GL surface in GLSurfaceView (depth 16, stencil 0)
headless: GL frame 1 (0 GL calls so far)
headless: uncaught java.lang.UnsatisfiedLinkError: no moonlight-core in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
headless: GL frame 60 (0 GL calls so far)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
