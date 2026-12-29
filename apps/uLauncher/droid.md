# Android-lite: uLauncher

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 3788 classes
ctorfix: 332 shared return tails copied onto their paths in 307 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 76 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 3788 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 99.7% (37827 of 37930 framework uses), 15 missing classes, 58 missing members
type limit: already in MobiVM's compiler
sootcheck: 4225 classes, 24867 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.content.pm.LauncherApps$PinItemRequest (5)
- android.accessibilityservice.AccessibilityService (4)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.icu.text.Normalizer2 (2)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.appwidget.AppWidgetProviderInfo.getProfile()Landroid/os/UserHandle; (5)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.appwidget.AppWidgetProviderInfo.loadPreviewImage(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
verify: 0 of 24867 app methods have code the JVM cannot map
autostub: 26 classes generated (39 overrides inherited from the runtime), 56 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.WindowManager$LayoutParams.setBlurBehindRadius()

## Exploring (taps on the app's screens)
- tap 'Navigate next' -> the screen changed
- tap 'Concept' -> nothing changed
- tap '0.2.13' -> nothing changed
- tap 'Version' -> nothing changed
- tap 'Usage' -> nothing changed
- tap 'μLauncher is designed to be' -> nothing changed
- tap 'minimal, efficient and free' -> nothing changed
- tap 'of distraction.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 23 views measured
- one-view relayout: 0.30 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 14.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.jrpie.android.launcher density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Preferences ? -> 1: Unknown preference version, trying to restore preferences from old version.
I/Preferences ? -> 1: No old preferences found. Probably this is a fresh installation.
I/Launcher - Preferences: migration of preferences  complete (-1 -> 101).
I/Launcher - Preferences: Resetting preferences
I/Launcher - Preferences: Hiding AppInfo(packageName=de.jrpie.android.launcher, activityName=de.jrpie.android.launcher.ui.HomeActivity, user=0)
W/Launcher: using icon pack DefaultIconPack
I/Launcher: 1 apps loaded (1ms)
I/WidgetContainer: updating ui.HomeActivity
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.view.WindowManager$LayoutParams.setBlurBehindRadius()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.jrpie.android.launcher
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.WindowManager$LayoutParams.setBlurBehindRadius() (2)
