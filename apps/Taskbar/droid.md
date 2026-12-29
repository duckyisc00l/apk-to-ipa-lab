# Android-lite: Taskbar

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 3460 classes
ctorfix: 139 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: org.lsposed.hiddenapibypass.j is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.c is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.d is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.k is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.a is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.g is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.f is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.h is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.e is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.b is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.i is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 1043 shared return tails copied onto their paths in 579 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 110 new arrays given a slot of their own
ctorfix: 139 constructors put back in 123 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 3492 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 12 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.7% (40045 of 40177 framework uses), 16 missing classes, 79 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4136 classes, 26946 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.TileService (11)
- android.app.AppComponentFactory (6)
- android.accessibilityservice.AccessibilityService (4)
- android.service.quicksettings.Tile (4)
- android.content.Intent$ShortcutIconResource (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ActivityManager$RecentTaskInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.service.notification.NotificationListenerService (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.telephony.SignalStrength (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.Intent.resolveActivityInfo(Landroid/content/pm/PackageManager;I)Landroid/content/pm/ActivityInfo; (2)
- android.content.pm.PackageManager.checkSignatures(Ljava/lang/String;Ljava/lang/String;)I (2)
verify: 0 of 26946 app methods have code the JVM cannot map
autostub: 30 classes generated (42 overrides inherited from the runtime), 77 members added, 0 filled in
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
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Taskbar' -> nothing changed
- tap 'General settings' -> the screen changed
- tap 'Grid' -> opened a dialog
- tap 'Position on screen' -> opened a dialog
- tap 'Bottom left (horizontal)' -> opened a dialog
- tap 'Search bar visibility' -> opened a dialog
- tap 'Always show search bar' -> opened a dialog
- tap '0 apps hidden 0 top apps' -> opened SelectAppActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.07 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 1.9 ms, worst 15.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.taskbar density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/ProfileInstaller: Installing profile for com.farmerbb.taskbar
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
