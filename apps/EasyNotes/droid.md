# Android-lite: EasyNotes

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.7M
dex2jar: 1 dex files -> 4538 classes
ctorfix: 69 interface-method calls fixed in 37 classes
ctorfix: 740 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1809 shared return tails copied onto their paths in 501 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 192 with too small a max stack, 183 new arrays given a slot of their own
ctorfix: 744 constructors put back in 728 classes
app classes: 4639 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 18 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 99.1% (16939 of 17085 framework uses), 30 missing classes, 59 missing members
type limit: already in MobiVM's compiler
sootcheck: 5283 classes, 25683 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.media.MediaDrm (3)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.database.AbstractWindowedCursor (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.app.ApplicationExitInfo (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.GraphemeClusterSegmentFinder (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
verify: 0 of 25683 app methods have code the JVM cannot map
lx: translated and assembled on Linux (468K for both iPhone and Simulator)
autostub: 43 classes generated (44 overrides inherited from the runtime), 66 members added, 0 filled in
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
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'No created notes.' -> nothing changed
- tap 'Search' -> nothing changed; keyboard came up, typed text showed
- tap 'No notes found.' -> nothing changed
- tap 'New Note' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 10.9 ms, worst 36.6 ms over 4 taps
- frame rate after taps: 59.7 fps (2 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kin.easynotes density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget com_kin_easynotes_widget_NotesWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 48 ms
droid: widget com_kin_easynotes_widget_NotesWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 15 ms
droid: widget com_kin_easynotes_widget_NotesWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget com_kin_easynotes_widget_AddNoteReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget com_kin_easynotes_widget_AddNoteReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget com_kin_easynotes_widget_AddNoteReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
D/ProfileInstaller: Installing profile for com.kin.easynotes
bench: keyboard up for G0.x (input type 0x8001, action 3)
bench: keyboard up for G0.x (input type 0x8001, action 3)
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setViewOutlinePreferredRadius() (2)
- android.os.PowerManager.isLowPowerStandbyEnabled() (2)
- android.os.PowerManager.isDeviceLightIdleMode() (2)
