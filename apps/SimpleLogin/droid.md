# Android-lite: SimpleLogin

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 9526 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 3473 shared return tails copied onto their paths in 1919 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 192 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 9526 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 21 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 84 files from the APK added to app.jar
coverage: 99.4% (68968 of 69415 framework uses), 59 missing classes, 166 missing members
type limit: already in MobiVM's compiler
sootcheck: 10170 classes, 69067 methods read, 1 MobiVM can't read (first: io.simplelogin.android.utils.extension.ActivityKt android.content.Intent getIntentChooser(android.app.Activity,android.content.Intent,java.lang.CharSequence,java.util.List): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ResolveInfo doesn't have field labelRes : int; failed to resolve in superclasses and interfacesLooking in android.content.pm.ResolveInfo which has fields [<android.content.pm.ResolveInfo: android.content.pm.ActivityInfo activityInfo>, <android.content.pm.ResolveInfo: android.content.pm.ServiceInfo serviceInfo>, <android.content.pm.ResolveInfo: android.content.pm.ProviderInfo providerInfo>, <android.content.pm.ResolveInfo: java.lang.String resolvePackageName>, <android.content.pm.ResolveInfo: android.content.IntentFilter filter>, <android.content.pm.ResolveInfo: int priority>, <android.content.pm.ResolveInfo: int match>, <android.content.pm.ResolveInfo: boolean isDefault>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.app.SharedElementCallback (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
- android.location.GnssMeasurementsEvent$Callback (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 69067 app methods have code the JVM cannot map
autostub: 79 classes generated (69 overrides inherited from the runtime), 167 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Show password' -> nothing changed
- tap 'or' -> nothing changed
- tap 'Forgot password' -> nothing changed
- tap 'Change API URL' -> nothing changed
- tap 'SimpleLogin v1.22.0' -> nothing changed
- tap 'About Us' -> opened AboutActivity
- tap 'Enter API key' -> nothing changed
- tap 'SET API KEY' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 78 views measured
- one-view relayout: 0.15 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 579.7 ms over 8 taps
- frame rate after taps: 59.5 fps (6 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.simplelogin.android.fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for io.simplelogin.android.fdroid
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
