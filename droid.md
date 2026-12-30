# Android-lite: CapybaraB

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 34 files in the APK, 0 under names that start with a dot
own APK kept for native code: 17M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 787 classes
ctorfix: 113 shared return tails copied onto their paths in 62 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 52 with too small a max stack, 32 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
app classes: 785 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 48
compat: 3 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.4% (3303 of 3322 framework uses), 4 missing classes, 11 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1222 classes, 5756 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.http.SslError (3)
- android.webkit.ClientCertRequest (2)
- android.webkit.RenderProcessGoneDetail (2)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)
- android.net.ConnectivityManager.getBackgroundDataSetting()Z (1)
- android.webkit.WebSettings.setLightTouchEnabled(Z)V (1)
- android.webkit.WebViewClient.onFormResubmission(Landroid/webkit/WebView;Landroid/os/Message;Landroid/os/Message;)V (1)
- android.webkit.WebViewClient.onReceivedClientCertRequest(Landroid/webkit/WebView;Landroid/webkit/ClientCertRequest;)V (1)
- android.webkit.WebViewClient.onReceivedHttpAuthRequest(Landroid/webkit/WebView;Landroid/webkit/HttpAuthHandler;Ljava/lang/String;Ljava/lang/String;)V (1)
- android.webkit.WebViewClient.onReceivedLoginRequest(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V (1)
- android.webkit.WebViewClient.onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V (1)
- android.webkit.WebViewClient.onUnhandledKeyEvent(Landroid/webkit/WebView;Landroid/view/KeyEvent;)V (1)
- android.webkit.WebViewClient.shouldOverrideKeyEvent(Landroid/webkit/WebView;Landroid/view/KeyEvent;)Z (1)

## Missing uses by package
- android.webkit: 12
- android.net.http: 3
- android.media: 2
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 5756 app methods have code the JVM cannot map
lx: translated and assembled on Linux (186M for both iPhone and Simulator)
autostub: 7 classes generated (1 overrides inherited from the runtime), 11 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Revenko.org.CapybaraAdventure density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (4 files),armeabi-v7a (4 files)
download sha1 a703efe9fc20a906f8896ae38b9946e3f47d2120, sha256 552b731aa6b6c50871ac218c65665669c089ddb09ec780f414c18e3d685b5730
java library: 18 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 7 classes generated (1 overrides inherited from the runtime), 11 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Capybara Adventure 1.1.4 (10), orientation landscape
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 6382 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: OpenGL ES through Metal (ANGLE) linked in
lx: translated _burst_generated il2cpp main unity for MobiVM (5 archives per target)
    lib_burst_generated.so: code 101 KB, data 6 KB, 104 pointers, 149 exports, ADRP re-aimed 924, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libil2cpp.so: code 60694 KB, data 7057 KB, 433106 pointers, 2358 exports, ADRP re-aimed 385508, canary loads 0, thread pointer stubs 1837, unwind table fixes 6659
    libmain.so: code 3 KB, data 4 KB, 20 pointers, 8 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libunity.so: code 17488 KB, data 1313 KB, 29320 pointers, 6 exports, ADRP re-aimed 35424, canary loads 0, thread pointer stubs 2731, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5038 instructions moved to stubs that keep it per thread
    imports: 411 bound (236 shim), 2 missing: __system_property_read gethostbyaddr
    lx: arm64: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (388 KB))
    lx: arm64-simulator: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB))
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 3158 (no earlier build here)
Simulator build: exit 0 in 210 s
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in CapybaraB.app
classes unchanged since the last arm64 build: 0 of 3158 (no earlier build here)
