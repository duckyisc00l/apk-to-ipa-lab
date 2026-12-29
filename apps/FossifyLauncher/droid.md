# Android-lite: FossifyLauncher

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: 1 dex files -> 4744 classes
ctorfix: 32 interface-method calls fixed in 20 classes
ctorfix: 774 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1903 shared return tails copied onto their paths in 613 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 231 with too small a max stack, 238 new arrays given a slot of their own
ctorfix: 778 constructors put back in 743 classes
app classes: 4851 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 99.5% (37746 of 37953 framework uses), 39 missing classes, 66 missing members
type limit: already in MobiVM's compiler
sootcheck: 5288 classes, 28179 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaDrm (5)
- android.content.pm.LauncherApps$PinItemRequest (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
verify: 0 of 28179 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 54 classes generated (75 overrides inherited from the runtime), 67 members added, 0 filled in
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
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- intent android.app.role.action.REQUEST_ROLE null
- android.view.WindowInsets.getRoundedCorner()
- android.provider.Telephony$Sms.getDefaultSmsPackage()

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'handleImage' -> nothing changed
- tap 'No items found.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 32 views measured
- one-view relayout: 0.07 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 1.4 ms, worst 4.3 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.home density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: intent android.app.role.action.REQUEST_ROLE null
droid-missing: android.view.WindowInsets.getRoundedCorner()
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-missing: android.provider.Telephony$Sms.getDefaultSmsPackage()
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/ProfileInstaller: Installing profile for org.fossify.home
droid: focus o.v{c667f46 id 7f090349}
droid: focus o.v{c667f46 id 7f090349}
droid: focus o.v{c667f46 id 7f090349}
```

## Not covered yet: Android parts the app called while running (calls)
- intent android.app.role.action.REQUEST_ROLE null (2)
- android.view.WindowInsets.getRoundedCorner() (2)
- android.provider.Telephony$Sms.getDefaultSmsPackage() (2)
