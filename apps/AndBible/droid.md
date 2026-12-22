# Android-lite: AndBible

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 65 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7525 classes
ctorfix: 1408 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2382 shared return tails copied onto their paths in 793 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 700 new arrays given a slot of their own
ctorfix: 1410 constructors put back in 1370 classes
app classes: 7674 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 62
compat: 18 missing methods rewritten, 0 without helper, 5 classes absent from the rt
java resources: 290 files from the APK added to app.jar
coverage: 99.8% (67700 of 67811 framework uses), 17 missing classes, 60 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8111 classes, 45613 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.TwoLineListItem (8)
- android.security.KeyChain (4)
- android.drm.DrmManagerClient (3)
- android.media.MediaDrm (3)
- android.view.ActionMode$Callback2 (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.security.KeyChainException (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.text.method.MetaKeyKeyListener (1)
- android.util.EventLog (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:read.andbible.org</string></array>
</dict></plist>
```
verify: 0 of 45567 app methods have code the JVM cannot map
lx: translated and assembled on Linux (4.2M for both iPhone and Simulator)
autostub: 25 classes generated (30 overrides inherited from the runtime), 61 members added, 0 filled in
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

## App errors (first line of each)
- droid-crash: uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: onReceive: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: onReceive (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase
- droid-crash: onReceive (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 19 views measured
- one-view relayout: 0.23 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.bible.android.activity density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/BibleApplication: BibleApplication:onCreate, AndBible version 5.1.1117#385a9b424 fdroid standard release (29/08/26 12:55:09) running on API 34
E/Slf4jAndroidLogger: Missing resource: Locale=en name=And Bible package=org.crosswire.jsword.JSMsg [MsgBase:obtainString:-1] Thread[main,5,main]
E/BibleApplication: Couldn't figure out SQLite version due to error: 
java.lang.UnsatisfiedLinkError: no sqlite3x in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.requery.android.database.sqlite.SQLiteDatabase.<clinit>(Unknown Source)
	at net.bible.android.BibleApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/BibleApplication: SQLite version: 
I/SwordInit: enableDefaultAndManualInstallFolder: manual folders enabled!
I/net.bible.service.sword.SwordEnvironmentInitialisation: Main JSword path:file:/tmp/wide/AndBible/out/headless/data/external/files/
I/BibleApplication: Finished all Upgrading
I/ProgressNotificatnMngr: Initializing
I/ProgressNotificatnMngr: Finished Initializing
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/Base-StartupActivity: StartupActivity.onCreate
D/Event: No subscribers registered for event class net.bible.android.control.event.apptobackground.AppToBackgroundEvent
D/Event: No subscribers registered for event class de.greenrobot.event.NoSubscriberEvent
I/LightSensor: check for a light sensor

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "logcat": an iPhone app can't start other programs (11)

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- onReceive: java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- onReceive (again, x3): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
- onReceive (again, x2): java.lang.NoClassDefFoundError: Could not initialize class io.requery.android.database.sqlite.SQLiteDatabase (2)
