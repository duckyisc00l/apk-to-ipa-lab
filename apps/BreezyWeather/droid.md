# Android-lite: BreezyWeather

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
Please report this file to one of following link if possible (any one).
    https://github.com/ThexXTURBOXx/dex2jar/issues
    nico.mexis@kabelmail.de
dex2jar: 1 dex files -> 8602 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1105 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1111 constructors put back in 1081 classes
app classes: 8724 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 73
compat: 9 missing methods rewritten, 9 without helper, 11 classes absent from the rt
java resources: 15 files from the APK added to app.jar
coverage: 98.2% (50773 of 51696 framework uses), 89 missing classes, 320 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.MeasureUnit (45)
- android.app.ActivityOptions (10)
- android.widget.Magnifier (10)
- android.icu.text.DateTimePatternGenerator (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.icu.number.LocalizedNumberFormatter (8)
- android.icu.text.MeasureFormat (7)
- android.view.OrientationEventListener (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.AppOpsManager (5)
- android.app.RemoteAction (5)
- android.drm.DrmManagerClient (5)
- android.icu.util.Measure (5)
- android.icu.util.ULocale$Builder (5)
- android.media.MediaDrm (5)
- android.security.NetworkSecurityPolicy (5)
- android.text.BidiFormatter (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.inputmethod.DeleteRangeGesture (5)
autostub: 121 classes generated (118 overrides inherited from the runtime), 290 members added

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
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.breezyweather density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start org.breezyweather.ui.main.MainActivity: java.lang.AssertionError: Should not happen
	at h3.invoke(Unknown Source)
	at j46.next(Unknown Source)
	at mw1.a(Unknown Source)
	at mw1.hasNext(Unknown Source)
	at org.breezyweather.BreezyWeather.c(Unknown Source)
	at org.breezyweather.BreezyWeather.b(Unknown Source)
	at tx3.<init>(Unknown Source)
	at f31.d(Unknown Source)
	at kp.a(Unknown Source)
	at ar0.onCreate(Unknown Source)
	at v52.onCreate(Unknown Source)
	at k20.onCreate(Unknown Source)
	at ce2.onCreate(Unknown Source)
	at org.breezyweather.ui.main.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.security.cert.CertificateException: Could not parse certificate: java.io.IOException: Empty input
	at java.base/sun.security.provider.X509Factory.engineGenerateCertificate(X509Factory.java:111)
	at java.base/java.security.cert.CertificateFactory.generateCertificate(CertificateFactory.java:355)
	... 20 more
Caused by: java.io.IOException: Empty input
	at java.base/sun.security.provider.X509Factory.engineGenerateCertificate(X509Factory.java:107)
	... 21 more

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.breezyweather.ui.main.MainActivity: java.lang.AssertionError: Should not happen (2)
