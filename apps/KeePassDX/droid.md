# Android-lite: KeePassDX

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 19514 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1767 shared return tails copied onto their paths in 1352 methods
ctorfix: 11 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1895 new arrays given a slot of their own
ctorfix: 1 constructors put back in 1 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 19512 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 7
compat: 35 missing methods rewritten, 3 without helper, 12 classes absent from the rt
java resources: 603 files from the APK added to app.jar
coverage: 99.0% (85789 of 86618 framework uses), 115 missing classes, 173 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: slow org.bouncycastle.pqc.crypto.hqc.ReedSolomon void <clinit>(): 11 s
sootcheck: 20156 classes, 128790 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.slice.SliceItem (76)
- android.app.slice.Slice$Builder (70)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.app.assist.AssistStructure$ViewNode (12)
- android.media.RemoteControlClient (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.app.slice.SliceSpec (10)
- android.service.autofill.Dataset$Builder (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.location.GpsSatellite (9)
- android.service.autofill.FillResponse$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.app.AppComponentFactory (7)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 128790 app methods have code the JVM cannot map
lx: translated and assembled on Linux (652K for both iPhone and Simulator)
autostub: 144 classes generated (94 overrides inherited from the runtime), 174 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'About' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 25 views measured
- one-view relayout: 0.50 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 27.0 ms, worst 27.0 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- open https://github.com/Kunzisoft/KeePassDX/wiki/File-Manager-and-Sync

## Log (last 200 lines)
```
droid: start com.kunzisoft.keepass.libre density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/com.kunzisoft.keepass.activities.stylish.Stylish: Attaching to com.kunzisoft.keepass.libre
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
D/ProfileInstaller: Installing profile for com.kunzisoft.keepass.libre
headless: open https://github.com/Kunzisoft/KeePassDX/wiki/File-Manager-and-Sync
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
