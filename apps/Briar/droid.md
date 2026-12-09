# Android-lite: Briar

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 9475 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9475 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 7 missing methods rewritten, 3 without helper, 13 classes absent from the rt
java resources: 97 files from the APK added to app.jar
coverage: 98.5% (46582 of 47295 framework uses), 59 missing classes, 284 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.hardware.Camera (26)
- android.hardware.Camera$Parameters (26)
- android.transition.Transition (25)
- android.bluetooth.BluetoothAdapter (24)
- android.transition.TransitionSet (17)
- android.hardware.Camera$Size (14)
- android.media.MediaExtractor (10)
- android.net.wifi.p2p.WifiP2pGroup (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.hardware.Camera$CameraInfo (6)
- android.hardware.biometrics.BiometricPrompt$Builder (6)
- android.net.wifi.p2p.WifiP2pManager (6)
- android.system.Os (6)
- android.view.KeyCharacterMap (6)
- android.bluetooth.BluetoothSocket (5)
- android.net.wifi.p2p.WifiP2pConfig$Builder (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.text.util.Linkify (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 104 classes generated (61 overrides inherited from the runtime), 257 members added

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
- android.transition.Transition.<init>
- android.transition.Visibility.<init>
- android.transition.Fade.<init>
- android.view.Window.setExitTransition()
- android.view.View.getFilterTouchesWhenObscured()
- android.bluetooth.BluetoothAdapter.getDefaultAdapter()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 70 views measured
- one-view relayout: 0.85 ms, 31 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.briarproject.briar.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.transition.Transition.<init>
droid-missing: android.transition.Visibility.<init>
droid-missing: android.transition.Fade.<init>
droid-missing: android.view.Window.setExitTransition()
droid-missing: android.view.View.getFilterTouchesWhenObscured()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.bluetooth.BluetoothAdapter.getDefaultAdapter()
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: start org.briarproject.briar.android.navdrawer.NavDrawerActivity: android.view.InflateException: Error inflating class io.github.kobakei.materialfabspeeddial.FabSpeedDial: java.lang.RuntimeException: Not implemented
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.briarproject.briar.android.contact.ContactListFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentStore.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentController.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at org.briarproject.briar.android.activity.BaseActivity.onStart(Unknown Source)
	at org.briarproject.briar.android.activity.BriarActivity.onStart(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setExitTransition() (2)
- android.view.View.getFilterTouchesWhenObscured() (2)
- android.transition.Visibility.<init> (2)
- android.transition.Transition.<init> (2)
- android.transition.Fade.<init> (2)
- android.bluetooth.BluetoothAdapter.getDefaultAdapter() (2)

## Errors the runtime caught (the app kept going)
- start org.briarproject.briar.android.navdrawer.NavDrawerActivity: android.view.InflateException: Error inflating class io.github.kobakei.materialfabspeeddial.FabSpeedDial: java.lang.RuntimeException: (2)
