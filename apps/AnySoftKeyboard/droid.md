# Android-lite: AnySoftKeyboard

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 9.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3144 classes
ctorfix: 628 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 267 shared return tails copied onto their paths in 188 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 113 new arrays given a slot of their own
ctorfix: 631 constructors put back in 604 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3248 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 9
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 99.7% (37576 of 37678 framework uses), 22 missing classes, 49 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3685 classes, 14814 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (6)
- android.provider.UserDictionary$Words (5)
- android.view.inputmethod.InlineSuggestionInfo (5)
- android.service.media.MediaBrowserService (4)
- android.view.inputmethod.InlineSuggestionsRequest$Builder (3)
- android.widget.inline.InlinePresentationSpec$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.service.media.MediaBrowserService$Result (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.inputmethod.InlineSuggestion (1)
- android.view.inputmethod.InlineSuggestionsResponse (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.widget.inline.InlineContentView (1)
verify: 0 of 14814 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.7M for both iPhone and Simulator)
autostub: 28 classes generated (51 overrides inherited from the runtime), 48 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> the screen changed
- tap '<━<' -> the screen changed
- tap '2ŵω' -> the screen changed
- tap '₁₂³ⁿ' -> the screen changed
- tap '123' -> the screen changed
- tap 'Thank you for giving AnySoftKe' -> the screen changed
- tap 'As with any other Android keyb' -> the screen changed
- tap 'enable AnySoftKeyboard in Andr' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 1 in 1 s (15 views measured)
- idle main thread: longest task 3 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.10 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 4.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.menny.android.anysoftkeyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
