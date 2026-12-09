# Android-lite: Oeffi

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 2604 classes
ctorfix: 41 interface-method calls fixed in 17 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 108 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 2604 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 15 missing methods rewritten, 2 without helper, 7 classes absent from the rt
java resources: 46 files from the APK added to app.jar
coverage: 98.8% (16197 of 16395 framework uses), 20 missing classes, 52 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.PopupMenu (42)
- android.widget.Gallery (19)
- android.preference.PreferenceFragment (16)
- android.widget.TableLayout (11)
- android.widget.ZoomButton (8)
- android.app.AppComponentFactory (6)
- android.preference.Preference (6)
- android.preference.PreferenceActivity (6)
- android.security.NetworkSecurityPolicy (4)
- android.app.PictureInPictureUiState (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.app.DatePickerDialog (2)
- android.app.TimePickerDialog (2)
- android.widget.RemoteViewsService (2)
- android.content.Intent$ShortcutIconResource (1)
- android.content.LocusId (1)
- android.preference.PreferenceGroup (1)
- android.provider.CalendarContract$Events (1)
- android.provider.ContactsContract$CommonDataKinds$StructuredPostal (1)

## Missing methods and fields in classes the runtime has (uses)
autostub: 46 classes generated (83 overrides inherited from the runtime), 42 members added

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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start de.schildbach.oeffi.stations.StationsActivity: java.lang.NoSuchMethodError: 'java.util.concurrent.CompletableFuture java.util.concurrent.CompletableFuture.whenComplete(lab.j8.function.BiConsumer (2)
- start de.schildbach.oeffi.network.NetworkPickerActivity: android.view.InflateException: Error inflating class de.schildbach.oeffi.OeffiMapView: java.lang.NoSuchMethodError: 'void org.osmdroid.views.Ma (2)
