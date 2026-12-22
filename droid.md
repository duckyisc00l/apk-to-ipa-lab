# Android-lite: UEIndianRunner

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 109M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 5773 classes
ctorfix:   com.google.android.gms.games.internal.api.zzcr implements [com/google/android/gms/internal/zzcbl]
ctorfix:   com.google.android.gms.games.internal.api.zzo implements [com/google/android/gms/internal/zzcbd]
ctorfix:   com.google.android.gms.internal.zzaus implements [com/google/android/gms/internal/zzaur]
ctorfix:   com.google.android.gms.internal.zzaux implements [com/google/android/gms/auth/api/accounttransfer/zzb, com/google/android/gms/auth/api/accounttransfer/zzr]
ctorfix:   com.google.android.gms.internal.zzbks implements [com/google/android/gms/drive/events/zzk]
ctorfix:   com.google.android.gms.internal.zzbnh implements [com/google/android/gms/drive/zzk]
ctorfix:   com.google.android.gms.internal.zzbpv implements [com/google/android/gms/drive/zzm]
ctorfix:   com.google.android.gms.internal.zzcmj implements [com/google/android/gms/internal/zzcmh]
ctorfix:   com.google.android.gms.internal.zzcty implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzctz implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzcua implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzcub implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzcus implements [com/google/android/gms/internal/zzcug]
ctorfix:   com.google.android.gms.internal.zzcux implements [com/google/android/gms/plus/zza]
ctorfix:   com.google.android.gms.internal.zzcuy implements [com/google/android/gms/plus/zzb]
ctorfix:   com.google.android.gms.nearby.messages.internal.zzby implements [com/google/android/gms/nearby/messages/zzd]
ctorfix: 16 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 640 shared return tails copied onto their paths in 427 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 370 with too small a max stack, 201 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
app classes: 5767 (dropped 6 that the runtime provides)
ads: 26 classes of Google's Android ads engine left out (never run with the iPhone kit); 247 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 81
compat: 7 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 35 files from the APK added to app.jar
coverage: 99.0% (35083 of 35449 framework uses), 46 missing classes, 117 missing members
type limit: big methods are typed with Soot's older type assigner when it can
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.media.MediaPlayer$TrackInfo (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (6)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.webkit.WebStorage$QuotaUpdater (4)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |
| Nearby | not available | Multipeer Connectivity |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 29171 app methods have code the JVM cannot map
lx: translated and assembled on Linux (522M for both iPhone and Simulator)
autostub: 64 classes generated (37 overrides inherited from the runtime), 121 members added, 0 filled in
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
- droid-crash: start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Raushan.indian_runner5 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE4: [NetworkChangedManager] Network Available: 100
V/UE4: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE4: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE4: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE4: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
V/UE4: [GameApp] App in foreground
droid-crash: start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
	at lab.droid.Droid$11.run(Droid.java:196)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.UnsatisfiedLinkError: no UE4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.epicgames.ue4.GameActivity.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$11.run(Droid.java:195)
	... 5 more

droid-crash: start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
droid-crash: start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
V/UE4: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE4: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- the app closed its first screen 8 times in a row at launch; not restarting it again (3)
- start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity (3)
- start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity (3)
- start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity (3)
native code folders in the APK: arm64-v8a (6 files)
download sha1 84fe4e3249d5eb4c94ebc046a8821167f9fe0060, sha256 ccfc1a2fdad690956583e13ca119c540fe1023c8314ee7d96e8a8c42844d03a9

## machine code at the reported addresses

### libUE4.so 0x6ce2840
```
0000000006ce2720 <_ZN13FOutputDevice8LogfImplEPKDsz>:
 6ce27c0:      	cmp	w0, #0x1ff
 6ce27c4:      	csinv	w0, w0, wzr, ls
 6ce27c8:      	cmn	w0, #0x1
 6ce27cc:      	b.eq	0x6ce27d8 <_ZN13FOutputDevice8LogfImplEPKDsz+0xb8>
 6ce27d0:      	mov	x21, xzr
 6ce27d4:      	b	0x6ce283c <_ZN13FOutputDevice8LogfImplEPKDsz+0x11c>
 6ce27d8:      	mov	x21, xzr
 6ce27dc:      	mov	w22, #0x400             // =1024
 6ce27e0:      	str	x19, [sp, #0x8]
 6ce27e4:      	mov	x0, x21
 6ce27e8:      	mov	w19, w22
 6ce27ec:      	bl	0xa82c530 <free@plt>
 6ce27f0:      	lsl	w22, w22, #1
 6ce27f4:      	mov	x0, x22
 6ce27f8:      	bl	0xa82c5b0 <malloc@plt>
 6ce27fc:      	cbz	x0, 0x6ce2864 <_ZN13FOutputDevice8LogfImplEPKDsz+0x144>
 6ce2800:      	stp	x26, x28, [sp, #0xc8]
 6ce2804:      	stp	x27, x25, [sp, #0xd8]
 6ce2808:      	ldp	q1, q0, [x24]
 6ce280c:      	mov	w1, w19
 6ce2810:      	add	x2, sp, #0xe8
 6ce2814:      	add	x3, sp, #0xf0
 6ce2818:      	mov	x21, x0
 6ce281c:      	stp	q1, q0, [sp, #0xf0]
 6ce2820:      	bl	0x6b4f918 <_ZN26FGenericWidePlatformString10GetVarArgsEPDsyRPKDsSt9__va_list>
 6ce2824:      	cmn	w0, #0x1
 6ce2828:      	b.eq	0x6ce27e4 <_ZN13FOutputDevice8LogfImplEPKDsz+0xc4>
 6ce282c:      	cmp	w0, w19
 6ce2830:      	b.ge	0x6ce27e4 <_ZN13FOutputDevice8LogfImplEPKDsz+0xc4>
 6ce2834:      	ldr	x19, [sp, #0x8]
 6ce2838:      	mov	x22, x21
 6ce283c:      	strh	wzr, [x22, w0, sxtw #1]
 6ce2840:      	ldr	x8, [x19]
 6ce2844:      	mov	x0, x19
 6ce2848:      	mov	x1, x22
 6ce284c:      	ldr	x8, [x8, #0x10]
 6ce2850:      	ldrb	w2, [x20], #0x4
 6ce2854:      	mov	x3, x20
 6ce2858:      	blr	x8
 6ce285c:      	mov	x0, x21
strings the code before it uses:
  0x6ce248c: 'N' (short)
  0x6ce2600: 'N' (short)
  0x6ce278c: 'N' (short)
  0x6ce2790: ':' (short)
  (no strings)
symbols around it:
out/work/dec/lib/arm64-v8a/libUE4.so: no symbols
0000000006ce2720 T _ZN13FOutputDevice8LogfImplEPKDsz
```

### libUE4.so 0x6ce27c0
```
0000000006ce2720 <_ZN13FOutputDevice8LogfImplEPKDsz>:
 6ce2780:      	add	x9, sp, #0x98
 6ce2784:      	movk	x25, #0xff80, lsl #32
 6ce2788:      	add	x26, x29, #0x10
 6ce278c:      	add	x27, x8, #0x80
 6ce2790:      	add	x28, x9, #0x30
 6ce2794:      	stp	x27, x25, [sp, #0xd8]
 6ce2798:      	stp	x26, x28, [sp, #0xc8]
 6ce279c:      	ldp	q1, q0, [x24]
 6ce27a0:      	mov	x20, x0
 6ce27a4:      	add	x0, sp, #0x118
 6ce27a8:      	add	x2, sp, #0xe8
 6ce27ac:      	add	x3, sp, #0xf0
 6ce27b0:      	mov	w1, #0x200              // =512
 6ce27b4:      	add	x22, sp, #0x118
 6ce27b8:      	stp	q1, q0, [sp, #0xf0]
 6ce27bc:      	bl	0x6b4f918 <_ZN26FGenericWidePlatformString10GetVarArgsEPDsyRPKDsSt9__va_list>
 6ce27c0:      	cmp	w0, #0x1ff
 6ce27c4:      	csinv	w0, w0, wzr, ls
 6ce27c8:      	cmn	w0, #0x1
 6ce27cc:      	b.eq	0x6ce27d8 <_ZN13FOutputDevice8LogfImplEPKDsz+0xb8>
 6ce27d0:      	mov	x21, xzr
 6ce27d4:      	b	0x6ce283c <_ZN13FOutputDevice8LogfImplEPKDsz+0x11c>
 6ce27d8:      	mov	x21, xzr
 6ce27dc:      	mov	w22, #0x400             // =1024
strings the code before it uses:
  0x6ce248c: 'N' (short)
  0x6ce2600: 'N' (short)
  0x6ce278c: 'N' (short)
  0x6ce2790: ':' (short)
  (no strings)
symbols around it:
out/work/dec/lib/arm64-v8a/libUE4.so: no symbols
0000000006ce2720 T _ZN13FOutputDevice8LogfImplEPKDsz
```

### libUE4.so 0x6cc7374
```
0000000006cc71ec <_ZN9FDateTimeC2Eiiiiiii>:
 6cc7334:      	and	w23, w27, #0x3
 6cc7338:      	str	w0, [sp, #0x1c]
 6cc733c:      	adrp	x0, 0x4ae5000
 6cc7340:      	adrp	x2, 0x496a000
 6cc7344:      	add	x0, x0, #0x1e5
 6cc7348:      	add	x2, x2, #0x1ee
 6cc734c:      	mov	w1, #0x25               // =37
 6cc7350:      	mov	w3, w27
 6cc7354:      	mov	w4, w25
 6cc7358:      	mov	w5, w26
 6cc735c:      	mov	w6, w21
 6cc7360:      	mov	w7, w24
 6cc7364:      	str	w22, [sp, #0x8]
 6cc7368:      	str	w19, [sp]
 6cc736c:      	bl	0x6c84a6c <_Z25LowLevelFatalErrorHandlerPKciPKDsz>
 6cc7370:      	bl	0x6c84a40 <_ZN6FDebug17ProcessFatalErrorEv>
 6cc7374:      	ldr	w0, [sp, #0x1c]
 6cc7378:      	cmp	w25, #0x3
 6cc737c:      	mov	w8, wzr
 6cc7380:      	b.ge	0x6cc72e8 <_ZN9FDateTimeC2Eiiiiiii+0xfc>
 6cc7384:      	mov	x14, #0x6800            // =26624
 6cc7388:      	movk	x14, #0x61c4, lsl #16
 6cc738c:      	sxtw	x13, w21
 6cc7390:      	movk	x14, #0x8, lsl #32
strings the code before it uses:
  0x6cc6cc4: Gamepad
  0x6cc6db8: 'ad' (short)
  0x6cc70c8: teChanged
  0x6cc7344: Unknown
  0x6cc7348: 'I' (short)
symbols around it:
out/work/dec/lib/arm64-v8a/libUE4.so: no symbols
0000000006cc71ec T _ZN9FDateTimeC2Eiiiiiii
```

### libUE4.so 0x8f5ecdc
```
0000000008f5e344 <_ZN6TArrayI10TSharedPtrI17FRootMotionSourceL7ESPMode1EE22TSizedDefaultAllocatorILi32EEE12ResizeShrinkEv>:
 8f5ec9c:      	add	x3, x3, #0xd26
 8f5eca0:      	mov	w4, #0x4                // =4
 8f5eca4:      	blr	x8
 8f5eca8:      	adrp	x1, 0xaffb000
 8f5ecac:      	adrp	x23, 0xaf97000
 8f5ecb0:      	ldr	x1, [x1, #0xb58]
 8f5ecb4:      	ldr	x23, [x23, #0xbb0]
 8f5ecb8:      	adrp	x19, 0xa82f000 <sched_setaffinity@plt+0xa20>
 8f5ecbc:      	add	x19, x19, #0x5f0
 8f5ecc0:      	mov	x2, x19
 8f5ecc4:      	add	x8, x23, #0x10
 8f5ecc8:      	stp	x8, x0, [x1]
 8f5eccc:      	adrp	x0, 0xaf97000
 8f5ecd0:      	ldr	x0, [x0, #0xbb8]
 8f5ecd4:      	bl	0xa82c120 <__cxa_atexit@plt>
 8f5ecd8:      	bl	0x6cc9954 <_ZN9FDateTime3NowEv>
 8f5ecdc:      	mov	x20, x0
 8f5ece0:      	add	x1, sp, #0x18
 8f5ece4:      	mov	w0, #0x1                // =1
 8f5ece8:      	bl	0xa82c1a0 <clock_gettime@plt>
 8f5ecec:      	mov	x8, #0x81e3             // =33251
 8f5ecf0:      	movk	x8, #0xe205, lsl #16
 8f5ecf4:      	movk	x8, #0xff1d, lsl #32
 8f5ecf8:      	movk	x8, #0xa2e3, lsl #48
strings the code before it uses:
  0x8f5e64c: 'D' (short)
  0x8f5e764: 'P' (short)
  0x8f5e7cc: 'P' (short)
  0x8f5e834: 'P' (short)
  0x8f5e89c: 'D' (short)
  0x8f5e904: 'P' (short)
  0x8f5e96c: 'D' (short)
  0x8f5e9d4: 'A' (short)
  0x8f5ea3c: 'D' (short)
  0x8f5eaa4: 'D' (short)
  0x8f5eb0c: 'L' (short)
  0x8f5eb74: 'S' (short)
  0x8f5ebdc: 'P' (short)
  0x8f5ec44: 'R' (short)
  0x8f5ec98: 'D' (short)
  0x8f5ec9c: '0' (short)
  (no strings)
symbols around it:
out/work/dec/lib/arm64-v8a/libUE4.so: no symbols
0000000008f5e344 W _ZN6TArrayI10TSharedPtrI17FRootMotionSourceL7ESPMode1EE22TSizedDefaultAllocatorILi32EEE12ResizeShrinkEv
```
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 64 classes generated (37 overrides inherited from the runtime), 121 members added, 0 filled in
app: indian_runner5 1.0 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog
reach: 32805 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated c++_shared OVRPlugin playcore try-alloc-lib UE4 vrapi for MobiVM (7 archives per target)
    libvrapi.so: code 205 KB, data 14 KB, 1033 pointers, 119 exports, ADRP re-aimed 548, canary loads 0, thread pointer stubs 16, unwind table fixes 1
    libOVRPlugin.so: code 511 KB, data 33 KB, 2599 pointers, 1042 exports, ADRP re-aimed 1549, canary loads 0, thread pointer stubs 60, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 20 instructions moved to stubs that keep it per thread
    libc++_shared.so: code 854 KB, data 45 KB, 3508 pointers, 2195 exports, ADRP re-aimed 2351, canary loads 0, thread pointer stubs 338, unwind table fixes 1
    libplaycore.so: code 124 KB, data 8 KB, 567 pointers, 49 exports, ADRP re-aimed 443, canary loads 0, thread pointer stubs 106, unwind table fixes 0
    libUE4.so: code 172217 KB, data 11827 KB, 766245 pointers, 440681 exports, ADRP re-aimed 438574, canary loads 877, thread pointer stubs 53941, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 4216 instructions moved to stubs that keep it per thread; 1 left as they were (pc-relative outside the library)
      note: code over 96 MB: 0 stubs placed before it and 58157 after, within reach of their jumps
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 2
    libtry-alloc-lib.so: code 1 KB, data 4 KB, 5 pointers, 8 exports, ADRP re-aimed 5, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
    imports: 580 bound (382 shim), 9 missing: gethostbyaddr glBindVertexBuffer glDispatchComputeIndirect glDrawArraysIndirect glDrawElementsIndirect glVertexAttribBinding glVertexAttribFormat glVertexAttribIFormat glVertexBindingDivisor
ads: Google's iPhone ads kit 13.13.0 ready ( 13M for the iPhone build)
ads: Google's iPhone ads kit 13.13.0 linked in
MobiVM heap: 3225m
Simulator build: exit 0 in 201 s
iPhone build: exit 0 in 231 s
IPA: debug symbols moved out to UEIndianRunner-symbols.zip (317.6 MB -> 303.5 MB)
total 653360
drwxr-xr-x   6 runner  staff        192 Dec 22 10:22 .
drwxr-xr-x  16 runner  staff        512 Dec 22 10:18 ..
-rw-r--r--   1 runner  staff   13968260 Dec 22 10:22 UEIndianRunner-symbols.zip
drwxrwxrwx  18 runner  staff        576 Dec 22 10:21 UEIndianRunner.app
drwxrwxrwx   3 runner  staff         96 Dec 22 10:21 UEIndianRunner.app.dSYM
-rw-r--r--   1 runner  staff  303460732 Dec 22 10:22 UEIndianRunner.ipa
