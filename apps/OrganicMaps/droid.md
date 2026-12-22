# Android-lite: OrganicMaps

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 178 files in the APK, 0 under names that start with a dot
own APK kept for native code: 35M
dex2jar: 2 dex files -> 7304 classes
ctorfix: 134 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 670 shared return tails copied onto their paths in 500 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 171 new arrays given a slot of their own
ctorfix: 134 constructors put back in 120 classes
app classes: 7332 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 450
compat: 13 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.7% (51389 of 51521 framework uses), 27 missing classes, 65 missing members
type limit: already in MobiVM's compiler
sootcheck: 7769 classes, 44532 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.net.MailTo (6)
- android.location.GnssStatus (4)
- android.location.GpsStatus (4)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.app.Presentation (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.location.GnssStatus$Callback (2)
- android.net.ssl.EchConfigList (2)
- android.net.ssl.EchConfigMismatchException (2)
- android.content.pm.PermissionInfo (1)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.location.GpsSatellite (1)
- android.media.MediaDrm (1)
- android.os.ParcelFormatException (1)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: 0 of 44532 app methods have code the JVM cannot map
lx: translated and assembled on Linux (36M for both iPhone and Simulator)
autostub: 43 classes generated (57 overrides inherited from the runtime), 66 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start app.organicmaps.SplashActivity: java.lang.NullPointerException: Cannot invoke "app.organicmaps.sdk.display.DisplayManager.isCarDisplayUsed()" because the return value of "app.organicmaps.MwmApplication.getDisplayManager()" is null

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 13 views measured
- one-view relayout: 0.18 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start app.organicmaps density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LogsManager: Logging started
I/MwmApplication: (main) Initializing application
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at app.organicmaps.sdk.OrganicMaps.<clinit>(Unknown Source)
	at app.organicmaps.MwmApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start app.organicmaps.SplashActivity: java.lang.NullPointerException: Cannot invoke "app.organicmaps.sdk.display.DisplayManager.isCarDisplayUsed()" because the return value of "app.organicmaps.MwmApplication.getDisplayManager()" is null
	at app.organicmaps.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start app.organicmaps.SplashActivity: java.lang.NullPointerException: Cannot invoke "app.organicmaps.sdk.display.DisplayManager.isCarDisplayUsed()" because the return value of "app.organicmaps.MwmAppl (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
