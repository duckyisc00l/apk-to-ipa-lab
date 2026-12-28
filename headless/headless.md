SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: uncaught on create_react_context: java.lang.UnsatisfiedLinkError: couldn't find DSO to load: libreactnativejni.so caused by: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnativejni.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnati

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.07 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.php_tech.piggybudget density 3.0 screen 1170x2289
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
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfb.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libfolly_json.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libglog.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libglog_init.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libgnustl_shared.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libicu_common.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libimagepipeline.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjsc.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjscexecutor.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libjsinspector.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libreactnativejni.so: deferring to libdir
D/ApkSoSource: not allowing consideration of lib/arm64-v8a/libyoga.so: deferring to libdir
V/fb-UnpackingSoSource: regenerating DSO store com.facebook.soloader.ApkSoSource
V/fb-UnpackingSoSource: Finished regenerating DSO store com.facebook.soloader.ApkSoSource
V/fb-UnpackingSoSource: starting syncer worker
V/fb-UnpackingSoSource: releasing dso store lock for /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main (from syncer thread)
V/fb-UnpackingSoSource: not releasing dso store lock for /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main (syncer thread started)
D/SoLoader: init finish: 4 SO sources prepared
D/SoLoader: init exiting
D/ReactNative: ReactInstanceManager.ctor()
D/SoLoader: init exiting
D/ReactNative: ReactInstanceManager.createReactContextInBackground()
D/ReactNative: ReactInstanceManager.recreateReactContextInBackgroundInner()
D/ReactNative: ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()
D/ReactNative: ReactInstanceManager.recreateReactContextInBackground()
D/ReactNative: ReactInstanceManager.runCreateReactContextOnNewThread()
D/SoLoader: About to load: libreactnativejni.so
D/SoLoader: libreactnativejni.so not found on /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/lib-main
D/SoLoader: libreactnativejni.so found on /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle
D/SoLoader: Not resolving dependencies for libreactnativejni.so
E/SoLoader: couldn't find DSO to load: libreactnativejni.so caused by: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnativejni.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnativejni.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
droid-crash: uncaught on create_react_context: java.lang.UnsatisfiedLinkError: couldn't find DSO to load: libreactnativejni.so caused by: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnativejni.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnativejni.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
	at com.facebook.soloader.SoLoader.doLoadLibraryBySoName(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibraryBySoName(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibrary(Unknown Source)
	at com.facebook.soloader.SoLoader.loadLibrary(Unknown Source)
	at com.facebook.react.bridge.ReactBridge.staticInit(Unknown Source)
	at com.facebook.react.bridge.NativeMap.<clinit>(Unknown Source)
	at com.facebook.react.jscexecutor.JSCExecutorFactory.create(Unknown Source)
	at com.facebook.react.ReactInstanceManager$5.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

```
