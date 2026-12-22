# Android-lite: Lightning

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 11 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3040 classes
ctorfix: 787 shared return tails copied onto their paths in 449 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 72 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 3040 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 5 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 361 files from the APK added to app.jar
coverage: 99.7% (34936 of 35050 framework uses), 18 missing classes, 43 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3477 classes, 18765 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.media.browse.MediaBrowser (6)
- android.net.http.SslError (6)
- android.service.media.MediaBrowserService (6)
- android.media.browse.MediaBrowser$MediaItem (5)
- android.net.MailTo (5)
- android.webkit.SslErrorHandler (5)
- android.net.http.SslCertificate (4)
- android.net.http.SslCertificate$DName (4)
- android.service.media.MediaBrowserService$Result (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.text.method.SingleLineTransformationMethod (2)
- android.webkit.HttpAuthHandler (2)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.media.browse.MediaBrowser$SubscriptionCallback (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.text.TextPaint.isElegantTextHeight()Z (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
verify: 0 of 18765 app methods have code the JVM cannot map
lx: translated and assembled on Linux (696K for both iPhone and Simulator)
autostub: 31 classes generated (8 overrides inherited from the runtime), 45 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 79 views measured
- one-view relayout: 0.25 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 13.5 ms, worst 13.5 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start acr.browser.lightning density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FileUtils: Unable to read bundle from storage
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
