# Android-lite: FossifyCalc

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 5280 classes
ctorfix: 34 interface-method calls fixed in 22 classes
ctorfix: 891 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 228 with too small a max stack
ctorfix: 895 constructors put back in 861 classes
app classes: 5382 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 3 without helper, 11 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 98.5% (41384 of 42012 framework uses), 66 missing classes, 247 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.provider.DocumentsContract (6)
- android.app.AppOpsManager (5)
- android.app.role.RoleManager (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.InputContentInfo (4)
autostub: 105 classes generated (88 overrides inherited from the runtime), 248 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 177 views measured
- one-view relayout: 0.15 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.math density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.fossify.math
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
