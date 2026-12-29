# Android-lite: SimpleKeyboard

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 122 classes
ctorfix: 21 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 14 shared return tails copied onto their paths in 4 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 2 with too small a max stack, 5 new arrays given a slot of their own
ctorfix: 21 constructors put back in 21 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 131 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 100.0% (2230 of 2231 framework uses), 0 missing classes, 1 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 568 classes, 2805 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)
- android.inputmethodservice.InputMethodService.dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V (1)

## Missing uses by package
- android.inputmethodservice: 1
verify: 0 of 2805 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 1 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 1000` -> ok
- `shot 01-keyboard` -> saved 01-keyboard.png
- `dump 01-keyboard` -> saved 01-keyboard.tree.txt
- `tapdrawn H` -> ok
- `field H` -> PASS
- `shot 02-after-h` -> saved 02-after-h.png
- `dump 02-after-h` -> saved 02-after-h.tree.txt
- `tapdrawn i` -> ok
- `field Hi` -> PASS
- `newfield 4` -> ok (keyboard 723 px tall)
- `shot 03-number-field` -> saved 03-number-field.png
- `dump 03-number-field` -> saved 03-number-field.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 16 views measured
- one-view relayout: 0.04 ms, 14 views measured

## Notes (system actions)
- vibrate 15
- vibrate 15

## Log (last 200 lines)
```
droid: start rkr.simplekeyboard.inputmethod density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/p2: Loading subtypes: 
W/l: No editor info for this field. Bug?
droid: keyboard rkr.simplekeyboard.inputmethod.latin.LatinIME started
I/LatinIME: Starting input. Cursor position = 0,0 Restarting = false
I/LatinIME: Update Selection. Cursor position = 0,0
bench: keyboard height 723 px
I/LatinIME: Update Selection. Cursor position = 1,1
I/LatinIME: Update Selection. Cursor position = 2,2
I/RichInputConnection: Clearing text caches.
I/LatinIME: Starting input. Cursor position = 0,0 Restarting = false
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
E/r0: The key is too wide to fit in the keyboard (78.15552 px). The width was reduced to fit.
I/LatinIME: Update Selection. Cursor position = 0,0
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
