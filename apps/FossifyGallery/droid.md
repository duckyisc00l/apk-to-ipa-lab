# Android-lite: FossifyGallery

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 7237 classes
ctorfix: 98 interface-method calls fixed in 44 classes
ctorfix: 968 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 443 with too small a max stack
ctorfix: 974 constructors put back in 928 classes
app classes: 7381 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 69
compat: 27 missing methods rewritten, 2 without helper, 21 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 98.3% (60532 of 61610 framework uses), 119 missing classes, 297 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (47)
- android.provider.ContactsContract$Data (43)
- android.graphics.BitmapRegionDecoder (28)
- android.transition.Transition (22)
- android.view.TextureView (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.transition.TransitionSet (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.provider.ContactsContract$Contacts (13)
- android.telephony.PhoneNumberUtils (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.system.Os (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.hardware.display.DisplayManager (8)
- android.system.OsConstants (8)
- android.app.WallpaperManager (7)
- android.view.KeyCharacterMap (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.role.RoleManager (6)
autostub: 182 classes generated (181 overrides inherited from the runtime), 300 members added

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
- android.provider.MediaStore.canManageMedia()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 27 views measured
- one-view relayout: 0.13 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.gallery density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.query content://media
droid-missing: android.provider.MediaStore.canManageMedia()
W/RecyclerView: No adapter attached; skipping layout
D/ProfileInstaller: Installing profile for org.fossify.gallery
```

## Not covered yet: Android parts the app called while running (calls)
- android.provider.MediaStore.canManageMedia() (2)
- ContentResolver.query content://media (2)
