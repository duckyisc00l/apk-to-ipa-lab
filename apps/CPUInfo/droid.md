# Android-lite: CPUInfo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4391 classes
ctorfix: 101 interface-method calls fixed in 40 classes
ctorfix: 746 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 163 with too small a max stack
ctorfix: 749 constructors put back in 738 classes
app classes: 4487 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 11 missing methods rewritten, 3 without helper, 6 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 96.8% (10675 of 11030 framework uses), 59 missing classes, 144 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.hardware.camera2.CameraCharacteristics (5)
- android.media.MediaDrm (5)
- android.service.quicksettings.TileService (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.app.ActivityOptions (4)
- android.hardware.TriggerEvent (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.service.quicksettings.Tile (3)
- android.system.Os (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
autostub: 77 classes generated (76 overrides inherited from the runtime), 145 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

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
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kgurgul.cpuinfo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].
	at com.kgurgul.cpuinfo.CpuInfoApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()'
	at com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName(Native Method)
	at p00.r(Unknown Source)
	at p00.g(Unknown Source)
	at i30.a(Unknown Source)
	at wp.i(Unknown Source)
	at wp.e(Unknown Source)
	at g.r(Unknown Source)
	at sj.h(Unknown Source)
	at x80.run(Unknown Source)
	at xo.run(Unknown Source)
	at z13.run(Unknown Source)
	at b00.run(Unknown Source)
	Suppressed: x70: [tu2{Cancelling}@2032e725, Dispatchers.Main.immediate]

D/ProfileInstaller: Installing profile for com.kgurgul.cpuinfo
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()' (2)
- Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: []. (2)
