# Android-lite: FossifyContacts

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 11061 classes
ctorfix: 205 interface-method calls fixed in 134 classes
ctorfix: 2 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 351 with too small a max stack
ctorfix: 4 constructors put back in 4 classes
app classes: 11055 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 2 missing methods rewritten, 7 without helper, 14 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 98.2% (48262 of 49142 framework uses), 82 missing classes, 286 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.ContactsContract$Data (42)
- android.media.MediaMetadataRetriever (32)
- android.provider.DocumentsContract (30)
- android.transition.Transition (22)
- android.transition.TransitionSet (17)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$Builder (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.MediaExtractor (10)
- android.media.RingtoneManager (10)
- android.provider.ContactsContract$Contacts (10)
- android.widget.Magnifier (10)
- android.location.Location (8)
- android.telephony.PhoneNumberUtils (7)
- android.widget.Magnifier$Builder (7)
- android.icu.text.BreakIterator (5)
- android.provider.ContactsContract$Groups (5)
- android.provider.ContactsContract$RawContacts (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.inputmethod.InputConnectionWrapper (5)
autostub: 128 classes generated (120 overrides inherited from the runtime), 286 members added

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
- full relayout: 1.0 ms, 88 views measured
- one-view relayout: 0.40 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.contacts density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.contacts
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
