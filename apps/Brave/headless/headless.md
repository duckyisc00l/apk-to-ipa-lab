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
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)'

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.brave.browser_nightly density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=1.103.40 (430304004) minSdkVersion=29 processName=com.brave.browser_nightly isIsolatedProcess=false splits=<none>
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at oza.c(Unknown Source)
	at oza.d(Unknown Source)
	at uva.a(Unknown Source)
	at hli.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:71)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/cr_BinderCallsListener: Failed to create the listener proxy. Has the framework changed?
W/cr_BinderCallsListener: Failed to install the Binder listener
I/cr_DisplayManager: Is Display Topology available: false
droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)'
	at J.N.J(Native Method)
	at ow3.g(Unknown Source)
	at jl7.a(Unknown Source)
	at jl7.j(Unknown Source)
	at xs3.r3(Unknown Source)
	at org.chromium.chrome.browser.ChromeTabbedActivity.r3(Unknown Source)
	at ao0.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

```
