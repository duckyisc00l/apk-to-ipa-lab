# Android-lite: TuxRider

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 111 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 16 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 16 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 2
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (278 of 278 framework uses), 0 missing classes, 0 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2351 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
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
- droid-crash: uncaught on Thread-0: java.lang.UnsatisfiedLinkError: no tuxrider in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.drodin.tuxrider density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: uncaught on Thread-0: java.lang.UnsatisfiedLinkError: no tuxrider in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.drodin.tuxrider.NativeLib.<clinit>(Unknown Source)
	at com.drodin.tuxrider.Installer.InstallFiles(Unknown Source)
	at com.drodin.tuxrider.Installer$1.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on Thread-0: java.lang.UnsatisfiedLinkError: no tuxrider in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (1 files),armeabi-v7a (1 files),x86 (1 files),x86_64 (1 files)

## machine code at the reported addresses

### libtuxrider.so 0x53a1c
```
0000000000053894 <fill_gl_arrays>:
   539bc:      	str	s4, [x0, x28]
   539c0:      	fneg	s5, s5
   539c4:      	ldr	d6, [x26]
   539c8:      	fcvt	d5, s5
   539cc:      	fdiv	d5, d5, d2
   539d0:      	fmul	d5, d5, d3
   539d4:      	fcvt	s5, d5
   539d8:      	fcvt	s6, d6
   539dc:      	str	s6, [x12, x28]
   539e0:      	str	s5, [x13, x28]
   539e4:      	ldp	d5, d6, [x25, #-0x10]
   539e8:      	ldr	d7, [x25]
   539ec:      	add	x24, x24, #0x1
   539f0:      	add	x27, x27, x19
   539f4:      	cmp	x10, x24
   539f8:      	add	x26, x26, x5
   539fc:      	fcvt	s5, d5
   53a00:      	fcvt	s6, d6
   53a04:      	fcvt	s7, d7
   53a08:      	add	x25, x25, x21
   53a0c:      	str	s5, [x14, x28]
   53a10:      	str	s6, [x15, x28]
   53a14:      	str	s7, [x16, x28]
   53a18:      	str	w22, [x17, x28]
   53a1c:      	strb	w23, [x18, x28]
   53a20:      	strb	w23, [x1, x28]
   53a24:      	strb	w23, [x2, x28]
   53a28:      	strb	w23, [x3, x28]
   53a2c:      	b.ne	0x539b4 <fill_gl_arrays+0x120>
   53a30:      	add	x9, x9, #0x1
   53a34:      	add	x8, x8, x11
   53a38:      	add	x7, x7, #0x8
symbols around it:
out/work/dec/lib/arm64-v8a/libtuxrider.so: no symbols
0000000000053894 T fill_gl_arrays
```

### libtuxrider.so 0x538f0
```
0000000000053804 <course_exists>:
   53890:      	bl	0x4cef0 <__stack_chk_fail@plt>

0000000000053894 <fill_gl_arrays>:
   53894:      	stp	x28, x27, [sp, #-0x60]!
   53898:      	stp	x26, x25, [sp, #0x10]
   5389c:      	stp	x24, x23, [sp, #0x20]
   538a0:      	stp	x22, x21, [sp, #0x30]
   538a4:      	stp	x20, x19, [sp, #0x40]
   538a8:      	stp	x29, x30, [sp, #0x50]
   538ac:      	add	x29, sp, #0x50
   538b0:      	bl	0x48e60 <get_course_normals@plt>
   538b4:      	mov	x19, x0
   538b8:      	mov	w0, #0x8074             // =32884
   538bc:      	bl	0x4ab30 <qglDisableClientState@plt>
   538c0:      	mov	w0, #0x8075             // =32885
   538c4:      	bl	0x4ab30 <qglDisableClientState@plt>
   538c8:      	mov	w0, #0x8076             // =32886
   538cc:      	bl	0x4ab30 <qglDisableClientState@plt>
   538d0:      	adrp	x8, 0x37c000 <mouse_func+0x133810>
   538d4:      	adrp	x9, 0x37c000 <mouse_func+0x133810>
   538d8:      	ldrsw	x21, [x8, #0x778]
   538dc:      	ldrsw	x22, [x9, #0x77c]
   538e0:      	mul	x8, x21, x22
   538e4:      	add	x8, x8, x8, lsl #3
   538e8:      	lsl	x0, x8, #2
   538ec:      	bl	0x49150 <malloc@plt>
   538f0:      	adrp	x20, 0x37c000 <mouse_func+0x133810>
   538f4:      	cmp	w21, #0x1
   538f8:      	str	x0, [x20, #0x740]
   538fc:      	b.lt	0x53a48 <fill_gl_arrays+0x1b4>
   53900:      	and	x10, x22, #0xffffffff
   53904:      	scvtf	d0, w21
   53908:      	fmov	d2, #-1.00000000
   5390c:      	adrp	x7, 0x248000 <qglDrawElements_currentWindowSize+0xb8bc>
symbols around it:
out/work/dec/lib/arm64-v8a/libtuxrider.so: no symbols
0000000000053894 T fill_gl_arrays
```

### libtuxrider.so 0x6b1a0
```
000000000006b0d4 <loading_loop>:
   6b140:      	bl	0x4c580 <reshape@plt>
   6b144:      	bl	0x4c850 <winsys_swap_buffers@plt>
   6b148:      	adrp	x8, 0x388000 <flying_time+0xa920>
   6b14c:      	ldrb	w9, [x8, #0xf88]
   6b150:      	tbz	w9, #0x0, 0x6b168 <loading_loop+0x94>
   6b154:      	strb	wzr, [x8, #0xf88]
   6b158:      	ldp	x29, x30, [sp, #0x20]
   6b15c:      	ldp	x20, x19, [sp, #0x10]
   6b160:      	ldr	d8, [sp], #0x30
   6b164:      	ret
   6b168:      	adrp	x20, 0x388000 <flying_time+0xa920>
   6b16c:      	adrp	x19, 0x23b000
   6b170:      	ldr	x8, [x20, #0xf90]
   6b174:      	ldr	x19, [x19, #0xc80]
   6b178:      	ldr	x0, [x19, #0x8a0]
   6b17c:      	cbz	x8, 0x6b19c <loading_loop+0xc8>
   6b180:      	cmp	x8, x0
   6b184:      	b.ne	0x6b19c <loading_loop+0xc8>
   6b188:      	adrp	x8, 0x23c000
   6b18c:      	ldr	w8, [x8, #0x18c]
   6b190:      	ldr	w9, [x19, #0x8fc]
   6b194:      	cmp	w8, w9
   6b198:      	b.eq	0x6b1b4 <loading_loop+0xe0>
   6b19c:      	bl	0x4d380 <load_course@plt>
   6b1a0:      	ldr	x8, [x19, #0x8a0]
   6b1a4:      	ldr	w9, [x19, #0x8fc]
   6b1a8:      	adrp	x10, 0x23c000
   6b1ac:      	str	x8, [x20, #0xf90]
   6b1b0:      	str	w9, [x10, #0x18c]
   6b1b4:      	ldr	w0, [x19, #0x8f8]
   6b1b8:      	bl	0x4b130 <set_course_mirroring@plt>
   6b1bc:      	ldp	x29, x30, [sp, #0x20]
symbols around it:
out/work/dec/lib/arm64-v8a/libtuxrider.so: no symbols
000000000006b0d4 T loading_loop
```
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Tux Rider 1.5.0 (15), orientation landscape
icon: lab-appicon.png, with an asset catalog
lx: translated tuxrider for MobiVM (2 archives per target)
    libtuxrider.so: code 2143 KB, data 2389 KB, 7062 pointers, 2163 exports, ADRP re-aimed 6283, canary loads 0, thread pointer stubs 1159, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 385 instructions moved to stubs that keep it per thread
    imports: 273 bound (163 shim), 13 missing: cfgetospeed cfsetispeed cfsetospeed deflateSetDictionary deflateSetHeader fts_close fts_open fts_read gethostbyaddr gethostbyname_r inflateGetHeader inflateSetDictionary mkstemps
Simulator build: exit 0 in 127 s
iPhone build: exit 0 in 113 s
total 76688
drwxr-xr-x   5 runner  staff       160 Dec 15 05:35 .
drwxr-xr-x  11 runner  staff       352 Dec 15 05:33 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 05:35 TuxRider.app
drwxrwxrwx   3 runner  staff        96 Dec 15 05:35 TuxRider.app.dSYM
-rw-rw-rw-   1 runner  staff  38242325 Dec 15 05:35 TuxRider.ipa
