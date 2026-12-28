# Android-lite: fShorey

android.jar: /tmp/android-34.jar
assets: 18 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1016K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1490 classes
ctorfix: 607 shared return tails copied onto their paths in 309 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 81 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1490 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 37
compat: 6 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.1% (4730 of 4774 framework uses), 5 missing classes, 15 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Presentation (18)
- android.app.AppComponentFactory (6)
- android.text.style.TtsSpan$Builder (2)
- android.hardware.HardwareBuffer (1)
- android.text.DynamicLayout (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon; (1)
- android.graphics.drawable.Icon.getResPackage()Ljava/lang/String; (1)
- android.graphics.drawable.Icon.getUri()Landroid/net/Uri; (1)
- android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon; (1)
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer; (1)
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V (1)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (1)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V (1)
- android.widget.FrameLayout.checkInputConnectionProxy(Landroid/view/View;)Z (1)
- android.widget.FrameLayout.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.widget.FrameLayout.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V (1)
- android.widget.FrameLayout.requestUnbufferedDispatch(Landroid/view/MotionEvent;)V (1)
verify: 0 of 12464 app methods have code the JVM cannot map
autostub: 5 classes generated (11 overrides inherited from the runtime), 14 members added, 0 filled in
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
native frames: 1 in i 1170x2289, 64 or more colours on screen

## Missing Android features hit
- android.view.View.requestUnbufferedDispatch()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.elementlo.spark_list density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/PathProviderPlugin: Don't use TaskQueues.
W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
W/AccessibilityBridge: can't access childNodeIdsField with reflection
W/FlutterActivityAndFragmentDelegate: A splash screen was provided to Flutter, but this is deprecated. See flutter.dev/go/android-splash-migration for migration steps.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView surface held 1977 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.view.View.requestUnbufferedDispatch()
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.requestUnbufferedDispatch() (2)
