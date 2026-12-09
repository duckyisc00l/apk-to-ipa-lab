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
droid: start org.kde.kdeconnect_tp density 3.0 screen 1170x2289
droid-crash: provider androidx.startup.InitializationProvider: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.Util.beginSection(java.lang.String)'
	at androidx.startup.InitializationProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/KdeConnect/Application: onCreate
D/ThemeUtil: Theme preference not set, using system default.
I/KDE/SslHelper: Key algorithm: EC
I/KDE/SslHelper: Generating a certificate
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(org.bouncycastle.asn1.x500.style.BCStyle)'
	at org.kde.kdeconnect.helpers.security.SslHelper.initialiseCertificate(Unknown Source)
	at org.kde.kdeconnect.KdeConnect.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.kde.kdeconnect.ui.MainActivity: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.Util.setDecorFitsSystemWindows(android.view.Window, boolean)'
	at androidx.activity.EdgeToEdgeApi29.setUp(Unknown Source)
	at androidx.activity.EdgeToEdge$$ExternalSyntheticLambda0.run(Unknown Source)
	at coil3.util.UtilsKt.enable(Unknown Source)
	at coil3.util.UtilsKt.enable$default(Unknown Source)
	at org.kde.kdeconnect.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```
