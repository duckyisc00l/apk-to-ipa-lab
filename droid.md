# Android-lite: zNewPipe

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 138 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11501 classes
ctorfix: 1652 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2161 shared return tails copied onto their paths in 1172 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 682 new arrays given a slot of their own
ctorfix: 1657 constructors put back in 1584 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 11735 (dropped 6 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 3; native methods with no stand-in: 8
compat: 22 missing methods rewritten, 11 without helper, 11 classes absent from the rt
java resources: 149 files from the APK added to app.jar
coverage: 99.2% (59172 of 59631 framework uses), 75 missing classes, 119 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 12172 classes, 68898 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaParser (42)
- android.media.MediaDrm (28)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.drm.DrmManagerClient (6)
- android.media.MediaParser$SeekMap (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.service.media.MediaBrowserService$Result (5)
- android.view.RoundedCorner (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
verify: 0 of 68898 app methods have code the JVM cannot map
lx: translated and assembled on Linux (2.6M for both iPhone and Simulator)
autostub: 104 classes generated (81 overrides inherited from the runtime), 119 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (java.util.StringJoiner, java.nio.file.FileSystems, java.nio.file.FileSystemException, java.nio.file.Files)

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
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.setSessionToken()
- android.service.media.MediaBrowserService.notifyChildrenChanged()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.6 ms, 193 views measured
- one-view relayout: 0.59 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.schabi.newpipe density 3.0 screen 1170x2289
I/ACRA: ACRA is enabled for org.schabi.newpipe, initializing...
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: App moved to foreground
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
D/ProfileInstaller: Installing profile for org.schabi.newpipe
```

## Not covered yet: Android parts the app called while running (calls)
- android.service.media.MediaBrowserService.setSessionToken() (2)
- android.service.media.MediaBrowserService.notifyChildrenChanged() (2)
- android.service.media.MediaBrowserService.<init> (2)
native code folders in the APK: arm64-v8a (2 files),armeabi-v7a (2 files),x86 (2 files),x86_64 (2 files)
download sha1 a4ca4aa42f544caa416fc8b009d57d3b6f90afc7, sha256 576228432fd261ab3d34b30ea9d5a23b3d53022e18c98f5b5e2e18b885988f05
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 83:10:87:55:C1:3C:C6:D5:5D:46:86:53:C8:2F:CA:9E:25:46:8A:C9
signer SHA256: 96:4D:FA:41:8E:66:39:01:10:B0:C0:61:A0:49:7C:BB:D7:39:5B:8B:25:26:BE:E4:DE:CE:95:59:7E:B5:E9:D4
