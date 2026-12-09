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
