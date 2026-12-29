# Android-lite: PFRuler

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 6168 classes
ctorfix: 2596 shared return tails copied onto their paths in 1432 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 143 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 6167 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 14 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.4% (61936 of 62327 framework uses), 49 missing classes, 154 missing members
type limit: already in MobiVM's compiler
sootcheck: 6811 classes, 50247 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.media.RemoteControlClient (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.print.PrintAttributes$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.graphics.RegionIterator (5)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.accessibilityservice.AccessibilityServiceInfo (3)
- android.print.PrintAttributes$MediaSize (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$LayoutResultCallback (3)
verify: 0 of 50247 app methods have code the JVM cannot map
autostub: 70 classes generated (42 overrides inherited from the runtime), 152 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable @drawable/ic_menu_ruler = @drawable/ic_menu_ruler (not in the build)

## App errors (first line of each)
- droid-crash: start org.secuso.privacyfriendlyrulerapp.activities.RulerActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlyruler density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable @drawable/ic_menu_ruler = @drawable/ic_menu_ruler (not in the build)
droid-crash: start org.secuso.privacyfriendlyrulerapp.activities.RulerActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler
	at android.view.LayoutInflater.createView(LayoutInflater.java:276)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:82)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at org.secuso.privacyfriendlyrulerapp.activities.RulerActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler
	at android.content.res.Resources.getDrawable(Resources.java:83)
	at android.content.Context.getDrawable(Context.java:56)
	at androidx.core.content.ContextCompat$Api21Impl.getDrawable(Unknown Source)
	at androidx.core.content.ContextCompat.getDrawable(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- drawable @drawable/ic_menu_ruler = @drawable/ic_menu_ruler (not in the build) (2)

## Errors the runtime caught (the app kept going)
- start org.secuso.privacyfriendlyrulerapp.activities.RulerActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resou (3)
