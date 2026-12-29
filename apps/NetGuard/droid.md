# Android-lite: NetGuard

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.8M
dex2jar: 1 dex files -> 1940 classes
ctorfix: 620 shared return tails copied onto their paths in 332 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 90 new arrays given a slot of their own
ctorfix: 173 constructors put back in 169 classes
app classes: 1935 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 54 files from the APK added to app.jar
coverage: 99.4% (26332 of 26496 framework uses), 11 missing classes, 54 missing members
type limit: already in MobiVM's compiler
sootcheck: 2579 classes, 16043 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyMapper (57)
- android.net.VpnService$Builder (13)
- android.view.inspector.PropertyReader (12)
- android.net.VpnService (7)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.service.quicksettings.Tile (3)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.net.wifi.WifiConfiguration (1)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.ContentResolver.getStreamTypes(Landroid/net/Uri;Ljava/lang/String;)[Ljava/lang/String; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.app.Activity.isLaunchedFromBubble()Z (1)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 16043 app methods have code the JVM cannot map
lx: translated and assembled on Linux (572K for both iPhone and Simulator)
autostub: 20 classes generated (22 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.net.VpnService.<init>

## Exploring (taps on the app's screens)
- tap 'OK' -> opened a dialog
- tap 'Search for app' -> opened a dialog
- tap 'Filter apps' -> opened a dialog
- tap 'Sort apps' -> opened a dialog
- tap 'Collapse' -> opened a dialog
- tap 'NetGuard' -> opened a dialog
- tap 'I DISAGREE' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 63 views measured
- one-view relayout: 0.04 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 4.1 ms, worst 30.9 ms over 7 taps
- frame rate after taps: 59.6 fps (4 of 630 frames dropped)

## Notes (system actions)
- StoreKit observer added
- StoreKit restore

## Log (last 200 lines)
```
droid: start eu.faircode.netguard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/NetGuard.App: Create version=2.337/2026080101
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/NetGuard.Main: Create version=2.337/2026080101
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NetGuard.Receiver: Upgrading from version -1 to 2026080101
I/NetGuard.Receiver: Initializing sdk=34
droid-missing: android.net.VpnService.<init>
I/NetGuard.Service: Create version=2.337/2026080101
I/NetGuard.Service: Created context=281130647121792
I/NetGuard.Service: Starting listening to network changes
I/NetGuard.Service: Received Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) }
D/NetGuard.Util: Command=stop (ServiceSinkhole$Command)
Reason=UI (String)
Temporary=false (Boolean)


## Not covered yet: Android parts the app called while running (calls)
- android.net.VpnService.<init> (2)
