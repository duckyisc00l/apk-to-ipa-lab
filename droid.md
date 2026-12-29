# Android-lite: wFairEmail

android.jar: /tmp/android-34.jar
assets: 109 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 0
java.lang.ArrayIndexOutOfBoundsException
Detail Error Information in File ./classes-error.zip
dex2jar: 3 dex files -> 20989 classes
ctorfix: 757 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1641 shared return tails copied onto their paths in 1209 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 3060 new arrays given a slot of their own
ctorfix: 762 constructors put back in 704 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 21144 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 10
compat: 20 missing methods rewritten, 13 without helper, 187 classes absent from the rt
java resources: 263 files from the APK added to app.jar
coverage: 99.4% (96353 of 96945 framework uses), 58 missing classes, 119 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.security.KeyChain (16)
- android.app.ApplicationExitInfo (15)
- android.service.controls.Control$StatefulBuilder (15)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.service.quicksettings.Tile (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaMuxer (9)
- android.icu.text.BreakIterator (8)
- android.text.method.ArrowKeyMovementMethod (8)
- android.graphics.BitmapRegionDecoder (6)
- android.service.controls.Control$StatelessBuilder (6)
- android.view.ScrollCaptureSession (6)
- android.drm.DrmManagerClient (5)
- android.graphics.pdf.PdfRenderer$Page (5)
- android.media.MediaDrm (5)
- android.view.RoundedCorner (5)
- android.view.textclassifier.ConversationAction (5)
- android.app.RemoteAction (4)
- android.graphics.pdf.PdfRenderer (4)
- android.view.textclassifier.ConversationActions$Request$Builder (4)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:oauth.faircode.eu</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 119712 app methods have code the JVM cannot map
autostub: 85 classes generated (109 overrides inherited from the runtime), 104 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 7 (javax.mail.Address, java.lang.management.ManagementFactory, java.lang.management.RuntimeMXBean, java.lang.ProcessHandle, java.util.StringJoiner, java.nio.file.FileSystems ...)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.widget.RemoteViews.setColorStateListAttr()

## Exploring (taps on the app's screens)
- tap 'FairEmail' -> nothing changed
- tap 'Welcome' -> nothing changed
- tap 'FairEmail is an open source em' -> nothing changed
- tap 'and security. For this reason' -> nothing changed
- tap 'differently from what you are' -> nothing changed
- tap 'For example, messages are refo' -> nothing changed
- tap 'opening links needs to be conf' -> nothing changed
- tap 'be disabled if desired.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 26 views measured
- one-view relayout: 0.26 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 59.7 ms, worst 61.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.faircode.email density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 9c54cf21-35ac-4add-9682-94806addb1adJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 52b24a55-af46-4258-8d3c-5a7823bc8846Job ID 1
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid-missing: android.widget.RemoteViews.setColorStateListAttr()
droid: widget eu_faircode_email_WidgetSync-small drawn 510x510 px, 1 place(s) to tap, in 78 ms
droid: widget eu_faircode_email_WidgetSync-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget eu_faircode_email_WidgetSync-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
droid: widget eu_faircode_email_Widget-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget eu_faircode_email_Widget-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setColorStateListAttr() (2)
