# Android-lite: wFlorisBoard

android.jar: /tmp/android-34.jar
assets: 225 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6217 classes
ctorfix: 65 interface-method calls fixed in 38 classes
ctorfix: 1149 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3320 shared return tails copied onto their paths in 717 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 148 with too small a max stack, 306 new arrays given a slot of their own
ctorfix: 1152 constructors put back in 1143 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 6329 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 8
compat: 33 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 91 files from the APK added to app.jar
coverage: 97.6% (9546 of 9785 framework uses), 49 missing classes, 41 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.text.BreakIterator (24)
- android.view.textservice.SuggestionsInfo (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.icu.lang.UCharacter (7)
- android.view.textservice.TextInfo (7)
- android.widget.inline.InlineContentView (7)
- android.provider.UserDictionary$Words (5)
- android.service.textservice.SpellCheckerService$Session (4)
- android.view.inputmethod.InlineSuggestionInfo (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.InlineSuggestionsRequest$Builder (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.widget.inline.InlinePresentationSpec$Builder (3)
verify: 0 of 32984 app methods have code the JVM cannot map
autostub: 67 classes generated (83 overrides inherited from the runtime), 42 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.inputmethod.InputMethodManager.getCurrentInputMethodInfo()

## Exploring (taps on the app's screens)
- tap 'Thanks for using FlorisBoard!' -> nothing changed
- tap 'guides you through the require' -> nothing changed
- tap 'FlorisBoard on your device.' -> nothing changed
- tap 'Enable FlorisBoard' -> nothing changed
- tap 'Android requires that every cu' -> nothing changed
- tap 'keyboard is separately enabled' -> nothing changed
- tap 'you can use it. Open the Syste' -> nothing changed
- tap 'Language & Input Settings, the' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 61.7 ms, worst 65.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.patrickgold.florisboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PREFS: Failure(java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/jetpref_datastore/florisboard-app-prefs.jetpref (No such file or directory))
droid-missing: android.view.inputmethod.InputMethodManager.getCurrentInputMethodInfo()
D/ProfileInstaller: Installing profile for dev.patrickgold.florisboard
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.inputmethod.InputMethodManager.getCurrentInputMethodInfo() (2)
