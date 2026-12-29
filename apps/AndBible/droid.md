# Android-lite: AndBible

android.jar: /tmp/android-34.jar
assets: 130 files in the APK, 0 under names that start with a dot
own APK kept for native code: 14M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 13781 classes
ctorfix: 3 interface-method calls fixed in 3 classes
ctorfix: 2492 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 11970 shared return tails copied onto their paths in 2172 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 852 new arrays given a slot of their own
ctorfix: 2495 constructors put back in 2451 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 13965 (dropped 6 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 3; native methods with no stand-in: 8
compat: 23 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 99.6% (63834 of 64084 framework uses), 45 missing classes, 101 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 14609 classes, 71183 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.view.textclassifier.TextClassification (7)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.ApplicationExitInfo (4)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.security.KeyChain (4)
- android.view.ActionMode$Callback2 (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.ActivityManager$RecentTaskInfo (2)
- android.app.PictureInPictureUiState (2)
- android.database.AbstractWindowedCursor (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:read.andbible.org</string></array>
</dict></plist>
```
verify: 0 of 71142 app methods have code the JVM cannot map
lx: translated and assembled on Linux (2.6M for both iPhone and Simulator)
autostub: 65 classes generated (84 overrides inherited from the runtime), 101 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'AndBible: Bible Study' -> nothing changed
- tap 'There are no documents in your' -> nothing changed
- tap 'Advanced' -> the screen changed
- tap 'Easy' -> the screen changed
- tap 'Browse the online catalog' -> nothing changed
- tap 'cross-references for getting s' -> nothing changed
- tap 'Version 6.0.1297#addfb75b34 fd' -> nothing changed
- tap '13:13:20)' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 31.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
I/Base-StartupActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false}]
I/Base-StartupActivity: onPause: net.bible.android.activity.StartupActivity@3ad394e6
I/Base-StartupActivity: Saving saved state from Bundle[{doNotMarkPaused=false, wasPaused=true, returningFromCalculator=false}]
I/Base-StartupActivity: onStop
I/Base-StartupActivity: StartupActivity.onCreate
I/Base-StartupActivity: applyTheme: nightMode = false
I/Base-StartupActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Base-StartupActivity: onCreate: loading state: Bundle[{doNotMarkPaused=false, wasPaused=false, returningFromCalculator=false, androidx.lifecycle.BundlableSavedStateRegistry.key=Bundle[{androidx.lifecycle.internal.SavedStateHandlesProvider=Bundle[{}], android:support:lifecycle=Bundle[{}], SaveableStateRegistry:-1=Bundle[{}]}]}]
I/Base-StartupActivity: onStart
I/Base-StartupActivity: onResume wasPaused:false returningFromCalculator:false
I/Base-StartupActivity: onDestroy
I/Base-StartupActivity: checkWebView: WebView version com.android.webview 130.0.6723.58
I/DbContainer: backupDatabaseIfNeeded
D/DocFacade: Getting bibles
D/DocFacade: Got bibles, Num=0

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setViewOutlinePreferredRadius() (1)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
- Cannot run program "logcat": an iPhone app can't start other programs (1)
