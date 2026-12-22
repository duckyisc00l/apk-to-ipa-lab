# Android-lite: HeliBoard

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 215 files in the APK, 0 under names that start with a dot
own APK kept for native code: 18M
dex2jar: 1 dex files -> 4195 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 749 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 3054 shared return tails copied onto their paths in 597 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 202 new arrays given a slot of their own
ctorfix: 749 constructors put back in 739 classes
app classes: 4287 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 39
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 77 files from the APK added to app.jar
coverage: 98.8% (17863 of 18087 framework uses), 46 missing classes, 53 missing members
type limit: already in MobiVM's compiler
sootcheck: 4931 classes, 25066 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textservice.SuggestionsInfo (16)
- android.provider.UserDictionary$Words (11)
- android.view.textservice.TextInfo (11)
- android.widget.Magnifier (10)
- android.view.textservice.SentenceSuggestionsInfo (9)
- android.app.RemoteAction (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.inputmethod.InlineSuggestionsRequest$Builder (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.widget.inline.InlinePresentationSpec$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.content.ContentResolver$MimeTypeInfo (2)
- android.graphics.text.PositionedGlyphs (2)
verify: 0 of 25066 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.9M for both iPhone and Simulator)
autostub: 58 classes generated (56 overrides inherited from the runtime), 54 members added, 0 filled in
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
- tap 'HeliBoard Settings' -> nothing changed
- tap 'Languages & Layouts' -> nothing changed
- tap 'English (US)' -> nothing changed
- tap 'Preferences' -> nothing changed
- tap 'Appearance' -> nothing changed
- tap 'Toolbar' -> nothing changed
- tap 'Text correction' -> nothing changed
- tap 'Secondary layouts' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 13.6 ms, worst 15.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start helium314.keyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeviceProtectedUtils: Device encrypted storage is empty, copying values from credential encrypted storage
I/FoldableUtils: foldable
W/Settings: onSharedPreferenceChanged called before loadSettings.
I/startup: Starting helium314.keyboard version 4.2 (4201) on Android 14 (SDK 34)
I/InputAttributes: InputType.TYPE_NULL is specified
I/Settings: loadSettings
W/JniUtils: Could not load system glide typing library jni_latinimegoogle: no jni_latinimegoogle in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
W/JniUtils: Could not load native library jni_latinime
java.lang.UnsatisfiedLinkError: no jni_latinime in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at helium314.keyboard.latin.utils.JniUtils.<clinit>(Unknown Source)
	at helium314.keyboard.latin.settings.SettingsValues.<init>(Unknown Source)
	at helium314.keyboard.latin.settings.Settings.loadSettings(Unknown Source)
	at helium314.keyboard.settings.SettingsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
