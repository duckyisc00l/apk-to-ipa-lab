# Android-lite: fKakuro

android.jar: /tmp/android-34.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 224K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 614 classes
ctorfix: 95 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 106 shared return tails copied onto their paths in 54 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 67 with too small a max stack, 56 new arrays given a slot of their own
ctorfix: 97 constructors put back in 94 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 632 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 48
compat: 6 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 44 files from the APK added to app.jar
coverage: 98.1% (3480 of 3546 framework uses), 16 missing classes, 18 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.SurfaceControl$Builder (7)
- android.view.SurfaceControl$Transaction (7)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.view.textservice.TextServicesManager (3)
- android.app.Presentation (2)
- android.hardware.SyncFence (2)
- android.text.style.TtsSpan$Builder (2)
- android.view.AttachedSurfaceControl (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.hardware.HardwareBuffer (1)
- android.text.DynamicLayout (1)
- android.view.RoundedCorner (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (4)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 4733 app methods have code the JVM cannot map
autostub: 19 classes generated (17 overrides inherited from the runtime), 21 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1 in a8 1170x2289, 64 or more colours on screen

## Missing Android features hit
- system service textservices
- android.view.WindowInsets.getRoundedCorner()
- android.view.View.requestUnbufferedDispatch()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.sidhant.kakuro density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service textservices
W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
W/AccessibilityBridge: can't access childNodeIdsField with reflection
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid-missing: android.view.WindowInsets.getRoundedCorner()
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
D/ProfileInstaller: Installing profile for com.sidhant.kakuro
droid: SurfaceView surface held 1992 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.view.View.requestUnbufferedDispatch()
```

## Not covered yet: Android parts the app called while running (calls)
- system service textservices (2)
- android.view.WindowInsets.getRoundedCorner() (2)
- android.view.View.requestUnbufferedDispatch() (2)
