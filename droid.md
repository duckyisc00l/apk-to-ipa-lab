# Android-lite: OpenCamV

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5525 classes
ctorfix: 9 constructors put back in 9 classes
anntry: static code taken out of 2 annotation types
app classes: 5522 (dropped 3 that the runtime provides)
compat: 9 missing methods rewritten, 7 without helper, 16 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 92.9% (40049 of 43129 framework uses), 212 missing classes, 600 missing members
## Missing Android classes (uses)
- android.preference.PreferenceFragment (243)
- android.view.accessibility.AccessibilityNodeInfo (190)
- android.location.Location (176)
- android.widget.AutoCompleteTextView (110)
- android.os.RemoteCallbackList (53)
- android.preference.PreferenceGroup (52)
- android.preference.Preference (49)
- android.view.accessibility.AccessibilityRecord (46)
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
- android.media.session.MediaSession (20)
- android.transition.TransitionSet (20)
verify: 0 of 40963 app methods have code the JVM cannot map
autostub: 286 classes generated (222 overrides inherited from the runtime), 519 members added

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
- system service location
- android.app.Activity.setRecentsScreenshotEnabled()
- android.speech.tts.TextToSpeech.<init>

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-missing: android.speech.tts.TextToSpeech.<init>
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep_hi.ogg
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
av: video writer /tmp/probe.mp4 30 fps, turned 0
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: surface 0 showed 1 frames
av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```
      2 droid-missing: system service location
      2 droid-missing: android.speech.tts.TextToSpeech.<init>
      2 droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
autostub: 286 classes generated (222 overrides inherited from the runtime), 519 members added
app: Open Camera 1.57 (97), orientation any
Simulator build: exit 0 in 618 s
iPhone build: exit 0 in 530 s
total 57480
drwxr-xr-x   5 runner  staff       160 Dec 14 18:53 .
drwxr-xr-x  10 runner  staff       320 Dec 14 18:44 ..
drwxrwxrwx  10 runner  staff       320 Dec 14 18:53 OpenCamV.app
drwxrwxrwx   3 runner  staff        96 Dec 14 18:53 OpenCamV.app.dSYM
-rw-rw-rw-   1 runner  staff  29130239 Dec 14 18:53 OpenCamV.ipa
