# Android-lite: AppManager

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 31 files in the APK, 0 under names that start with a dot
own APK kept for native code: 13M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 30717 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 4392 shared return tails copied onto their paths in 2837 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1888 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 30714 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 164
compat: 28 missing methods rewritten, 17 without helper, 52 classes absent from the rt
java resources: 808 files from the APK added to app.jar
coverage: 99.2% (106805 of 107687 framework uses), 112 missing classes, 244 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 31358 classes, 219971 methods read, 1 MobiVM can't read (first: io.github.muntashirakon.AppManager.details.info.AppInfoViewModel void loadTagCloudInternal(android.content.pm.PackageInfo,boolean): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field process : java.lang.String; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.pm.PermissionInfo (68)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.hardware.biometrics.BiometricPrompt$Builder (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.accessibilityservice.AccessibilityService (11)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.util.StringBuilderPrinter (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.Notification$ProgressStyle (9)
- android.app.RemoteAction (9)
- android.content.pm.PackageStats (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.security.KeyPairGeneratorSpec$Builder (8)
- android.text.method.MetaKeyKeyListener (8)
- android.view.inspector.PropertyReader (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.app.AppComponentFactory (7)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 219973 app methods have code the JVM cannot map
lx: translated and assembled on Linux (2.8M for both iPhone and Simulator)
autostub: 147 classes generated (119 overrides inherited from the runtime), 240 members added, 0 filled in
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
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- dalvik.system.ZipPathValidator.clearCallback()

## Exploring (taps on the app's screens)
- tap 'KeyStore' -> opened a dialog
- tap 'Show password' -> opened a dialog
- tap '"The following is the App Mana' -> opened a dialog
- tap 'password. Please store it in a' -> opened a dialog
- tap 'KeyStore. "This message will n' -> opened a dialog
- tap 'again.' -> opened a dialog
- tap 'gRxDl3U5MbH7spmy' -> opened a dialog
- tap 'lC26Yb7onK56rB' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 52 views measured
- one-view relayout: 0.22 ms, 40 views measured

## Speed on the bench (taps)
- tap response: median 13.2 ms, worst 13.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.muntashirakon.AppManager density 3.0 screen 1170x2289
droid-missing: dalvik.system.ZipPathValidator.clearCallback()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/KSManager: Using keystore BKS
I/CompatUtil: Loading local protection key
I/CompatUtil: Generating AES key with keystore
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget drawing (no widget placed yet) io.github.muntashirakon.AppManager.usage.ScreenTimeAppWidget: java.lang.NoSuchFieldError: UID_STATE_PERSISTENT
droid: widget drawing (no widget placed yet) io.github.muntashirakon.AppManager.usage.DataUsageAppWidget: java.lang.NoClassDefFoundError: Could not initialize class io.github.muntashirakon.AppManager.compat.AppOpsManagerCompat
droid: widget io_github_muntashirakon_AppManager_oneclickops_ClearCacheAppWidget-small drawn 510x510 px, 1 place(s) to tap, in 48 ms
droid: widget io_github_muntashirakon_AppManager_oneclickops_ClearCacheAppWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 38 ms
droid: widget io_github_muntashirakon_AppManager_oneclickops_ClearCacheAppWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 57 ms
droid: widget io_github_muntashirakon_AppManager_logcat_RecordingWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 18 ms
droid: widget io_github_muntashirakon_AppManager_logcat_RecordingWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 33 ms
droid: widget io_github_muntashirakon_AppManager_logcat_RecordingWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 71 ms
D/ProfileInstaller: Installing profile for io.github.muntashirakon.AppManager
```

## Not covered yet: Android parts the app called while running (calls)
- dalvik.system.ZipPathValidator.clearCallback() (2)
