# Android-lite: Fedilab

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 7 dex files -> 33548 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 3 constructors put back in 3 classes
app classes: 33545 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 305
compat: 15 missing methods rewritten, 24 without helper, 224 classes absent from the rt
java resources: 125 files from the APK added to app.jar
coverage: 98.7% (136733 of 138578 framework uses), 185 missing classes, 538 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (26)
- android.media.MediaDrm (24)
- android.media.effect.EffectFactory (24)
- android.view.TextureView (23)
- android.transition.TransitionSet (22)
- android.media.effect.Effect (20)
- android.media.browse.MediaBrowser (19)
- android.preference.Preference (19)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.widget.TimePicker (17)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.transition.TransitionValues (16)
- android.view.accessibility.CaptioningManager$CaptionStyle (16)
- android.widget.PopupMenu (16)
- android.app.DownloadManager$Request (15)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 268 classes generated (223 overrides inherited from the runtime), 424 members added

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
- full relayout: 0.6 ms, 21 views measured
- one-view relayout: 0.51 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.gouv.etalab.mastodon density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid: Conscrypt replaced by the platform TLS
droid: Conscrypt replaced by the platform TLS
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
D/ProfileInstaller: Installing profile for fr.gouv.etalab.mastodon
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
