# Android-lite: NewPipe

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11501 classes
ctorfix: 1652 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1657 constructors put back in 1584 classes
app classes: 11735 (dropped 6 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 3; native methods with no stand-in: 8
compat: 2 missing methods rewritten, 21 without helper, 84 classes absent from the rt
java resources: 149 files from the APK added to app.jar
coverage: 97.8% (58295 of 59632 framework uses), 125 missing classes, 349 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.opengl.GLES20 (83)
- android.opengl.EGL14 (63)
- android.media.MediaParser (42)
- android.media.MediaDrm (28)
- android.media.MediaMetadataRetriever (22)
- android.transition.Transition (22)
- android.provider.DocumentsContract (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.opengl.GLSurfaceView (16)
- android.transition.TransitionSet (16)
- android.view.accessibility.CaptioningManager$CaptionStyle (16)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.SurfaceView (14)
- android.opengl.Matrix (13)
- android.view.TextureView (11)
- android.widget.PopupMenu (11)
- android.os.ConditionVariable (10)
- android.view.accessibility.CaptioningManager (10)
- android.view.inputmethod.InputConnectionWrapper (10)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
autostub: 172 classes generated (146 overrides inherited from the runtime), 323 members added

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
- android.widget.TextView.getMovementMethod()
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.setSessionToken()
- android.service.media.MediaBrowserService.notifyChildrenChanged()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 5.2 ms, 193 views measured
- one-view relayout: 0.83 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.schabi.newpipe density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MainActivity: App moved to foreground
droid-missing: android.widget.TextView.getMovementMethod()
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
D/ProfileInstaller: Installing profile for org.schabi.newpipe
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getMovementMethod() (2)
- android.service.media.MediaBrowserService.setSessionToken() (2)
- android.service.media.MediaBrowserService.notifyChildrenChanged() (2)
- android.service.media.MediaBrowserService.<init> (2)
