# Android-lite: Diary

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 347 classes
ctorfix: 33 shared return tails copied onto their paths in 26 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 4 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 347 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.6% (2060 of 2068 framework uses), 3 missing classes, 3 missing members
type limit: already in MobiVM's compiler
sootcheck: 784 classes, 3856 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (3)
- android.print.PrintAttributes$MediaSize (1)
- android.print.PrintManager (1)

## Missing methods and fields in classes the runtime has (uses)
- android.webkit.WebView.createPrintDocumentAdapter(Ljava/lang/String;)Landroid/print/PrintDocumentAdapter; (1)
- android.webkit.WebView.findAll(Ljava/lang/String;)I (1)
- android.webkit.WebView.getDrawingCache()Landroid/graphics/Bitmap; (1)

## Missing uses by package
- android.print: 5
- android.webkit: 3
verify: 0 of 3856 app methods have code the JVM cannot map
autostub: 3 classes generated (3 overrides inherited from the runtime), 3 members added, 0 filled in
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
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.diary density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 41 ms
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 20 ms
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 37 ms
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
