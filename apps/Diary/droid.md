# Android-lite: Diary

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 434 classes
ctorfix: 22 shared return tails copied onto their paths in 21 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 11 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 434 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 99.7% (2126 of 2133 framework uses), 3 missing classes, 2 missing members
type limit: already in MobiVM's compiler
sootcheck: 871 classes, 4278 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (3)
- android.print.PrintAttributes$MediaSize (1)
- android.print.PrintManager (1)

## Missing methods and fields in classes the runtime has (uses)
- android.webkit.WebView.createPrintDocumentAdapter(Ljava/lang/String;)Landroid/print/PrintDocumentAdapter; (1)
- android.webkit.WebView.findAll(Ljava/lang/String;)I (1)

## Missing uses by package
- android.print: 5
- android.webkit: 2
verify: 0 of 4278 app methods have code the JVM cannot map
autostub: 3 classes generated (3 overrides inherited from the runtime), 2 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'file:///tmp/wide/Diar…' -> nothing changed
- tap 'Diary' -> nothing changed
- tap 'Android personal diary.' -> nothing changed
- tap '• Entries saved in plain text' -> nothing changed
- tap '• Browse entries' -> nothing changed
- tap '• English, Catalan, Spanish, I' -> nothing changed
- tap 'German, French, Polish, Brazil' -> nothing changed
- tap 'and simplified Chinese' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 1.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.diary density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 53 ms
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 31 ms
droid: widget org_billthefarmer_diary_DiaryWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 53 ms
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
