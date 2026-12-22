# Android-lite: Eternity

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.1M
dex2jar: 2 dex files -> 12150 classes
ctorfix: 2295 shared return tails copied onto their paths in 1326 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 273 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 12150 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 23
compat: 14 missing methods rewritten, 4 without helper, 3 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.7% (89788 of 90073 framework uses), 45 missing classes, 98 missing members
type limit: already in MobiVM's compiler
sootcheck: 12794 classes, 68772 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (19)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.media.MediaDrm (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaMuxer (8)
- android.renderscript.Allocation (8)
- android.app.AppComponentFactory (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.renderscript.RenderScript (5)
- android.app.ApplicationExitInfo (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.media.MediaDrm$KeyRequest (3)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:www.google.com</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 68772 app methods have code the JVM cannot map
lx: translated and assembled on Linux (432K for both iPhone and Simulator)
autostub: 72 classes generated (65 overrides inherited from the runtime), 99 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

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
- ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy
- ContentResolver.openAssetFileDescriptor android.resource
- BitmapShader

## Exploring (taps on the app's screens)
- tap 'Search' -> opened SearchActivity
- tap 'Sort' -> opened a dialog
- tap 'Eternity' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'New' -> the screen changed
- tap 'Local' -> the screen changed
- tap 'Active' -> the screen changed
- tap 'All' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 84 views measured
- one-view relayout: 0.31 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 12.4 ms, worst 58.2 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.toldi.infinityforlemmy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/Glide: Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/RetrofitHolder: Access token changed
W/DefaultTrackSelector: Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.
droid-missing: ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy
droid-missing: ContentResolver.openAssetFileDescriptor android.resource
droid-missing: BitmapShader
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2f71f5ae-5a77-4711-8c9a-32aa917a5ac1, tags={ eu.toldi.infinityforlemmy.PullNotificationWorker } ]
I/ViewTarget: Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus androidx.appcompat.widget.AppCompatEditText{24534cb0 id 7f0a07b0}
droid: focus androidx.appcompat.widget.AppCompatEditText{24534cb0 id 7f0a07b0}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Glide: Load failed for https://lemmy.zip/pictrs/image/5a6eb8fc-293e-41e4-bde5-6f29e9e8c489.avif with size [-2147483648x-2147483648]

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy (2)
- ContentResolver.openAssetFileDescriptor android.resource (2)
- BitmapShader (2)
