# Android-lite: CPUInfo

android.jar: /tmp/android-34.jar
assets: 26 files in the APK, 0 under names that start with a dot
own APK kept for native code: 548K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4391 classes
ctorfix: 101 interface-method calls fixed in 40 classes
ctorfix: 746 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2964 shared return tails copied onto their paths in 633 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 163 with too small a max stack, 220 new arrays given a slot of their own
ctorfix: 749 constructors put back in 738 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4487 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 98.5% (10844 of 11010 framework uses), 39 missing classes, 47 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4924 classes, 21933 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.media.MediaDrm (5)
- android.service.quicksettings.TileService (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.service.quicksettings.Tile (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.PictureInPictureUiState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.ScrollCaptureSession (2)
- android.view.ScrollCaptureTarget (2)
- android.view.SoundEffectConstants (2)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 21933 app methods have code the JVM cannot map
lx: translated and assembled on Linux (684K for both iPhone and Simulator)
autostub: 48 classes generated (48 overrides inherited from the runtime), 48 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://com.google.android.gsf.gservices
- android.net.wifi.WifiManager.isP2pSupported()
- android.net.wifi.WifiManager.is24GHzBandSupported()
- android.net.wifi.WifiManager.is6GHzBandSupported()
- android.net.wifi.WifiManager.is60GHzBandSupported()
- system service consumer_ir

## Exploring (taps on the app's screens)
- tap 'CPU' -> the screen changed
- tap 'GPU' -> the screen changed
- tap 'RAM' -> the screen changed
- tap 'Storage' -> the screen changed
- tap 'Screen' -> the screen changed
- tap 'OS' -> nothing changed
- tap 'Hardware' -> the screen changed
- tap 'Sensors' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 4.6 ms, worst 15.9 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)
- GL context ES 1

## Log (last 200 lines)
```
droid: start com.kgurgul.cpuinfo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "getprop": an iPhone app can't start other programs (4)
- Cannot run program "/system/xbin/which": an iPhone app can't start other programs (2)
- system service consumer_ir (1)
- android.net.wifi.WifiManager.isP2pSupported() (1)
- android.net.wifi.WifiManager.is6GHzBandSupported() (1)
- android.net.wifi.WifiManager.is60GHzBandSupported() (1)
- android.net.wifi.WifiManager.is24GHzBandSupported() (1)
- ContentResolver.query content://com.google.android.gsf.gservices (1)
