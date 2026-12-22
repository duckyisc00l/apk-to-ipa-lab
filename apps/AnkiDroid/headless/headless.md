SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.WindowInsets.getRoundedCorner()

## App errors (first line of each)
- droid-crash: provider com.ichi2.anki.provider.CardContentProvider: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'strengthening your weakest mem' -> the screen changed
- tap 'and preserving your strongest' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 19 views measured
- one-view relayout: 0.18 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.3 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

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
	at lab.droid.Droid$8.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.startProviders(Droid.java:132)
	at lab.droid.Droid.boot(Droid.java:113)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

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
	at ep8.getValue(Unknown Source)
	at fe1.a(Unknown Source)
	at ep8.getValue(Unknown Source)
	at tx6.a(Unknown Source)
	at leakcanary.internal.MainProcessAppWatcherInstaller.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$8.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.startProviders(Droid.java:132)
	at lab.droid.Droid.boot(Droid.java:113)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/c: ACRA is enabled for com.ichi2.anki, initializing...
W/c: ACRA#init called more than once. This might have unexpected side effects. Doing this outside of tests is discouraged.
I/c: ACRA is enabled for com.ichi2.anki, initializing...
I/AnkiDroid: Timber config: PRODUCTION
I/AnkiDroid: AnkiDroidUsageAnalytics:: initialize()
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/AnkiDroid: initialize()
I/AnkiDroid: AnkiDroidApp: listing debug info
W/AnkiDroid: Droid/ executed makeBackendUsable in 286.835us [FAILED]
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at at1.L(Unknown Source)
	at com.ichi2.anki.AnkiDroidApp.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

W/AnkiDroid: r2/ Decor view was initialized before setTheme(): windowBackground is stale. Move window access (e.g. enableEdgeToEdge()) after super.onCreate()
I/AnkiDroid: Launching DeckPicker
I/AnkiDroid: AnkiDroid Version = 2.25.3 (d9bf072f814a0c37d30a694192593b31ff2df875)  
Backend Version = 0.1.68-anki26.05 (26.05 e64c6b1aee3e8d668fb8bbe084beada8e070d985)  
Android Version = 14 (SDK 34)  
ProductFlavor = full  
Device Info = Apple | Apple | iphone | iphone | iPhone | apple  
WebView Info = [com.android.webview | 672305800]: Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/120.0 Mobile Safari/537.36  
ACRA UUID = a3b9290c-732a-4310-bea9-ef57615e87fd  
FSRS = 5.2.0 (Enabled: null)  
Crash Reports Enabled = true
I/AnkiDroid: Displaying app intro
I/AnkiDroid: finishWithAnimation DEFAULT
W/AnkiDroid: lt/ Decor view was initialized before setTheme(): windowBackground is stale. Move window access (e.g. enableEdgeToEdge()) after super.onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.WindowInsets.getRoundedCorner()
droid: 4 widget provider(s) drawing their iPhone widgets
W/AnkiDroid: AppWidgetProvider/ Opening widget com.ichi2.widget.AnkiDroidWidgetSmall without storage access
W/AnkiDroid: AppWidgetProvider/ Opening widget com.ichi2.widget.AddNoteWidget without storage access
W/AnkiDroid: AppWidgetProvider/ Opening widget com.ichi2.widget.deckpicker.DeckPickerWidget without storage access
W/AnkiDroid: AppWidgetProvider/ Opening widget com.ichi2.widget.cardanalysis.CardAnalysisWidget without storage access
D/ProfileInstaller: Installing profile for com.ichi2.anki
```
