# Android-lite: OpenCamT

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5525 classes
ctorfix: 9 constructors put back in 9 classes
anntry: static code taken out of 2 annotation types
app classes: 5522 (dropped 3 that the runtime provides)
compat: 9 missing methods rewritten, 7 without helper, 16 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 92.3% (39828 of 43129 framework uses), 227 missing classes, 607 missing members
## Missing Android classes (uses)
- android.preference.PreferenceFragment (243)
- android.view.accessibility.AccessibilityNodeInfo (190)
- android.location.Location (176)
- android.widget.AutoCompleteTextView (110)
- android.media.CamcorderProfile (85)
- android.os.RemoteCallbackList (53)
- android.preference.PreferenceGroup (52)
- android.preference.Preference (49)
- android.view.accessibility.AccessibilityRecord (46)
- android.media.MediaRecorder (42)
- android.preference.ListPreference (37)
- android.provider.DocumentsContract (37)
- android.location.LocationManager (35)
- android.app.SearchableInfo (31)
- android.widget.MultiAutoCompleteTextView (28)
- android.preference.DialogPreference (27)
- android.app.RemoteInput (25)
- android.transition.Transition (25)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (25)
- android.app.DialogFragment (23)
- android.view.accessibility.AccessibilityWindowInfo (22)
- android.app.Notification$BubbleMetadata (21)
verify: 0 of 40963 app methods have code the JVM cannot map
autostub: 310 classes generated (228 overrides inherited from the runtime), 525 members added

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
- system service location
- android.app.Activity.setRecentsScreenshotEnabled()
- android.speech.tts.TextToSpeech.<init>
- system service display

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-missing: android.speech.tts.TextToSpeech.<init>
droid-missing: system service display
droid-crash: start net.sourceforge.opencamera.MainActivity: java.lang.NullPointerException: Cannot invoke "android.hardware.display.DisplayManager.registerDisplayListener(android.hardware.display.DisplayManager$DisplayListener, android.os.Handler)" because the return value of "net.sourceforge.opencamera.MainActivity.getSystemService(String)" is null
	at net.sourceforge.opencamera.MainActivity.registerDisplayListener(Unknown Source)
	at net.sourceforge.opencamera.MainActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$7.run(Droid.java:142)
	at lab.droid.Droid.guard(Droid.java:248)
	at lab.droid.Droid.launch(Droid.java:129)
	at lab.droid.Droid.start(Droid.java:65)
	at lab.droid.headless.Main.main(Main.java:23)

D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```
      2 droid-missing: system service location
      2 droid-missing: system service display
      2 droid-missing: android.speech.tts.TextToSpeech.<init>
      2 droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
      2 droid-crash: start net.sourceforge.opencamera.MainActivity: java.lang.NullPointerException: Cannot invoke "android.hardware.display.DisplayManager.registerDisplayListener(android.hardware.display.DisplayManager$DisplayListener, android.os.Handler)" because the return value of "net.sourceforge.opencamera.MainActivity.getSystemService(String)" is null
autostub: 310 classes generated (228 overrides inherited from the runtime), 525 members added
app: Open Camera 1.57 (97), orientation any
Simulator build: exit 0 in 391 s
iPhone build: exit 0 in 456 s
total 56576
drwxr-xr-x   5 runner  staff       160 Dec 14 17:47 .
drwxr-xr-x  10 runner  staff       320 Dec 14 17:40 ..
drwxrwxrwx  10 runner  staff       320 Dec 14 17:47 OpenCamT.app
drwxrwxrwx   3 runner  staff        96 Dec 14 17:47 OpenCamT.app.dSYM
-rw-rw-rw-   1 runner  staff  28564495 Dec 14 17:47 OpenCamT.ipa
