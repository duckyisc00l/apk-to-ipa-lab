# Android-lite: PixelWheels

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 116 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5147 classes
libGDX natives: libgdx-box2d.so libgdx-freetype.so libgdx.so (iOS libraries 1.9.14 linked in the iPhone build)
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2120 shared return tails copied onto their paths in 1181 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 173 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 5146 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 370
compat: 13 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 34 files from the APK added to app.jar
coverage: 97.0% (9243 of 9532 framework uses), 34 missing classes, 112 missing members
sootcheck: 5790 classes, 43052 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.wallpaper.WallpaperService$Engine (22)
- android.location.GnssStatus (15)
- android.service.dreams.DreamService (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.service.wallpaper.WallpaperService (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.InputDevice$MotionRange (7)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.icu.util.MeasureUnit (2)
- android.location.GnssStatus$Callback (2)
verify: 0 of 43052 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.6M for both iPhone and Simulator)
autostub: 47 classes generated (29 overrides inherited from the runtime), 113 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.opengles.GL10)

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
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 5 views measured

## Notes (system actions)
- GL context ES 2
- GL surface in GLSurfaceView20 (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start com.agateau.tinywheels.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/AndroidInput: sensor listener setup
W/GL2JNIView: creating OpenGL ES 2.0 context
headless: GL context ES 2
W/GL2JNIView: Returning a GLES 2 context
headless: GL surface in GLSurfaceView20 (depth 16, stencil 0)
I/AndroidGraphics: OGL renderer: Headless GL
I/AndroidGraphics: OGL vendor: Lab
I/AndroidGraphics: OGL version: OpenGL ES 3.0 Headless
I/AndroidGraphics: OGL extensions: 
I/AndroidGraphics: framebuffer: (8, 8, 8, 0)
I/AndroidGraphics: depthbuffer: (16)
I/AndroidGraphics: stencilbuffer: (0)
I/AndroidGraphics: samples: (0)
I/AndroidGraphics: coverage sampling: (false)
I/AndroidGraphics: Managed meshes/app: { }
I/AndroidGraphics: Managed textures/app: { }
I/AndroidGraphics: Managed cubemap/app: { }
I/AndroidGraphics: Managed shaders/app: { }
I/AndroidGraphics: Managed buffers/app: { }
I/PwGame.logStartup: -------------------------------------------
I/PwGame.logStartup: Pixel Wheels: version='1.0.1'
I/PwGame.logStartup: Java: vendor='Eclipse Adoptium' version='17.0.21.1'
I/PwGame.logStartup: OS: name='Linux' version='7.0.0-1024-azure' arch='amd64'
I/PwGame.logStartup: Android: version='14' sdk='34'
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_1_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_2_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_3_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_4_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/loop_5_0.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/drifting.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/bonus.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/explosion.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/shoot.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/impact.wav
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/assets/sounds/turbo.wav

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files),armeabi (3 files),x86 (3 files),x86_64 (3 files)
download sha1 f3aa707069b07a0e70dc36e249e4533d4f59b7fc, sha256 61a50936e728518ce90e7191f8454a98ff24a80b866fa58292a0b474d2dabcd1
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 6A:43:08:BC:86:CD:F5:F9:DF:35:6F:29:EB:64:42:63:92:0C:D5:8E
signer SHA256: D2:49:12:99:2E:85:D9:9D:AA:17:5D:BD:C1:45:61:D2:28:7B:25:3D:D6:56:FB:BB:14:BD:8F:D4:A8:61:38:CC
abc limit: already in MobiVM's compiler
autostub: 47 classes generated (29 overrides inherited from the runtime), 113 members added, 0 filled in
app: Pixel Wheels 1.0.1 (33), orientation landscape
icon: lab-appicon.png, with an asset catalog
reach: 45977 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated gdx-box2d gdx-freetype gdx for MobiVM (4 archives per target)
    libgdx-box2d.so: code 223 KB, data 9 KB, 527 pointers, 827 exports, ADRP re-aimed 375, canary loads 0, thread pointer stubs 80, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 81 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 25
    libgdx-freetype.so: code 749 KB, data 28 KB, 1561 pointers, 698 exports, ADRP re-aimed 324, canary loads 0, thread pointer stubs 322, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1214 instructions moved to stubs that keep it per thread; 1 left as they were (stub not found)
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 7
    libgdx.so: code 155 KB, data 4 KB, 51 pointers, 122 exports, ADRP re-aimed 156, canary loads 0, thread pointer stubs 37, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 455 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 4
    imports: 45 bound (10 shim), 0 missing
libGDX: its native code is the app's own, translated (libGDX's iOS libraries not needed)
MobiVM heap: 3225m
Simulator build: exit 0 in 167 s
iPhone build: exit 0 in 142 s
total 164280
drwxr-xr-x   5 runner  staff       160 Dec 22 00:10 .
drwxr-xr-x  15 runner  staff       480 Dec 22 00:08 ..
drwxrwxrwx  17 runner  staff       544 Dec 22 00:10 PixelWheels.app
drwxrwxrwx   3 runner  staff        96 Dec 22 00:10 PixelWheels.app.dSYM
-rw-rw-rw-   1 runner  staff  80654961 Dec 22 00:10 PixelWheels.ipa
