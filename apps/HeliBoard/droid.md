# Android-lite: HeliBoard

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 4195 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 749 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 749 constructors put back in 739 classes
app classes: 4287 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 39
compat: 7 missing methods rewritten, 1 without helper, 13 classes absent from the rt
java resources: 77 files from the APK added to app.jar
coverage: 96.5% (17459 of 18087 framework uses), 66 missing classes, 144 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.inputmethodservice.InputMethodService (81)
- android.view.inputmethod.InputMethodSubtype (51)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder (44)
- android.view.inputmethod.InputMethodInfo (18)
- android.view.textservice.SuggestionsInfo (16)
- android.provider.UserDictionary$Words (11)
- android.view.textservice.TextInfo (11)
- android.widget.Magnifier (10)
- android.view.textservice.SentenceSuggestionsInfo (9)
- android.app.RemoteAction (7)
- android.util.PrintWriterPrinter (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.ActivityOptions (6)
- android.inputmethodservice.InputMethodService$Insets (6)
- android.view.inputmethod.BaseInputConnection (6)
- android.view.inputmethod.ExtractedTextRequest (6)
- android.provider.ContactsContract$Contacts (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
autostub: 86 classes generated (80 overrides inherited from the runtime), 144 members added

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
- android.content.Context.moveSharedPreferencesFrom()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.<init>
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeIconResId()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeNameResId()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeId()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeLocale()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setLanguageTag()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeMode()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeExtraValue()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setIsAsciiCapable()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.build()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start helium314.keyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeviceProtectedUtils: Device encrypted storage is empty, copying values from credential encrypted storage
droid-missing: android.content.Context.moveSharedPreferencesFrom()
I/FoldableUtils: foldable
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.<init>
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeIconResId()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeNameResId()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeId()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeLocale()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setLanguageTag()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeMode()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeExtraValue()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setIsAsciiCapable()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.build()
droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null
	at helium314.keyboard.latin.utils.KtxKt.getResourceSubtypes(Unknown Source)
	at helium314.keyboard.latin.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

I/InputAttributes: InputType.TYPE_NULL is specified
I/Settings: loadSettings
droid-crash: start helium314.keyboard.settings.SettingsActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local4>" is null
	at helium314.keyboard.latin.utils.SubtypeSettings.getDefaultEnabledSubtypes(Unknown Source)
	at helium314.keyboard.latin.utils.SubtypeSettings.getSelectedSubtype(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeNameResId() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeMode() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeLocale() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeId() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeIconResId() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeExtraValue() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setLanguageTag() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setIsAsciiCapable() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.build() (2)
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.<init> (2)
- android.content.Context.moveSharedPreferencesFrom() (2)

## Errors the runtime caught (the app kept going)
- start helium314.keyboard.settings.SettingsActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local4>" is null (2)
- Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null (2)
