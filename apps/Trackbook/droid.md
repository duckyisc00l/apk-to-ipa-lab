# Android-lite: Trackbook

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 2110 classes
ctorfix: 351 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 132 with too small a max stack
ctorfix: 353 constructors put back in 327 classes
app classes: 2184 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 554
compat: 14 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 18 files from the APK added to app.jar
coverage: 98.8% (32009 of 32407 framework uses), 28 missing classes, 201 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.Tile (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.service.quicksettings.TileService (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.TextureView (5)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.InputContentInfo (4)
- android.app.PictureInPictureUiState (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm (2)
- android.system.Os (2)
- android.graphics.drawable.ColorStateListDrawable (1)
autostub: 39 classes generated (56 overrides inherited from the runtime), 199 members added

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
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.y20k.trackbook density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Trackbook: Trackbook application started.
I/sw: Theme: Follow System Mode activated.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
E/Mbgl-LibraryLoader: Failed to load native shared library.
java.lang.UnsatisfiedLinkError: no maplibre in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at uy.a(Unknown Source)
	at org.maplibre.android.net.NativeConnectivityListener.<clinit>(Unknown Source)
	at org.maplibre.android.net.a.a(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.y20k.trackbook.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start org.y20k.trackbook.MainActivity: java.lang.UnsatisfiedLinkError: no maplibre in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at uy.a(Unknown Source)
	at org.maplibre.android.net.NativeConnectivityListener.<clinit>(Unknown Source)
	at org.maplibre.android.net.a.a(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.y20k.trackbook.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.y20k.trackbook.MainActivity: java.lang.UnsatisfiedLinkError: no maplibre in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
