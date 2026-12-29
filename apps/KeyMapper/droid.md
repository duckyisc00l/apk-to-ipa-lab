# Android-lite: KeyMapper

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.2M
dex2jar: 1 dex files -> 10577 classes
ctorfix: 85 interface-method calls fixed in 45 classes
ctorfix: 3 super calls on indirect superinterfaces routed through a direct one in 1 classes
ctorfix: 1591 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 8100 shared return tails copied onto their paths in 1263 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 421 with too small a max stack, 394 new arrays given a slot of their own
ctorfix: 1595 constructors put back in 1557 classes
app classes: 10726 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 361
compat: 35 missing methods rewritten, 5 without helper, 1 classes absent from the rt
java resources: 151 files from the APK added to app.jar
coverage: 99.2% (62162 of 62674 framework uses), 61 missing classes, 98 missing members
type limit: already in MobiVM's compiler
Looking in android.os.Parcelable which has fields [<android.os.Parcelable: int PARCELABLE_WRITE_RETURN_VALUE>, <android.os.Parcelable: int CONTENTS_FILE_DESCRIPTOR>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityService (63)
- android.service.quicksettings.TileService (39)
- android.accessibilityservice.GestureDescription$Builder (37)
- android.service.quicksettings.Tile (34)
- android.accessibilityservice.GestureDescription$StrokeDescription (27)
- android.view.textclassifier.TextClassification (17)
- android.accessibilityservice.AccessibilityServiceInfo (16)
- android.accessibilityservice.AccessibilityService$SoftKeyboardController (10)
- android.widget.Magnifier (10)
- android.bluetooth.BluetoothDevice (8)
- android.service.notification.NotificationListenerService (8)
- android.accessibilityservice.GestureDescription (6)
- android.app.RemoteAction (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.media.MediaDrm (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.accessibilityservice.FingerprintGestureController (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 63160 app methods have code the JVM cannot map
lx: translated and assembled on Linux (10M for both iPhone and Simulator)
autostub: 78 classes generated (76 overrides inherited from the runtime), 104 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.AudioManager.getActivePlaybackConfigurations()
- android.media.AudioManager$AudioPlaybackCallback.<init>
- android.media.AudioManager.unregisterAudioPlaybackCallback()

## Exploring (taps on the app's screens)
- tap 'The accessibility service need' -> opened a dialog
- tap 'turned on for your key maps to' -> nothing changed
- tap 'Fix' -> opened a dialog
- tap 'New group' -> the screen changed; keyboard came up, typed text showed
- tap 'New constraint' -> nothing changed
- tap 'Home' -> nothing changed
- tap 'Untitled group' -> nothing changed
- tap 'New subgroup' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.8 ms, 20 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 1.8 ms, worst 15.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.sds100.keymapper density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/m20: KeyMapperApp: OnCreate
I/m20: KeyMapperApp: Init
droid-missing: android.media.AudioManager.getActivePlaybackConfigurations()
droid-missing: android.media.AudioManager$AudioPlaybackCallback.<init>
droid-missing: android.media.AudioManager.unregisterAudioPlaybackCallback()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for io.github.sds100.keymapper
bench: keyboard up for pf (input type 0x8001, action 6)
bench: keyboard up for pf (input type 0x8001, action 6)
```

## Not covered yet: Android parts the app called while running (calls)
- android.media.AudioManager.unregisterAudioPlaybackCallback() (2)
- android.media.AudioManager.getActivePlaybackConfigurations() (2)
- android.media.AudioManager$AudioPlaybackCallback.<init> (2)
- Cannot run program "su": an iPhone app can't start other programs (1)
- Cannot run program "sh": an iPhone app can't start other programs (1)
