# Android-lite: LibreTorrent

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 4634 classes
ctorfix: 56 interface-method calls fixed in 28 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 709 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 296 with too small a max stack
ctorfix: 711 constructors put back in 662 classes
app classes: 4746 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 3665
compat: 31 missing methods rewritten, 1 without helper, 3 classes absent from the rt
java resources: 112 files from the APK added to app.jar
coverage: 98.9% (50300 of 50840 framework uses), 37 missing classes, 226 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.transition.TransitionSet (16)
- android.provider.DocumentsContract (13)
- android.view.RoundedCorner (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.app.PictureInPictureUiState (3)
- android.media.RingtoneManager (3)
- android.os.DropBoxManager$Entry (3)
- android.os.FileObserver (3)
- android.system.Os (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
autostub: 48 classes generated (51 overrides inherited from the runtime), 224 members added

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
- android.media.RingtoneManager.getDefaultUri()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.proninyaroslav.libretorrent density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for org.proninyaroslav.libretorrent, initializing...
E/MainApplication: Unable to increase CursorWindow size
java.lang.NoSuchFieldException: sCursorWindowSize
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at org.proninyaroslav.libretorrent.MainApplication.increaseCursorWindowSize(Unknown Source)
	at org.proninyaroslav.libretorrent.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.media.RingtoneManager.getDefaultUri()
droid-crash: Application.onCreate: java.lang.ExceptionInInitializerError
	at org.proninyaroslav.libretorrent.core.settings.SettingsRepositoryImpl.theme(Unknown Source)
	at org.proninyaroslav.libretorrent.core.utils.Utils.applyNightMode(Unknown Source)
	at org.proninyaroslav.libretorrent.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at org.proninyaroslav.libretorrent.core.settings.SettingsRepositoryImpl$Default.<clinit>(Unknown Source)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.proninyaroslav.libretorrent.MainActivity: java.lang.RuntimeException: Cannot create an instance of class org.proninyaroslav.libretorrent.ui.home.HomeViewModel
	at okio.Buffer$$ExternalSyntheticBUOutline0.m(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.SavedStateViewModelFactory.create(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.media.RingtoneManager.getDefaultUri() (2)

## Errors the runtime caught (the app kept going)
- start org.proninyaroslav.libretorrent.MainActivity: java.lang.RuntimeException: Cannot create an instance of class org.proninyaroslav.libretorrent.ui.home.HomeViewModel (2)
- Application.onCreate: java.lang.ExceptionInInitializerError (2)
