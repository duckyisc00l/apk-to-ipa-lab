# Android-lite: CapybaraThreads

android.jar: /tmp/android-34.jar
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
app classes: 785 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 48
compat: 3 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.4% (3303 of 3322 framework uses), 4 missing classes, 11 missing members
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
autostub: 7 classes generated (1 overrides inherited from the runtime), 11 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: the main thread after 5 minutes
    "main" #1 prio=5 os_prio=0 cpu=698.38ms elapsed=200.21s tid=0x0000ffcb8002bda0 nid=0xe8b waiting on condition  [0x0000ffcb86d6c000]
       java.lang.Thread.State: TIMED_WAITING (sleeping)
    	at java.lang.Thread.sleep(java.base@17.0.21.1/Native Method)
    	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:163)
    	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
    	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
    	at lab.droid.headless.Main.main(Main.java:78)
    

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
"main" TIMED_WAITING
	at java.base@17.0.21.1/java.lang.Thread.sleep(Native Method)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:163)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:78)
[171.561s] Safepoint "ThreadDump", Time since last: 21524994948 ns, Reaching safepoint: 27046 ns, Cleanup: 6855 ns, At safepoint: 67160 ns, Total: 101061 ns
[200.214s] Safepoint "PrintThreads", Time since last: 28651930021 ns, Reaching safepoint: 17515 ns, Cleanup: 3320 ns, At safepoint: 563916 ns, Total: 584751 ns
[200.214s] Safepoint "PrintJNI", Time since last: 21879 ns, Reaching safepoint: 440 ns, Cleanup: 256 ns, At safepoint: 2487 ns, Total: 3183 ns
[200.214s] Safepoint "FindDeadlocks", Time since last: 7680 ns, Reaching safepoint: 316 ns, Cleanup: 124 ns, At safepoint: 2776 ns, Total: 3216 ns
[210.036s] Safepoint "ThreadDump", Time since last: 9822601283 ns, Reaching safepoint: 4724 ns, Cleanup: 3324 ns, At safepoint: 15499 ns, Total: 23547 ns
	at java.util.concurrent.DelayQueue.take(java.base@17.0.21.1/DelayQueue.java:217)
	at android.os.Looper.loop(Looper.java:45)
	at android.os.HandlerThread.run(HandlerThread.java:14)

"G1 Refine#1" os_prio=0 cpu=0.13ms elapsed=200.00s tid=0x0000ffcb50000e50 nid=0xea3 runnable  

"GC Thread#3" os_prio=0 cpu=6.40ms elapsed=200.01s tid=0x0000ffcb4c006650 nid=0xea2 runnable  

"GC Thread#2" os_prio=0 cpu=10.54ms elapsed=200.01s tid=0x0000ffcb4c005bf0 nid=0xea1 runnable  

"GC Thread#1" os_prio=0 cpu=8.53ms elapsed=200.01s tid=0x0000ffcb4c005190 nid=0xea0 runnable  

"VM Periodic Task Thread" os_prio=0 cpu=22.05ms elapsed=200.19s tid=0x0000ffcb801bff70 nid=0xe9c waiting on condition  

"VM Thread" os_prio=0 cpu=5.94ms elapsed=200.20s tid=0x0000ffcb801687f0 nid=0xe91 runnable  

"G1 Service" os_prio=0 cpu=11.03ms elapsed=200.21s tid=0x0000ffcb80135300 nid=0xe90 runnable  

"G1 Refine#0" os_prio=0 cpu=2.11ms elapsed=200.21s tid=0x0000ffcb801343e0 nid=0xe8f runnable  

"G1 Conc#0" os_prio=0 cpu=0.03ms elapsed=200.21s tid=0x0000ffcb8007a7c0 nid=0xe8e runnable  

"G1 Main Marker" os_prio=0 cpu=0.05ms elapsed=200.21s tid=0x0000ffcb80079830 nid=0xe8d runnable  

"GC Thread#0" os_prio=0 cpu=9.00ms elapsed=200.21s tid=0x0000ffcb80068390 nid=0xe8c runnable  

JNI global refs: 177, weak refs: 2

Heap
 garbage-first heap   total 258048K, used 43401K [0x0000000080000000, 0x0000000100000000)
  region size 1024K, 25 young (25600K), 4 survivors (4096K)
 Metaspace       used 17251K, committed 17472K, reserved 1114112K
  class space    used 1946K, committed 2048K, reserved 1048576K

droid-watch: step 'wait 60000' running 38 s, heap 44 of 2048 MB; main thread TIMED_WAITING
	at java.base@17.0.21.1/java.lang.Thread.sleep(Native Method)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:163)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:78)

## Not covered yet: Android parts the app called while running (calls)
- android.webkit.WebSettings.setLightTouchEnabled() (1)
- android.net.ConnectivityManager.getBackgroundDataSetting() (1)
