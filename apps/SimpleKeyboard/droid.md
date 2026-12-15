# Android-lite: SimpleKeyboard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 122 classes
ctorfix: 21 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 2 with too small a max stack
ctorfix: 21 constructors put back in 21 classes
app classes: 131 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 96.8% (2169 of 2241 framework uses), 4 missing classes, 7 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.inputmethodservice.InputMethodService (43)
- android.view.inputmethod.InputMethodInfo (10)
- android.inputmethodservice.InputMethodService$Insets (6)
- android.util.PrintWriterPrinter (5)

## Missing methods and fields in classes the runtime has (uses)
- android.view.inputmethod.InputMethodManager.shouldOfferSwitchingToNextInputMethod(Landroid/os/IBinder;)Z (2)
- android.view.View.findViewsWithText(Ljava/util/ArrayList;Ljava/lang/CharSequence;I)V (1)
- android.view.inputmethod.EditorInfo.getInitialSurroundingText(III)Landroid/view/inputmethod/SurroundingText; (1)
- android.view.inputmethod.EditorInfo.hintLocales:Landroid/os/LocaleList; (1)
- android.view.inputmethod.InputMethodManager.getEnabledInputMethodSubtypeList(Landroid/view/inputmethod/InputMethodInfo;Z)Ljava/util/List; (1)
- android.view.inputmethod.InputMethodManager.setInputMethodAndSubtype(Landroid/os/IBinder;Ljava/lang/String;Landroid/view/inputmethod/InputMethodSubtype;)V (1)
- android.view.inputmethod.InputMethodManager.switchToNextInputMethod(Landroid/os/IBinder;Z)Z (1)

## Missing uses by package
- android.inputmethodservice: 49
- android.view.inputmethod: 17
- android.util: 5
- android.view: 1
verify: 0 of 2805 app methods have code the JVM cannot map
autostub: 5 classes generated (15 overrides inherited from the runtime), 7 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Languages' -> opened SettingsActivity
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 22 views measured
- one-view relayout: 0.11 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start rkr.simplekeyboard.inputmethod density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/p2: Loading subtypes: 
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
