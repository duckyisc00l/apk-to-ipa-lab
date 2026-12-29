# Android-lite: Olauncher

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1833 classes
ctorfix: 281 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 444 shared return tails copied onto their paths in 206 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 126 with too small a max stack, 79 new arrays given a slot of their own
ctorfix: 283 constructors put back in 260 classes
app classes: 1896 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 82 files from the APK added to app.jar
coverage: 99.8% (28947 of 29012 framework uses), 9 missing classes, 41 missing members
type limit: already in MobiVM's compiler
sootcheck: 2333 classes, 12306 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityService (3)
- android.content.pm.LauncherApps$PinItemRequest (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.widget.TextView.setImeHintLocales(Landroid/os/LocaleList;)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.content.pm.ComponentInfo.getIconResource()I (1)
verify: 0 of 12306 app methods have code the JVM cannot map
autostub: 14 classes generated (35 overrides inherited from the runtime), 41 members added, 0 filled in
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
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- intent android.intent.action.SHOW_ALARMS null
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap '11:25' -> nothing changed
- tap 'Tue, 29 Dec, 80%' -> nothing changed
- tap 'App' -> opened a menu or pop-up
- tap '1. Swipe up for all apps' -> nothing changed
- tap '2. Long press anywhere for set' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 19 views measured
- one-view relayout: 0.03 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 3.4 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)
- open Settings (this app's page)
- openUrl content://com.android.calendar/time

## Log (last 200 lines)
```
droid: start app.olauncher density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
headless: open Settings (this app's page)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for app.olauncher
droid-missing: intent android.intent.action.SHOW_ALARMS null
droid-missing: ContentResolver.openInputStream content://com.android.calendar
links: can't read content://com.android.calendar/time: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time
headless: open content://com.android.calendar/time
droid-toast: Long press to select app
```

## Not covered yet: Android parts the app called while running (calls)
- intent android.intent.action.SHOW_ALARMS null (2)
- ContentResolver.openInputStream content://com.android.calendar (2)
