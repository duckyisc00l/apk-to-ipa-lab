# Android-lite: Mullvad

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.7M
dex2jar: 1 dex files -> 8162 classes
ctorfix: 98 interface-method calls fixed in 52 classes
ctorfix: 1271 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5907 shared return tails copied onto their paths in 1050 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 252 with too small a max stack, 321 new arrays given a slot of their own
ctorfix: 1273 constructors put back in 1262 classes
app classes: 8287 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 14
compat: 22 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 148 files from the APK added to app.jar
coverage: 97.8% (12125 of 12397 framework uses), 55 missing classes, 71 missing members
type limit: already in MobiVM's compiler
sootcheck: 8931 classes, 44636 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (17)
- android.net.LocalSocket (15)
- android.net.VpnService$Builder (15)
- android.widget.Magnifier (12)
- android.service.quicksettings.TileService (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.net.VpnService (6)
- android.service.quicksettings.Tile (6)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.credentials.CreateCredentialRequest$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.text.Annotation (3)
- android.text.ShowSecretsSetting (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.textclassifier.TextSelection (3)
verify: 0 of 44636 app methods have code the JVM cannot map
lx: translated and assembled on Linux (31M for both iPhone and Simulator)
autostub: 69 classes generated (60 overrides inherited from the runtime), 76 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.09 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.mullvad.mullvadvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/mullvad: ManagementService connection state: Closed
droid: can't create service net.mullvad.mullvadvpn.app.service.MullvadVpnService: java.lang.UnsatisfiedLinkError: no mullvad_jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
I/mullvad: DaemonScreenEvent: Remove
D/ProfileInstaller: Installing profile for net.mullvad.mullvadvpn
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
