# Android-lite: Notepad

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 460K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4693 classes
ctorfix: 870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2807 shared return tails copied onto their paths in 1079 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 185 new arrays given a slot of their own
ctorfix: 870 constructors put back in 835 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 4820 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 96 files from the APK added to app.jar
coverage: 99.1% (17852 of 18008 framework uses), 35 missing classes, 66 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5464 classes, 28907 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.print.pdf.PrintedPdfDocument (4)
- android.graphics.pdf.PdfDocument (3)
- android.print.PrintDocumentAdapter$LayoutResultCallback (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.print.PrintDocumentInfo$Builder (3)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.print.PageRange (2)
- android.print.PrintDocumentAdapter (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.app.AppComponentFactory (1)
- android.graphics.pdf.PdfDocument$Page (1)
- android.os.NetworkOnMainThreadException (1)
- android.print.PrintManager (1)
verify: 0 of 28907 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 53 classes generated (47 overrides inherited from the runtime), 73 members added, 0 filled in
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
- `explore 8` -> 4 taps, 4 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- system service print

## Exploring (taps on the app's screens)
- tap 'No notes found' -> opened a dialog
- tap 'Notepad' -> opened a dialog
- tap 'Welcome to Notepad!' -> opened a dialog
- tap 'To create a note, click the Ne' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 15 views measured
- one-view relayout: 0.54 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 4.5 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.notepad density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service print
D/ProfileInstaller: Installing profile for com.farmerbb.notepad
```

## Not covered yet: Android parts the app called while running (calls)
- system service print (2)
