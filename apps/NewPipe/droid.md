# Android-lite: NewPipe

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 138 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11501 classes
ctorfix: 1652 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1657 constructors put back in 1584 classes
app classes: 11735 (dropped 6 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 3; native methods with no stand-in: 8
compat: 22 missing methods rewritten, 11 without helper, 11 classes absent from the rt
java resources: 149 files from the APK added to app.jar
coverage: 99.1% (59093 of 59631 framework uses), 85 missing classes, 131 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaParser (42)
- android.media.MediaDrm (28)
- android.transition.Transition (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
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
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
verify: 0 of 68898 app methods have code the JVM cannot map
autostub: 119 classes generated (100 overrides inherited from the runtime), 131 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 5 (java.util.StringJoiner, java.nio.file.FileSystems, java.nio.file.FileSystemException, java.nio.file.Files, java.util.function.Function)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.notifyChildrenChanged()
- android.service.media.MediaBrowserService.setSessionToken()

## Exploring (taps on the app's screens)
- tap 'Live' -> opened a dialog
- tap 'What's New' -> opened a dialog
- tap 'Bookmarked Playlists' -> opened a dialog
- tap 'Channel groups' -> opened a dialog
- tap 'List view mode' -> opened a dialog
- tap 'NEW' -> opened a dialog
- tap 'All' -> opened a dialog
- tap '¯\\_(ツ)_/¯' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 6.4 ms, 193 views measured
- one-view relayout: 0.92 ms, 15 views measured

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
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: App moved to foreground
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
D/ProfileInstaller: Installing profile for org.schabi.newpipe

## Not covered yet: Android parts the app called while running (calls)
- android.service.media.MediaBrowserService.setSessionToken() (2)
- android.service.media.MediaBrowserService.notifyChildrenChanged() (2)
- android.service.media.MediaBrowserService.<init> (2)
