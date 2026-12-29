# Android-lite: Notes

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 449 classes
ctorfix: 20 shared return tails copied onto their paths in 20 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 11 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 449 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 99.6% (1772 of 1780 framework uses), 4 missing classes, 2 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 886 classes, 4267 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (3)
- android.content.Intent$ShortcutIconResource (1)
- android.print.PrintAttributes$MediaSize (1)
- android.print.PrintManager (1)

## Missing methods and fields in classes the runtime has (uses)
- android.webkit.WebView.createPrintDocumentAdapter(Ljava/lang/String;)Landroid/print/PrintDocumentAdapter; (1)
- android.webkit.WebView.findAll(Ljava/lang/String;)I (1)

## Missing uses by package
- android.print: 5
- android.webkit: 2
- android.content: 1
verify: 0 of 4267 app methods have code the JVM cannot map
autostub: 4 classes generated (4 overrides inherited from the runtime), 2 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 17 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
