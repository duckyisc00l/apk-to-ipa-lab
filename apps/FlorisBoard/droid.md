# Android-lite: FlorisBoard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 225 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6217 classes
ctorfix: 65 interface-method calls fixed in 38 classes
ctorfix: 1149 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 148 with too small a max stack
ctorfix: 1152 constructors put back in 1143 classes
app classes: 6329 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 8
compat: 33 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 91 files from the APK added to app.jar
coverage: 96.8% (9479 of 9793 framework uses), 54 missing classes, 55 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.inputmethodservice.InputMethodService (44)
- android.icu.text.BreakIterator (24)
- android.view.textservice.SuggestionsInfo (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.icu.lang.UCharacter (7)
- android.view.inputmethod.InputMethodInfo (7)
- android.view.textservice.TextInfo (7)
- android.widget.inline.InlineContentView (7)
- android.inputmethodservice.InputMethodService$Insets (6)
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
verify: 0 of 32984 app methods have code the JVM cannot map
autostub: 75 classes generated (100 overrides inherited from the runtime), 56 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application dev.patrickgold.florisboard.FlorisApplication: java.lang.UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start dev.patrickgold.florisboard.app.FlorisAppActivity: java.lang.RuntimeException: can't create activity dev.patrickgold.florisboard.app.FlorisAppActivity

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.patrickgold.florisboard density 3.0 screen 1170x2289
droid-crash: Application dev.patrickgold.florisboard.FlorisApplication: java.lang.UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at dev.patrickgold.florisboard.FlorisApplication.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$1.run(Droid.java:65)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:62)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start dev.patrickgold.florisboard.app.FlorisAppActivity: java.lang.RuntimeException: can't create activity dev.patrickgold.florisboard.app.FlorisAppActivity
	at lab.droid.Droid$10.run(Droid.java:164)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.NullPointerException
	at dev.patrickgold.florisboard.FlorisApplicationKt.florisApplication(Unknown Source)
	at dev.patrickgold.florisboard.FlorisApplicationKt.appContext(Unknown Source)
	at dev.patrickgold.florisboard.app.FlorisAppActivity.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start dev.patrickgold.florisboard.app.FlorisAppActivity: java.lang.RuntimeException: can't create activity dev.patrickgold.florisboard.app.FlorisAppActivity (3)
- Application dev.patrickgold.florisboard.FlorisApplication: java.lang.UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
