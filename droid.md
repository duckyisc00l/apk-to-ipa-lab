# Android-lite: AlexVsBus

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
own APK kept for native code: 560K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 1 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (13 of 13 framework uses), 0 missing classes, 0 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2275 app methods have code the JVM cannot map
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
- NativeActivity: ANativeActivity_onCreate in libmain.so (the app's native code isn't in this build)

## App errors (first line of each)
- droid-crash: start com.github.m374lx.alexvsbus.NativeLoader: java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.m374lx.alexvsbus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: NativeActivity: ANativeActivity_onCreate in libmain.so (the app's native code isn't in this build)
droid-crash: start com.github.m374lx.alexvsbus.NativeLoader: java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.github.m374lx.alexvsbus.NativeLoader.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:81)
	at lab.droid.Droid$10.run(Droid.java:176)
	at lab.droid.Droid.guard(Droid.java:320)
	at lab.droid.Droid.create(Droid.java:160)
	at lab.droid.Droid$9.run(Droid.java:154)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:42)

```

## Not covered yet: Android parts the app called while running (calls)
- NativeActivity: ANativeActivity_onCreate in libmain.so (the app's native code isn't in this build) (2)

## Errors the runtime caught (the app kept going)
- start com.github.m374lx.alexvsbus.NativeLoader: java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (1 files),armeabi-v7a (1 files),x86 (1 files),x86_64 (1 files)

## machine code at the reported addresses

### libmain.so 0x5b37c
```
000000000005b2dc <ma_spinlock_lock_noyield>:
   5b31c:      	ret

000000000005b320 <ma_spinlock_unlock>:
   5b320:      	cbz	x0, 0x5b334 <ma_spinlock_unlock+0x14>
   5b324:      	mov	x8, x0
   5b328:      	mov	w0, wzr
   5b32c:      	stlr	wzr, [x8]
   5b330:      	ret
   5b334:      	mov	w0, #-0x2               // =-2
   5b338:      	ret

000000000005b33c <ma_mutex_lock>:
   5b33c:      	cbz	x0, 0x5b344 <ma_mutex_lock+0x8>
   5b340:      	b	0xc4d80 <pthread_mutex_lock@plt>
   5b344:      	ret

000000000005b348 <ma_mutex_unlock>:
   5b348:      	cbz	x0, 0x5b350 <ma_mutex_unlock+0x8>
   5b34c:      	b	0xc4d90 <pthread_mutex_unlock@plt>
   5b350:      	ret

000000000005b354 <ma_event_init>:
   5b354:      	stp	x29, x30, [sp, #-0x30]!
   5b358:      	str	x21, [sp, #0x10]
   5b35c:      	stp	x20, x19, [sp, #0x20]
   5b360:      	mov	x29, sp
   5b364:      	cbz	x0, 0x5b384 <ma_event_init+0x30>
   5b368:      	add	x20, x0, #0x4
   5b36c:      	mov	x19, x0
   5b370:      	mov	x0, x20
   5b374:      	mov	x1, xzr
   5b378:      	bl	0xc4d50 <pthread_mutex_init@plt>
   5b37c:      	cbz	w0, 0x5b38c <ma_event_init+0x38>
   5b380:      	b	0x5b3ac <ma_event_init+0x58>
   5b384:      	mov	w0, #-0x2               // =-2
   5b388:      	b	0x5b3c0 <ma_event_init+0x6c>
   5b38c:      	add	x0, x19, #0x2c
   5b390:      	mov	x1, xzr
   5b394:      	bl	0xc4df0 <pthread_cond_init@plt>
   5b398:      	cbz	w0, 0x5b3bc <ma_event_init+0x68>
symbols around it:
out/work/dec/lib/arm64-v8a/libmain.so: no symbols
000000000005b354 T ma_event_init
```

### libmain.so 0x5ed00
```
000000000005e8dc <ma_device_init>:
   5eca0:      	bl	0x77658 <ma_data_converter_reset+0x44>
   5eca4:      	add	x8, x25, #0x1
   5eca8:      	strb	w0, [x20, x25]
   5ecac:      	cmp	w8, w24
   5ecb0:      	b.hs	0x5ecc0 <ma_device_init+0x3e4>
   5ecb4:      	cmp	x25, #0xfd
   5ecb8:      	mov	x25, x8
   5ecbc:      	b.ne	0x5ec94 <ma_device_init+0x3b8>
   5ecc0:      	movi	v0.2d, #0000000000000000
   5ecc4:      	mov	x25, x19
   5ecc8:      	ldr	d1, [x22, #0x88]
   5eccc:      	mov	x1, xzr
   5ecd0:      	str	q0, [x25, #0x38]!
   5ecd4:      	mov	x0, x25
   5ecd8:      	str	d1, [x25, #0x638]
   5ecdc:      	str	q0, [x25, #0x10]
   5ece0:      	str	xzr, [x25, #0x20]
   5ece4:      	bl	0xc4d50 <pthread_mutex_init@plt>
   5ece8:      	cbz	w0, 0x5ecf8 <ma_device_init+0x41c>
   5ecec:      	bl	0x5aa7c <ma_fopen+0x68>
   5ecf0:      	mov	w26, w0
   5ecf4:      	cbnz	w0, 0x5ea34 <ma_device_init+0x158>
   5ecf8:      	add	x0, x19, #0x60
   5ecfc:      	bl	0xc4de0 <ma_event_init@plt>
   5ed00:      	cbz	w0, 0x5ed0c <ma_device_init+0x430>
   5ed04:      	mov	w26, w0
   5ed08:      	b	0x5eea4 <ma_device_init+0x5c8>
   5ed0c:      	add	x0, x19, #0xbc
   5ed10:      	bl	0xc4de0 <ma_event_init@plt>
   5ed14:      	cbz	w0, 0x5ed20 <ma_device_init+0x444>
   5ed18:      	mov	w26, w0
   5ed1c:      	b	0x5ee94 <ma_device_init+0x5b8>
symbols around it:
out/work/dec/lib/arm64-v8a/libmain.so: no symbols
000000000005e8dc T ma_device_init
```
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Alex vs Bus: The Race 2025.06.16.0 (5), orientation landscape
icon: lab-appicon.png, with an asset catalog
lx: translated main for MobiVM (2 archives per target)
    libmain.so: code 793 KB, data 65 KB, 707 pointers, 1788 exports, ADRP re-aimed 2040, canary loads 0, thread pointer stubs 389, unwind table fixes 0
    imports: 247 bound (205 shim), 0 missing
Simulator build: exit 0 in 117 s
iPhone build: exit 0 in 92 s
total 48384
drwxr-xr-x   5 runner  staff       160 Dec 15 02:48 .
drwxr-xr-x  11 runner  staff       352 Dec 15 02:46 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 02:48 AlexVsBus.app
drwxrwxrwx   3 runner  staff        96 Dec 15 02:48 AlexVsBus.app.dSYM
-rw-rw-rw-   1 runner  staff  24023349 Dec 15 02:48 AlexVsBus.ipa
