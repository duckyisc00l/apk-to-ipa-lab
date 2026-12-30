# Android-lite: Pendulum

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 10 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4733 classes
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2185 shared return tails copied onto their paths in 1184 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 119 new arrays given a slot of their own
ctorfix: 4 constructors put back in 4 classes
java library: 34 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 4727 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 93
compat: 15 missing methods rewritten, 7 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.3% (34263 of 34506 framework uses), 22 missing classes, 127 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5371 classes, 38796 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.graphics.RegionIterator (5)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
- android.view.DragAndDropPermissions (1)
- android.view.PixelCopy (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
verify: 0 of 38796 app methods have code the JVM cannot map
lx: translated and assembled on Linux (157M for both iPhone and Simulator)
autostub: 41 classes generated (18 overrides inherited from the runtime), 126 members added, 0 filled in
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
- droid-crash: start com.unity3d.player.UnityPlayerGameActivity: java.lang.RuntimeException: can't create activity com.unity3d.player.UnityPlayerGameActivity

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Avt0r.Pendulum density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start com.unity3d.player.UnityPlayerGameActivity: java.lang.RuntimeException: can't create activity com.unity3d.player.UnityPlayerGameActivity
	at lab.droid.Droid$13.run(Droid.java:341)
	at lab.droid.Droid.guard(Droid.java:513)
	at lab.droid.Droid.create(Droid.java:337)
	at lab.droid.Droid$12.run(Droid.java:295)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.UnsatisfiedLinkError: no game in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at com.unity3d.player.UnityPlayerGameActivity.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$13.run(Droid.java:340)
	... 6 more

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.unity3d.player.UnityPlayerGameActivity: java.lang.RuntimeException: can't create activity com.unity3d.player.UnityPlayerGameActivity (3)
native code folders in the APK: arm64-v8a (7 files)
download sha1 2befa5facb6cf940c306085c569861c97c4fe28f, sha256 62a902ac504a6e500d641d5d96a8f9972c98f861820dd17bac3c518fa305263e
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: B2:8A:00:45:02:DE:24:5B:82:51:06:3A:DC:8B:2F:2D:68:9D:32:80
signer SHA256: 45:10:50:C5:AD:96:31:6B:03:34:CC:B5:A3:B4:EB:B8:E0:9E:96:8D:69:99:9F:F0:1C:BF:F1:B7:3A:98:30:55

## machine code at the reported addresses

### libunity.so 0xed8ac0
```
000000000071d2c4 <UnityShutdown>:
  ed87c0:      	ldr	w8, [x2, #0x28]
  ed87c4:      	cmp	w1, #0x1
  ed87c8:      	b.ne	0xed87dc <UnityShutdown+0x7bb518>
  ed87cc:      	cmp	w8, #0x0
  ed87d0:      	mov	x8, #-0x64              // =-100
  ed87d4:      	csel	x0, x0, x8, eq
  ed87d8:      	ret
  ed87dc:      	cbz	w8, 0xed87e8 <UnityShutdown+0x7bb524>
  ed87e0:      	mov	x0, #-0x64              // =-100
  ed87e4:      	ret
  ed87e8:      	adrp	x8, 0x12df000
  ed87ec:      	ldr	x8, [x8, #0xb38]
  ed87f0:      	adrp	x11, 0x164000
  ed87f4:      	ldr	d0, [x11, #0xe98]
  ed87f8:      	mov	x12, #0x3               // =3
  ed87fc:      	ldr	x8, [x8]
  ed8800:      	adrp	x9, 0x10b000
  ed8804:      	adrp	x10, 0x127000
  ed8808:      	movk	x12, #0x100, lsl #16
  ed880c:      	add	x9, x9, #0xd5
  ed8810:      	add	x10, x10, #0xb4c
  ed8814:      	movk	x12, #0x100, lsl #32
  ed8818:      	stp	x9, x10, [x2]
  ed881c:      	stp	x8, x12, [x2, #0x20]
  ed8820:      	str	d0, [x2, #0x10]
  ed8824:      	str	xzr, [x2, #0x18]
  ed8828:      	mov	x0, #-0x64              // =-100
  ed882c:      	ret
  ed8830:      	sub	sp, sp, #0x30
  ed8834:      	stp	x30, x21, [sp, #0x10]
  ed8838:      	stp	x20, x19, [sp, #0x20]
  ed883c:      	mov	x19, x2
  ed8840:      	mov	x20, x0
  ed8844:      	cmn	x0, #0x64
  ed8848:      	mov	x21, x1
  ed884c:      	b.ne	0xed8858 <UnityShutdown+0x7bb594>
  ed8850:      	ldr	w8, [x19, #0x28]
  ed8854:      	cbz	w8, 0xed88d4 <UnityShutdown+0x7bb610>
  ed8858:      	ldr	w8, [x19, #0x28]
  ed885c:      	cbz	x21, 0xed891c <UnityShutdown+0x7bb658>
  ed8860:      	cbnz	w8, 0xed8920 <UnityShutdown+0x7bb65c>
  ed8864:      	bl	0x1298070 <dlerror@plt>
  ed8868:      	mov	x0, x20
  ed886c:      	mov	x1, x21
  ed8870:      	bl	0x1297f10 <dlsym@plt>
  ed8874:      	cbnz	x0, 0xed8924 <UnityShutdown+0x7bb660>
  ed8878:      	bl	0x1298070 <dlerror@plt>
  ed887c:      	cbz	x0, 0xed8924 <UnityShutdown+0x7bb660>
  ed8880:      	adrp	x1, 0xde000
  ed8884:      	mov	x2, x0
  ed8888:      	add	x1, x1, #0xd4a
  ed888c:      	add	x0, sp, #0x8
  ed8890:      	bl	0xed9a50 <UnityShutdown+0x7bc78c>
  ed8894:      	ldr	w8, [x19, #0x28]
  ed8898:      	cbnz	w8, 0xed8920 <UnityShutdown+0x7bb65c>
  ed889c:      	ldr	x8, [sp, #0x8]
  ed88a0:      	mov	x12, #0x1               // =1
  ed88a4:      	adrp	x9, 0x10b000
  ed88a8:      	adrp	x10, 0x11e000
  ed88ac:      	movk	x12, #0x600, lsl #16
  ed88b0:      	add	x9, x9, #0xd5
  ed88b4:      	add	x10, x10, #0x5a
  ed88b8:      	mov	w11, #0x63              // =99
  ed88bc:      	movk	x12, #0x200, lsl #32
  ed88c0:      	stp	x9, x10, [x19]
  ed88c4:      	str	w11, [x19, #0x10]
  ed88c8:      	stp	xzr, x8, [x19, #0x18]
  ed88cc:      	str	x12, [x19, #0x28]
  ed88d0:      	b	0xed8920 <UnityShutdown+0x7bb65c>
  ed88d4:      	adrp	x8, 0x12df000
  ed88d8:      	ldr	x8, [x8, #0xb38]
  ed88dc:      	adrp	x11, 0x164000
  ed88e0:      	ldr	d0, [x11, #0xe98]
  ed88e4:      	mov	x12, #0x3               // =3
  ed88e8:      	ldr	x8, [x8]
  ed88ec:      	adrp	x9, 0x10f000
  ed88f0:      	adrp	x10, 0x11e000
  ed88f4:      	movk	x12, #0x100, lsl #16
  ed88f8:      	add	x9, x9, #0x80f
  ed88fc:      	add	x10, x10, #0x5a
  ed8900:      	movk	x12, #0x100, lsl #32
  ed8904:      	stp	x9, x10, [x19]
  ed8908:      	str	d0, [x19, #0x10]
  ed890c:      	stp	xzr, x8, [x19, #0x18]
  ed8910:      	str	x12, [x19, #0x28]
  ed8914:      	ldr	w8, [x19, #0x28]
  ed8918:      	cbnz	x21, 0xed8860 <UnityShutdown+0x7bb59c>
  ed891c:      	cbz	w8, 0xed8934 <UnityShutdown+0x7bb670>
  ed8920:      	mov	x0, xzr
  ed8924:      	ldp	x20, x19, [sp, #0x20]
  ed8928:      	ldp	x30, x21, [sp, #0x10]
  ed892c:      	add	sp, sp, #0x30
  ed8930:      	ret
  ed8934:      	adrp	x8, 0x12df000
  ed8938:      	ldr	x8, [x8, #0xb38]
  ed893c:      	adrp	x11, 0x165000
  ed8940:      	ldr	d0, [x11, #0x840]
  ed8944:      	mov	x12, #0x3               // =3
  ed8948:      	ldr	x8, [x8]
  ed894c:      	adrp	x9, 0x10f000
  ed8950:      	adrp	x10, 0x11e000
  ed8954:      	movk	x12, #0x100, lsl #16
  ed8958:      	add	x9, x9, #0x80f
  ed895c:      	add	x10, x10, #0x5a
  ed8960:      	movk	x12, #0x100, lsl #32
  ed8964:      	mov	x0, xzr
  ed8968:      	stp	x9, x10, [x19]
  ed896c:      	str	d0, [x19, #0x10]
  ed8970:      	stp	xzr, x8, [x19, #0x18]
  ed8974:      	str	x12, [x19, #0x28]
  ed8978:      	b	0xed8924 <UnityShutdown+0x7bb660>
  ed897c:      	str	x30, [sp, #-0x10]!
  ed8980:      	cmn	x0, #0x64
  ed8984:      	b.eq	0xed8990 <UnityShutdown+0x7bb6cc>
  ed8988:      	bl	0x1298080 <dlclose@plt>
  ed898c:      	cbnz	w0, 0xed8998 <UnityShutdown+0x7bb6d4>
  ed8990:      	ldr	x30, [sp], #0x10
  ed8994:      	ret
  ed8998:      	bl	0xed8344 <UnityShutdown+0x7bb080>
  ed899c:      	cbz	x0, 0xed89c0 <UnityShutdown+0x7bb6fc>
  ed89a0:      	stp	x30, x19, [sp, #-0x10]!
  ed89a4:      	mov	x19, x0
  ed89a8:      	bl	0x1297f60 <getpagesize@plt>
  ed89ac:      	sxtw	x8, w0
  ed89b0:      	mov	w9, #0x1                // =1
  ed89b4:      	stp	x8, x8, [x19]
  ed89b8:      	str	x9, [x19, #0x38]
  ed89bc:      	ldp	x30, x19, [sp], #0x10
  ed89c0:      	ret
  ed89c4:      	sub	sp, sp, #0xa0
  ed89c8:      	str	x30, [sp, #0x50]
  ed89cc:      	stp	x26, x25, [sp, #0x60]
  ed89d0:      	stp	x24, x23, [sp, #0x70]
  ed89d4:      	stp	x22, x21, [sp, #0x80]
  ed89d8:      	stp	x20, x19, [sp, #0x90]
  ed89dc:      	mov	x20, x5
  ed89e0:      	mov	w25, w4
  ed89e4:      	mov	w26, w3
  ed89e8:      	mov	x24, x2
  ed89ec:      	mov	x21, x1
  ed89f0:      	mov	x22, x0
  ed89f4:      	mov	x19, x8
  ed89f8:      	bl	0x1297f60 <getpagesize@plt>
  ed89fc:      	sxtw	x8, w0
  ed8a00:      	mov	w9, #0x1                // =1
  ed8a04:      	mov	x3, sp
  ed8a08:      	mov	x0, x22
  ed8a0c:      	mov	x1, x21
  ed8a10:      	mov	x2, x24
  ed8a14:      	mov	x4, x20
  ed8a18:      	stp	x8, x8, [sp]
  ed8a1c:      	str	x9, [sp, #0x38]
  ed8a20:      	bl	0xed8e34 <UnityShutdown+0x7bbb70>
  ed8a24:      	ldr	w8, [x20, #0x28]
  ed8a28:      	cbnz	w8, 0xed8b2c <UnityShutdown+0x7bb868>
  ed8a2c:      	sub	x8, x24, #0x1
  ed8a30:      	cmn	x22, x8
  ed8a34:      	b.hs	0xed8a48 <UnityShutdown+0x7bb784>
  ed8a38:      	add	x9, x8, x21
  ed8a3c:      	cbz	x22, 0xed8a8c <UnityShutdown+0x7bb7c8>
  ed8a40:      	umulh	x8, x22, x9
  ed8a44:      	cbz	x8, 0xed8a8c <UnityShutdown+0x7bb7c8>
  ed8a48:      	adrp	x12, 0x165000
  ed8a4c:      	ldr	d0, [x12, #0xa08]
  ed8a50:      	adrp	x8, 0xf7000
  ed8a54:      	adrp	x10, 0xed000
  ed8a58:      	add	x8, x8, #0x54a
  ed8a5c:      	add	x10, x10, #0x679
  ed8a60:      	mov	w11, #0x18              // =24
  ed8a64:      	mov	w9, wzr
  ed8a68:      	mov	x23, xzr
  ed8a6c:      	stp	xzr, xzr, [x20, #0x18]
  ed8a70:      	stp	x8, x10, [x20]
  ed8a74:      	str	w11, [x20, #0x10]
  ed8a78:      	str	d0, [x20, #0x28]
  ed8a7c:      	mov	w8, #0x2000000          // =33554432
  ed8a80:      	cmp	w26, #0x14
  ed8a84:      	b.ls	0xed8aa0 <UnityShutdown+0x7bb7dc>
  ed8a88:      	b	0xed8ac8 <UnityShutdown+0x7bb804>
  ed8a8c:      	mov	w8, wzr
  ed8a90:      	mul	x23, x9, x22
  ed8a94:      	mov	w9, #0x1                // =1
  ed8a98:      	cmp	w26, #0x14
  ed8a9c:      	b.hi	0xed8ac8 <UnityShutdown+0x7bb804>
  ed8aa0:      	adrp	x11, 0x1eb000
  ed8aa4:      	mov	w10, w26
  ed8aa8:      	add	x11, x11, #0x961
  ed8aac:      	adr	x12, 0xed8abc <UnityShutdown+0x7bb7f8>
  ed8ab0:      	ldrb	w13, [x11, x10]
  ed8ab4:      	add	x12, x12, x13, lsl #2
  ed8ab8:      	br	x12
  ed8abc:      	orr	w25, w25, #0x1
  ed8ac0:      	cbnz	w8, 0xed8b2c <UnityShutdown+0x7bb868>
  ed8ac4:      	b	0xed8b58 <UnityShutdown+0x7bb894>
  ed8ac8:      	stp	xzr, xzr, [sp, #0x40]
  ed8acc:      	cbz	w9, 0xed8b08 <UnityShutdown+0x7bb844>
  ed8ad0:      	adrp	x8, 0x152000
  ed8ad4:      	adrp	x9, 0xde000
  ed8ad8:      	add	x8, x8, #0x7d7
  ed8adc:      	add	x9, x9, #0xd59
strings the code before it uses:
  0xed82d0: '%s' (short)
  0xed82d8: ' - ' (short)
  0xed82fc:  (errno:0x%08x)
  0xed8454: External/baselib/baselib/Source/CProxy/Baselib_Thread_CProxy.inl.h
  0xed8458: Baselib_Thread_Create
  0xed84f0: External/baselib/baselib/Source/Posix/Baselib_Thread_PosixApi.inl.h
  0xed8510: baselib_thread
  0xed8540: ityEngine.Rendering.CommandBuffer::SetGlobalInt_Injected
  0xed86c4: Baselib_Thread_Join
  0xed8728: 'ted' (short)
  0xed880c: External/baselib/baselib/Source/Posix/Baselib_DynamicLibrary_PosixApi.inl.h
  0xed8810: Baselib_DynamicLibrary_FromNativeHandle
  0xed8888: dlerror() = %s
  0xed88b4: Baselib_DynamicLibrary_GetFunction
  0xed88f8: External/baselib/baselib/Source/CProxy/Baselib_DynamicLibrary_CProxy.inl.h
  0xed8a58: External/baselib/baselib/Source/Baselib_Memory_Utils.h
  0xed8a5c: Baselib_MemoryState_Utils_GetReservedByteCountWithAlignmentPadding
  0xed8ad8: External/baselib/baselib/Source/Linux/../Posix/Baselib_Memory_PageAllocator_PosixApi.inl.h
  0xed8adc: PageStateToNativeState
symbols around it:
out/work/dec/lib/arm64-v8a/libunity.so: no symbols
000000000071d2c4 T UnityShutdown@@libunity
```

### libunity.so 0xed854c
```
000000000071d2c4 <UnityShutdown>:
  ed824c:      	str	x29, [sp, #-0x30]!
  ed8250:      	stp	x30, x21, [sp, #0x10]
  ed8254:      	stp	x20, x19, [sp, #0x20]
  ed8258:      	sub	sp, sp, #0x420
  ed825c:      	mrs	x21, TPIDR_EL0
  ed8260:      	ldr	x8, [x21, #0x28]
  ed8264:      	mov	w20, w3
  ed8268:      	mov	x19, x0
  ed826c:      	str	x8, [sp, #0x418]
  ed8270:      	str	x1, [sp, #0x8]
  ed8274:      	stp	w2, wzr, [sp, #0x10]
  ed8278:      	cbz	x1, 0xed828c <UnityShutdown+0x7bafc8>
  ed827c:      	mov	w2, w2
  ed8280:      	mov	x0, x1
  ed8284:      	mov	w1, wzr
  ed8288:      	bl	0x1297650 <memset@plt>
  ed828c:      	add	x1, sp, #0x8
  ed8290:      	mov	x0, x19
  ed8294:      	mov	w2, w20
  ed8298:      	bl	0xed7cec <UnityShutdown+0x7baa28>
  ed829c:      	tbz	w0, #0x0, 0xed830c <UnityShutdown+0x7bb048>
  ed82a0:      	ldrb	w8, [x19, #0x2c]
  ed82a4:      	cmp	w8, #0x1
  ed82a8:      	b.ne	0xed830c <UnityShutdown+0x7bb048>
  ed82ac:      	ldr	w19, [x19, #0x18]
  ed82b0:      	cmp	w20, #0x1
  ed82b4:      	b.ne	0xed82f8 <UnityShutdown+0x7bb034>
  ed82b8:      	add	x1, sp, #0x18
  ed82bc:      	mov	w2, #0x400              // =1024
  ed82c0:      	mov	w0, w19
  ed82c4:      	bl	0x1298490 <strerror_r@plt>
  ed82c8:      	cbnz	w0, 0xed82f8 <UnityShutdown+0x7bb034>
  ed82cc:      	adrp	x20, 0xdb000
  ed82d0:      	add	x20, x20, #0x1a7
  ed82d4:      	adrp	x2, 0x131000
  ed82d8:      	add	x2, x2, #0x8f
  ed82dc:      	add	x0, sp, #0x8
  ed82e0:      	mov	x1, x20
  ed82e4:      	bl	0xed7c30 <UnityShutdown+0x7ba96c>
  ed82e8:      	add	x0, sp, #0x8
  ed82ec:      	add	x2, sp, #0x18
  ed82f0:      	mov	x1, x20
  ed82f4:      	bl	0xed7c30 <UnityShutdown+0x7ba96c>
  ed82f8:      	adrp	x1, 0xf2000
  ed82fc:      	add	x1, x1, #0x128
  ed8300:      	add	x0, sp, #0x8
  ed8304:      	mov	w2, w19
  ed8308:      	bl	0xed7c30 <UnityShutdown+0x7ba96c>
  ed830c:      	ldr	w8, [sp, #0x14]
  ed8310:      	ldr	x9, [x21, #0x28]
  ed8314:      	ldr	x10, [sp, #0x418]
  ed8318:      	cmp	x9, x10
  ed831c:      	b.ne	0xed8338 <UnityShutdown+0x7bb074>
  ed8320:      	add	w0, w8, #0x1
  ed8324:      	add	sp, sp, #0x420
  ed8328:      	ldp	x20, x19, [sp, #0x20]
  ed832c:      	ldp	x30, x21, [sp, #0x10]
  ed8330:      	ldr	x29, [sp], #0x30
  ed8334:      	ret
  ed8338:      	bl	0x1297610 <__stack_chk_fail@plt>
  ed833c:      	str	x30, [sp, #-0x10]!
  ed8340:      	bl	0xed8344 <UnityShutdown+0x7bb080>
  ed8344:      	str	x30, [sp, #-0x10]!
  ed8348:      	bl	0x7134b0 <UnitySwappy_injectTracer+0x25458>
  ed834c:      	mov	w8, #0x4dd3             // =19923
  ed8350:      	movk	w8, #0x1062, lsl #16
  ed8354:      	umull	x8, w2, w8
  ed8358:      	mov	w9, #0x3e8              // =1000
  ed835c:      	mov	w10, #0x4240            // =16960
  ed8360:      	lsr	x8, x8, #38
  ed8364:      	movk	w10, #0xf, lsl #16
  ed8368:      	msub	w9, w8, w9, w2
  ed836c:      	mov	w3, w1
  ed8370:      	mov	x1, x0
  ed8374:      	mul	w9, w9, w10
  ed8378:      	str	x8, [sp, #-0x20]!
  ed837c:      	mov	x4, sp
  ed8380:      	mov	w0, #0x62               // =98
  ed8384:      	mov	w2, #0x80               // =128
  ed8388:      	mov	x5, xzr
  ed838c:      	mov	w6, wzr
  ed8390:      	stp	x9, x30, [sp, #0x8]
  ed8394:      	bl	0x1297ac0 <syscall@plt>
  ed8398:      	ldr	x30, [sp, #0x10]
  ed839c:      	add	sp, sp, #0x20
  ed83a0:      	ret
  ed83a4:      	mov	w9, #0x7fffffff         // =2147483647
  ed83a8:      	mov	x8, x0
  ed83ac:      	cmp	w1, w9
  ed83b0:      	csel	w3, w1, w9, lo
  ed83b4:      	mov	w0, #0x62               // =98
  ed83b8:      	mov	w2, #0x81               // =129
  ed83bc:      	mov	x1, x8
  ed83c0:      	mov	x4, xzr
  ed83c4:      	mov	x5, xzr
  ed83c8:      	mov	w6, wzr
  ed83cc:      	b	0x1297ac0 <syscall@plt>
  ed83d0:      	str	x30, [sp, #-0x10]!
  ed83d4:      	add	x0, sp, #0xc
  ed83d8:      	mov	x1, xzr
  ed83dc:      	bl	0x1298450 <pthread_key_create@plt>
  ed83e0:      	cbz	w0, 0xed83f0 <UnityShutdown+0x7bb12c>
  ed83e4:      	mov	w0, #0x1                // =1
  ed83e8:      	movk	w0, #0x100, lsl #16
  ed83ec:      	bl	0xed8060 <UnityShutdown+0x7bad9c>
  ed83f0:      	ldrsw	x0, [sp, #0xc]
  ed83f4:      	ldr	x30, [sp], #0x10
  ed83f8:      	ret
  ed83fc:      	b	0x12984a0 <pthread_key_delete@plt>
  ed8400:      	sub	sp, sp, #0x90
  ed8404:      	str	x30, [sp, #0x50]
  ed8408:      	stp	x24, x23, [sp, #0x60]
  ed840c:      	stp	x22, x21, [sp, #0x70]
  ed8410:      	stp	x20, x19, [sp, #0x80]
  ed8414:      	mrs	x24, TPIDR_EL0
  ed8418:      	ldr	x8, [x24, #0x28]
  ed841c:      	mov	x19, x1
  ed8420:      	str	x8, [sp, #0x48]
  ed8424:      	ldr	x9, [x0, #0x10]
  ed8428:      	ldr	w8, [x1, #0x28]
  ed842c:      	cbz	x9, 0xed843c <UnityShutdown+0x7bb178>
  ed8430:      	cbz	w8, 0xed848c <UnityShutdown+0x7bb1c8>
  ed8434:      	mov	x20, xzr
  ed8438:      	b	0xed8648 <UnityShutdown+0x7bb384>
  ed843c:      	mov	x20, xzr
  ed8440:      	cbnz	w8, 0xed8648 <UnityShutdown+0x7bb384>
  ed8444:      	adrp	x8, 0x12df000
  ed8448:      	ldr	x8, [x8, #0xb38]
  ed844c:      	adrp	x9, 0xd4000
  ed8450:      	adrp	x10, 0xed000
  ed8454:      	add	x9, x9, #0xa55
  ed8458:      	add	x10, x10, #0x620
  ed845c:      	ldr	x8, [x8]
  ed8460:      	stp	x9, x10, [x19]
  ed8464:      	adrp	x9, 0x165000
  ed8468:      	ldr	d0, [x9, #0x730]
  ed846c:      	mov	w9, #0x1                // =1
  ed8470:      	movk	w9, #0x100, lsl #16
  ed8474:      	stp	xzr, x8, [x19, #0x18]
  ed8478:      	mov	w8, #0x100              // =256
  ed847c:      	orr	w9, w9, #0x2
  ed8480:      	str	d0, [x19, #0x10]
  ed8484:      	stp	w9, w8, [x19, #0x28]
  ed8488:      	b	0xed8648 <UnityShutdown+0x7bb384>
  ed848c:      	ldp	x21, x20, [x0]
  ed8490:      	ldp	x22, x23, [x0, #0x10]
  ed8494:      	add	x0, sp, #0x10
  ed8498:      	bl	0x1297a60 <pthread_attr_init@plt>
  ed849c:      	cbz	x20, 0xed8504 <UnityShutdown+0x7bb240>
  ed84a0:      	cmp	x20, #0x4, lsl #12      // =0x4000
  ed84a4:      	mov	w8, #0x4000             // =16384
  ed84a8:      	csel	x20, x20, x8, hi
  ed84ac:      	bl	0x1297f60 <getpagesize@plt>
  ed84b0:      	sxtw	x8, w0
  ed84b4:      	udiv	x9, x20, x8
  ed84b8:      	msub	x9, x9, x8, x20
  ed84bc:      	sub	x8, x8, x9
  ed84c0:      	cmp	x9, #0x0
  ed84c4:      	csel	x8, xzr, x8, eq
  ed84c8:      	add	x1, x8, x20
  ed84cc:      	add	x0, sp, #0x10
  ed84d0:      	bl	0x1297a70 <pthread_attr_setstacksize@plt>
  ed84d4:      	cbz	w0, 0xed8504 <UnityShutdown+0x7bb240>
  ed84d8:      	strb	wzr, [sp, #0xe]
  ed84dc:      	strh	wzr, [sp, #0xc]
  ed84e0:      	ldr	w8, [x19, #0x28]
  ed84e4:      	cbnz	w8, 0xed863c <UnityShutdown+0x7bb378>
  ed84e8:      	adrp	x9, 0xfc000
  ed84ec:      	adrp	x10, 0xed000
  ed84f0:      	add	x9, x9, #0x4f2
  ed84f4:      	add	x10, x10, #0x620
  ed84f8:      	sxtw	x8, w0
  ed84fc:      	mov	w11, #0x5c              // =92
  ed8500:      	b	0xed8610 <UnityShutdown+0x7bb34c>
  ed8504:      	mov	w0, #0xa8               // =168
  ed8508:      	bl	0x477e10 <.text+0x52080>
  ed850c:      	adrp	x8, 0xfc000
  ed8510:      	add	x8, x8, #0x536
  ed8514:      	cmp	x21, #0x0
  ed8518:      	csel	x21, x8, x21, eq
  ed851c:      	mov	x20, x0
  ed8520:      	stp	xzr, x22, [x0]
  ed8524:      	str	x23, [x0, #0x10]
  ed8528:      	str	wzr, [x0, #0x18]
  ed852c:      	mov	x0, x21
  ed8530:      	bl	0x1297620 <strlen@plt>
  ed8534:      	cmp	x0, #0x40
  ed8538:      	mov	w8, #0x40               // =64
  ed853c:      	csel	x22, x0, x8, lo
  ed8540:      	add	x23, x20, #0x58
  ed8544:      	mov	x0, x23
  ed8548:      	mov	x1, x21
  ed854c:      	mov	x2, x22
  ed8550:      	bl	0x1297630 <memcpy@plt>
  ed8554:      	mov	x0, x20
  ed8558:      	adrp	x2, 0xed9000 <UnityShutdown+0x7bbd3c>
  ed855c:      	strb	wzr, [x23, x22]
  ed8560:      	str	xzr, [x0, #0xa0]!
  ed8564:      	add	x2, x2, #0xad0
  ed8568:      	add	x1, sp, #0x10
strings the code before it uses:
  0xed7d54: '%d' (short)
  0xed7d68: '):' (short)
  0xed7d8c: ': ' (short)
  0xed7dc4: '%s' (short)
  0xed7dcc: ' ' (short)
  0xed7e0c: '%s' (short)
  0xed7e10: ' ' (short)
  0xed7f20: '%s' (short)
  0xed7f3c: <lost extra info>
  0xed810c: /proc/self/status
  0xed814c: TracerPid:
  0xed8164: indowSize parameter when BufferTarget is ConstantBuffer.
  0xed82d0: '%s' (short)
  0xed82d8: ' - ' (short)
  0xed82fc:  (errno:0x%08x)
  0xed8454: External/baselib/baselib/Source/CProxy/Baselib_Thread_CProxy.inl.h
  0xed8458: Baselib_Thread_Create
  0xed84f0: External/baselib/baselib/Source/Posix/Baselib_Thread_PosixApi.inl.h
  0xed8510: baselib_thread
  0xed8540: ityEngine.Rendering.CommandBuffer::SetGlobalInt_Injected
symbols around it:
out/work/dec/lib/arm64-v8a/libunity.so: no symbols
000000000071d2c4 T UnityShutdown@@libunity
```
java library: 4 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 41 classes generated (18 overrides inherited from the runtime), 126 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Pendulum 1.0 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 40863 methods, under 60000: every class is kept
case fix: 65 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: OpenGL ES through Metal (ANGLE) linked in
lx: translated _burst_generated c++_shared game il2cpp main swappywrapper unity for MobiVM (8 archives per target)
    lib_burst_generated.so: code 296 KB, data 41 KB, 327 pointers, 422 exports, ADRP re-aimed 4864, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libc++_shared.so: code 953 KB, data 70 KB, 3873 pointers, 2276 exports, ADRP re-aimed 2629, canary loads 0, thread pointer stubs 430, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgame.so: code 142 KB, data 17 KB, 701 pointers, 303 exports, ADRP re-aimed 647, canary loads 0, thread pointer stubs 61, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 44944 KB, data 5597 KB, 315664 pointers, 2349 exports, ADRP re-aimed 254602, canary loads 0, thread pointer stubs 3325, unwind table fixes 2322
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 7 KB, data 8 KB, 20 pointers, 1 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 202 KB, data 22 KB, 680 pointers, 479 exports, ADRP re-aimed 1187, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 19042 KB, data 1366 KB, 32485 pointers, 7 exports, ADRP re-aimed 40587, canary loads 0, thread pointer stubs 2698, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5102 instructions moved to stubs that keep it per thread
    imports: 412 bound (241 shim), 2 missing: __system_property_read gethostbyaddr
    lx: arm64: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (388 KB))
    lx: arm64-simulator: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB))
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9420m
classes unchanged since the last arm64-simulator build: 0 of 3192 (no earlier build here)
Simulator build: exit 0 in 202 s
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in Pendulum.app
classes unchanged since the last arm64 build: 0 of 3192 (no earlier build here)
