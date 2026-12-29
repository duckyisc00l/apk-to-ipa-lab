# Android-lite: Coffee

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 3189 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 292 shared return tails copied onto their paths in 258 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 82 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 3186 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 70 files from the APK added to app.jar
coverage: 99.7% (32770 of 32856 framework uses), 17 missing classes, 51 missing members
type limit: already in MobiVM's compiler
sootcheck: 3623 classes, 21247 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.Tile (4)
- android.view.RoundedCorner (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.service.voice.VoiceInteractionSession (2)
- android.content.Intent$ShortcutIconResource (1)
- android.content.res.loader.ResourcesProvider (1)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.service.voice.VoiceInteractionService (1)
- android.service.voice.VoiceInteractionSessionService (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
verify: 0 of 21247 app methods have code the JVM cannot map
autostub: 25 classes generated (40 overrides inherited from the runtime), 49 members added, 0 filled in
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
- `explore 8` -> 4 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.quicksettings.TileService.requestListeningState()
- system service android.app.StatusBarManager

## Exploring (taps on the app's screens)
- tap 'TOGGLE COFFEE' -> opened a menu or pop-up
- tap 'ADD TOGGLE TO HOME SCREEN' -> opened a menu or pop-up
- tap 'ADD TILE' -> nothing changed
- tap 'SETTINGS' -> opened PreferenceActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 20 views measured
- one-view relayout: 0.07 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 7.0 ms, worst 30.3 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.muellerma.coffee density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: getShortcutInfo(true)
D/MainActivity: onResume()
D/MainActivity: requestNotificationPermissionIfRequired()
D/ProfileInstaller: Installing profile for com.github.muellerma.coffee
D/ForegroundService: changeState(TOGGLE)
D/ForegroundService: onCreate()
D/ForegroundService: onStartCommand()
D/ForegroundService: Acquire wakelock with level 10
D/ForegroundService: No timeout set
D/ToggleTile: requestTileStateUpdate()
droid-missing: android.service.quicksettings.TileService.requestListeningState()
D/TimeoutTile: requestTileStateUpdate()
D/ForegroundService: getTimeoutAction()
droid-toast: Turned on
D/MainActivity: getShortcutInfo(false)
shortcut: pinned toggle-1798566670855 (shown as a quick action on the app icon)
droid-toast: Pinned to home
droid-missing: system service android.app.StatusBarManager
D/MainActivity: onPause()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- system service android.app.StatusBarManager (2)
- android.service.quicksettings.TileService.requestListeningState() (2)
