# Android-lite: AdAway

android.jar: /tmp/android-34.jar
assets: 6 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.1M
dex2jar: 1 dex files -> 6047 classes
ctorfix: 3 interface-method calls fixed in 3 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1558 shared return tails copied onto their paths in 893 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 364 with too small a max stack, 108 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
app classes: 6043 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 3
compat: 23 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.7% (38287 of 38421 framework uses), 14 missing classes, 68 missing members
type limit: already in MobiVM's compiler
sootcheck: 6687 classes, 41109 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.FrameMetrics (16)
- android.net.VpnService$Builder (14)
- android.net.VpnService (6)
- android.app.ApplicationExitInfo (5)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.service.quicksettings.Tile (2)
- android.service.quicksettings.TileService (2)
- android.app.ActivityManager$ProcessErrorStateInfo (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.security.KeyChain (1)
- android.view.PixelCopy (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
- android.view.Window.removeOnFrameMetricsAvailableListener(Landroid/view/Window$OnFrameMetricsAvailableListener;)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
verify: 0 of 41109 app methods have code the JVM cannot map
lx: assembling on Linux failed (the Mac tries again):   add x31, x31, lx1_dp26f77@PAGEOFF                 ^ 
lx-error: lx.s:31720:9: error: Could not find incbin file 'lx1.text.bin.37'
lx-error: lx.s:31721:9: error: Could not find incbin file 'lx1.text.bin.38'
lx-error: lx.s:31722:9: error: Could not find incbin file 'lx1.text.bin.39'
lx-error: lx.s:31723:9: error: Could not find incbin file 'lx1.text.bin.40'
lx-lib: libc++_shared.so: code 966 KB, data 71 KB, 3747 pointers, 2281 exports, ADRP re-aimed 2463, canary loads 0, thread pointer stubs 509, unwind table fixes 1
lx-lib:   note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
lx-lib: libcrypto.so: code 2367 KB, data 188 KB, 10127 pointers, 4398 exports, ADRP re-aimed 2639, canary loads 0, thread pointer stubs 0, unwind table fixes 0
lx-lib:   note: x18 (cleared by Apple's kernel): 469 instructions moved to stubs that keep it per thread; 24 left as they were (pc-relative outside the library); 27 left as they were (newer Arm extension, never run on Apple chips); 39 left as they were (SVE/SME, never run on Apple chips); 36 left as they we
lx-lib:   note: 25 data labels inside pointers, set from the data start
lx-lib: libsentry.so: code 1141 KB, data 53 KB, 4302 pointers, 216 exports, ADRP re-aimed 2751, canary loads 0, thread pointer stubs 754, unwind table fixes 1
lx-lib:   note: x18 (cleared by Apple's kernel): 3 instructions moved to stubs that keep it per thread
lx-lib: libsentry-android.so: code 12 KB, data 1 KB, 57 pointers, 11 exports, ADRP re-aimed 57, canary loads 0, thread pointer stubs 2, unwind table fixes 0
lx-lib: libssl.so: code 503 KB, data 56 KB, 2748 pointers, 495 exports, ADRP re-aimed 913, canary loads 0, thread pointer stubs 0, unwind table fixes 0
autostub: 21 classes generated (26 overrides inherited from the runtime), 72 members added, 0 filled in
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

## Exploring (taps on the app's screens)
- tap 'you like:' -> nothing changed
- tap 'Root based' -> nothing changed
- tap 'Run in' -> nothing changed
- tap 'background' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 66 views measured
- one-view relayout: 1.08 ms, 55 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.1 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.adaway density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/Sentry: io.sentry.auto-init read: false
I/Sentry: Retrieving auto-init from AndroidManifest.xml
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=88df5541-b8f1-475c-9486-d23d2e57a480, tags={ org.adaway.model.update.ApkUpdateService$ApkUpdateWorker } ]
D/ProfileInstaller: Installing profile for org.adaway
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
