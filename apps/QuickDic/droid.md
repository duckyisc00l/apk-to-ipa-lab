# Android-lite: QuickDic

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 1703 classes
ctorfix: 381 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 383 constructors put back in 340 classes
app classes: 1777 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 3272 files from the APK added to app.jar
coverage: 98.1% (21498 of 21914 framework uses), 32 missing classes, 189 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (11)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.app.DownloadManager (7)
- android.app.DownloadManager$Request (7)
- android.app.DownloadManager$Query (6)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.speech.tts.TextToSpeech (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.ContentInfo (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.widget.TableLayout (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.system.Os (2)
autostub: 42 classes generated (53 overrides inherited from the runtime), 168 members added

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
- system service download

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 21 views measured
- one-view relayout: 0.16 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.reimardoeffinger.quickdic density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/QuickDic: Application: onCreate
D/QuickDic: onCreate:com.hughes.android.dictionary.DictionaryManagerActivity@49fc609f
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service download
droid-crash: start com.hughes.android.dictionary.DictionaryManagerActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null
	at com.hughes.android.dictionary.DictionaryManagerActivity.u(Unknown Source)
	at mc.getView(Unknown Source)
	at android.widget.AbsListView.lab$fillItems(AbsListView.java:102)
	at android.widget.AbsListView.lab$rebuild(AbsListView.java:93)
	at android.widget.ListView.lab$rebuild(ListView.java:84)
	at android.widget.AbsListView.setAdapter(AbsListView.java:64)
	at com.hughes.android.dictionary.DictionaryManagerActivity.w(Unknown Source)
	at zc.onCheckedChanged(Unknown Source)
	at android.widget.CompoundButton.setChecked(CompoundButton.java:58)
	at android.widget.ToggleButton.setChecked(ToggleButton.java:21)
	at com.hughes.android.dictionary.DictionaryManagerActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for de.reimardoeffinger.quickdic
```

## Not covered yet: Android parts the app called while running (calls)
- system service download (2)

## Errors the runtime caught (the app kept going)
- start com.hughes.android.dictionary.DictionaryManagerActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null (2)
