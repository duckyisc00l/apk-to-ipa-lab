# Android-lite: AnkiDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11204 classes
ctorfix: 108 interface-method calls fixed in 65 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 2242 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 567 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 2248 constructors put back in 2196 classes
app classes: 11416 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 38 missing methods rewritten, 4 without helper, 30 classes absent from the rt
java resources: 279 files from the APK added to app.jar
coverage: 98.4% (76813 of 78037 framework uses), 120 missing classes, 373 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.speech.tts.TextToSpeech (50)
- android.app.SearchableInfo (31)
- android.widget.Chronometer (26)
- android.transition.Transition (22)
- android.media.MediaRecorder (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ActivityOptions (11)
- android.view.KeyCharacterMap (11)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.hardware.display.DisplayManager (10)
- android.widget.Magnifier (10)
- android.widget.PopupMenu (10)
- android.speech.tts.Voice (9)
- android.system.Os (9)
- android.view.RoundedCorner (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.app.RemoteAction (8)
- android.app.DownloadManager$Request (7)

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
autostub: 171 classes generated (158 overrides inherited from the runtime), 370 members added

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
- android.system.Os.getenv()
- android.system.Os.setenv()
- android.app.FragmentManager$FragmentLifecycleCallbacks.<init>
- android.content.pm.PackageManager.isInstantApp()
- system service permission_controller
- android.webkit.WebView.getCurrentWebViewPackage()
- android.app.FragmentManager.registerFragmentLifecycleCallbacks()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ichi2.anki density 3.0 screen 1170x2289
droid-missing: android.system.Os.getenv()
droid-missing: android.system.Os.setenv()
droid-crash: provider com.ichi2.anki.provider.CardContentProvider: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at at1.L(Unknown Source)
	at com.ichi2.anki.provider.CardContentProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.app.FragmentManager$FragmentLifecycleCallbacks.<init>
droid-missing: android.content.pm.PackageManager.isInstantApp()
W/WindowManagerSpy: 
java.lang.ClassNotFoundException: android.view.WindowManagerGlobal
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at bn4.a(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service permission_controller (2)
- android.webkit.WebView.getCurrentWebViewPackage() (2)
- android.system.Os.setenv() (2)
- android.system.Os.getenv() (2)
- android.content.pm.PackageManager.isInstantApp() (2)
- android.app.FragmentManager$FragmentLifecycleCallbacks.<init> (2)
- android.app.FragmentManager.registerFragmentLifecycleCallbacks() (1)

## Errors the runtime caught (the app kept going)
- provider com.ichi2.anki.provider.CardContentProvider: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
- start com.ichi2.anki.DeckPicker: android.view.InflateException: Error inflating class androidx.recyclerview.widget.RecyclerView: java.lang.IllegalArgumentException: Trying to set fast scroller without (1)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (1)
