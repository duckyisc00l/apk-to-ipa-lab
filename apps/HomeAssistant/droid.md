# Android-lite: HomeAssistant

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 9 dex files -> 50377 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 5 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 17 constructors put back in 17 classes
app classes: 50366 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 170
compat: 12 missing methods rewritten, 24 without helper, 50 classes absent from the rt
java resources: 172 files from the APK added to app.jar
coverage: 96.6% (109090 of 112967 framework uses), 505 missing classes, 777 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.health.connect.datatypes.NutritionRecord (91)
- android.health.connect.datatypes.NutritionRecord$Builder (48)
- android.hardware.Camera$Parameters (46)
- android.transition.Transition (44)
- android.view.TextureView (42)
- android.bluetooth.BluetoothAdapter (36)
- android.media.browse.MediaBrowser (35)
- android.app.SearchableInfo (31)
- android.app.ActivityOptions (29)
- android.system.Os (28)
- android.media.MediaDrm (26)
- android.bluetooth.BluetoothDevice (23)
- android.hardware.Camera (23)
- android.bluetooth.le.ScanResult (22)
- android.transition.TransitionSet (22)
- android.service.voice.VoiceInteractionService (21)
- android.bluetooth.BluetoothGattCharacteristic (19)
- android.bluetooth.BluetoothManager (19)
- android.health.connect.HealthConnectManager (19)
- android.widget.TabHost (19)
- android.bluetooth.BluetoothGatt (18)
- android.net.http.HttpEngine$Builder (18)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:my.home-assistant.io</string><string>applinks:www.home-assistant.io</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 655 classes generated (564 overrides inherited from the runtime), 646 members added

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
- android.app.Activity.getSplashScreen()
- android.webkit.WebView.getCurrentWebViewPackage()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.homeassistant.companion.android.minimal density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HomeAssistantApplication: Running 2026.11.1-minimal on SDK 34
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.app.Activity.getSplashScreen()
droid-crash: start io.homeassistant.companion.android.launch.LaunchActivity: java.lang.NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExitAnimationListener)" because "<parameter1>" is null
	at androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at androidx.core.splashscreen.SplashScreen$Impl31.setOnExitAnimationListener(Unknown Source)
	at androidx.core.splashscreen.SplashScreen.setOnExitAnimationListener(Unknown Source)
	at io.homeassistant.companion.android.launch.LaunchActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.webkit.WebView.getCurrentWebViewPackage()
D/HomeAssistantApplication: Current webview package null and version null
D/ProfileInstaller: Installing profile for io.homeassistant.companion.android.minimal
```

## Not covered yet: Android parts the app called while running (calls)
- android.webkit.WebView.getCurrentWebViewPackage() (2)
- android.app.Activity.getSplashScreen() (2)

## Errors the runtime caught (the app kept going)
- start io.homeassistant.companion.android.launch.LaunchActivity: java.lang.NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExit (2)
