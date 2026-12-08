# Android-lite: FossifyFiles

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6022 classes
ctorfix: 99 interface-method calls fixed in 43 classes
ctorfix: 789 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 318 with too small a max stack
ctorfix: 793 constructors put back in 750 classes
app classes: 6147 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 2 missing methods rewritten, 17 without helper, 25 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 98.1% (51676 of 52684 framework uses), 91 missing classes, 281 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaMetadataRetriever (58)
- android.provider.DocumentsContract (47)
- android.provider.ContactsContract$Data (43)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.graphics.Gainmap (17)
- android.transition.TransitionSet (16)
- android.telephony.PhoneNumberUtils (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.provider.ContactsContract$Contacts (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.system.Os (9)
- android.location.Location (8)
- android.view.KeyCharacterMap (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.app.role.RoleManager (6)
- android.media.RingtoneManager (6)
- android.system.OsConstants (6)
- android.app.AppOpsManager (5)
autostub: 136 classes generated (126 overrides inherited from the runtime), 281 members added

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
- ContentResolver.query content://media
- system service storagestats

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.1 ms, 141 views measured
- one-view relayout: 0.85 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.filemanager density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: ContentResolver.query content://media
droid-missing: system service storagestats
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.filemanager
```

## Not covered yet: Android parts the app called while running (calls)
- system service storagestats (2)
- ContentResolver.query content://media (2)
