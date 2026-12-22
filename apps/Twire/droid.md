# Android-lite: Twire

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.2M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11898 classes
ctorfix: 149 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1209 shared return tails copied onto their paths in 942 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 379 new arrays given a slot of their own
ctorfix: 149 constructors put back in 136 classes
app classes: 11933 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 13
compat: 14 missing methods rewritten, 3 without helper, 9 classes absent from the rt
java resources: 78 files from the APK added to app.jar
coverage: 99.6% (60446 of 60708 framework uses), 41 missing classes, 89 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 12370 classes, 75235 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.media.MediaDrm (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.FrameMetrics (10)
- android.service.media.MediaBrowserService (7)
- android.app.AppComponentFactory (6)
- android.app.SharedElementCallback (6)
- android.media.MediaMuxer (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.app.ApplicationExitInfo (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.service.media.MediaBrowserService$Result (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ScrollFeedbackProvider (3)
- android.media.MediaDrm$MediaDrmStateException (2)
verify: 0 of 75217 app methods have code the JVM cannot map
lx: translated and assembled on Linux (4.2M for both iPhone and Simulator)
autostub: 72 classes generated (55 overrides inherited from the runtime), 90 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.beans.ConstructorProperties)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 23 views measured
- one-view relayout: 0.07 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.perflyst.twire density 3.0 screen 1170x2289
D/Sentry: io.sentry.auto-init read: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Sentry: Unable to get the frame timestamp from the choreographer: 
java.lang.NoSuchFieldException: mLastFrameTimeNanos
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at io.sentry.android.core.internal.util.SentryFrameMetricsCollector.<init>(Unknown Source)
	at io.sentry.android.core.internal.util.SentryFrameMetricsCollector.<init>(Unknown Source)
	at io.sentry.android.core.AndroidOptionsInitializer.loadDefaultAndMetadataOptions(Unknown Source)
	at io.sentry.android.core.SentryAndroid.$r8$lambda$u9xsdYYlOSkKyF7dlRFyeBgNhY4(Unknown Source)
	at io.sentry.android.core.SentryAndroid$$ExternalSyntheticLambda2.configure(Unknown Source)
	at io.sentry.Sentry.applyOptionsConfiguration(Unknown Source)
	at io.sentry.Sentry.init(Unknown Source)
	at io.sentry.android.core.SentryAndroid.init(Unknown Source)
	at io.sentry.android.core.SentryAndroid.init(Unknown Source)
	at com.perflyst.twire.TwireApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.perflyst.twire
```

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "/system/xbin/which": an iPhone app can't start other programs (1)
