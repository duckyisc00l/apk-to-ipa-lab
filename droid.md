# Android-lite: KeePassDX

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 18278 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 18278 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 7
compat: 2 missing methods rewritten, 31 without helper, 66 classes absent from the rt
java resources: 605 files from the APK added to app.jar
coverage: 97.9% (84788 of 86567 framework uses), 172 missing classes, 455 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.slice.SliceItem (76)
- android.app.slice.Slice$Builder (70)
- android.transition.Transition (42)
- android.view.inputmethod.InputConnectionWrapper (41)
- android.inputmethodservice.InputMethodService (33)
- android.app.SearchableInfo (31)
- android.location.Location (30)
- android.location.LocationManager (30)
- android.provider.DocumentsContract (25)
- android.transition.TransitionSet (20)
- android.widget.NumberPicker (20)
- android.widget.TabHost (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.security.keystore.KeyGenParameterSpec$Builder (15)
- android.os.ParcelUuid (14)
- android.view.ContentInfo$Builder (14)
- android.app.ActivityOptions (13)
- android.media.browse.MediaBrowser (13)
- android.app.assist.AssistStructure$ViewNode (12)
autostub: 235 classes generated (195 overrides inherited from the runtime), 373 members added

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
- full relayout: 2.7 ms, 25 views measured
- one-view relayout: 1.34 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kunzisoft.keepass.libre density 3.0 screen 1170x2289
D/com.kunzisoft.keepass.activities.stylish.Stylish: Attaching to com.kunzisoft.keepass.libre
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
D/ProfileInstaller: Installing profile for com.kunzisoft.keepass.libre
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
