# Android-lite: KISS

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 1814 classes
ctorfix: 319 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 333 shared return tails copied onto their paths in 220 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 109 new arrays given a slot of their own
ctorfix: 319 constructors put back in 286 classes
app classes: 1888 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 99.6% (24304 of 24407 framework uses), 21 missing classes, 43 missing members
type limit: already in MobiVM's compiler
sootcheck: 2325 classes, 13068 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.notification.NotificationListenerService (7)
- android.telephony.PhoneNumberUtils (6)
- android.widget.QuickContactBadge (6)
- android.accessibilityservice.AccessibilityServiceInfo (3)
- android.content.pm.LauncherApps$PinItemRequest (3)
- android.service.notification.NotificationListenerService$Ranking (3)
- android.accessibilityservice.AccessibilityService (2)
- android.content.SyncAdapterType (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.telecom.Call$Details (2)
- android.telecom.CallScreeningService (2)
- android.telecom.CallScreeningService$CallResponse$Builder (2)
- android.app.AppComponentFactory (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.service.notification.NotificationListenerService$RankingMap (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

verify: 0 of 13068 app methods have code the JVM cannot map
autostub: 32 classes generated (48 overrides inherited from the runtime), 41 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 122 s, heap 2044 of 2048 MB; main thread RUNNABLE
    	at java.base@17.0.21.1/java.lang.StrictMath.atan2(Native Method)
    	at java.base@17.0.21.1/java.lang.Math.atan2(Math.java:587)
    	at app//com.google.android.material.color.utilities.Cam16.hueOf(Unknown Source)
    	at app//com.google.android.material.color.utilities.Hct.from(Unknown Source)
    	at app//com.google.android.material.color.utilities.TemperatureCache.getHctsByHue(Unknown Source)
    	at app//com.google.android.material.color.utilities.SchemeContent.<init>(Unknown Source)
    	at app//com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(Unknown Source)
    	at app//fr.neamar.kiss.UIColors.applyAccentColor(Unknown Source)
    	at app//fr.neamar.kiss.forwarder.OreoShortcuts.applyTheme(Unknown Source)
    	at app//fr.neamar.kiss.forwarder.ForwarderManager.<init>(Unknown Source)
    	at app//fr.neamar.kiss.MainActivity.onCreate(Unknown Source)
    	at app//android.app.Activity.performCreate(Activity.java:104)
    	at app//lab.droid.Droid$11.run(Droid.java:236)
    	at app//lab.droid.Droid.guard(Droid.java:391)
    	at app//lab.droid.Droid.create(Droid.java:220)
    	at app//lab.droid.Droid$10.run(Droid.java:214)
    	at app//lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
    	at app//lab.droid.headless.Main.main(Main.java:70)

## Linux test run (headless Android-lite)
exit 1
I/ColorResLoaderCreator: Table created, length: 10372
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(Unknown Source)
	at fr.neamar.kiss.UIColors.applyAccentColor(Unknown Source)
	at fr.neamar.kiss.forwarder.OreoShortcuts.applyTheme(Unknown Source)
	at fr.neamar.kiss.forwarder.ForwarderManager.<init>(Unknown Source)
	at fr.neamar.kiss.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/ColorResLoaderCreator: Table created, length: 10372
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(Unknown Source)
	at fr.neamar.kiss.UIColors.applyAccentColor(Unknown Source)
	at fr.neamar.kiss.forwarder.OreoShortcuts.applyTheme(Unknown Source)
	at fr.neamar.kiss.forwarder.ForwarderManager.<init>(Unknown Source)
	at fr.neamar.kiss.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "main"

## Not covered yet: Android parts the app called while running (calls)
- android.content.res.Resources.parseBundleExtra() (1)
- ContentResolver.query null (1)

## Errors the runtime caught (the app kept going)
- fr.neamar.kiss.MainActivity rebuilt itself (recreate) 8 times in 10 s; not rebuilding it again (asked by fr.neamar.kiss.MainActivity.onConfigurationChanged < lab.droid.Droid$21.run < lab.droid.Droid.g (3238)
