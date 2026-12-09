# Android-lite: Wallabag

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 10420 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 6 constructors put back in 6 classes
app classes: 10410 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 10 missing methods rewritten, 19 without helper, 30 classes absent from the rt
java resources: 197 files from the APK added to app.jar
coverage: 98.5% (82831 of 84088 framework uses), 107 missing classes, 494 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (42)
- android.app.SearchableInfo (31)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.speech.tts.TextToSpeech (18)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.provider.DocumentsContract (13)
- android.service.media.MediaBrowserService (11)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.ViewDebug$ExportedProperty (9)
- android.util.AtomicFile (8)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
autostub: 160 classes generated (99 overrides inherited from the runtime), 373 members added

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
- drawable @drawable/ic_menu_articles

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.gaulupeau.apps.InThePoche density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: drawable @drawable/ic_menu_articles
droid-crash: start fr.gaulupeau.apps.Poche.ui.MainActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_articles
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at fr.gaulupeau.apps.Poche.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.ComponentActivity.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at fr.gaulupeau.apps.Poche.ui.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_articles
	at android.content.res.Resources.getDrawable(Resources.java:63)
	at android.content.Context.getDrawable(Context.java:33)
	at androidx.core.content.ContextCompat$Api21Impl.getDrawable(Unknown Source)
	at androidx.core.content.ContextCompat.getDrawable(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- drawable @drawable/ic_menu_articles (2)

## Errors the runtime caught (the app kept going)
- start fr.gaulupeau.apps.Poche.ui.MainActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resources$NotFoundExcepti (2)
