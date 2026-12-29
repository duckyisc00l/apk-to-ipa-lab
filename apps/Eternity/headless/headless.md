SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy
- ContentResolver.openAssetFileDescriptor android.resource
- BitmapShader

## Exploring (taps on the app's screens)
- tap 'Search' -> opened SearchActivity
- tap 'Sort' -> opened a dialog
- tap 'Eternity' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'New' -> nothing changed
- tap 'Local' -> the screen changed
- tap 'Active' -> nothing changed
- tap 'All' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 84 views measured
- one-view relayout: 0.26 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 14.8 ms, worst 41.7 ms over 8 taps
- frame rate after taps: 59.1 fps (11 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.toldi.infinityforlemmy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/Glide: Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/RetrofitHolder: Access token changed
W/DefaultTrackSelector: Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.
droid-missing: ContentResolver.openInputStream android.resource://eu.toldi.infinityforlemmy
droid-missing: ContentResolver.openAssetFileDescriptor android.resource
droid-missing: BitmapShader
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7b2c78fd-756b-4680-ae34-af06be61457f, tags={ eu.toldi.infinityforlemmy.PullNotificationWorker } ]
I/ViewTarget: Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus androidx.appcompat.widget.AppCompatEditText{6f044c58 id 7f0a07b0}
droid: focus androidx.appcompat.widget.AppCompatEditText{6f044c58 id 7f0a07b0}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Glide: Load failed for https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp with size [72x72]
class com.bumptech.glide.load.engine.GlideException: Failed to load resource
There were 5 root causes:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
  Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{DirectByteBufferR->Object->Drawable}, REMOTE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
There were 2 root causes:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->GifDrawable->Drawable}
    Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->Bitmap->Drawable}
There was 1 root cause:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.lang.IllegalArgumentException: MediaDataSource is not supported
    Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->BitmapDrawable->Drawable}
There was 1 root cause:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.lang.IllegalArgumentException: MediaDataSource is not supported
  Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{FileInputStream->Object->Drawable}, REMOTE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
    Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->GifDrawable->Drawable}
    Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->Bitmap->Drawable}
    Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->BitmapDrawable->Drawable}
  Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{ParcelFileDescriptor->Object->Drawable}, REMOTE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
There were 3 root causes:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ParcelFileDescriptor->Bitmap->Drawable}
There were 2 root causes:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 2): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
      Cause (2 of 2): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
    Cause (2 of 2): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ParcelFileDescriptor->BitmapDrawable->Drawable}
There was 1 root cause:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS

I/Glide: Root cause (1 of 5)
java.lang.IllegalArgumentException: MediaDataSource is not supported
	at android.media.MediaMetadataRetriever.setDataSource(MediaMetadataRetriever.java:67)
	at androidx.exifinterface.media.ExifInterface$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)

I/Glide: Root cause (2 of 5)
java.lang.IllegalArgumentException: MediaDataSource is not supported
	at android.media.MediaMetadataRetriever.setDataSource(MediaMetadataRetriever.java:67)
	at androidx.exifinterface.media.ExifInterface$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)

I/Glide: Root cause (3 of 5)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 41 more

I/Glide: Root cause (4 of 5)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 41 more

I/Glide: Root cause (5 of 5)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 41 more

W/Glide: Load failed for https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp with size [72x72]
class com.bumptech.glide.load.engine.GlideException: Failed to load resource
There were 10 root causes:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
  Cause (1 of 6): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{DirectByteBufferR->Object->Drawable}, DATA_DISK_CACHE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
There were 2 root causes:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->GifDrawable->Drawable}
    Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->Bitmap->Drawable}
There was 1 root cause:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.lang.IllegalArgumentException: MediaDataSource is not supported
    Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->BitmapDrawable->Drawable}
There was 1 root cause:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.lang.IllegalArgumentException: MediaDataSource is not supported
  Cause (2 of 6): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{FileInputStream->Object->Drawable}, DATA_DISK_CACHE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
    Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->GifDrawable->Drawable}
    Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->Bitmap->Drawable}
    Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->BitmapDrawable->Drawable}
  Cause (3 of 6): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{ParcelFileDescriptor->Object->Drawable}, DATA_DISK_CACHE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
There were 3 root causes:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ParcelFileDescriptor->Bitmap->Drawable}
There were 2 root causes:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 2): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
      Cause (2 of 2): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
    Cause (2 of 2): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ParcelFileDescriptor->BitmapDrawable->Drawable}
There was 1 root cause:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
  Cause (4 of 6): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{DirectByteBufferR->Object->Drawable}, REMOTE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
There were 2 root causes:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->GifDrawable->Drawable}
    Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->Bitmap->Drawable}
There was 1 root cause:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.lang.IllegalArgumentException: MediaDataSource is not supported
    Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{DirectByteBufferR->BitmapDrawable->Drawable}
There was 1 root cause:
java.lang.IllegalArgumentException(MediaDataSource is not supported)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.lang.IllegalArgumentException: MediaDataSource is not supported
  Cause (5 of 6): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{FileInputStream->Object->Drawable}, REMOTE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
    Cause (1 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->GifDrawable->Drawable}
    Cause (2 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->Bitmap->Drawable}
    Cause (3 of 3): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{FileInputStream->BitmapDrawable->Drawable}
  Cause (6 of 6): class com.bumptech.glide.load.engine.GlideException: Failed LoadPath{ParcelFileDescriptor->Object->Drawable}, REMOTE, https://lemmy.world/pictrs/image/64bfcc49-c61e-44c8-9908-037f6bf61361.webp
There were 3 root causes:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
    Cause (1 of 2): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ParcelFileDescriptor->Bitmap->Drawable}
There were 2 root causes:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 2): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
      Cause (2 of 2): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
    Cause (2 of 2): class com.bumptech.glide.load.engine.GlideException: Failed DecodePath{ParcelFileDescriptor->BitmapDrawable->Drawable}
There was 1 root cause:
java.io.IOException(android.system.ErrnoException: lseek failed: ENOSYS)
 call GlideException#logRootCauses(String) for more detail
      Cause (1 of 1): class java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS

I/Glide: Root cause (1 of 10)
java.lang.IllegalArgumentException: MediaDataSource is not supported
	at android.media.MediaMetadataRetriever.setDataSource(MediaMetadataRetriever.java:67)
	at androidx.exifinterface.media.ExifInterface$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)

I/Glide: Root cause (2 of 10)
java.lang.IllegalArgumentException: MediaDataSource is not supported
	at android.media.MediaMetadataRetriever.setDataSource(MediaMetadataRetriever.java:67)
	at androidx.exifinterface.media.ExifInterface$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)

I/Glide: Root cause (3 of 10)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 35 more

I/Glide: Root cause (4 of 10)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 35 more

I/Glide: Root cause (5 of 10)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 35 more

I/Glide: Root cause (6 of 10)
java.lang.IllegalArgumentException: MediaDataSource is not supported
	at android.media.MediaMetadataRetriever.setDataSource(MediaMetadataRetriever.java:67)
	at androidx.exifinterface.media.ExifInterface$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)

I/Glide: Root cause (7 of 10)
java.lang.IllegalArgumentException: MediaDataSource is not supported
	at android.media.MediaMetadataRetriever.setDataSource(MediaMetadataRetriever.java:67)
	at androidx.exifinterface.media.ExifInterface$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder$ByteBufferInitializer.initialize(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.VideoDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder.decode(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)

I/Glide: Root cause (8 of 10)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 41 more

I/Glide: Root cause (9 of 10)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 41 more

I/Glide: Root cause (10 of 10)
java.io.IOException: android.system.ErrnoException: lseek failed: ENOSYS
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder.rewind(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.rewindAndGet(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResourceWithList(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decodeResource(Unknown Source)
	at com.bumptech.glide.load.engine.DecodePath.decode(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.loadWithExceptionList(Unknown Source)
	at com.bumptech.glide.load.engine.LoadPath.load(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runLoadPath(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromFetcher(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.FileLoader$FileFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.decodeFromRetrievedData(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.onDataFetcherReady(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.onDataReady(Unknown Source)
	at com.bumptech.glide.load.model.ByteBufferFileLoader$ByteBufferFetcher.loadData(Unknown Source)
	at com.bumptech.glide.load.engine.DataCacheGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.SourceGenerator.startNext(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runGenerators(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.runWrapped(Unknown Source)
	at com.bumptech.glide.load.engine.DecodeJob.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at com.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory$1.run(Unknown Source)
Caused by: android.system.ErrnoException: lseek failed: ENOSYS
	at android.system.Os.lseek(Os.java:118)
	... 41 more

```
