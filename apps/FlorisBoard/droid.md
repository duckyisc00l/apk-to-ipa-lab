# Android-lite: FlorisBoard

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6217 classes
ctorfix: 65 interface-method calls fixed in 38 classes
ctorfix: 1149 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 148 with too small a max stack
ctorfix: 1152 constructors put back in 1143 classes
app classes: 6330 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 8
compat: 23 missing methods rewritten, 6 without helper, 9 classes absent from the rt
java resources: 91 files from the APK added to app.jar
coverage: 95.3% (9333 of 9793 framework uses), 65 missing classes, 120 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.inputmethodservice.InputMethodService (44)
- android.icu.text.BreakIterator (24)
- android.view.textservice.SuggestionsInfo (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
- android.app.RemoteAction (7)
- android.icu.lang.UCharacter (7)
- android.view.inputmethod.InputMethodInfo (7)
- android.view.textservice.TextInfo (7)
- android.widget.inline.InlineContentView (7)
- android.inputmethodservice.InputMethodService$Insets (6)
- android.provider.UserDictionary$Words (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.os.FileObserver (4)
- android.service.textservice.SpellCheckerService$Session (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.InlineSuggestionInfo (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
autostub: 90 classes generated (111 overrides inherited from the runtime), 122 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.patrickgold.florisboard density 3.0 screen 1170x2289
droid: application class dev.patrickgold.florisboard.FlorisApplication failed: java.lang.UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start dev.patrickgold.florisboard.app.FlorisAppActivity: java.lang.RuntimeException: can't create activity dev.patrickgold.florisboard.app.FlorisAppActivity
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NullPointerException
	at dev.patrickgold.florisboard.FlorisApplicationKt.florisApplication(Unknown Source)
	at dev.patrickgold.florisboard.FlorisApplicationKt.appContext(Unknown Source)
	at dev.patrickgold.florisboard.app.FlorisAppActivity.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more

D/ProfileInstaller: Installing profile for dev.patrickgold.florisboard
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start dev.patrickgold.florisboard.app.FlorisAppActivity: java.lang.RuntimeException: can't create activity dev.patrickgold.florisboard.app.FlorisAppActivity (2)
