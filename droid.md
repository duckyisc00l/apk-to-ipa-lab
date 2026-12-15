# Android-lite: PackageManagerProbe

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 18778 classes
ctorfix: 92 interface-method calls fixed in 56 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 27 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 1306 with too small a max stack
ctorfix: 33 constructors put back in 32 classes
app classes: 18776 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 1
compat: 33 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 99.0% (76925 of 77736 framework uses), 120 missing classes, 246 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (47)
- android.transition.TransitionSet (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.ContentInfo$Builder (14)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.view.WindowInsetsAnimationController (10)
- android.adservices.adselection.AdSelectionConfig$Builder (9)
- android.adservices.customaudience.CustomAudience$Builder (9)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.graphics.pdf.PdfDocument (7)
- android.text.PrecomputedText (7)
- android.adservices.measurement.DeletionRequest$Builder (6)
- android.adservices.measurement.MeasurementManager (6)
- android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |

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
verify: 0 of 111583 app methods have code the JVM cannot map
autostub: 179 classes generated (143 overrides inherited from the runtime), 246 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: where the main thread was stuck
    droid-watch: step 'dump 01-launch' running 62 s, heap 539 of 2048 MB; main thread RUNNABLE
    	at java.desktop@17.0.21.1/sun.java2d.loops.MaskFill.FillAAPgram(Native Method)
    	at java.desktop@17.0.21.1/sun.java2d.pipe.AlphaColorPipe.fillParallelogram(AlphaColorPipe.java:75)
    	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fillRectangle(PixelToParallelogramConverter.java:322)
    	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fill(PixelToParallelogramConverter.java:159)
    	at java.desktop@17.0.21.1/sun.java2d.pipe.ValidatePipe.fill(ValidatePipe.java:160)
    	at java.desktop@17.0.21.1/sun.java2d.SunGraphics2D.fill(SunGraphics2D.java:2537)
    	at app//lab.droid.headless.AwtCanvas.paint(AwtCanvas.java:30)
    	at app//lab.droid.headless.AwtCanvas.rect(AwtCanvas.java:33)
    	at app//lab.droid.Painter.paint(Painter.java:22)
    	at app//lab.droid.headless.HNode.paint(HNode.java:46)
    	at app//lab.droid.headless.HNode.paint(HNode.java:51)
    	at app//lab.droid.headless.HeadlessBackend.screenshot(HeadlessBackend.java:192)
    	at app//lab.droid.headless.Main.main(Main.java:67)

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
"main" RUNNABLE
	at java.desktop@17.0.21.1/sun.java2d.loops.MaskFill.FillAAPgram(Native Method)
	at java.desktop@17.0.21.1/sun.java2d.pipe.AlphaColorPipe.fillParallelogram(AlphaColorPipe.java:75)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fillRectangle(PixelToParallelogramConverter.java:322)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fill(PixelToParallelogramConverter.java:159)
	at java.desktop@17.0.21.1/sun.java2d.pipe.ValidatePipe.fill(ValidatePipe.java:160)
	at java.desktop@17.0.21.1/sun.java2d.SunGraphics2D.fill(SunGraphics2D.java:2537)
	at app//lab.droid.headless.AwtCanvas.paint(AwtCanvas.java:30)
	at app//lab.droid.headless.AwtCanvas.rect(AwtCanvas.java:33)
	at app//lab.droid.Painter.paint(Painter.java:22)
	at app//lab.droid.headless.HNode.paint(HNode.java:46)
	at app//lab.droid.headless.HNode.paint(HNode.java:51)
	at app//lab.droid.headless.HeadlessBackend.screenshot(HeadlessBackend.java:192)
	at app//lab.droid.headless.Main.main(Main.java:67)
[150.050s] Safepoint "ThreadDump", Time since last: 1486746 ns, Reaching safepoint: 2524 ns, Cleanup: 7080 ns, At safepoint: 32649 ns, Total: 42253 ns
[178.053s] Safepoint "Cleanup", Time since last: 28002418680 ns, Reaching safepoint: 9294 ns, Cleanup: 13490 ns, At safepoint: 30225 ns, Total: 53009 ns
[180.051s] Safepoint "ThreadDump", Time since last: 1997800517 ns, Reaching safepoint: 6950 ns, Cleanup: 4186 ns, At safepoint: 36385 ns, Total: 47521 ns
[191.804s] GC(47) Pause Young (Normal) (G1 Evacuation Pause) 565M->413M(694M) 0.980ms
[191.804s] Safepoint "G1CollectForAllocation", Time since last: 11752298473 ns, Reaching safepoint: 6019 ns, Cleanup: 4176 ns, At safepoint: 1014519 ns, Total: 1024714 ns
droid-gms: com.google.android.gms.common.internal.IGmsServiceBroker#1 failed: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.IGmsServiceBroker
droid-crash: uncaught on AdWorker(Default) #39: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.IGmsServiceBroker
	at android.os.Parcel.readException(Parcel.java:231)
	at com.google.android.gms.internal.ads_identifier.zza.zzb(Unknown Source)
	at com.google.android.gms.internal.ads_identifier.zzd.zzc(Unknown Source)
	at com.google.android.gms.ads.identifier.AdvertisingIdClient.zzd(Unknown Source)
	at com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(Unknown Source)
	at com.google.android.gms.internal.ads.zzcfm.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-watch: step 'dump 01-launch' running 32 s, heap 470 of 2048 MB; main thread RUNNABLE
	at java.desktop@17.0.21.1/sun.java2d.loops.MaskFill.FillAAPgram(Native Method)
	at java.desktop@17.0.21.1/sun.java2d.pipe.AlphaColorPipe.fillParallelogram(AlphaColorPipe.java:75)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fillRectangle(PixelToParallelogramConverter.java:322)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fill(PixelToParallelogramConverter.java:159)
	at java.desktop@17.0.21.1/sun.java2d.pipe.ValidatePipe.fill(ValidatePipe.java:160)
	at java.desktop@17.0.21.1/sun.java2d.SunGraphics2D.fill(SunGraphics2D.java:2537)
	at app//lab.droid.headless.AwtCanvas.paint(AwtCanvas.java:30)
	at app//lab.droid.headless.AwtCanvas.rect(AwtCanvas.java:33)
	at app//lab.droid.Painter.paint(Painter.java:22)
	at app//lab.droid.headless.HNode.paint(HNode.java:46)
	at app//lab.droid.headless.HNode.paint(HNode.java:51)
	at app//lab.droid.headless.HeadlessBackend.screenshot(HeadlessBackend.java:192)
	at app//lab.droid.headless.Main.main(Main.java:67)
droid-watch: step 'dump 01-launch' running 62 s, heap 539 of 2048 MB; main thread RUNNABLE
	at java.desktop@17.0.21.1/sun.java2d.loops.MaskFill.FillAAPgram(Native Method)
	at java.desktop@17.0.21.1/sun.java2d.pipe.AlphaColorPipe.fillParallelogram(AlphaColorPipe.java:75)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fillRectangle(PixelToParallelogramConverter.java:322)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fill(PixelToParallelogramConverter.java:159)
	at java.desktop@17.0.21.1/sun.java2d.pipe.ValidatePipe.fill(ValidatePipe.java:160)
	at java.desktop@17.0.21.1/sun.java2d.SunGraphics2D.fill(SunGraphics2D.java:2537)
	at app//lab.droid.headless.AwtCanvas.paint(AwtCanvas.java:30)
	at app//lab.droid.headless.AwtCanvas.rect(AwtCanvas.java:33)
	at app//lab.droid.Painter.paint(Painter.java:22)
	at app//lab.droid.headless.HNode.paint(HNode.java:46)
	at app//lab.droid.headless.HNode.paint(HNode.java:51)
	at app//lab.droid.headless.HeadlessBackend.screenshot(HeadlessBackend.java:192)
	at app//lab.droid.headless.Main.main(Main.java:67)

## Not covered yet: Android parts the app called while running (calls)
- dalvik.system.DexClassLoader.<init> (1)
- dalvik.system.BaseDexClassLoader.<init> (1)
- bindService com.android.vending.licensing.ILicensingService com.android.vending (1)
- android.webkit.WebSettings.setDatabasePath() (1)
- android.content.pm.PackageManager.requestChecksums() (1)
- android.content.Intent.toURI() (1)
- android.app.AppOpsManager.startWatchingActive() (1)
- WebView web page (shown as its address) (1)

## Errors the runtime caught (the app kept going)
- uncaught on AdWorker(Default) #6: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.g (1)
- uncaught on AdWorker(Default) #3: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.g (1)
- uncaught on AdWorker(Default) #39: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android. (1)
- start com.fengchengxiuyu.tools.packagemanager.MainActivity: android.view.InflateException: Error inflating class androidx.appcompat.widget.ActionBarContextView: android.content.res.Resources$NotFoundE (1)
- Application.attachBaseContext: java.lang.StackOverflowError (1)
missing parts: 8 Android parts called but not translated; 5 errors caught; hung on the test run; 99.0% of Android uses covered
