# Android-lite: SDMaidSE

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 11085 classes
ctorfix: 1058 interface-method calls fixed in 112 classes
ctorfix: static initialiser taken out of 1 annotation types (3 reads of their fields redirected)
ctorfix: 1739 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 646 with too small a max stack
ctorfix: 1743 constructors put back in 1734 classes
app classes: 11220 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 23 missing methods rewritten, 16 without helper, 25 classes absent from the rt
java resources: 141 files from the APK added to app.jar
coverage: 96.2% (21783 of 22649 framework uses), 102 missing classes, 207 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (36)
- android.graphics.Gainmap (30)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.media.metrics.EditingEndedEvent$Builder (23)
- android.system.Os (22)
- android.accessibilityservice.AccessibilityService (19)
- android.accessibilityservice.AccessibilityServiceInfo (18)
- android.graphics.SurfaceTexture (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.MediaExtractor (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ApplicationExitInfo (11)
- android.app.usage.StorageStats (11)
- android.content.pm.SharedLibraryInfo (11)
- android.app.usage.UsageStats (10)
- android.content.UriPermission (10)
- android.widget.Magnifier (10)
- android.media.MediaMuxer (9)
- android.system.OsConstants (9)
- android.app.AppOpsManager (8)
- android.app.RemoteAction (8)
autostub: 140 classes generated (116 overrides inherited from the runtime), 210 members added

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
- system service usagestats

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.darken.sdmse density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service usagestats
droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.SingleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get3(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.Hilt_App.onCreate(Unknown Source)
	at eu.darken.sdmse.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start eu.darken.sdmse.main.ui.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get1(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service usagestats (2)

## Errors the runtime caught (the app kept going)
- start eu.darken.sdmse.main.ui.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null (2)
- Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null (2)
