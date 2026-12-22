# Android-lite: Fedilab

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 368 files in the APK, 0 under names that start with a dot
own APK kept for native code: 19M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
Detail Error Information in File ./classes4-error.zip
dex2jar: 7 dex files -> 33622 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 10594 shared return tails copied onto their paths in 6234 methods
ctorfix: 9 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1616 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 33618 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 305
compat: 32 missing methods rewritten, 11 without helper, 192 classes absent from the rt
java resources: 125 files from the APK added to app.jar
coverage: 99.4% (137982 of 138800 framework uses), 126 missing classes, 222 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 34262 classes, 239764 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (24)
- android.media.effect.EffectFactory (24)
- android.media.effect.Effect (20)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.RemoteControlClient (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.media.MediaParser (8)
- android.renderscript.Allocation (8)
- android.view.inspector.PropertyReader (8)
- android.webkit.ServiceWorkerWebSettings (8)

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
verify: 0 of 239762 app methods have code the JVM cannot map
lx: translated and assembled on Linux (8.2M for both iPhone and Simulator)
autostub: 176 classes generated (135 overrides inherited from the runtime), 226 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- BitmapShader
- drawing onto a bitmap decoded from an image

## Exploring (taps on the app's screens)
- tap 'More options' -> opened a menu or pop-up
- tap 'Continue' -> the screen changed
- tap 'JOIN THE FEDIVERSE' -> the screen changed
- tap 'JOIN MASTODON' -> the screen changed
- tap 'JOIN PEERTUBE' -> the screen changed
- tap 'General' -> opened a dialog
- tap 'Logo of the instance' -> the screen changed
- tap '[general] - 5.0.4' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 21 views measured
- one-view relayout: 0.67 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 17.1 ms, worst 29.4 ms over 8 taps
- frame rate after taps: 58.8 fps (15 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.gouv.etalab.mastodon density 3.0 screen 1170x2289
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
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-missing: BitmapShader
droid-missing: drawing onto a bitmap decoded from an image
```

## Not covered yet: Android parts the app called while running (calls)
- drawing onto a bitmap decoded from an image (2)
- BitmapShader (2)
