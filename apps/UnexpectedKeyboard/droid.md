# Android-lite: UnexpectedKeyboard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 596K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 448 classes
ctorfix: 88 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 88 constructors put back in 85 classes
app classes: 470 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 10
compat: 3 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 27 files from the APK added to app.jar
coverage: 97.0% (1803 of 1858 framework uses), 4 missing classes, 4 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.inputmethodservice.InputMethodService (31)
- android.view.inputmethod.InputMethodInfo (10)
- android.util.LogPrinter (8)
- android.app.AppComponentFactory (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.inputmethod.InputMethodManager.getEnabledInputMethodSubtypeList(Landroid/view/inputmethod/InputMethodInfo;Z)Ljava/util/List; (2)
- android.view.inputmethod.EditorInfo.dump(Landroid/util/Printer;Ljava/lang/String;)V (1)
- android.view.inputmethod.InputMethodManager.switchToLastInputMethod(Landroid/os/IBinder;)Z (1)
- android.view.inputmethod.InputMethodManager.switchToNextInputMethod(Landroid/os/IBinder;Z)Z (1)

## Missing uses by package
- android.inputmethodservice: 31
- android.view.inputmethod: 15
- android.util: 8
- android.app: 1
verify: 0 of 3834 app methods have code the JVM cannot map
autostub: 5 classes generated (15 overrides inherited from the runtime), 4 members added, 0 filled in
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
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'ENABLE KEYBOARD' -> nothing changed
- tap 'SELECT KEYBOARD' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 27 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Notes (system actions)
- open Settings (this app's page)

## Log (last 200 lines)
```
droid: start juloo.keyboard2 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ProfileInstaller: Installing profile for juloo.keyboard2
headless: open Settings (this app's page)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
