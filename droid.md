# Android-lite: lCatima

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4277 classes
ctorfix: 850 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1300 shared return tails copied onto their paths in 530 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 510 new arrays given a slot of their own
ctorfix: 854 constructors put back in 796 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4406 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.6% (48909 of 49106 framework uses), 33 missing classes, 89 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4843 classes, 26810 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.controls.Control$StatefulBuilder (10)
- android.service.controls.Control$StatelessBuilder (7)
- android.bluetooth.BluetoothSocket (6)
- android.graphics.pdf.PdfRenderer (5)
- android.view.RoundedCorner (5)
- android.bluetooth.BluetoothDevice (4)
- android.graphics.pdf.PdfRenderer$Page (4)
- android.app.PictureInPictureUiState (3)
- android.bluetooth.BluetoothServerSocket (3)
- android.os.DropBoxManager$Entry (3)
- android.text.style.TtsSpan$Builder (3)
- android.view.ScrollCaptureSession (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.drm.DrmManagerClient (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm (2)
- android.os.DropBoxManager (2)
- android.view.ScrollCaptureTarget (2)
verify: 0 of 26810 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 47 classes generated (64 overrides inherited from the runtime), 86 members added, 0 filled in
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 18 views measured
- one-view relayout: 0.20 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: language de (572 texts; phone: [de-DE])
droid: locale de_DE
droid: start me.hackerchick.catima density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for me.hackerchick.catima, initializing...
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException: / by zero
D/ProfileInstaller: Installing profile for me.hackerchick.catima
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (1 files),armeabi-v7a (1 files),x86 (1 files),x86_64 (1 files)
download sha1 b77c6d11a5eebfd2fe319cbd2ed3fa3ba2a5e01d, sha256 51fc905c91fcd9ffa17ded84925355e9f2e79cf077f95890cb5055d5539ab3f5
signer Owner: CN=Sylvia van Os
signer SHA1: 2A:22:04:EA:B1:4E:F5:86:27:5C:74:9F:DF:3F:7B:82:D9:84:87:9E
signer SHA256: D4:05:CD:69:ED:E4:C2:20:74:C3:28:FB:82:56:89:A8:4A:B3:FC:A4:B3:FD:F0:B6:CC:13:33:AF:62:C6:7E:B3
