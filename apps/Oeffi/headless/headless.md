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
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.schildbach.oeffi density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Application: [main] === Starting app version 14.0.12 (140012)

I/OsmDroid: Using tile source: Mapnik
I/OsmDroid: Tile cache increased from 0 to 9
droid-crash: start de.schildbach.oeffi.network.NetworkPickerActivity: android.view.InflateException: Error inflating class de.schildbach.oeffi.OeffiMapView: java.lang.NoSuchMethodError: 'void org.osmdroid.views.MapView.setHasTransientState(boolean)'
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.Window.setContentView(Window.java:212)
	at android.app.Activity.setContentView(Activity.java:177)
	at androidx.activity.ComponentActivity.setContentView(Unknown Source)
	at de.schildbach.oeffi.network.NetworkPickerActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.ComponentActivity.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at de.schildbach.oeffi.network.NetworkPickerActivity.start(Unknown Source)
	at de.schildbach.oeffi.OeffiMainActivity.onCreate(Unknown Source)
	at de.schildbach.oeffi.stations.StationsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NoSuchMethodError: 'void org.osmdroid.views.MapView.setHasTransientState(boolean)'
	at org.osmdroid.views.MapView.<init>(Unknown Source)
	at org.osmdroid.views.MapView.<init>(Unknown Source)
	at org.osmdroid.views.MapView.<init>(Unknown Source)
	at de.schildbach.oeffi.OeffiMapView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 26 more

droid-crash: start de.schildbach.oeffi.stations.StationsActivity: java.lang.NoSuchMethodError: 'java.util.concurrent.CompletableFuture java.util.concurrent.CompletableFuture.whenComplete(lab.j8.function.BiConsumer)'
	at de.schildbach.oeffi.OeffiMainActivity.downloadAndProcessMessages(Unknown Source)
	at de.schildbach.oeffi.OeffiMainActivity.onCreate(Unknown Source)
	at de.schildbach.oeffi.stations.StationsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/Application: [OkHttp https://oeffi.schildbach.de/...] --> GET https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations http/1.1

D/Application: [OkHttp https://oeffi.schildbach.de/...] <-- 200 OK https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations (170ms, 1924-byte body)

I/Downloader: [OkHttp https://oeffi.schildbach.de/...] Download 'https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations' successful; 1924 content bytes read.

```
