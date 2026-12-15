# Android-lite: AnkiDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 153 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11204 classes
ctorfix: 108 interface-method calls fixed in 65 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 2242 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 567 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 2248 constructors put back in 2196 classes
app classes: 11415 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 47 missing methods rewritten, 1 without helper, 4 classes absent from the rt
java resources: 279 files from the APK added to app.jar
coverage: 99.3% (77503 of 78037 framework uses), 84 missing classes, 170 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.view.RoundedCorner (9)
- android.app.RemoteAction (8)
- android.view.ContentInfo$Builder (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.BitmapRegionDecoder (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.webkit.RenderProcessGoneDetail (6)
- android.content.pm.PackageStats (5)
- android.speech.SpeechRecognizer (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo (5)
- android.media.AudioDescriptor (4)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string></array>
</dict></plist>
```
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 71360 app methods have code the JVM cannot map
autostub: 120 classes generated (126 overrides inherited from the runtime), 174 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, java.nio.file.FileSystemException)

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
- droid-crash: provider com.ichi2.anki.provider.CardContentProvider: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.ichi2.anki.DeckPicker: android.view.InflateException: Error inflating class androidx.recyclerview.widget.RecyclerView: java.lang.IllegalArgumentException: Trying to set fast scroller without both required drawables. androidx.recyclerview.widget.RecyclerView{51684e4a id 7f0a021

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ichi2.anki density 3.0 screen 1170x2289
droid-crash: provider com.ichi2.anki.provider.CardContentProvider: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at at1.L(Unknown Source)
	at com.ichi2.anki.provider.CardContentProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.startProviders(Droid.java:100)
	at lab.droid.Droid.start(Droid.java:76)
	at lab.droid.headless.Main.main(Main.java:45)

D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
W/WindowManagerSpy: 
java.lang.ClassNotFoundException: android.view.WindowManagerGlobal
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at bn4.a(Unknown Source)
	at ep8.getValue(Unknown Source)
	at bn4.a(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- provider com.ichi2.anki.provider.CardContentProvider: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- start com.ichi2.anki.DeckPicker: android.view.InflateException: Error inflating class androidx.recyclerview.widget.RecyclerView: java.lang.IllegalArgumentException: Trying to set fast scroller without (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
