# Android-lite: FossifyGallery

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.9M
dex2jar: 1 dex files -> 7237 classes
ctorfix: 98 interface-method calls fixed in 44 classes
ctorfix: 968 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2260 shared return tails copied onto their paths in 826 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 441 with too small a max stack, 666 new arrays given a slot of their own
ctorfix: 974 constructors put back in 928 classes
app classes: 7381 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 69
compat: 31 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 99.4% (61212 of 61585 framework uses), 70 missing classes, 96 missing members
type limit: already in MobiVM's compiler
sootcheck: 8025 classes, 51303 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (28)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.telephony.PhoneNumberUtils (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.graphics.pdf.PdfDocument (5)
- android.icu.text.BreakIterator (5)
- android.print.PrintAttributes$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.MediaDrm (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.print.PrintDocumentInfo$Builder (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.text.Annotation (4)
- android.view.RoundedCorner (4)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 51303 app methods have code the JVM cannot map
lx: translated and assembled on Linux (17M for both iPhone and Simulator)
autostub: 102 classes generated (135 overrides inherited from the runtime), 99 members added, 0 filled in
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
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Show all folders content' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 27 views measured
- one-view relayout: 0.16 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 30.7 ms, worst 30.7 ms over 2 taps
- frame rate after taps: 59.7 fps (1 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.gallery density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
droid: 1 widget provider(s) drawing their iPhone widgets
D/ProfileInstaller: Installing profile for org.fossify.gallery
droid: focus ll{232a7d73 id 7f090566}
droid: focus ll{232a7d73 id 7f090566}
droid: focus ll{232a7d73 id 7f090566}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
