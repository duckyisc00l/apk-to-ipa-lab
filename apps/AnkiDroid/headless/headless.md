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
	at ep8.getValue(Unknown Source)
	at fe1.a(Unknown Source)
	at ep8.getValue(Unknown Source)
	at tx6.a(Unknown Source)
	at leakcanary.internal.MainProcessAppWatcherInstaller.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.startProviders(Droid.java:100)
	at lab.droid.Droid.start(Droid.java:76)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/c: ACRA is enabled for com.ichi2.anki, initializing...
W/c: ACRA#init called more than once. This might have unexpected side effects. Doing this outside of tests is discouraged.
I/c: ACRA is enabled for com.ichi2.anki, initializing...
I/AnkiDroid: Timber config: PRODUCTION
I/AnkiDroid: AnkiDroidUsageAnalytics:: initialize()
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/AnkiDroid: initialize()
I/AnkiDroid: AnkiDroidApp: listing debug info
W/AnkiDroid: Droid/ executed makeBackendUsable in 342.499us [FAILED]
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no rsdroid in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at at1.L(Unknown Source)
	at com.ichi2.anki.AnkiDroidApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

W/AnkiDroid: r2/ Decor view was initialized before setTheme(): windowBackground is stale. Move window access (e.g. enableEdgeToEdge()) after super.onCreate()
I/AnkiDroid: Launching DeckPicker
I/AnkiDroid: AnkiDroid Version = 2.25.3 (d9bf072f814a0c37d30a694192593b31ff2df875)  
Backend Version = 0.1.68-anki26.05 (26.05 e64c6b1aee3e8d668fb8bbe084beada8e070d985)  
Android Version = 14 (SDK 34)  
ProductFlavor = full  
Device Info = Apple | Apple | iphone | iphone | iPhone | apple  
WebView Info = [com.android.webview | 672305800]: Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/120.0 Mobile Safari/537.36  
ACRA UUID = 7f2d7d6e-b811-46ae-9aa8-2d4df9b643ab  
FSRS = 5.2.0 (Enabled: null)  
Crash Reports Enabled = true
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-crash: start com.ichi2.anki.DeckPicker: android.view.InflateException: Error inflating class androidx.recyclerview.widget.RecyclerView: java.lang.IllegalArgumentException: Trying to set fast scroller without both required drawables. androidx.recyclerview.widget.RecyclerView{51684e4a id 7f0a0218}, adapter:null, layout:null, context:com.ichi2.anki.DeckPicker@72b16078
	at android.view.LayoutInflater.createView(LayoutInflater.java:276)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:178)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:133)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:138)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at com.ichi2.anki.DeckPicker.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.IllegalArgumentException: Trying to set fast scroller without both required drawables. androidx.recyclerview.widget.RecyclerView{51684e4a id 7f0a0218}, adapter:null, layout:null, context:com.ichi2.anki.DeckPicker@72b16078
	at y00.n(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView.<init>(Unknown Source)
	at androidx.recyclerview.widget.RecyclerView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	... 22 more

D/ProfileInstaller: Installing profile for com.ichi2.anki
```
