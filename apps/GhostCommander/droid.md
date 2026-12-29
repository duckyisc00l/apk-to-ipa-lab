# Android-lite: GhostCommander

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5461 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1080 shared return tails copied onto their paths in 630 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1261 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5461 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; threads given Android's stack size: 1
compat: 6 missing methods rewritten, 1 without helper, 26 classes absent from the rt
java resources: 14 files from the APK added to app.jar
coverage: 99.4% (12675 of 12756 framework uses), 11 missing classes, 19 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5898 classes, 36415 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.ExifInterface (16)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.media.MediaScannerConnection (5)
- android.graphics.pdf.PdfRenderer$Page (4)
- android.graphics.pdf.PdfRenderer (3)
- android.content.Intent$ShortcutIconResource (2)
- android.content.pm.ApplicationInfo$DisplayNameComparator (2)
- android.content.pm.PathPermission (2)
- android.net.UrlQuerySanitizer (2)
- android.os.FileUtils (1)
- android.os.ProxyFileDescriptorCallback (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.pm.PackageInfo.providers:[Landroid/content/pm/ProviderInfo; (5)
- android.content.pm.PackageInfo.services:[Landroid/content/pm/ServiceInfo; (5)
- android.content.pm.PackageInfo.gids:[I (4)
- android.content.pm.PackageInfo.permissions:[Landroid/content/pm/PermissionInfo; (3)
- android.content.pm.ProviderInfo.pathPermissions:[Landroid/content/pm/PathPermission; (2)
- android.content.pm.ProviderInfo.uriPermissionPatterns:[Landroid/os/PatternMatcher; (2)
- android.media.ThumbnailUtils.createVideoThumbnail(Ljava/lang/String;I)Landroid/graphics/Bitmap; (2)
- android.os.ParcelFileDescriptor.closeWithError(Ljava/lang/String;)V (2)
- android.content.pm.ResolveInfo.preferredOrder:I (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 36415 app methods have code the JVM cannot map
autostub: 14 classes generated (4 overrides inherited from the runtime), 19 members added, 0 filled in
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
- android.net.UrlQuerySanitizer.<init>
- android.net.UrlQuerySanitizer.unescape()

## Exploring (taps on the app's screens)
- tap 'Favorites' -> opened a dialog
- tap 'Internal storage' -> the screen changed
- tap '..' -> the screen changed
- tap 'external' -> the screen changed
- tap 'DCIM' -> the screen changed
- tap 'Default location' -> the screen changed
- tap 'Dec 29 17:41' -> the screen changed
- tap '❔ HELP' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 56 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 7.8 ms, worst 20.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ghostsq.commander density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.net.UrlQuerySanitizer.<init>
droid-missing: android.net.UrlQuerySanitizer.unescape()
D/GhostCommanderActivity: Started 1.64.2b6
E/GhostCommanderActivity: onCreateDialog() is called when the activity is down
E/Dialogs: null
java.lang.NullPointerException: Cannot invoke "android.widget.TextView.setMovementMethod(android.text.method.MovementMethod)" because "<local12>" is null
	at com.ghostsq.commander.Dialogs.prepareDialog(Unknown Source)
	at com.ghostsq.commander.FileCommander.onPrepareDialog(Unknown Source)
	at android.app.Activity.onPrepareDialog(Activity.java:459)
	at android.app.Activity.showDialog(Activity.java:461)
	at android.app.Activity.showDialog(Activity.java:460)
	at com.ghostsq.commander.Dialogs.showDialog(Unknown Source)
	at com.ghostsq.commander.FileCommander.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)

## Not covered yet: Android parts the app called while running (calls)
- android.net.UrlQuerySanitizer.unescape() (2)
- android.net.UrlQuerySanitizer.<init> (2)
