# Android-lite: Mastodon

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 2516 classes
ctorfix: 410 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 412 constructors put back in 383 classes
app classes: 2598 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 6 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 5 files from the APK added to app.jar
coverage: 99.0% (30610 of 30907 framework uses), 29 missing classes, 56 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.PopupMenu (67)
- android.transition.TransitionSet (13)
- android.widget.DatePicker (10)
- android.graphics.Movie (8)
- android.view.RoundedCorner (8)
- android.media.ExifInterface (6)
- android.app.DownloadManager$Request (4)
- android.renderscript.Allocation (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.transition.Transition (4)
- android.view.textclassifier.TextLanguage (4)
- android.icu.text.BreakIterator (3)
- android.transition.Fade (3)
- android.transition.TransitionManager (3)
- android.view.TextureView (3)
- android.view.inputmethod.InputContentInfo (3)
- android.app.assist.AssistContent (2)
- android.drm.DrmManagerClient (2)
- android.media.MediaDrm (2)
- android.media.MediaScannerConnection (2)
- android.transition.ChangeBounds (2)
- android.view.textclassifier.TextLanguage$Request$Builder (2)
autostub: 36 classes generated (34 overrides inherited from the runtime), 55 members added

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
- full relayout: 0.2 ms, 41 views measured
- one-view relayout: 0.19 ms, 24 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.joinmastodon.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
