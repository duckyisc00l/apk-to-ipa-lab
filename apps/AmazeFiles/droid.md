# Android-lite: AmazeFiles

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7988 classes
ctorfix: 3 interface-method calls fixed in 1 classes
ctorfix: 1026 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1581 shared return tails copied onto their paths in 520 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1751 new arrays given a slot of their own
ctorfix: 1029 constructors put back in 939 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8157 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 1
compat: 21 missing methods rewritten, 6 without helper, 10 classes absent from the rt
java resources: 108 files from the APK added to app.jar
coverage: 99.8% (51091 of 51219 framework uses), 18 missing classes, 53 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8801 classes, 44494 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.service.quicksettings.Tile (4)
- android.media.MediaScannerConnection (3)
- android.net.UrlQuerySanitizer (3)
- android.os.DropBoxManager$Entry (3)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.os.DropBoxManager (2)
- android.content.Intent$ShortcutIconResource (1)
- android.drm.DrmManagerClient (1)
- android.media.MediaDrm (1)
- android.os.ParcelFormatException (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:teamamaze.xyz</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 44494 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.2M for both iPhone and Simulator)
autostub: 26 classes generated (29 overrides inherited from the runtime), 54 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Folders' -> nothing changed
- tap 'Properties' -> opened a menu or pop-up
- tap 'files' -> the screen changed
- tap 'Dec 29, 2026 | 10:54 AM' -> the screen changed
- tap 'No Files' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Home' -> the screen changed
- tap 'Amaze' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 238 views measured
- one-view relayout: 0.47 ms, 56 views measured

## Speed on the bench (taps)
- tap response: median 5.4 ms, worst 7.6 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.amaze.filemanager density 3.0 screen 1170x2289
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/ACRA: ACRA is enabled for com.amaze.filemanager, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/RecyclerView: No adapter attached; skipping layout
E/RecyclerView: No adapter attached; skipping layout
E/GlideExecutor: Request threw uncaught throwable
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
