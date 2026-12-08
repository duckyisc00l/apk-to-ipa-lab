# Android-lite: Feeder

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 12492 classes
ctorfix: 161 interface-method calls fixed in 78 classes
ctorfix: 3 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 1246 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 588 with too small a max stack
ctorfix: 1248 constructors put back in 1233 classes
app classes: 12636 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 19
compat: 2 missing methods rewritten, 48 without helper, 47 classes absent from the rt
java resources: 4278 files from the APK added to app.jar
coverage: 96.8% (14286 of 14752 framework uses), 68 missing classes, 170 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (17)
- android.media.MediaMetadataRetriever (16)
- android.speech.tts.TextToSpeech (12)
- android.view.translation.TranslationCapability (10)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
- android.view.translation.TranslationSpec (8)
- android.view.translation.Translator (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.text.Annotation (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
autostub: 90 classes generated (93 overrides inherited from the runtime), 170 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nononsenseapps.feeder density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
I/FEEDER_CLEANUP_FILES: Scheduled daily cleanup of orphaned files
I/FEEDER_CLEANUP_FILES: Starting cleanup of orphaned article files
I/FEEDER_CLEANUP_FILES: Completed cleanup of orphaned article files
E/FEEDER_RSS_LOCAL_SYNC: Failed to sync Feeder News: https://news.nononsenseapps.com/index.atom because:
no gojni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
D/ProfileInstaller: Installing profile for com.nononsenseapps.feeder
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
