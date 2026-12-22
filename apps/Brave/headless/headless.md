SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.IllegalStateException: ClassLoader mismatch detected.

## Exploring (taps on the app's screens)
- tap 'OK' -> the app closed its screen; error: droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity (again, x2): java.lang.IllegalStateException: ClassLoader mismatch detected.
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity (again, x2): java.lang.IllegalStateException: ClassLoader mismatch detected.

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 25 views measured
- one-view relayout: 0.06 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 3.3 ms, worst 3.3 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.brave.browser_beta density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=1.103.53 (430305304) minSdkVersion=29 processName=com.brave.browser_beta isIsolatedProcess=false splits=<none>
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at txa.c(Unknown Source)
	at txa.d(Unknown Source)
	at eua.a(Unknown Source)
	at kii.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.IllegalStateException: ClassLoader mismatch detected.
A: jdk.internal.loader.ClassLoaders$AppClassLoader@5ffd2b27
B: dalvik.system.PathClassLoader[app]
C: jdk.internal.loader.ClassLoaders$PlatformClassLoader@33065d67
D: jdk.internal.loader.ClassLoaders$AppClassLoader@5ffd2b27
E: org.chromium.chrome.browser.base.SplitChromeApplication@712625fd
	at vt3.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.ChromeTabbedActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:39)
	at lab.droid.Droid$11.run(Droid.java:203)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

I/cr_DisplayManager: Is Display Topology available: false
I/cr_LibraryLoader: Loading chrome from within /tmp/wide/Brave/out/work/bundle/base.apk
W/cr_Linker: Failed to load native library with shared RELRO, retrying without
I/cr_Linker: loadLibraryImplLocked: chrome, relroMode=0
E/cr_Linker: Failed at System.loadLibrary()
W/cr_Linker: Failed to load native library without RELRO sharing
droid: receiver org.chromium.chrome.browser.widget.quickactionsearchandbookmark.QuickActionSearchAndBookmarkWidgetProvider: java.lang.UnsatisfiedLinkError: Failed at System.loadLibrary()
droid: 3 widget provider(s) drawing their iPhone widgets
W/cr_ChromeCrashReporter: Invalid configuration
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid: widget list org.chromium.chrome.browser.bookmarkswidget.BookmarkWidgetService: java.lang.NoSuchFieldException: mClassLoader
droid: widget com_google_android_apps_chrome_appwidget_bookmarks_BookmarkThumbnailWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 37 ms
droid: widget list org.chromium.chrome.browser.bookmarkswidget.BookmarkWidgetService: java.lang.NoSuchFieldException: mClassLoader
droid: widget com_google_android_apps_chrome_appwidget_bookmarks_BookmarkThumbnailWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 22 ms
droid: widget list org.chromium.chrome.browser.bookmarkswidget.BookmarkWidgetService: java.lang.NoSuchFieldException: mClassLoader
droid: widget com_google_android_apps_chrome_appwidget_bookmarks_BookmarkThumbnailWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 37 ms
droid: widget org_chromium_chrome_browser_searchwidget_SearchWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 62 ms
droid: widget org_chromium_chrome_browser_searchwidget_SearchWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 29 ms
droid: widget org_chromium_chrome_browser_searchwidget_SearchWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 52 ms
droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity (again, x2): java.lang.IllegalStateException: ClassLoader mismatch detected.
A: jdk.internal.loader.ClassLoaders$AppClassLoader@5ffd2b27
B: dalvik.system.PathClassLoader[app]
C: jdk.internal.loader.ClassLoaders$PlatformClassLoader@33065d67
D: jdk.internal.loader.ClassLoaders$AppClassLoader@5ffd2b27
E: org.chromium.chrome.browser.base.SplitChromeApplication@712625fd
```
