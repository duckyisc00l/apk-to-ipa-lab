# Android-lite: SGTPuzzles

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3978 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 737 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 737 constructors put back in 706 classes
app classes: 4092 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 43
compat: 7 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 98.6% (34999 of 35482 framework uses), 38 missing classes, 264 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.widget.TableLayout (9)
- android.view.KeyCharacterMap (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.system.Os (2)
- android.widget.TableRow (2)
- android.app.AppComponentFactory (1)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
autostub: 74 classes generated (80 overrides inherited from the runtime), 238 members added

## Linux test run (headless Android-lite)
exit 1
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "main"

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
