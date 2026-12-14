# Android-lite: OpenCamU

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5525 classes
ctorfix: 9 constructors put back in 9 classes
anntry: static code taken out of 2 annotation types
app classes: 5522 (dropped 3 that the runtime provides)
compat: 9 missing methods rewritten, 7 without helper, 16 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 92.4% (39853 of 43129 framework uses), 222 missing classes, 604 missing members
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
autostub: 302 classes generated (226 overrides inherited from the runtime), 522 members added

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
- android.media.SoundPool$Builder.<init>
- android.media.SoundPool$Builder.setMaxStreams()
- android.media.SoundPool$Builder.setAudioAttributes()
- android.media.SoundPool$Builder.build()
- android.view.OrientationEventListener.<init>
- android.view.OrientationEventListener.enable()
- android.media.CamcorderProfile.hasProfile()
- android.app.KeyguardManager.inKeyguardRestrictedInputMode()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service location
droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
droid-missing: android.speech.tts.TextToSpeech.<init>
droid-missing: android.media.SoundPool$Builder.<init>
droid-missing: android.media.SoundPool$Builder.setMaxStreams()
droid-missing: android.media.SoundPool$Builder.setAudioAttributes()
droid-missing: android.media.SoundPool$Builder.build()
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
droid-missing: android.view.OrientationEventListener.<init>
droid-missing: android.view.OrientationEventListener.enable()
droid-missing: android.media.CamcorderProfile.hasProfile()
E/Preview: no video qualities found
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: surface 0 showed 1 frames
droid-missing: android.app.KeyguardManager.inKeyguardRestrictedInputMode()
droid-crash: onDraw: java.lang.NullPointerException: Cannot invoke "android.content.Intent.getIntExtra(String, int)" because "<local33>" is null
	at net.sourceforge.opencamera.ui.DrawPreview.drawUI(Unknown Source)
	at net.sourceforge.opencamera.ui.DrawPreview.onDrawPreview(Unknown Source)
	at net.sourceforge.opencamera.MyApplicationInterface.onDrawPreview(Unknown Source)
	at net.sourceforge.opencamera.preview.Preview.draw(Unknown Source)
	at net.sourceforge.opencamera.preview.camerasurface.MySurfaceView.onDraw(Unknown Source)
	at android.view.View.draw(View.java:625)
	at android.view.SurfaceView.draw(SurfaceView.java:84)
	at android.view.View$13.run(View.java:642)
	at lab.droid.Droid.guard(Droid.java:248)
	at android.view.View.lab$drawNative(View.java:642)
	at lab.droid.headless.HNode.paint(HNode.java:45)
      2 droid-missing: system service location
      2 droid-missing: android.view.OrientationEventListener.enable()
      2 droid-missing: android.view.OrientationEventListener.<init>
      2 droid-missing: android.speech.tts.TextToSpeech.<init>
      2 droid-missing: android.media.SoundPool$Builder.setMaxStreams()
      2 droid-missing: android.media.SoundPool$Builder.setAudioAttributes()
      2 droid-missing: android.media.SoundPool$Builder.build()
      2 droid-missing: android.media.SoundPool$Builder.<init>
      2 droid-missing: android.media.CamcorderProfile.hasProfile()
      2 droid-missing: android.app.KeyguardManager.inKeyguardRestrictedInputMode()
      2 droid-missing: android.app.Activity.setRecentsScreenshotEnabled()
      2 droid-crash: onDraw: java.lang.NullPointerException: Cannot invoke "android.content.Intent.getIntExtra(String, int)" because "<local33>" is null
      2 droid-crash: onDraw (again, x2): java.lang.NullPointerException: Cannot invoke "android.content.Intent.getIntExtra(String, int)" because "<local33>" is null
autostub: 302 classes generated (226 overrides inherited from the runtime), 522 members added
app: Open Camera 1.57 (97), orientation any
Simulator build: exit 0 in 536 s
iPhone build: exit 0 in 379 s
total 57856
drwxr-xr-x   5 runner  staff       160 Dec 14 18:27 .
drwxr-xr-x  10 runner  staff       320 Dec 14 18:21 ..
drwxrwxrwx  10 runner  staff       320 Dec 14 18:27 OpenCamU.app
drwxrwxrwx   3 runner  staff        96 Dec 14 18:27 OpenCamU.app.dSYM
-rw-rw-rw-   1 runner  staff  28920369 Dec 14 18:27 OpenCamU.ipa
