# Android-lite: OpenCamW

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5525 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 9 constructors put back in 9 classes
anntry: static code taken out of 0 annotation types
app classes: 5518 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 97.4% (42010 of 43128 framework uses), 105 missing classes, 179 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.PreferenceFragment (243)
- android.preference.PreferenceGroup (52)
- android.preference.Preference (49)
- android.preference.ListPreference (37)
- android.preference.DialogPreference (27)
- android.transition.Transition (25)
- android.transition.TransitionSet (20)
- android.widget.TabHost (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.media.MediaMuxer (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.service.media.MediaBrowserService (9)
verify: 0 of 44735 app methods have code the JVM cannot map
autostub: 146 classes generated (98 overrides inherited from the runtime), 176 members added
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 30 views measured
- one-view relayout: 0.06 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
autostub: 146 classes generated (98 overrides inherited from the runtime), 176 members added
app: Open Camera 1.57 (97), orientation any
icon: lab-appicon.png, with an asset catalog
Simulator build: exit 0 in 140 s
iPhone build: exit 0 in 176 s
total 66400
drwxr-xr-x   5 runner  staff       160 Dec 15 00:21 .
drwxr-xr-x  10 runner  staff       320 Dec 15 00:18 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 00:21 OpenCamW.app
drwxrwxrwx   3 runner  staff        96 Dec 15 00:21 OpenCamW.app.dSYM
-rw-rw-rw-   1 runner  staff  33179620 Dec 15 00:21 OpenCamW.ipa
