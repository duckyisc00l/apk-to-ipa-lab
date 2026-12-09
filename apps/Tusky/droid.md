# Android-lite: Tusky

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 8094 classes
ctorfix: 118 interface-method calls fixed in 55 classes
ctorfix: 1113 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 438 with too small a max stack
ctorfix: 1118 constructors put back in 1071 classes
app classes: 8253 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 307
compat: 19 missing methods rewritten, 15 without helper, 16 classes absent from the rt
java resources: 134 files from the APK added to app.jar
coverage: 98.5% (61773 of 62744 framework uses), 104 missing classes, 335 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.app.ActivityOptions (20)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.widget.PopupMenu (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.view.inputmethod.InputConnectionWrapper (10)
- android.widget.Magnifier (10)
- android.app.Notification$ProgressStyle (9)
- android.media.MediaExtractor (9)
- android.hardware.display.DisplayManager (8)
- android.icu.text.BreakIterator (7)
- android.view.ContentInfo$Builder (7)
- android.view.KeyCharacterMap (7)
- android.view.TextureView (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.BitmapRegionDecoder (6)
- android.graphics.drawable.AnimatedImageDrawable (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 156 classes generated (174 overrides inherited from the runtime), 334 members added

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
- full relayout: 0.2 ms, 33 views measured
- one-view relayout: 0.23 ms, 28 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.keylesspalace.tusky density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
