# Android-lite: Parti

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 284K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1108 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 1081 (dropped 27 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 48
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 28 files from the APK added to app.jar
coverage: 98.5% (3282 of 3331 framework uses), 11 missing classes, 16 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.ImageReader$Builder (10)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.hardware.SyncFence (2)
- android.view.InputDevice$MotionRange (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.text.DynamicLayout (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.Image.getFence()Landroid/hardware/SyncFence; (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer; (1)
- android.view.InputDevice.getMotionRange(I)Landroid/view/InputDevice$MotionRange; (1)
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V (1)
- android.view.MotionEvent.getToolMajor(I)F (1)
- android.view.MotionEvent.getToolMinor(I)F (1)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (1)
verify: 0 of 6839 app methods have code the JVM cannot map
autostub: 16 classes generated (12 overrides inherited from the runtime), 15 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.example.parti.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.gitlab.carsten_scholtes.parti density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at o.d.f(Unknown Source)
	at io.flutter.embedding.engine.d.<init>(Unknown Source)
	at io.flutter.embedding.android.g.I(Unknown Source)
	at io.flutter.embedding.android.g.q(Unknown Source)
	at io.flutter.embedding.android.f.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at o.d$a.b(Unknown Source)
	at o.d$a.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start com.example.parti.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at o.d.f(Unknown Source)
	at io.flutter.embedding.engine.d.<init>(Unknown Source)
	at io.flutter.embedding.android.g.I(Unknown Source)
	at io.flutter.embedding.android.g.q(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.example.parti.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/ (3)
native code folders in the APK: arm64-v8a (2 files)

## machine code at the reported addresses

### libflutter.so 0x985c28
```
0000000000449b54 <JNI_OnLoad>:
  985bc8:      	mov	w3, #0x9                // =9
  985bcc:      	b	0x9bb190 <__memcpy_chk@plt>
  985bd0:      	add	x0, sp, #0x8
  985bd4:      	add	x1, sp, #0x2c
  985bd8:      	str	w8, [sp, #0x2c]
  985bdc:      	b	0x4bc870 <JNI_OnLoad+0x72d1c>
  985be0:      	mov	x3, x21
  985be4:      	mov	x4, x20
  985be8:      	ret
  985bec:      	ldur	x8, [x8, #-0x18]
  985bf0:      	add	x0, x20, x8
  985bf4:      	b	0x5c29c8 <JNI_OnLoad+0x178e74>
  985bf8:      	ldur	x8, [x8, #-0x18]
  985bfc:      	add	x0, x27, x8
  985c00:      	b	0x5c29c8 <JNI_OnLoad+0x178e74>
  985c04:      	add	x8, x8, #0x1
  985c08:      	ucvtf	s0, x8
  985c0c:      	ret
  985c10:      	ldr	x8, [x0]
  985c14:      	ldr	x8, [x8, #0x120]
  985c18:      	br	x8
  985c1c:      	mov	x19, x0
  985c20:      	ldr	x8, [x19, #-0x8]!
  985c24:      	ret
  985c28:      	mov	x19, x0
  985c2c:      	b	0x468cf4 <JNI_OnLoad+0x1f1a0>
  985c30:      	mov	x21, x0
  985c34:      	add	x0, sp, #0x110
  985c38:      	add	x1, sp, #0x30
  985c3c:      	b	0x73863c <JNI_OnLoad+0x2eeae8>
  985c40:      	mov	x21, x0
  985c44:      	mov	x0, x20
strings the code before it uses:
  0x985638: ../../flutter/third_party/skia/src/sksl/ir/SkSLType.cpp
  0x985af8: ../../third_party/boringssl/src/ssl/tls13_server.cc
symbols around it:
out/work/dec/lib/arm64-v8a/libflutter.so: no symbols
0000000000449b54 T JNI_OnLoad
```

### libflutter.so 0x9899ac
```
0000000000449b54 <JNI_OnLoad>:
  98994c:      	ldp	x14, x4, [x1]
  989950:      	lsl	w13, w2, #1
  989954:      	mov	w5, #0x1                // =1
  989958:      	ldr	w6, [x0, #0x88]
  98995c:      	ldp	x12, x11, [x10, #0x20]
  989960:      	bfi	w5, w2, #1, #31
  989964:      	ldp	x15, x16, [x10, #0x30]
  989968:      	ret
  98996c:      	stp	xzr, xzr, [sp, #0x8]
  989970:      	str	xzr, [sp, #0x18]
  989974:      	ret
  989978:      	ldp	x10, x9, [x0, #0x20]
  98997c:      	mov	w8, #0x27               // =39
  989980:      	mov	x11, #-0xfd8            // =-4056
  989984:      	add	x9, x9, x10
  989988:      	ldr	x10, [x0, #0x8]
  98998c:      	sub	x9, x9, #0x1
  989990:      	udiv	x8, x9, x8
  989994:      	ldr	x10, [x10, x8, lsl #3]
  989998:      	nop
  98999c:      	madd	x8, x8, x11, x10
  9899a0:      	mov	w10, #0x68              // =104
  9899a4:      	madd	x0, x9, x10, x8
  9899a8:      	ret
  9899ac:      	ldr	x1, [x19, #0x10]
  9899b0:      	mov	x19, x0
  9899b4:      	ret
  9899b8:      	mov	x2, x20
  9899bc:      	b	0x46f0b8 <JNI_OnLoad+0x25564>
  9899c0:      	add	x1, sp, #0x20
  9899c4:      	mov	x0, x21
  9899c8:      	ret
strings the code before it uses:
  (no strings)
symbols around it:
out/work/dec/lib/arm64-v8a/libflutter.so: no symbols
0000000000449b54 T JNI_OnLoad
```

### libflutter.so 0x989dec
```
0000000000449b54 <JNI_OnLoad>:
  989d8c:      	add	w26, w8, w0
  989d90:      	ldr	x30, [sp], #0x10
  989d94:      	ret
  989d98:      	mov	x0, x22
  989d9c:      	b	0x9bb940 <memcpy@plt>
  989da0:      	mov	w1, #0x11               // =17
  989da4:      	ldr	x8, [x0]
  989da8:      	ldr	x9, [x8, #0x40]
  989dac:      	add	x8, sp, #0x8
  989db0:      	br	x9
  989db4:      	add	x8, x8, #0x1
  989db8:      	str	x8, [x19, #0x18]
  989dbc:      	ret
  989dc0:      	ldp	x20, x19, [sp, #0x30]
  989dc4:      	ldp	x24, x23, [sp, #0x10]
  989dc8:      	ret
  989dcc:      	ldr	x8, [x0, #0x10]
  989dd0:      	mov	x19, x0
  989dd4:      	ret
  989dd8:      	ldr	x8, [x19]
  989ddc:      	add	x1, x20, #0xf4
  989de0:      	mov	x0, x19
  989de4:      	ldr	x8, [x8, #0x80]
  989de8:      	br	x8
  989dec:      	ldr	x8, [x19]
  989df0:      	mov	x1, x0
  989df4:      	mov	x0, x19
  989df8:      	ldr	x8, [x8, #0xf8]
  989dfc:      	br	x8
  989e00:      	ldr	x8, [x19]
  989e04:      	movi	d1, #0000000000000000
  989e08:      	ldr	s0, [x20, #0x18]
strings the code before it uses:
  (no strings)
symbols around it:
out/work/dec/lib/arm64-v8a/libflutter.so: no symbols
0000000000449b54 T JNI_OnLoad
```
autostub: 16 classes generated (12 overrides inherited from the runtime), 15 members added, 0 filled in
app: Parti 1.0.0 (104), orientation any
icon: lab-appicon.png, with an asset catalog
lx: translated app flutter for MobiVM (3 archives per target)
    libapp.so: code 4683 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x1b0050, BSS at 0x4a0000, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x1c65d0, BSS at 0x4a0018, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 9966 KB, data 517 KB, 38531 pointers, 3 exports, ADRP re-aimed 14452, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 447 bound (322 shim), 0 missing
Simulator build: exit 0 in 135 s
iPhone build: exit 0 in 149 s
total 64136
drwxr-xr-x   5 runner  staff       160 Dec 15 09:34 .
drwxr-xr-x  11 runner  staff       352 Dec 15 09:31 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 09:34 Parti.app
drwxrwxrwx   3 runner  staff        96 Dec 15 09:33 Parti.app.dSYM
-rw-rw-rw-   1 runner  staff  32437954 Dec 15 09:34 Parti.ipa
