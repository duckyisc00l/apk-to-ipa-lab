# Android-lite: OpenVPN

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11042 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 7 constructors put back in 7 classes
app classes: 11034 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 549
compat: 24 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 71 files from the APK added to app.jar
coverage: 99.1% (80685 of 81440 framework uses), 94 missing classes, 232 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.VpnService (59)
- android.transition.Transition (44)
- android.net.VpnService$Builder (23)
- android.transition.TransitionSet (22)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.net.LocalSocket (12)
- android.app.Notification$ProgressStyle (11)
- android.security.KeyChain (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (9)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.text.PrecomputedText (7)
- android.security.KeyChainException (6)
- android.view.ContentInfo (6)
- android.view.accessibility.AccessibilityNodeInfo$StructuredDataInfo (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 93053 app methods have code the JVM cannot map
autostub: 126 classes generated (110 overrides inherited from the runtime), 232 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- android.net.VpnService.<init>
- android.net.VpnService.isAlwaysOn()

## Exploring (taps on the app's screens)
- tap 'Profiles' -> nothing changed
- tap 'Graph' -> the screen changed
- tap 'Settings' -> the screen changed
- tap 'FAQ' -> the screen changed; error: droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils
- tap 'About' -> the screen changed
- tap 'Application behaviour' -> nothing changed
- tap 'Show log window' -> nothing changed
- tap 'OpenVPN 3 Core' -> nothing changed
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 53 views measured
- one-view relayout: 0.19 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.blinkt.openvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.blinkt.openvpn
droid-missing: android.net.VpnService.<init>
droid-missing: android.net.VpnService.isAlwaysOn()
droid-crash: posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils
	at de.blinkt.openvpn.fragments.AboutFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.lambda$performCreateView$6$androidx_fragment_app_Fragment(Unknown Source)
	at androidx.fragment.app.Fragment$$ExternalSyntheticLambda18.run(Unknown Source)
	at androidx.fragment.app.FragmentTracer.trace(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.BackStackRecord.commitNow(Unknown Source)
	at androidx.viewpager2.adapter.FragmentStateAdapter.placeFragmentInViewHolder(Unknown Source)
	at androidx.viewpager2.adapter.FragmentStateAdapter.onViewAttachedToWindow(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.net.VpnService.isAlwaysOn() (2)
- android.net.VpnService.<init> (2)

## Errors the runtime caught (the app kept going)
- posted: java.lang.NoClassDefFoundError: Could not initialize class de.blinkt.openvpn.core.NativeUtils (4)
