# Android-lite: CalculatorPP

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 3213 classes
ctorfix: 1097 shared return tails copied onto their paths in 616 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 145 new arrays given a slot of their own
ctorfix: 312 constructors put back in 306 classes
app classes: 3213 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 6 missing methods rewritten, 0 without helper, 51 classes absent from the rt
java resources: 108 files from the APK added to app.jar
coverage: 99.8% (47346 of 47460 framework uses), 8 missing classes, 71 missing members
type limit: already in MobiVM's compiler
sootcheck: 3650 classes, 21443 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.util.TimingLogger (14)
- android.app.AppComponentFactory (6)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.showContextMenu()Z (6)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.content.pm.ComponentInfo.getIconResource()I (1)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (1)
verify: 0 of 21443 app methods have code the JVM cannot map
autostub: 19 classes generated (10 overrides inherited from the runtime), 68 members added, 0 filled in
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

## Missing Android features hit
- android.util.TimingLogger.<init>
- android.util.TimingLogger.reset()
- android.util.TimingLogger.addSplit()
- android.util.TimingLogger.dumpToLog()

## Exploring (taps on the app's screens)
- tap 'Choose mode' -> nothing changed
- tap 'Simple' -> opened a dialog
- tap 'NEXT' -> the screen changed
- tap 'Choose theme' -> nothing changed
- tap 'Dark' -> opened a dialog
- tap '3.1415' -> nothing changed
- tap 'Thank you for choosing Calcula' -> nothing changed
- tap 'Calculator++ is a powerful too' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 40 views measured
- one-view relayout: 0.08 ms, 25 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 35.2 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.solovyev.android.calculator density 3.0 screen 1170x2289
droid-missing: android.util.TimingLogger.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.util.TimingLogger.reset()
droid-missing: android.util.TimingLogger.addSplit()
droid-missing: android.util.TimingLogger.dumpToLog()
droid: focus org.solovyev.android.calculator.EditorView{205d38da id 7f09005f}
droid: focus org.solovyev.android.calculator.EditorView{205d38da id 7f09005f}
droid: focus org.solovyev.android.calculator.EditorView{205d38da id 7f09005f}
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_solovyev_android_calculator_widget_CalculatorWidget-small drawn 510x510 px, 31 place(s) to tap, in 71 ms
droid: widget org_solovyev_android_calculator_widget_CalculatorWidget-medium drawn 1092x510 px, 31 place(s) to tap, in 31 ms
droid: widget org_solovyev_android_calculator_widget_CalculatorWidget-large drawn 1092x1146 px, 31 place(s) to tap, in 61 ms
```

## Not covered yet: Android parts the app called while running (calls)
- android.util.TimingLogger.reset() (2)
- android.util.TimingLogger.dumpToLog() (2)
- android.util.TimingLogger.addSplit() (2)
- android.util.TimingLogger.<init> (2)
