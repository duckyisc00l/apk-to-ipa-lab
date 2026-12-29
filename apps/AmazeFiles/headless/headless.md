SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Folders' -> nothing changed
- tap 'Properties' -> opened a menu or pop-up
- tap 'files' -> the screen changed
- tap 'Dec 29, 2026 | 10:54 AM' -> the screen changed
- tap 'No Files' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Home' -> the screen changed
- tap 'Amaze' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 238 views measured
- one-view relayout: 0.47 ms, 56 views measured

## Speed on the bench (taps)
- tap response: median 5.4 ms, worst 7.6 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.amaze.filemanager density 3.0 screen 1170x2289
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/ACRA: ACRA is enabled for com.amaze.filemanager, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/RecyclerView: No adapter attached; skipping layout
E/RecyclerView: No adapter attached; skipping layout
E/GlideExecutor: Request threw uncaught throwable
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

W/Glide: Load failed for [2131230971] with dimensions [72x72]
class com.bumptech.glide.load.engine.GlideException: Failed to load resource
There were 2 root causes:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
java.lang.NullPointerException(null)
 call GlideException#logRootCauses(String) for more detail
  Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Fetching data failed, class java.io.InputStream, LOCAL
There was 1 root cause:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 1): class android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
  Cause (2 of 2): class java.lang.NullPointerException: 

I/Glide: Root cause (1 of 2)
android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
	at android.content.res.Resources.openRawResource(Resources.java:140)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

I/Glide: Root cause (2 of 2)
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

W/Glide: Load failed for [2131230971] with dimensions [72x72]
class com.bumptech.glide.load.engine.GlideException: Failed to load resource
There were 2 root causes:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
java.lang.NullPointerException(null)
 call GlideException#logRootCauses(String) for more detail
  Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Fetching data failed, class java.io.InputStream, LOCAL
There was 1 root cause:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 1): class android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
  Cause (2 of 2): class java.lang.NullPointerException: 

I/Glide: Root cause (1 of 2)
android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
	at android.content.res.Resources.openRawResource(Resources.java:140)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

I/Glide: Root cause (2 of 2)
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

D/ProfileInstaller: Installing profile for com.amaze.filemanager
W/Glide: Load failed for [2131230971] with dimensions [72x72]
class com.bumptech.glide.load.engine.GlideException: Failed to load resource
There were 2 root causes:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
java.lang.NullPointerException(null)
 call GlideException#logRootCauses(String) for more detail
  Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Fetching data failed, class java.io.InputStream, LOCAL
There was 1 root cause:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 1): class android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
  Cause (2 of 2): class java.lang.NullPointerException: 

E/GlideExecutor: Request threw uncaught throwable
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

I/Glide: Root cause (1 of 2)
android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
	at android.content.res.Resources.openRawResource(Resources.java:140)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

I/Glide: Root cause (2 of 2)
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

droid: focus androidx.appcompat.widget.AppCompatEditText{5ee34b1b id 7f0902d8}
droid: focus androidx.appcompat.widget.AppCompatEditText{5ee34b1b id 7f0902d8}
E/GlideExecutor: Request threw uncaught throwable
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

W/Glide: Load failed for [2131230971] with dimensions [72x72]
class com.bumptech.glide.load.engine.GlideException: Failed to load resource
There were 2 root causes:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
java.lang.NullPointerException(null)
 call GlideException#logRootCauses(String) for more detail
  Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Fetching data failed, class java.io.InputStream, LOCAL
There was 1 root cause:
android.content.res.Resources$NotFoundException(raw ic_grid_folder_new)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 1): class android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
  Cause (2 of 2): class java.lang.NullPointerException: 

I/Glide: Root cause (1 of 2)
android.content.res.Resources$NotFoundException: raw ic_grid_folder_new
	at android.content.res.Resources.openRawResource(Resources.java:140)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

I/Glide: Root cause (2 of 2)
java.lang.NullPointerException
	at java.base/java.io.File.<init>(File.java:361)
	at android.content.res.Resources.openRawResourceFd(Resources.java:144)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherFailed(Unknown Source)
	at androidx.cardview.widget.CardView$1.onLoadFailed(Unknown Source)
	at com.bumptech.glide.load.model.DirectResourceLoader$ResourceDataFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at org.greenrobot.eventbus.AsyncPoster.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at okio.AsyncTimeout$Watchdog.run(Unknown Source)

```
