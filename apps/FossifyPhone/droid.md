# Android-lite: FossifyPhone

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.5M
dex2jar: 1 dex files -> 5271 classes
ctorfix: 46 interface-method calls fixed in 25 classes
ctorfix: 810 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1394 shared return tails copied onto their paths in 619 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 247 with too small a max stack, 249 new arrays given a slot of their own
ctorfix: 814 constructors put back in 777 classes
app classes: 5379 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1784 files from the APK added to app.jar
coverage: 99.3% (45520 of 45828 framework uses), 50 missing classes, 69 missing members
type limit: already in MobiVM's compiler
sootcheck: 5816 classes, 30942 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Call (31)
- android.telephony.PhoneNumberUtils (25)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.telecom.InCallService (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.telecom.Call$Details (8)
- android.telecom.CallScreeningService$CallResponse$Builder (6)
- android.telecom.PhoneAccountHandle (6)
- android.icu.text.BreakIterator (5)
- android.media.MediaDrm (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.ToneGenerator (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telecom.CallAudioState (4)
- android.telecom.PhoneAccount (4)
- android.text.Annotation (4)
- android.telecom.Call$Callback (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
verify: 0 of 30942 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 66 classes generated (91 overrides inherited from the runtime), 70 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://org.fossify.commons.contactsprovider

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Change view type' -> opened a dialog
- tap 'Favorites' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 84 views measured
- one-view relayout: 0.43 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 14.2 ms, worst 41.2 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.phone density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-missing: ContentResolver.query content://org.fossify.commons.contactsprovider
D/ProfileInstaller: Installing profile for org.fossify.phone
droid: focus p.u{7e5c856f id 7f090410}
droid: focus p.u{7e5c856f id 7f090410}
droid: focus p.u{7e5c856f id 7f090410}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
```

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://org.fossify.commons.contactsprovider (2)
