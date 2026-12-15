# Android-lite: OpenKeychain

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 7 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 9794 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9793 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 1 without helper, 7 classes absent from the rt
java resources: 82 files from the APK added to app.jar
coverage: 99.6% (53391 of 53595 framework uses), 27 missing classes, 100 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (11)
- android.transition.TransitionSet (9)
- android.nfc.tech.IsoDep (7)
- android.app.AppComponentFactory (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.view.ContentInfo (3)
- android.app.ApplicationExitInfo (2)
- android.content.pm.LabeledIntent (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.YuvImage (2)
- android.text.method.Touch (2)
- android.transition.Transition$EpicenterCallback (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.AnimatedStateListDrawable (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.nfc.NdefMessage (1)
- android.nfc.NdefRecord (1)
- android.text.method.MetaKeyKeyListener (1)
- android.transition.ChangeBounds (1)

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
autostub: 50 classes generated (58 overrides inherited from the runtime), 103 members added, 0 filled in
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
- one-view relayout: 0.11 ms, 12 views measured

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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ec6ea526-1966-4bf1-8c79-9c6b73dd10f9, tags={ org.sufficientlysecure.keychain.provider.TemporaryFileProvider$CleanupWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6ff8810d-7e52-4236-af08-76f26150e3ca, tags={ org.sufficientlysecure.keychain.keysync.KeyserverSyncWorker } ]
D/ProfileInstaller: Installing profile for org.sufficientlysecure.keychain
droid: focus androidx.appcompat.widget.AppCompatEditText{76318a7d id 7f090126}
droid: focus androidx.appcompat.widget.AppCompatEditText{76318a7d id 7f090126}
droid: focus androidx.appcompat.widget.AppCompatEditText{3b1bb3ab id 7f090120}
droid: focus androidx.appcompat.widget.AppCompatEditText{3b1bb3ab id 7f090120}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
