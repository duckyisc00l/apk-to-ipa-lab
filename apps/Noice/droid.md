# Android-lite: Noice

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5832 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 800 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2457 shared return tails copied onto their paths in 1109 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 418 new arrays given a slot of their own
ctorfix: 800 constructors put back in 757 classes
app classes: 5979 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 12 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 101 files from the APK added to app.jar
coverage: 99.6% (50531 of 50733 framework uses), 32 missing classes, 86 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6623 classes, 31764 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.MediaDrm (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.AppComponentFactory (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.app.ApplicationExitInfo (2)
- android.content.res.loader.ResourcesLoader (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.AudioTrack$StreamEventCallback (1)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:trynoice.com</string></array>
</dict></plist>
```
verify: 0 of 31764 app methods have code the JVM cannot map
autostub: 61 classes generated (70 overrides inherited from the runtime), 88 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Design your ideal environment' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Save your favourite mixes' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 30 views measured
- one-view relayout: 0.50 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 4.3 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.ashutoshgngwr.noice density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AlarmInitReceiver: onReceive: rescheduling alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
D/SubscriptionStatusPoll: scheduling poll after 1m or sooner if sign-in state changes
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
I/SubscriptionRepository: getActive:
retrofit2.HttpException: HTTP 401 
	at h9.u.b(Unknown Source)
	at o3.c.m(Unknown Source)
	at n8.j.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/SoundDownloadsRefreshWo: doWork: user doesn't have an active subscription
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=74055009-0a10-4aa2-b6d3-5b6c55d9452e, tags={ com.github.ashutoshgngwr.noice.worker.SoundDownloadsRefreshWorker } ]

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
