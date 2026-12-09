# Android-lite: Mullvad

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 8162 classes
ctorfix: 98 interface-method calls fixed in 52 classes
ctorfix: 1271 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 252 with too small a max stack
ctorfix: 1273 constructors put back in 1262 classes
app classes: 8288 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 14
compat: 14 missing methods rewritten, 6 without helper, 13 classes absent from the rt
java resources: 148 files from the APK added to app.jar
coverage: 96.4% (11947 of 12397 framework uses), 67 missing classes, 159 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (17)
- android.text.PrecomputedText$Params (16)
- android.net.LocalSocket (15)
- android.net.VpnService$Builder (15)
- android.widget.Magnifier (12)
- android.view.inputmethod.InputConnectionWrapper (10)
- android.service.quicksettings.TileService (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.net.VpnService (6)
- android.service.quicksettings.Tile (6)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.ActivityOptions (4)
- android.credentials.CreateCredentialRequest$Builder (4)
- android.security.NetworkSecurityPolicy (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.text.Annotation (3)
- android.text.ShowSecretsSetting (3)
autostub: 86 classes generated (84 overrides inherited from the runtime), 161 members added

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
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.mullvad.mullvadvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/mullvad: ManagementService connection state: Closed
droid: can't create service net.mullvad.mullvadvpn.app.service.MullvadVpnService: java.lang.UnsatisfiedLinkError: no mullvad_jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
D/ProfileInstaller: Installing profile for net.mullvad.mullvadvpn
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
