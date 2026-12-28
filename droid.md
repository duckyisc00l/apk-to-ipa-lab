# Android-lite: DiceRoller

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 181 files in the APK, 65 under names that start with a dot (e.g. assets/.godot/imported/d4-blueprint.png-df9ffda498b8e44e35de7b89c4a1d89d.ctex)
  game data files: assets/.godot/imported/d4.glb-bfa689192bddbe30b9ec6d03265fbdbf.scn, assets/.godot/exported/133200997/export-99b13945eca45f3d94aec4e70d1108db-d4_dice.scn, assets/.godot/imported/d6.glb-bcb3d3fb22d839d59277a8b5973e7933.scn
own APK kept for native code: 6.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3857 classes
ctorfix: 1875 shared return tails copied onto their paths in 1020 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 63 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3857 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 59
compat: 12 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 33 files from the APK added to app.jar
coverage: 98.5% (13374 of 13581 framework uses), 24 missing classes, 86 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4501 classes, 30936 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (7)
- android.graphics.RegionIterator (5)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.hardware.HardwareBuffer (1)
- android.opengl.GLDebugHelper (1)
- android.opengl.GLException (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
verify: 0 of 30936 app methods have code the JVM cannot map
lx: translated and assembled on Linux (153M for both iPhone and Simulator)
autostub: 34 classes generated (16 overrides inherited from the runtime), 87 members added, 0 filled in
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
- droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.canvoki.godot_dice_roller density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Starting intent Intent { act=android.intent.action.MAIN cmp=net.canvoki.godot_dice_roller/com.godot.game.GodotApp } with parameters null
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: OnCreate: GodotFragment{6d3a388c} (1fb642c9-e612-4b88-926a-f077b5d9c9f1 id=0x7f070033)
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: OnInitNativeLayer: GodotFragment{6d3a388c} (1fb642c9-e612-4b88-926a-f077b5d9c9f1 id=0x7f070033)
droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:28)
	at org.godotengine.godot.GodotLib.<clinit>(Unknown Source)
	at org.godotengine.godot.Godot.onInitNativeLayer(Unknown Source)
	at org.godotengine.godot.GodotFragment.performEngineInitialization(Unknown Source)
	at org.godotengine.godot.GodotFragment.onCreate(Unknown Source)
	at androidx.fragment.app.Fragment.performCreate(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.create(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.BackStackRecord.commitNowAllowingStateLoss(Unknown Source)
	at org.godotengine.godot.GodotActivity.onCreate(Unknown Source)
	at com.godot.game.GodotApp.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

D/ProfileInstaller: Installing profile for net.canvoki.godot_dice_roller
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 30d45f9346ab29cdbd61479dc91103a6728d4bc5, sha256 dfb8ac75ef3f668e50c601552ced2fc5b178cd01c89df2b2cf6bc86e1a4dea6b
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: DD:82:FC:6C:36:B2:4C:F2:24:89:D3:55:E3:18:92:09:43:E7:55:9E
signer SHA256: B6:DD:42:71:C5:02:97:20:2E:0E:41:5A:EC:E5:FA:70:D7:CC:59:56:5B:F6:EA:5B:78:EF:90:B7:B6:AF:B0:34

## machine code at the reported addresses

### libgodot_android.so 0x3e46264
```
00000000038d26d4 <ZSTD_CCtxParams_registerSequenceProducer>:
 3e46204:      	add	x6, x6, #0xe0b
 3e46208:      	add	x7, x7, #0x44e
 3e4620c:      	strb	w8, [sp, #0x8]
 3e46210:      	mov	w2, #0xb2               // =178
 3e46214:      	strb	wzr, [sp]
 3e46218:      	mov	x3, x25
 3e4621c:      	b	0x3e4625c <ZSTD_CCtxParams_registerSequenceProducer+0x573b88>
 3e46220:      	adrp	x0, 0x424000
 3e46224:      	adrp	x1, 0x554000
 3e46228:      	adrp	x5, 0x39f000
 3e4622c:      	adrp	x6, 0x3f5000
 3e46230:      	adrp	x7, 0x519000
 3e46234:      	mov	w8, #0x1                // =1
 3e46238:      	add	x0, x0, #0xe0b
 3e4623c:      	add	x1, x1, #0xf23
 3e46240:      	add	x5, x5, #0x257
 3e46244:      	add	x6, x6, #0xe0b
 3e46248:      	add	x7, x7, #0x44e
 3e4624c:      	mov	w2, #0xb2               // =178
 3e46250:      	mov	x3, x20
 3e46254:      	strb	w8, [sp, #0x8]
 3e46258:      	strb	wzr, [sp]
 3e4625c:      	bl	0x3eb618c <ZSTD_CCtxParams_registerSequenceProducer+0x5e3ab8>
 3e46260:      	bl	0x3eb69a0 <ZSTD_CCtxParams_registerSequenceProducer+0x5e42cc>
 3e46264:      	brk	#0x1
 3e46268:      	sub	x0, x29, #0x20
 3e4626c:      	bl	0x3b0a344 <ZSTD_CCtxParams_registerSequenceProducer+0x237c70>
 3e46270:      	ldr	w8, [sp, #0x50]
 3e46274:      	mov	w22, w27
 3e46278:      	lsr	x8, x26, x8
 3e4627c:      	tbz	w8, #0x0, 0x3e4611c <ZSTD_CCtxParams_registerSequenceProducer+0x573a48>
 3e46280:      	add	x0, sp, #0x50
strings the code before it uses:
  0x3e461f8: operator[]
  0x3e461fc: ./core/templates/local_vector.h
  0x3e46200: p_index
  0x3e46204: count
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
00000000038d26d4 T ZSTD_CCtxParams_registerSequenceProducer
```

### libgodot_android.so 0x3e46e64
```
00000000038d26d4 <ZSTD_CCtxParams_registerSequenceProducer>:
 3e46e04:      	ldr	x8, [x0]
 3e46e08:      	add	x1, sp, #0x18
 3e46e0c:      	mov	x0, x22
 3e46e10:      	str	x8, [sp, #0x18]
 3e46e14:      	bl	0x3e46290 <ZSTD_CCtxParams_registerSequenceProducer+0x573bbc>
 3e46e18:      	ldr	w3, [x0]
 3e46e1c:      	ldr	w4, [x19, #0x2d8]
 3e46e20:      	cmp	w4, w3
 3e46e24:      	b.ls	0x3e47080 <ZSTD_CCtxParams_registerSequenceProducer+0x5749ac>
 3e46e28:      	ldr	x8, [x19, #0x2e0]
 3e46e2c:      	mov	w9, #0x68               // =104
 3e46e30:      	madd	x22, x3, x9, x8
 3e46e34:      	cbnz	w21, 0x3e46e94 <ZSTD_CCtxParams_registerSequenceProducer+0x5747c0>
 3e46e38:      	b	0x3e46f2c <ZSTD_CCtxParams_registerSequenceProducer+0x574858>
 3e46e3c:      	ldrb	w8, [x22, #0x8]
 3e46e40:      	cbz	w8, 0x3e470c4 <ZSTD_CCtxParams_registerSequenceProducer+0x5749f0>
 3e46e44:      	ldr	x0, [x22]
 3e46e48:      	bl	0x4067220 <_ZNSt6__ndk15mutex6unlockEv@plt>
 3e46e4c:      	strb	wzr, [x22, #0x8]
 3e46e50:      	cbz	w21, 0x3e46e6c <ZSTD_CCtxParams_registerSequenceProducer+0x574798>
 3e46e54:      	mov	w21, w21
 3e46e58:      	ldr	x1, [x20], #0x8
 3e46e5c:      	mov	x0, x19
 3e46e60:      	bl	0x3e45c60 <ZSTD_CCtxParams_registerSequenceProducer+0x57358c>
 3e46e64:      	subs	x21, x21, #0x1
 3e46e68:      	b.ne	0x3e46e58 <ZSTD_CCtxParams_registerSequenceProducer+0x574784>
 3e46e6c:      	ldr	x0, [x22]
 3e46e70:      	cbz	x0, 0x3e470d4 <ZSTD_CCtxParams_registerSequenceProducer+0x574a00>
 3e46e74:      	ldrb	w8, [x22, #0x8]
 3e46e78:      	cbnz	w8, 0x3e470e4 <ZSTD_CCtxParams_registerSequenceProducer+0x574a10>
 3e46e7c:      	bl	0x4067200 <_ZNSt6__ndk15mutex4lockEv@plt>
 3e46e80:      	mov	w8, #0x1                // =1
strings the code before it uses:
  0x3e4683c: remove
  0x3e46840: ./core/templates/self_list.h
  0x3e46844: Condition "p_elem->_root != this" is true.
  0x3e46870: add_last
  0x3e46878: Condition "p_elem->_root" is true.
  0x3e46a58: operator[]
  0x3e46a5c: ./core/templates/local_vector.h
  0x3e46a60: p_index
  0x3e46a64: count
  0x3e46d14: unique_lock::unlock: not locked
  0x3e46d24: unique_lock::lock: references null mutex
  0x3e46d34: unique_lock::lock: already locked
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
00000000038d26d4 T ZSTD_CCtxParams_registerSequenceProducer
```

### libgodot_android.so 0x3e472b8
```
00000000038d26d4 <ZSTD_CCtxParams_registerSequenceProducer>:
 3e47258:      	cbz	x9, 0x3e47280 <ZSTD_CCtxParams_registerSequenceProducer+0x574bac>
 3e4725c:      	ldaxr	x10, [x8]
 3e47260:      	cmp	x10, x9
 3e47264:      	b.ne	0x3e47250 <ZSTD_CCtxParams_registerSequenceProducer+0x574b7c>
 3e47268:      	add	x9, x9, #0x1
 3e4726c:      	stlxr	w10, x9, [x8]
 3e47270:      	cbnz	w10, 0x3e47254 <ZSTD_CCtxParams_registerSequenceProducer+0x574b80>
 3e47274:      	cbz	x9, 0x3e47280 <ZSTD_CCtxParams_registerSequenceProducer+0x574bac>
 3e47278:      	ldr	x8, [x22]
 3e4727c:      	str	x8, [x23, #0x30]
 3e47280:      	ldr	x8, [sp, #0x10]
 3e47284:      	add	x0, x19, #0x350
 3e47288:      	add	x1, sp, #0x8
 3e4728c:      	add	x2, sp, #0x10
 3e47290:      	str	x21, [x8, #0xd0]
 3e47294:      	mov	x8, sp
 3e47298:      	mov	w3, wzr
 3e4729c:      	bl	0x3e47460 <ZSTD_CCtxParams_registerSequenceProducer+0x574d8c>
 3e472a0:      	and	w3, w20, #0x1
 3e472a4:      	add	x1, sp, #0x10
 3e472a8:      	add	x4, sp, #0x18
 3e472ac:      	mov	w2, #0x1                // =1
 3e472b0:      	mov	x0, x19
 3e472b4:      	bl	0x3e46d40 <ZSTD_CCtxParams_registerSequenceProducer+0x57466c>
 3e472b8:      	ldrb	w8, [sp, #0x20]
 3e472bc:      	ldr	x19, [sp, #0x8]
 3e472c0:      	cbz	w8, 0x3e472cc <ZSTD_CCtxParams_registerSequenceProducer+0x574bf8>
 3e472c4:      	ldr	x0, [sp, #0x18]
 3e472c8:      	bl	0x4067220 <_ZNSt6__ndk15mutex6unlockEv@plt>
 3e472cc:      	ldr	x8, [x27, #0x28]
 3e472d0:      	ldur	x9, [x29, #-0x8]
 3e472d4:      	cmp	x8, x9
strings the code before it uses:
  0x3e46d14: unique_lock::unlock: not locked
  0x3e46d24: unique_lock::lock: references null mutex
  0x3e46d34: unique_lock::lock: already locked
  0x3e46eb0: ./core/templates/self_list.h
  0x3e46eb4: Condition "p_elem->_root" is true.
  0x3e46f08: add_last
  0x3e47098: operator[]
  0x3e4709c: ./core/templates/local_vector.h
  0x3e470a0: p_index
  0x3e470a4: count
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
00000000038d26d4 T ZSTD_CCtxParams_registerSequenceProducer
```

### libgodot_android.so 0x3e47138
```
00000000038d26d4 <ZSTD_CCtxParams_registerSequenceProducer>:
 3e470d8:      	add	x1, x1, #0x8e5
 3e470dc:      	mov	w0, #0x1                // =1
 3e470e0:      	bl	0x40673e0 <_ZNSt6__ndk120__throw_system_errorEiPKc@plt>
 3e470e4:      	adrp	x1, 0x3cc000
 3e470e8:      	add	x1, x1, #0x660
 3e470ec:      	mov	w0, #0x23               // =35
 3e470f0:      	bl	0x40673e0 <_ZNSt6__ndk120__throw_system_errorEiPKc@plt>
 3e470f4:      	bl	0x4066ab0 <__stack_chk_fail@plt>
 3e470f8:      	sub	sp, sp, #0x40
 3e470fc:      	stp	x29, x30, [sp, #0x20]
 3e47100:      	stp	x20, x19, [sp, #0x30]
 3e47104:      	add	x29, sp, #0x20
 3e47108:      	mrs	x20, TPIDR_EL0
 3e4710c:      	ldr	x9, [x20, #0x28]
 3e47110:      	mov	x8, x2
 3e47114:      	mov	x6, x4
 3e47118:      	mov	x2, x1
 3e4711c:      	and	w5, w3, #0x1
 3e47120:      	add	x1, sp, #0x8
 3e47124:      	mov	x3, x8
 3e47128:      	mov	x4, xzr
 3e4712c:      	stur	x9, [x29, #-0x8]
 3e47130:      	stp	xzr, xzr, [sp, #0x8]
 3e47134:      	bl	0x3e4716c <ZSTD_CCtxParams_registerSequenceProducer+0x574a98>
 3e47138:      	mov	x19, x0
 3e4713c:      	add	x0, sp, #0x8
 3e47140:      	bl	0x3aef504 <ZSTD_CCtxParams_registerSequenceProducer+0x21ce30>
 3e47144:      	ldr	x8, [x20, #0x28]
 3e47148:      	ldur	x9, [x29, #-0x8]
 3e4714c:      	cmp	x8, x9
 3e47150:      	b.ne	0x3e47168 <ZSTD_CCtxParams_registerSequenceProducer+0x574a94>
 3e47154:      	mov	x0, x19
strings the code before it uses:
  0x3e46a58: operator[]
  0x3e46a5c: ./core/templates/local_vector.h
  0x3e46a60: p_index
  0x3e46a64: count
  0x3e46ac4: remove
  0x3e46ac8: ./core/templates/self_list.h
  0x3e46acc: Condition "p_elem->_root != this" is true.
  0x3e46d14: unique_lock::unlock: not locked
  0x3e46d24: unique_lock::lock: references null mutex
  0x3e46d34: unique_lock::lock: already locked
  0x3e46eb4: Condition "p_elem->_root" is true.
  0x3e46f08: add_last
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
00000000038d26d4 T ZSTD_CCtxParams_registerSequenceProducer
```

### libgodot_android.so 0x190f8b4
```
0000000000f01310 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene>:
 190f854:      	cbnz	w10, 0x190f848 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa0e538>
 190f858:      	ldr	w8, [sp, #0x24]
 190f85c:      	cbnz	w8, 0x190f8c0 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa0e5b0>
 190f860:      	mov	w8, #0x70               // =112
 190f864:      	madd	x8, x23, x8, x22
 190f868:      	add	x8, x8, #0x40
 190f86c:      	ldxr	w9, [x8]
 190f870:      	add	w9, w9, #0x1
 190f874:      	stxr	w10, w9, [x8]
 190f878:      	cbnz	w10, 0x190f86c <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa0e55c>
 190f87c:      	adrp	x8, 0x41e4000
 190f880:      	add	x8, x8, #0xc40
 190f884:      	ldarb	w8, [x8]
 190f888:      	tbz	w8, #0x0, 0x190f8f0 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa0e5e0>
 190f88c:      	adrp	x8, 0x41b1000
 190f890:      	ldr	x8, [x8, #0x2c0]
 190f894:      	adrp	x1, 0x190f000 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa0dcf0>
 190f898:      	adrp	x4, 0x41e4000
 190f89c:      	add	x1, x1, #0x4e4
 190f8a0:      	ldr	x0, [x8]
 190f8a4:      	add	x4, x4, #0xc38
 190f8a8:      	mov	w3, #0x1                // =1
 190f8ac:      	mov	x2, x20
 190f8b0:      	bl	0x3e470f8 <ZSTD_CCtxParams_registerSequenceProducer+0x574a24>
 190f8b4:      	mov	w8, #0x70               // =112
 190f8b8:      	madd	x8, x23, x8, x22
 190f8bc:      	str	x0, [x8, #0x48]
 190f8c0:      	ldr	x8, [x24, #0x28]
 190f8c4:      	ldur	x9, [x29, #-0x8]
 190f8c8:      	cmp	x8, x9
 190f8cc:      	b.ne	0x190f950 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa0e640>
 190f8d0:      	ldp	x20, x19, [sp, #0xa0]
strings the code before it uses:
  0x190f0c0: Condition "not_acquired()" is true. Returning: nullptr
  0x190f154: _release_internal
  0x190f158: modules/jolt_physics/spaces/jolt_body_accessor_3d.cpp
  0x190f15c: Condition "not_acquired()" is true.
  0x190f280: get_count
  0x190f288: Condition "not_acquired()" is true. Returning: 0
  0x190f2c0: try_get
  0x190f4f4: er[4];patch in float gl_TessLevelInner[2];out gl_PerVertex {vec4 gl_Position;float gl_PointSize;float gl_ClipDistance[];
  0x190f658: lOuter[4];patch in float gl_TessLevelInner[2];out gl_PerVertex {vec4 gl_Position;float gl_PointSize;float gl_ClipDistanc
  0x190f708: CreateJob
  0x190f70c: modules/jolt_physics/spaces/jolt_job_system.cpp
  0x190f710: Jolt Physics job system exceeded the maximum number of jobs. This should not happen. Please report this. Waiting for job
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
0000000000f01310 T Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene
```

### libgodot_android.so 0x1922998
```
0000000000f01310 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene>:
 1922938:      	blr	x8
 192293c:      	b	0x19228ec <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa215dc>
 1922940:      	ldr	x8, [x0]
 1922944:      	ldr	x8, [x8, #0x20]
 1922948:      	blr	x8
 192294c:      	adrp	x8, 0x4098000 <_ZTINSt6__ndk110__function6__baseIFvjRfS2_ffffffEEE+0x2c40>
 1922950:      	add	x9, x8, #0x1c8
 1922954:      	add	x8, sp, #0x160
 1922958:      	stp	x9, x8, [sp, #0x1e0]
 192295c:      	str	x28, [sp, #0x1f0]
 1922960:      	str	x27, [sp, #0x200]
 1922964:      	ldr	x8, [x22]
 1922968:      	adrp	x9, 0x41e4000
 192296c:      	ldr	w2, [x9, #0xc84]
 1922970:      	cmp	x26, #0x0
 1922974:      	ldr	x9, [x8, #0x18]
 1922978:      	adrp	x1, 0x49e000
 192297c:      	cset	w4, ne
 1922980:      	add	x8, sp, #0x158
 1922984:      	add	x3, sp, #0x1e0
 1922988:      	mov	x0, x22
 192298c:      	add	x1, x1, #0x966
 1922990:      	str	w4, [sp, #0x138]
 1922994:      	blr	x9
 1922998:      	madd	x19, x26, x23, x20
 192299c:      	ldr	x1, [x19, #0x1200]
 19229a0:      	ldr	x8, [sp, #0x158]
 19229a4:      	cmp	x1, x8
 19229a8:      	b.eq	0x1922a0c <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa216fc>
 19229ac:      	cbz	x1, 0x19229dc <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa216cc>
 19229b0:      	add	x8, x1, #0x40
 19229b4:      	ldxr	w9, [x8]
strings the code before it uses:
  0x1922890: UpdateBroadPhaseFinalize
  0x19228b4: e2DGradARB
  0x192298c: UpdateBroadPhasePrepare
  0x19229b0: hitObjectGetCurrentTimeNV
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
0000000000f01310 T Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene
```

### libgodot_android.so 0x191bdf4
```
0000000000f01310 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene>:
 191bd94:      	ldp	x29, x30, [sp], #0x20
 191bd98:      	ret
 191bd9c:      	sub	sp, sp, #0x70
 191bda0:      	str	d8, [sp, #0x20]
 191bda4:      	stp	x29, x30, [sp, #0x28]
 191bda8:      	str	x25, [sp, #0x38]
 191bdac:      	stp	x24, x23, [sp, #0x40]
 191bdb0:      	stp	x22, x21, [sp, #0x50]
 191bdb4:      	stp	x20, x19, [sp, #0x60]
 191bdb8:      	add	x29, sp, #0x28
 191bdbc:      	mrs	x24, TPIDR_EL0
 191bdc0:      	ldr	x8, [x24, #0x28]
 191bdc4:      	mov	w9, #0x1                // =1
 191bdc8:      	mov	v8.16b, v0.16b
 191bdcc:      	mov	x19, x0
 191bdd0:      	stur	x8, [x29, #-0x10]
 191bdd4:      	strb	w9, [x0, #0x89]
 191bdd8:      	str	s0, [x0, #0x80]
 191bddc:      	bl	0x191b5f8 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa1a2e8>
 191bde0:      	ldr	x0, [x19, #0x68]
 191bde4:      	ldp	x3, x2, [x19, #0x48]
 191bde8:      	mov	w1, #0x1                // =1
 191bdec:      	mov	v0.16b, v8.16b
 191bdf0:      	bl	0x19223dc <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa210cc>
 191bdf4:      	mov	w20, w0
 191bdf8:      	tbz	w0, #0x0, 0x191bee0 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa1abd0>
 191bdfc:      	adrp	x21, 0x41e4000
 191be00:      	ldrb	w8, [x21, #0xc66]
 191be04:      	tbnz	w8, #0x0, 0x191bee0 <Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene+0xa1abd0>
 191be08:      	adrp	x8, 0x449000
 191be0c:      	add	x8, x8, #0x898
 191be10:      	mov	w9, #0xd5               // =213
strings the code before it uses:
  0x191b630: remove
  0x191b634: ./core/templates/self_list.h
  0x191b638: Condition "p_elem->_root != this" is true.
  0x191b710: rce_length
  0x191b940: Limited
  0x191b978: o2/*
  0x191be0c: Jolt Physics manifold cache exceeded capacity and contacts were ignored. Consider increasing maximum number of contact c
symbols around it:
out/work/dec/lib/arm64-v8a/libgodot_android.so: no symbols
0000000000f01310 T Java_org_godotengine_godot_utils_GameMenuUtils_playMainScene
```
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 34 classes generated (16 overrides inherited from the runtime), 87 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Godot Dice Roller 1.5.3 (10503), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 32516 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: Vulkan on MoltenVK linked in
lx: translated c++_shared godot_android for MobiVM (4 archives per target)
    libc++_shared.so: code 953 KB, data 70 KB, 3873 pointers, 2276 exports, ADRP re-aimed 2629, canary loads 0, thread pointer stubs 430, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgodot_android.so: code 65957 KB, data 3160 KB, 150210 pointers, 598 exports, ADRP re-aimed 104139, canary loads 0, thread pointer stubs 46180, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 7
    imports: 460 bound (299 shim), 0 missing
    lx: arm64: Vulkan from MoltenVK/MoltenVK/static/MoltenVK.xcframework/ios-arm64/libMoltenVK.a
    lx: arm64-simulator: Vulkan from MoltenVK/MoltenVK/static/MoltenVK.xcframework/ios-arm64_x86_64-simulator/libMoltenVK.a
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2725 of 2727
Simulator build: exit 0 in 27 s
files whose names start with a dot: 65, 0 put back in DiceRoller.app
classes unchanged since the last arm64 build: 2725 of 2727
