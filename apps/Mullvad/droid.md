# Android-lite: Mullvad

android.jar: /tmp/android-34.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 8162 classes
ctorfix: 98 interface-method calls fixed in 52 classes
ctorfix: 1271 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5907 shared return tails copied onto their paths in 1050 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 252 with too small a max stack, 321 new arrays given a slot of their own
ctorfix: 1273 constructors put back in 1262 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8287 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 14
compat: 22 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 148 files from the APK added to app.jar
coverage: 98.1% (12131 of 12364 framework uses), 49 missing classes, 48 missing members
type limit: big methods are typed with Soot's older type assigner when it can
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
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
verify: 0 of 44636 app methods have code the JVM cannot map
lx: translated and assembled on Linux (31M for both iPhone and Simulator)
autostub: 61 classes generated (59 overrides inherited from the runtime), 53 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.net.VpnService.<init>
- android.net.VpnService.onBind()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.mullvad.mullvadvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/mullvad: ManagementService connection state: Closed
droid-missing: android.net.VpnService.<init>
I/mullvad: MullvadVpnService: onCreate
I/mullvad: Start daemon
I/mullvad: MullvadVpnService: Daemon initialized
I/mullvad: Start management service
I/mullvad: onBind: Intent { act=null cmp=net.mullvad.mullvadvpn/.app.service.MullvadVpnService }, bindCount: 1
droid-missing: android.net.VpnService.onBind()
I/mullvad: DaemonScreenEvent: Remove
I/mullvad: ManagementService connection state: Failed
E/mullvad: Get version info error
E/mullvad: Failed to fetch subscribe to events
java.net.UnknownServiceException: CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
	at cn4.c(Unknown Source)
	at cn4.b(Unknown Source)
	at ho1.d(Unknown Source)
	at ho1.a(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at h30.a(Unknown Source)
	at an4.b(Unknown Source)
	at k82.a(Unknown Source)
	at an4.b(Unknown Source)
	at vm4.f(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.net.VpnService.onBind() (2)
- android.net.VpnService.<init> (2)
