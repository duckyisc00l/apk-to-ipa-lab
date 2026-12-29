# Android-lite: Briar

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.1M
dex2jar: 2 dex files -> 9475 classes
ctorfix: 987 shared return tails copied onto their paths in 812 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 439 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 9475 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 13 missing methods rewritten, 0 without helper, 12 classes absent from the rt
java resources: 97 files from the APK added to app.jar
coverage: 99.6% (47140 of 47308 framework uses), 23 missing classes, 92 missing members
type limit: already in MobiVM's compiler
sootcheck: 9912 classes, 61414 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.wifi.p2p.WifiP2pGroup (7)
- android.app.AppComponentFactory (6)
- android.hardware.biometrics.BiometricPrompt$Builder (6)
- android.net.wifi.p2p.WifiP2pManager (6)
- android.bluetooth.BluetoothSocket (5)
- android.net.wifi.p2p.WifiP2pConfig$Builder (5)
- android.bluetooth.BluetoothDevice (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.text.method.ArrowKeyMovementMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.bluetooth.BluetoothServerSocket (1)
- android.drm.DrmManagerClient (1)
- android.hardware.biometrics.BiometricPrompt (1)
- android.hardware.biometrics.BiometricPrompt$AuthenticationCallback (1)
- android.media.MediaDrm (1)
- android.media.MediaScannerConnection (1)
- android.net.wifi.p2p.WifiP2pManager$Channel (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 61414 app methods have code the JVM cannot map
lx: assembling on Linux failed (the Mac tries again): lx: left out libtor.so (a program, not a library; iPhone apps can't start other programs) lx: no arm64 shared libraries to translate 
autostub: 38 classes generated (43 overrides inherited from the runtime), 93 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.Window.setExitTransition()

## Exploring (taps on the app's screens)
- tap 'MORE INFORMATION' -> opened a dialog
- tap 'NEXT' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 30 views measured
- one-view relayout: 0.36 ms, 29 views measured

## Speed on the bench (taps)
- tap response: median 9.8 ms, worst 9.8 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.briarproject.briar.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.view.Window.setExitTransition()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.briarproject.briar.android
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setExitTransition() (2)
