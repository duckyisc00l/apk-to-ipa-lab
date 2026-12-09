# Android-lite: RedReader

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7336 classes
ctorfix: 1446 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1446 constructors put back in 1384 classes
app classes: 7531 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 129
compat: 9 missing methods rewritten, 4 without helper, 2 classes absent from the rt
java resources: 24 files from the APK added to app.jar
coverage: 98.3% (50425 of 51283 framework uses), 94 missing classes, 315 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.MediaExtractor (15)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.widget.Magnifier (10)
- android.graphics.Movie (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.app.RemoteAction (8)
- android.media.MediaMuxer (8)
- android.view.KeyCharacterMap (7)
- android.view.TextureView (7)
- android.widget.Magnifier$Builder (7)
- android.hardware.display.DisplayManager (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.security.NetworkSecurityPolicy (6)
- android.view.accessibility.CaptioningManager (6)
- android.view.inputmethod.DeleteRangeGesture (6)
autostub: 147 classes generated (148 overrides inherited from the runtime), 288 members added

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.quantumbadger.redreader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/RedReader: Application created.
droid-crash: Application.onCreate: java.security.cert.CertificateException: Could not parse certificate: java.io.IOException: Empty input
	at java.base/sun.security.provider.X509Factory.engineGenerateCertificate(X509Factory.java:111)
	at java.base/java.security.cert.CertificateFactory.generateCertificate(CertificateFactory.java:355)
	at org.quantumbadger.redreader.common.AndroidCommon.getPackageInfo(Unknown Source)
	at org.quantumbadger.redreader.RedReader.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.io.IOException: Empty input
	at java.base/sun.security.provider.X509Factory.engineGenerateCertificate(X509Factory.java:107)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.quantumbadger.redreader.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.res.Resources.getString(int)" because "org.quantumbadger.redreader.common.PrefsUtility.mRes" is null
	at org.quantumbadger.redreader.common.PrefsUtility.getString(Unknown Source)
	at org.quantumbadger.redreader.common.PrefsUtility.applyTheme(Unknown Source)
	at org.quantumbadger.redreader.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for org.quantumbadger.redreader
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.quantumbadger.redreader.activities.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.res.Resources.getString(int)" because "org.quantumbadger.redreader.common.Pref (2)
- Application.onCreate: java.security.cert.CertificateException: Could not parse certificate: java.io.IOException: Empty input (2)
