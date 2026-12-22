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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class u6
- droid-crash: onReceive: java.lang.NoClassDefFoundError: Could not initialize class u6

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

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
	at u6.<clinit>(Unknown Source)
	at com.foobnix.LibreraApp.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-crash: start com.foobnix.ui2.MainTabs2: java.lang.NoClassDefFoundError: Could not initialize class u6
	at sd.k(Unknown Source)
	at gf1.G(Unknown Source)
	at s6.b(Unknown Source)
	at p6.e(Unknown Source)
	at w2.G(Unknown Source)
	at com.foobnix.ui2.MainTabs2.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:39)
	at lab.droid.Droid$11.run(Droid.java:203)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at u6.<clinit>(Unknown Source)
	at com.foobnix.LibreraApp.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	... 1 more

droid: 3 widget provider(s) drawing their iPhone widgets
droid-crash: onReceive: java.lang.NoClassDefFoundError: Could not initialize class u6
	at sd.k(Unknown Source)
	at gf1.G(Unknown Source)
	at s6.b(Unknown Source)
	at p6.e(Unknown Source)
	at com.foobnix.pdf.info.widget.RecentBooksWidget.onReceive(Unknown Source)
	at lab.droid.Broadcasts$2.run(Broadcasts.java:75)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Broadcasts.receive(Broadcasts.java:75)
	at lab.droid.Broadcasts.access$000(Broadcasts.java:14)
	at lab.droid.Broadcasts$1.run(Broadcasts.java:58)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:71)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no mupdf in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at u6.<clinit>(Unknown Source)
	at com.foobnix.LibreraApp.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid: widget drawing (no widget placed yet) com.foobnix.pdf.info.widget.TTSWidget: java.lang.NoClassDefFoundError: Could not initialize class u6
droid: widget drawing (no widget placed yet) com.foobnix.pdf.info.widget.RecentBooksWidget: java.lang.NoClassDefFoundError: Could not initialize class u6
droid: widget com_foobnix_pdf_info_widget_BookCoverWidget-small drawn 510x510 px, 1 place(s) to tap, in 94 ms
droid: widget com_foobnix_pdf_info_widget_BookCoverWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_foobnix_pdf_info_widget_BookCoverWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 38 ms
D/ProfileInstaller: Installing profile for com.foobnix.pro.pdf.reader
```
