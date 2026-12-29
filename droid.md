# Android-lite: FeatKeePassDX

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 19514 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1767 shared return tails copied onto their paths in 1352 methods
ctorfix: 11 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1895 new arrays given a slot of their own
ctorfix: 1 constructors put back in 1 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 19512 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 7
compat: 35 missing methods rewritten, 3 without helper, 12 classes absent from the rt
java resources: 603 files from the APK added to app.jar
coverage: 99.2% (85889 of 86605 framework uses), 96 missing classes, 170 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 20156 classes, 128790 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.slice.SliceItem (76)
- android.app.slice.Slice$Builder (70)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.app.assist.AssistStructure$ViewNode (12)
- android.media.RemoteControlClient (12)
- android.app.slice.SliceSpec (10)
- android.service.autofill.Dataset$Builder (10)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.service.autofill.FillResponse$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.app.slice.Slice (7)
- android.service.autofill.Presentations$Builder (7)
- android.service.autofill.AutofillService (6)
- android.service.credentials.BeginGetCredentialResponse$Builder (6)
- android.service.credentials.CredentialProviderService (6)
- android.credentials.CreateCredentialRequest$Builder (5)
- android.credentials.CredentialManager (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 128790 app methods have code the JVM cannot map
lx: translated and assembled on Linux (652K for both iPhone and Simulator)
autostub: 124 classes generated (77 overrides inherited from the runtime), 172 members added, 0 filled in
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
- full relayout: 1.0 ms, 25 views measured
- one-view relayout: 0.50 ms, 14 views measured

## Notes (system actions)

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
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 2 native libraries; 99.2% of Android uses covered
