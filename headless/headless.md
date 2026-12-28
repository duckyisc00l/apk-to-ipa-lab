SUMMARY: FAIL (app errors logged)

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
STOPPED: signal 11 at libhermes.so+0x43b80, address 0x7f42e7414030

## Missing Android features hit

## App errors (first line of each)
- droid-crash: native code stopped: signal 11 at libhermes.so+0x43b80, address 0x7f42e7414030

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 13 views measured
- one-view relayout: 0.03 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.controlloid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/SoLoader: init start
D/SoLoader: adding system library source: /vendor/lib
D/SoLoader: adding system library source: /system/lib
D/SoLoader: adding application source: com.facebook.soloader.DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]
D/SoLoader: adding backup source from : com.facebook.soloader.ApkSoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main flags = 1]
D/SoLoader: Preparing SO source: com.facebook.soloader.DirectorySoSource[root = /system/lib flags = 2]
D/SoLoader: Preparing SO source: com.facebook.soloader.DirectorySoSource[root = /vendor/lib flags = 2]
D/SoLoader: Preparing SO source: com.facebook.soloader.DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]
D/SoLoader: Preparing SO source: com.facebook.soloader.ApkSoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main flags = 1]
V/fb-UnpackingSoSource: locked dso store /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main
V/fb-UnpackingSoSource: deps mismatch on deps store: regenerating
V/fb-UnpackingSoSource: so store dirty: regenerating
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libc++_shared.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfb.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfolly_futures.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfolly_json.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libglog.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libglog_init.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libhermes-executor-release.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libhermes.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libimagepipeline.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjsijniprofiler.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjsinspector.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libnative-filters.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libnative-imagetranscoder.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libreactnativeblob.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libreactnativejni.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libyoga.so: deferring to libdir
V/fb-UnpackingSoSource: regenerating DSO store com.facebook.soloader.ApkSoSource
V/fb-UnpackingSoSource: Finished regenerating DSO store com.facebook.soloader.ApkSoSource
V/fb-UnpackingSoSource: starting syncer worker
V/fb-UnpackingSoSource: releasing dso store lock for /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main (from syncer thread)
V/fb-UnpackingSoSource: not releasing dso store lock for /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main (syncer thread started)
D/SoLoader: init finish: 4 SO sources prepared
D/SoLoader: init exiting
D/SoLoader: About to load: libjscexecutor.so
D/SoLoader: libjscexecutor.so not found on /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main
D/SoLoader: libjscexecutor.so not found on /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle
D/SoLoader: libjscexecutor.so not found on /vendor/lib
D/SoLoader: libjscexecutor.so not found on /system/lib
E/SoLoader: couldn't find DSO to load: libjscexecutor.so
D/ReactNative: ReactInstanceManager.ctor()
D/SoLoader: init exiting
D/ReactNative: ReactInstanceManager.createReactContextInBackground()
D/ReactNative: ReactInstanceManager.recreateReactContextInBackgroundInner()
D/ReactNative: ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()
D/ReactNative: ReactInstanceManager.recreateReactContextInBackground()
D/ReactNative: ReactInstanceManager.runCreateReactContextOnNewThread()
D/SoLoader: About to load: libfb.so
D/SoLoader: libfb.so not found on /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main
D/SoLoader: libfb.so found on /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle
D/SoLoader: Not resolving dependencies for libfb.so
D/SoLoader: Loaded: libfb.so
D/ReactNative: ReactInstanceManager.createReactContext()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ReactNative: Initializing React Xplat Bridge.
D/ReactNative: Initializing React Xplat Bridge before initializeBridge
droid-crash: native code stopped: signal 11 at libhermes.so+0x43b80, address 0x7f42e7414030
W/unknown:ReactNative: Unable to dispatch touch to JS as the catalyst instance has not been attached
W/unknown:ReactNative: Unable to dispatch touch to JS as the catalyst instance has not been attached
```
