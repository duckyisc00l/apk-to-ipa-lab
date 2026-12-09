# Android-lite: Librera

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 3695 classes
ctorfix: 6 interface-method calls fixed in 4 classes
ctorfix: 578 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 270 with too small a max stack
ctorfix: 581 constructors put back in 552 classes
app classes: 3817 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 161
compat: 21 missing methods rewritten, 3 without helper, 9 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 98.5% (37037 of 37612 framework uses), 43 missing classes, 149 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.PopupMenu (127)
- android.provider.DocumentsContract (42)
- android.speech.tts.TextToSpeech (26)
- android.widget.ListPopupWindow (17)
- android.media.MediaDrm (10)
- android.media.MediaExtractor (9)
- android.media.browse.MediaBrowser (6)
- android.service.media.MediaBrowserService$Result (6)
- android.system.Os (6)
- android.content.UriPermission (5)
- android.service.media.MediaBrowserService (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.app.ActivityManager$RecentTaskInfo (4)
- android.app.ApplicationExitInfo (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.hardware.biometrics.BiometricPrompt$Builder (4)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.app.PictureInPictureUiState (3)
- android.media.browse.MediaBrowser$MediaItem (3)
autostub: 60 classes generated (45 overrides inherited from the runtime), 149 members added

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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.03 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.foobnix.pro.pdf.reader density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at q6.<clinit>(Unknown Source)
	at com.foobnix.LibreraApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class q6
	at u01.g(Unknown Source)
	at x42.G(Unknown Source)
	at n6.b(Unknown Source)
	at k6.e(Unknown Source)
	at gr0.a0(Unknown Source)
	at com.foobnix.ui2.MainTabs2.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:38)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at q6.<clinit>(Unknown Source)
	at com.foobnix.LibreraApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class q6 (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
