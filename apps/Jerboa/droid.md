# Android-lite: Jerboa

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 10966 classes
ctorfix: 72 interface-method calls fixed in 40 classes
ctorfix: 3152 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6658 shared return tails copied onto their paths in 1342 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 340 with too small a max stack, 708 new arrays given a slot of their own
ctorfix: 3157 constructors put back in 3130 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 11105 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 44 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 113 files from the APK added to app.jar
coverage: 98.9% (25959 of 26237 framework uses), 51 missing classes, 76 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 11749 classes, 54601 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.graphics.BitmapRegionDecoder (9)
- android.app.RemoteAction (8)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.app.ApplicationExitInfo (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.MediaDrm (3)
- android.text.Annotation (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
verify: 0 of 54601 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 80 classes generated (85 overrides inherited from the runtime), 85 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'SOLUTION' -> opened a dialog
- tap 'Actually Existing Socialism' -> the screen changed
- tap '831 users / month' -> nothing changed
- tap '🇨🇺Spiral🇨🇺' -> the screen changed
- tap 'About' -> the screen changed
- tap 'Posts' -> the screen changed
- tap 'Cuba has no "dictators for life."' -> the screen changed
- tap 'Memes' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 34 views measured
- one-view relayout: 0.09 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 3.8 ms, worst 25.4 ms over 8 taps
- frame rate after taps: 58.9 fps (13 of 720 frames dropped)

## Notes (system actions)
- open https://github.com/woheller69/FreeDroidWarn?tab=readme-ov-file#solutions

## Log (last 200 lines)
```
droid: start com.jerboa density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/jerboa: got to home screen
D/PostsViewModel: Fetching posts
D/PostsViewModel: Appending posts
D/jerboa: Getting RELEASES.md from assets...
D/setLemmyInstance: Setting lemmy instance to https://lemmy.ml
D/LemmyAPI: REQUEST: https://lemmy.ml/api/v3/post/list?type_=Local&sort=Active
METHOD: GET
COMMON HEADERS
-> Accept: application/json
-> User-Agent: Jerboa
CONTENT HEADERS
-> Content-Length: 0
BODY Content-Type: null
BODY START

BODY END

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
