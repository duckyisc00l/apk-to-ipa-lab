# Android-lite: PermissionManagerX

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 2236 classes
ctorfix: 48 interface-method calls fixed in 27 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 359 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 372 shared return tails copied onto their paths in 209 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 151 with too small a max stack, 150 new arrays given a slot of their own
ctorfix: 361 constructors put back in 334 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 2310 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 6
compat: 26 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 99.7% (35138 of 35230 framework uses), 10 missing classes, 66 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2954 classes, 16986 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.content.pm.PermissionGroupInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.media.MediaDrm (2)
- android.view.RoundedCorner (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.webkit.SafeBrowsingResponse (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.os.Debug.dumpHprofData(Ljava/lang/String;)V (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.widget.TextView.setImeHintLocales(Landroid/os/LocaleList;)V (2)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 16986 app methods have code the JVM cannot map
lx: translated and assembled on Linux (476K for both iPhone and Simulator)
autostub: 15 classes generated (29 overrides inherited from the runtime), 64 members added, 0 filled in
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
- `explore 8` -> 4 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.graphics.drawable.GradientDrawable.setPadding()
- android.graphics.drawable.LayerDrawable.setPadding()

## Exploring (taps on the app's screens)
- tap '1/7' -> opened PackageActivityM
- tap 'Open' -> the screen changed
- tap 'Settings' -> opened SettingsActivityM
- tap 'Search' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 117 views measured
- one-view relayout: 0.16 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 14.9 ms, worst 21.2 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.mirfatif.permissionmanagerx density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/DaemonHandler: Privileged daemon is not running
W/DaemonStarter: connectOrStartDaemon(): Root / ABD access unavailable
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
E/AppOpsParser: buildAppOpsList(): com.mirfatif.err.HiddenAPIsException: 'int android.app.AppOpsManager.getNumOps()'
E/PackageParser: buildRequiredData(): com.mirfatif.err.HiddenAPIsException: FLAG_PERMISSION_SYSTEM_FIXED
droid-toast: Cannot read AppOps without root / ADB
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.mirfatif.permissionmanagerx
droid-missing: android.graphics.drawable.GradientDrawable.setPadding()
droid-missing: android.graphics.drawable.LayerDrawable.setPadding()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6b44435b id 7f09022d}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6b44435b id 7f09022d}
```

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.drawable.LayerDrawable.setPadding() (2)
- android.graphics.drawable.GradientDrawable.setPadding() (2)
