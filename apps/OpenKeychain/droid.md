# Android-lite: OpenKeychain

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 7 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 9794 classes
ctorfix: 1965 shared return tails copied onto their paths in 1116 methods
ctorfix: 8 methods with mixed-up value kinds repaired, 0 with too small a max stack, 763 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 9793 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 1 without helper, 7 classes absent from the rt
java resources: 82 files from the APK added to app.jar
coverage: 99.7% (53438 of 53595 framework uses), 18 missing classes, 95 missing members
type limit: already in MobiVM's compiler
sootcheck: slow com.mikepenz.community_material_typeface_library.CommunityMaterial$Icon void <clinit>(): 27 s
sootcheck: slow com.mikepenz.fontawesome_typeface_library.FontAwesome$Icon void <clinit>(): 18 s
sootcheck: 10230 classes, 53789 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.nfc.tech.IsoDep (7)
- android.app.AppComponentFactory (6)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.app.ApplicationExitInfo (2)
- android.content.pm.LabeledIntent (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.YuvImage (2)
- android.text.method.Touch (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.AnimatedStateListDrawable (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.nfc.NdefMessage (1)
- android.nfc.NdefRecord (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.ClipDescription.compareMimeTypes(Ljava/lang/String;Ljava/lang/String;)Z (13)
- android.content.pm.ResolveInfo.specificIndex:I (4)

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
verify: 0 of 53789 app methods have code the JVM cannot map
autostub: 37 classes generated (50 overrides inherited from the runtime), 98 members added, 0 filled in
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
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'OpenKeychain' -> nothing changed
- tap 'CREATE MY KEY' -> the screen changed
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 22 views measured
- one-view relayout: 0.08 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 8.8 ms, worst 12.9 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2f9798cf-8228-4a3a-a462-e160384ebf37, tags={ org.sufficientlysecure.keychain.provider.TemporaryFileProvider$CleanupWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ccfec12f-755d-4c79-8220-0f78fe80a305, tags={ org.sufficientlysecure.keychain.keysync.KeyserverSyncWorker } ]
D/ProfileInstaller: Installing profile for org.sufficientlysecure.keychain
droid: focus androidx.appcompat.widget.AppCompatEditText{35293c05 id 7f090126}
droid: focus androidx.appcompat.widget.AppCompatEditText{35293c05 id 7f090126}
droid: focus androidx.appcompat.widget.AppCompatEditText{797501a id 7f090120}
droid: focus androidx.appcompat.widget.AppCompatEditText{797501a id 7f090120}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
