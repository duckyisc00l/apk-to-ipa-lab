# Android-lite: Forkgram

android.jar: /tmp/android-34.jar
assets: 191 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 18408 classes
ctorfix: 1497 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1436 shared return tails copied onto their paths in 889 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 2171 new arrays given a slot of their own
ctorfix: 1507 constructors put back in 1460 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 18699 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 513
compat: 14 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 99.8% (542535 of 543480 framework uses), 100 missing classes, 175 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 19136 classes, 105920 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.RuntimeShader (72)
- android.telecom.Connection (48)
- android.opengl.GLException (23)
- android.telephony.SubscriptionManager (20)
- android.media.MediaDrm (18)
- android.view.RoundedCorner (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.telephony.SubscriptionInfo (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.MediaMuxer (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.hardware.biometrics.BiometricPrompt$Builder (12)
- android.media.RemoteControlClient$MetadataEditor (12)
- android.media.RemoteControlClient (10)
- android.telecom.PhoneAccount$Builder (10)
- android.graphics.HardwareRenderer (9)
- android.telecom.DisconnectCause (9)
- android.animation.TimeAnimator (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.icu.text.RelativeDateTimeFormatter$RelativeUnit (7)
- android.view.ActionMode$Callback2 (7)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:telegram.me</string><string>applinks:telegram.dog</string><string>applinks:t.me</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 105920 app methods have code the JVM cannot map
lx: translated and assembled on Linux (77M for both iPhone and Simulator)
autostub: 142 classes generated (94 overrides inherited from the runtime), 168 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 3 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.ActivityManager.isBackgroundRestricted()
- android.view.WindowManager.addCrossWindowBlurEnabledListener()
- EGL window surface on android.graphics.SurfaceTexture
- android.view.inspector.WindowInspector.getGlobalWindowViews()
- android.content.Context.bindIsolatedService()
- android.view.PixelCopy.request()

## Exploring (taps on the app's screens)
- tap 'Fast' -> nothing changed
- tap 'Telegram' -> nothing changed
- tap 'Switch to night theme' -> the screen changed
- tap 'Switch to day theme' -> the screen changed
- tap 'The world's fastest messaging' -> nothing changed
- tap 'It is free and secure.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 47 views measured
- one-view relayout: 0.09 ms, 35 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 1047.7 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start org.forkgram.messenger density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/TFOSS: Starting push service...
droid-missing: android.app.ActivityManager.isBackgroundRestricted()
droid-missing: android.view.WindowManager.addCrossWindowBlurEnabledListener()
headless: GL context ES 2
droid-missing: EGL window surface on android.graphics.SurfaceTexture
droid-missing: android.view.inspector.WindowInspector.getGlobalWindowViews()
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.content.Context.bindIsolatedService()
droid: widget org_telegram_messenger_ChatsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 33 ms
droid: widget org_telegram_messenger_ChatsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget org_telegram_messenger_ChatsWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget org_telegram_messenger_ContactsWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms

## Not covered yet: Android parts the app called while running (calls)
- android.view.inspector.WindowInspector.getGlobalWindowViews() (2)
- android.view.WindowManager.addCrossWindowBlurEnabledListener() (2)
- android.view.PixelCopy.request() (2)
- android.content.Context.bindIsolatedService() (2)
- android.app.ActivityManager.isBackgroundRestricted() (2)
- EGL window surface on android.graphics.SurfaceTexture (2)
- Cannot run program "/system/bin/netcfg": an iPhone app can't start other programs (1)
