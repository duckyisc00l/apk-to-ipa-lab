# Android-lite: Odyssey

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 8610 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 8610 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 5 without helper, 20 classes absent from the rt
java resources: 73 files from the APK added to app.jar
coverage: 98.4% (79833 of 81170 framework uses), 121 missing classes, 478 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (42)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (26)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.widget.TabHost (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.app.ActivityOptions (14)
- android.view.ContentInfo$Builder (14)
- android.media.RemoteControlClient (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.service.media.MediaBrowserService (11)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.widget.NumberPicker (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
autostub: 174 classes generated (137 overrides inherited from the runtime), 363 members added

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
- include of @layout/imageview_appbar
- include of @layout/now_playing_layout
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 50 views measured
- one-view relayout: 0.31 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.gateshipone.odyssey density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: include of @layout/imageview_appbar
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: include of @layout/now_playing_layout
droid-crash: start org.gateshipone.odyssey.activities.OdysseyMainActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnCreateContextMenuListener(android.view.View$OnCreateContextMenuListener)" because "<parameter1>" is null
	at android.app.Activity.registerForContextMenu(Activity.java:301)
	at org.gateshipone.odyssey.activities.OdysseyMainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.view.View.invalidateOutline()
D/ProfileInstaller: Installing profile for org.gateshipone.odyssey
```

## Not covered yet: Android parts the app called while running (calls)
- include of @layout/now_playing_layout (2)
- include of @layout/imageview_appbar (2)
- android.view.View.invalidateOutline() (2)

## Errors the runtime caught (the app kept going)
- start org.gateshipone.odyssey.activities.OdysseyMainActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnCreateContextMenuListener(android.view.View$OnCreateContextMenuListe (2)
