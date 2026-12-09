# Android-lite: OpenKeychain

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 9794 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9794 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 6 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 82 files from the APK added to app.jar
coverage: 98.6% (52842 of 53595 framework uses), 56 missing classes, 290 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.Camera$Parameters (40)
- android.preference.Preference (32)
- android.app.SearchableInfo (31)
- android.hardware.Camera (21)
- android.preference.ListPreference (16)
- android.preference.PreferenceFragment (16)
- android.widget.PopupMenu (14)
- android.preference.PreferenceActivity (12)
- android.transition.Transition (11)
- android.widget.DatePicker (11)
- android.transition.TransitionSet (9)
- android.view.TextureView (9)
- android.nfc.NfcAdapter (8)
- android.nfc.tech.IsoDep (7)
- android.view.KeyCharacterMap (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.hardware.Camera$CameraInfo (6)
- android.hardware.Camera$Size (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:my.yubico.com</string></array>
</dict></plist>
```
autostub: 112 classes generated (118 overrides inherited from the runtime), 261 members added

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
- android.view.View.setFadingEdgeLength()
- android.nfc.NfcAdapter.getDefaultAdapter()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 22 views measured
- one-view relayout: 0.17 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.sufficientlysecure.keychain density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.view.View.setFadingEdgeLength()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.nfc.NfcAdapter.getDefaultAdapter()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bb40ea4b-f258-46f4-8a2c-14fcf7cc7c16, tags={ org.sufficientlysecure.keychain.provider.TemporaryFileProvider$CleanupWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=39d666ff-fa3f-4cb4-acf7-77324048a659, tags={ org.sufficientlysecure.keychain.keysync.KeyserverSyncWorker } ]
D/ProfileInstaller: Installing profile for org.sufficientlysecure.keychain
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.setFadingEdgeLength() (2)
- android.nfc.NfcAdapter.getDefaultAdapter() (2)
