# Android-lite: CapybaraAdventure

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 34 files in the APK, 0 under names that start with a dot
own APK kept for native code: 17M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 787 classes
ctorfix: 113 shared return tails copied onto their paths in 62 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 52 with too small a max stack, 32 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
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
- one-view relayout: 0.06 ms, 8 views measured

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

## machine code at the reported addresses

### libunity.so uses of "Failed to load Il2CPP"
```
string at 0xe4c09b
used at 0x39a198
libunity.so 0x39a198
```

### libunity.so 0x3b4130
```
00000000003b2244 <JNI_OnUnload>:
  3b3f30:      	adrp	x0, 0x11e3000
  3b3f34:      	adrp	x1, 0x115d000
  3b3f38:      	adrp	x2, 0x11e3000
  3b3f3c:      	add	x0, x0, #0x528
  3b3f40:      	add	x1, x1, #0xca4
  3b3f44:      	add	x2, x2, #0x5a9
  3b3f48:      	b	0x3b3ee0 <JNI_OnUnload+0x1c9c>
  3b3f4c:      	stp	x19, x30, [sp, #-0x10]!
  3b3f50:      	adrp	x19, 0x11e3000
  3b3f54:      	ldrb	w8, [x19, #0x5b0]
  3b3f58:      	cmp	w8, #0x1
  3b3f5c:      	b.ne	0x3b3f6c <JNI_OnUnload+0x1d28>
  3b3f60:      	adrp	x8, 0x11e3000
  3b3f64:      	ldr	w0, [x8, #0x5ac]
  3b3f68:      	b	0x3b3fbc <JNI_OnUnload+0x1d78>
  3b3f6c:      	adrp	x0, 0x11e3000
  3b3f70:      	add	x0, x0, #0x568
  3b3f74:      	mov	w1, wzr
  3b3f78:      	bl	0x22c238 <.text+0x17afb8>
  3b3f7c:      	mov	w8, #0x7fffffff         // =2147483647
  3b3f80:      	cmp	w0, w8
  3b3f84:      	adrp	x8, 0x11e3000
  3b3f88:      	b.ne	0x3b3f94 <JNI_OnUnload+0x1d50>
  3b3f8c:      	ldr	w0, [x8, #0x5ac]
  3b3f90:      	b	0x3b3fb0 <JNI_OnUnload+0x1d6c>
  3b3f94:      	cmn	w0, #0x14
  3b3f98:      	b.ge	0x3b3fa4 <JNI_OnUnload+0x1d60>
  3b3f9c:      	mov	w0, #-0x14              // =-20
  3b3fa0:      	b	0x3b3fb0 <JNI_OnUnload+0x1d6c>
  3b3fa4:      	cmp	w0, #0x13
  3b3fa8:      	mov	w9, #0x13               // =19
  3b3fac:      	csel	w0, w0, w9, lt
  3b3fb0:      	str	w0, [x8, #0x5ac]
  3b3fb4:      	mov	w8, #0x1                // =1
  3b3fb8:      	strb	w8, [x19, #0x5b0]
  3b3fbc:      	ldp	x19, x30, [sp], #0x10
  3b3fc0:      	ret
  3b3fc4:      	mov	w0, #-0x1               // =-1
  3b3fc8:      	ret
  3b3fcc:      	stp	x19, x30, [sp, #-0x10]!
  3b3fd0:      	bl	0x38eeec <UnitySwappy_injectTracer+0x5ed8>
  3b3fd4:      	mov	w19, w0
  3b3fd8:      	bl	0x38ef6c <UnitySwappy_injectTracer+0x5f58>
  3b3fdc:      	mvn	w8, w19
  3b3fe0:      	and	w8, w8, #0x1
  3b3fe4:      	sub	w8, w0, w8
  3b3fe8:      	cmp	w8, #0x8
  3b3fec:      	mov	w9, #0x8                // =8
  3b3ff0:      	csel	w0, w8, w9, gt
  3b3ff4:      	ldp	x19, x30, [sp], #0x10
  3b3ff8:      	ret
  3b3ffc:      	stp	x19, x30, [sp, #-0x10]!
  3b4000:      	bl	0x38eeec <UnitySwappy_injectTracer+0x5ed8>
  3b4004:      	mov	w19, w0
  3b4008:      	bl	0x38ef6c <UnitySwappy_injectTracer+0x5f58>
  3b400c:      	mvn	w8, w19
  3b4010:      	and	w8, w8, #0x1
  3b4014:      	sub	w0, w0, w8
  3b4018:      	ldp	x19, x30, [sp], #0x10
  3b401c:      	ret
  3b4020:      	str	x30, [sp, #-0x10]!
  3b4024:      	bl	0x38eeec <UnitySwappy_injectTracer+0x5ed8>
  3b4028:      	tbz	w0, #0x0, 0x3b4034 <JNI_OnUnload+0x1df0>
  3b402c:      	ldr	x30, [sp], #0x10
  3b4030:      	b	0x38efb4 <UnitySwappy_injectTracer+0x5fa0>
  3b4034:      	bl	0x38ddb8 <UnitySwappy_injectTracer+0x4da4>
  3b4038:      	sub	w0, w0, #0x1
  3b403c:      	ldr	x30, [sp], #0x10
  3b4040:      	ret
  3b4044:      	str	x30, [sp, #-0x10]!
  3b4048:      	bl	0x38eeec <UnitySwappy_injectTracer+0x5ed8>
  3b404c:      	tbz	w0, #0x0, 0x3b4058 <JNI_OnUnload+0x1e14>
  3b4050:      	ldr	x30, [sp], #0x10
  3b4054:      	b	0x38effc <UnitySwappy_injectTracer+0x5fe8>
  3b4058:      	mov	w0, #-0x1               // =-1
  3b405c:      	ldr	x30, [sp], #0x10
  3b4060:      	ret
  3b4064:      	mov	w0, #0x1                // =1
  3b4068:      	ret
  3b406c:      	mov	w0, #0x4                // =4
  3b4070:      	ret
  3b4074:      	str	x30, [sp, #-0x10]!
  3b4078:      	adrp	x0, 0x11e3000
  3b407c:      	add	x0, x0, #0x588
  3b4080:      	mov	w1, wzr
  3b4084:      	bl	0x22c238 <.text+0x17afb8>
  3b4088:      	mov	w8, #0x3a800000         // =981467136
  3b408c:      	scvtf	s0, w0
  3b4090:      	fmov	s1, w8
  3b4094:      	cmp	w0, #0x400
  3b4098:      	fmul	s0, s0, s1
  3b409c:      	fmov	s1, #-1.00000000
  3b40a0:      	fcsel	s0, s1, s0, hi
  3b40a4:      	ldr	x30, [sp], #0x10
  3b40a8:      	ret
  3b40ac:      	sub	sp, sp, #0xf0
  3b40b0:      	stp	x23, x22, [sp, #0xc0]
  3b40b4:      	stp	x21, x20, [sp, #0xd0]
  3b40b8:      	stp	x19, x30, [sp, #0xe0]
  3b40bc:      	mov	x22, x0
  3b40c0:      	add	x0, sp, #0xb8
  3b40c4:      	mov	x19, x3
  3b40c8:      	mov	x20, x2
  3b40cc:      	mov	x21, x1
  3b40d0:      	add	x23, sp, #0xb8
  3b40d4:      	bl	0xa14570 <UnitySendMessage+0x61322c>
  3b40d8:      	orr	x0, x23, #0x1
  3b40dc:      	mov	w1, #0x40               // =64
  3b40e0:      	bl	0xa145f4 <UnitySendMessage+0x6132b0>
  3b40e4:      	bl	0x3b1460 <UnitySwappy_injectTracer+0x2844c>
  3b40e8:      	mov	x0, sp
  3b40ec:      	mov	x1, x22
  3b40f0:      	bl	0x233c18 <.text+0x182998>
  3b40f4:      	cbz	x21, 0x3b4104 <JNI_OnUnload+0x1ec0>
  3b40f8:      	mov	x0, sp
  3b40fc:      	mov	x1, x21
  3b4100:      	bl	0x233cec <.text+0x182a6c>
  3b4104:      	cbz	x20, 0x3b4114 <JNI_OnUnload+0x1ed0>
  3b4108:      	mov	x0, sp
  3b410c:      	mov	x1, x20
  3b4110:      	bl	0x233d2c <.text+0x182aac>
  3b4114:      	cbz	x19, 0x3b4124 <JNI_OnUnload+0x1ee0>
  3b4118:      	mov	x0, sp
  3b411c:      	mov	x1, x19
  3b4120:      	bl	0x3b41c8 <JNI_OnUnload+0x1f84>
  3b4124:      	mov	x0, sp
  3b4128:      	mov	x20, sp
  3b412c:      	bl	0x233dd4 <.text+0x182b54>
  3b4130:      	mov	w19, w0
  3b4134:      	bl	0xa1c7a8 <UnitySendMessage+0x61b464>
  3b4138:      	adrp	x8, 0x111b000
  3b413c:      	add	x8, x8, #0x100
  3b4140:      	add	x9, x8, #0x98
  3b4144:      	add	x10, x8, #0xf0
  3b4148:      	add	x11, x8, #0x148
  3b414c:      	add	x12, x8, #0x1a0
strings the code before it uses:
  0x3b3c18: Priority %d for %s is not supported, using %d instead
  0x3b3d1c: 'any' (short)
  0x3b3d38: 'big' (short)
  0x3b3d50: little
  0x3b3dac: Invalid affinity mask 0 (%s) is treated as 'any'
  0x3b413c: ',?#' (short)
  0x3b4148: '|B#' (short)
symbols around it:
out/work/dec/lib/arm64-v8a/libunity.so: no symbols
00000000003b2244 T JNI_OnUnload@@libunity
```

### libunity.so 0x39a198
```
0000000000389014 <UnitySwappy_injectTracer>:
  399e98:      	str	x8, [sp, #0x4f0]
  399e9c:      	stur	q1, [x27, #0x18]
  399ea0:      	stur	q0, [x27, #0x28]
  399ea4:      	str	wzr, [sp, #0x528]
  399ea8:      	str	xzr, [sp, #0x530]
  399eac:      	bl	0x7c4104 <UnitySendMessage+0x3c2dc0>
  399eb0:      	ldrb	w8, [sp, #0xd0]
  399eb4:      	cbnz	w8, 0x399ed0 <UnitySwappy_injectTracer+0x10ebc>
  399eb8:      	ldr	x0, [sp, #0xb0]
  399ebc:      	ldr	w1, [sp, #0xd4]
  399ec0:      	adrp	x2, 0xec0000
  399ec4:      	add	x2, x2, #0x62d
  399ec8:      	mov	w3, #0x20d              // =525
  399ecc:      	bl	0x1633ac <.text+0xb212c>
  399ed0:      	bl	0x16c960 <.text+0xbb6e0>
  399ed4:      	add	x8, sp, #0xaf0
  399ed8:      	add	x19, sp, #0xaf0
  399edc:      	bl	0x3a9788 <UnitySwappy_injectTracer+0x20774>
  399ee0:      	ldrb	w8, [sp, #0xb10]
  399ee4:      	ldr	x9, [sp, #0xaf0]
  399ee8:      	cmp	w8, #0x1
  399eec:      	csel	x19, x19, x9, eq
  399ef0:      	bl	0x16c960 <.text+0xbb6e0>
  399ef4:      	add	x8, sp, #0xa70
  399ef8:      	add	x20, sp, #0xa70
  399efc:      	bl	0x3a9884 <UnitySwappy_injectTracer+0x20870>
  399f00:      	ldrb	w8, [sp, #0xa90]
  399f04:      	ldr	x9, [sp, #0xa70]
  399f08:      	adrp	x0, 0xe4c000
  399f0c:      	add	x0, x0, #0x9
  399f10:      	cmp	w8, #0x1
  399f14:      	csel	x2, x20, x9, eq
  399f18:      	add	x8, sp, #0xb0
  399f1c:      	mov	x1, x19
  399f20:      	add	x20, sp, #0xb0
  399f24:      	bl	0x2c374c <.text+0x2124cc>
  399f28:      	ldrb	w9, [sp, #0xd0]
  399f2c:      	ldr	q1, [sp, #0x10]
  399f30:      	ldr	x10, [sp, #0xb0]
  399f34:      	adrp	x11, 0xe4b000
  399f38:      	ldr	q0, [x11, #0xc10]
  399f3c:      	mov	w8, #0x1                // =1
  399f40:      	cmp	w9, #0x1
  399f44:      	stur	q1, [x27, #0x8]
  399f48:      	strb	w8, [sp, #0x538]
  399f4c:      	csel	x8, x20, x10, eq
  399f50:      	add	x0, sp, #0x4f0
  399f54:      	str	x8, [sp, #0x4f0]
  399f58:      	stur	q1, [x27, #0x18]
  399f5c:      	stur	q0, [x27, #0x28]
  399f60:      	str	wzr, [sp, #0x528]
  399f64:      	str	xzr, [sp, #0x530]
  399f68:      	bl	0x7c4104 <UnitySendMessage+0x3c2dc0>
  399f6c:      	ldrb	w8, [sp, #0xd0]
  399f70:      	cbnz	w8, 0x399f8c <UnitySwappy_injectTracer+0x10f78>
  399f74:      	ldr	x0, [sp, #0xb0]
  399f78:      	ldr	w1, [sp, #0xd4]
  399f7c:      	adrp	x2, 0xec0000
  399f80:      	add	x2, x2, #0x62d
  399f84:      	mov	w3, #0x20d              // =525
  399f88:      	bl	0x1633ac <.text+0xb212c>
  399f8c:      	ldrb	w8, [sp, #0xa90]
  399f90:      	cbnz	w8, 0x399fac <UnitySwappy_injectTracer+0x10f98>
  399f94:      	ldr	x0, [sp, #0xa70]
  399f98:      	ldr	w1, [sp, #0xa94]
  399f9c:      	adrp	x2, 0xec0000
  399fa0:      	add	x2, x2, #0x62d
  399fa4:      	mov	w3, #0x20d              // =525
  399fa8:      	bl	0x1633ac <.text+0xb212c>
  399fac:      	ldrb	w8, [sp, #0xb10]
  399fb0:      	cbnz	w8, 0x399fcc <UnitySwappy_injectTracer+0x10fb8>
  399fb4:      	ldr	x0, [sp, #0xaf0]
  399fb8:      	ldr	w1, [sp, #0xb14]
  399fbc:      	adrp	x2, 0xec0000
  399fc0:      	add	x2, x2, #0x62d
  399fc4:      	mov	w3, #0x20d              // =525
  399fc8:      	bl	0x1633ac <.text+0xb212c>
  399fcc:      	adrp	x8, 0x1158000
  399fd0:      	adrp	x9, 0x1157000
  399fd4:      	ldr	x8, [x8, #0x348]
  399fd8:      	ldr	x9, [x9, #0x8a8]
  399fdc:      	adrp	x0, 0xe4c000
  399fe0:      	adrp	x3, 0xdc9000
  399fe4:      	ldr	x1, [x8]
  399fe8:      	ldr	x2, [x9]
  399fec:      	adrp	x4, 0xe4c000
  399ff0:      	adrp	x5, 0xe4a000
  399ff4:      	adrp	x6, 0xe02000
  399ff8:      	add	x0, x0, #0x27
  399ffc:      	add	x3, x3, #0xe24
  39a000:      	add	x4, x4, #0xb3
  39a004:      	add	x5, x5, #0x993
  39a008:      	add	x6, x6, #0x61
  39a00c:      	add	x8, sp, #0xb0
  39a010:      	add	x20, sp, #0xb0
  39a014:      	bl	0x2c374c <.text+0x2124cc>
  39a018:      	ldrb	w8, [sp, #0xd0]
  39a01c:      	ldr	x9, [sp, #0xb0]
  39a020:      	adrp	x10, 0xe4b000
  39a024:      	ldr	q1, [sp, #0x10]
  39a028:      	ldr	q0, [x10, #0xc20]
  39a02c:      	cmp	w8, #0x1
  39a030:      	mov	w19, #0x1               // =1
  39a034:      	csel	x8, x20, x9, eq
  39a038:      	add	x0, sp, #0x4f0
  39a03c:      	stur	q1, [x27, #0x8]
  39a040:      	strb	w19, [sp, #0x538]
  39a044:      	str	x8, [sp, #0x4f0]
  39a048:      	stur	q1, [x27, #0x18]
  39a04c:      	stur	q0, [x27, #0x28]
  39a050:      	str	wzr, [sp, #0x528]
  39a054:      	str	xzr, [sp, #0x530]
  39a058:      	bl	0x7c4104 <UnitySendMessage+0x3c2dc0>
  39a05c:      	ldrb	w8, [sp, #0xd0]
  39a060:      	cbnz	w8, 0x39a07c <UnitySwappy_injectTracer+0x11068>
  39a064:      	ldr	x0, [sp, #0xb0]
  39a068:      	ldr	w1, [sp, #0xd4]
  39a06c:      	adrp	x2, 0xec0000
  39a070:      	add	x2, x2, #0x62d
  39a074:      	mov	w3, #0x20d              // =525
  39a078:      	bl	0x1633ac <.text+0xb212c>
  39a07c:      	adrp	x1, 0xe4c000
  39a080:      	mov	w8, #0x49               // =73
  39a084:      	mov	w9, #0x18               // =24
  39a088:      	add	x1, x1, #0x8f
  39a08c:      	add	x0, sp, #0x9f8
  39a090:      	mov	w2, #0xb                // =11
  39a094:      	strb	wzr, [sp, #0x9f8]
  39a098:      	str	w8, [sp, #0xa1c]
  39a09c:      	strb	w9, [sp, #0xa10]
  39a0a0:      	strb	w19, [sp, #0xa18]
  39a0a4:      	bl	0x11af24 <.text+0x69ca4>
  39a0a8:      	adrp	x1, 0xe34000
  39a0ac:      	add	x1, x1, #0x2f5
  39a0b0:      	add	x8, sp, #0x4f0
  39a0b4:      	add	x0, sp, #0x9f8
  39a0b8:      	bl	0x2c82f0 <.text+0x217070>
  39a0bc:      	add	x0, sp, #0xa48
  39a0c0:      	add	x1, sp, #0x4f0
  39a0c4:      	bl	0x11adf8 <.text+0x69b78>
  39a0c8:      	ldrb	w8, [sp, #0x510]
  39a0cc:      	cbnz	w8, 0x39a0e8 <UnitySwappy_injectTracer+0x110d4>
  39a0d0:      	ldr	x0, [sp, #0x4f0]
  39a0d4:      	ldr	w1, [sp, #0x514]
  39a0d8:      	adrp	x2, 0xec0000
  39a0dc:      	add	x2, x2, #0x62d
  39a0e0:      	mov	w3, #0x20d              // =525
  39a0e4:      	bl	0x1633ac <.text+0xb212c>
  39a0e8:      	adrp	x1, 0xdd8000
  39a0ec:      	add	x1, x1, #0x1d7
  39a0f0:      	add	x8, sp, #0x9d0
  39a0f4:      	add	x0, sp, #0xa48
  39a0f8:      	bl	0x2c81ec <.text+0x216f6c>
  39a0fc:      	add	x8, sp, #0x4f0
  39a100:      	bl	0x2bf1a4 <.text+0x20df24>
  39a104:      	add	x8, sp, #0x9a8
  39a108:      	add	x0, sp, #0x4f0
  39a10c:      	add	x1, sp, #0x9d0
  39a110:      	bl	0x18eb2c <.text+0xdd8ac>
  39a114:      	ldrb	w8, [sp, #0x510]
  39a118:      	cbnz	w8, 0x39a134 <UnitySwappy_injectTracer+0x11120>
  39a11c:      	ldr	x0, [sp, #0x4f0]
  39a120:      	ldr	w1, [sp, #0x514]
  39a124:      	adrp	x2, 0xec0000
  39a128:      	add	x2, x2, #0x62d
  39a12c:      	mov	w3, #0x20d              // =525
  39a130:      	bl	0x1633ac <.text+0xb212c>
  39a134:      	add	x0, sp, #0xa20
  39a138:      	add	x1, sp, #0x9f8
  39a13c:      	bl	0x11aee4 <.text+0x69c64>
  39a140:      	adrp	x0, 0xe4c000
  39a144:      	mov	w8, #0x49               // =73
  39a148:      	mov	w9, #0x18               // =24
  39a14c:      	mov	w10, #0x1               // =1
  39a150:      	add	x0, x0, #0xb3
  39a154:      	add	x1, sp, #0x958
  39a158:      	strb	wzr, [sp, #0x980]
  39a15c:      	strb	wzr, [sp, #0x958]
  39a160:      	str	w8, [sp, #0x9a4]
  39a164:      	strb	w9, [sp, #0x998]
  39a168:      	strb	w10, [sp, #0x9a0]
  39a16c:      	str	w8, [sp, #0x97c]
  39a170:      	strb	w9, [sp, #0x970]
  39a174:      	strb	w10, [sp, #0x978]
  39a178:      	bl	0x3910ac <UnitySwappy_injectTracer+0x8098>
  39a17c:      	tbz	w0, #0x0, 0x39a18c <UnitySwappy_injectTracer+0x11178>
  39a180:      	add	x0, sp, #0x958
  39a184:      	bl	0x319d10 <.text+0x268a90>
  39a188:      	tbnz	w0, #0x0, 0x39a1b4 <UnitySwappy_injectTracer+0x111a0>
  39a18c:      	adrp	x0, 0xeb2000
  39a190:      	adrp	x1, 0xe4c000
  39a194:      	add	x0, x0, #0x591
  39a198:      	add	x1, x1, #0x9b
  39a19c:      	mov	x2, xzr
  39a1a0:      	mov	x3, xzr
  39a1a4:      	bl	0x3b40ac <JNI_OnUnload+0x1e68>
  39a1a8:      	adrp	x0, 0x11df000
  39a1ac:      	add	x0, x0, #0x458
  39a1b0:      	bl	0x382acc <.text+0x2d184c>
  39a1b4:      	adrp	x8, 0x1158000
strings the code before it uses:
  0x399ab8: UnityMain
  0x399b98: UnityDataAssetPack
  0x399b9c: UnityStreamingAssetsPack
  0x399d10: SystemInfo CPU = %s, Cores = %d, Memory = %dmb
  0x399dcc: SystemInfo ARM big.LITTLE configuration: %d big (mask: 0x%x), %d little (mask: 0x%x)
  0x399e58: XR UsableCoreMask: 0x%x
  0x399f0c: ApplicationInfo %s version %s
  0x399ff8: Built from '%s' branch, Version '%s', Build type '%s', Scripting Backend '%s', CPU '%s', Stripping '%s'
  0x399ffc: Release
  0x39a000: il2cpp
  0x39a004: arm64-v8a
  0x39a008: Enabled
  0x39a088: assets/bin/
  0x39a0ac: Data
  0x39a0ec: Managed
  0x39a194: Error
  0x39a198: Failed to load Il2CPP.
symbols around it:
out/work/dec/lib/arm64-v8a/libunity.so: no symbols
0000000000389014 T UnitySwappy_injectTracer@@libunity
```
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
    lx: arm64: OpenGL ES through Metal (ANGLE chromium/8118.1)
    lx: arm64-simulator: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a)
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2719 of 2719
Simulator build: exit 0 in 13 s
OpenGL ES through Metal: libLabGL.dylib (6067 KB) in CapybaraAdventure.app
classes unchanged since the last arm64 build: 2719 of 2719
