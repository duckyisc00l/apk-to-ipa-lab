# Android-lite: BreezyWeather

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.1M
Detail Error Information in File ./classes-error.zip
dex2jar: 1 dex files -> 8822 classes
ctorfix: 274 interface-method calls fixed in 145 classes
ctorfix: 1178 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3046 shared return tails copied onto their paths in 1015 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 183 with too small a max stack, 451 new arrays given a slot of their own
ctorfix: 1182 constructors put back in 1152 classes
app classes: 8943 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 73
compat: 23 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 15 files from the APK added to app.jar
coverage: 99.5% (50965 of 51224 framework uses), 48 missing classes, 82 missing members
type limit: already in MobiVM's compiler
sootcheck: 9587 classes, 49960 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.text.DateTimePatternGenerator (10)
- android.service.wallpaper.WallpaperService$Engine (10)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.service.quicksettings.TileService (6)
- android.app.RemoteAction (5)
- android.icu.util.ULocale$Builder (5)
- android.media.MediaDrm (5)
- android.text.BidiFormatter (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.service.quicksettings.Tile (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 49960 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.3M for both iPhone and Simulator)
autostub: 63 classes generated (75 overrides inherited from the runtime), 84 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.widget.AnalogClock.<init>

## Exploring (taps on the app's screens)
- tap 'Add a new location' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{46d63dbb id 7f0a0242} is not attached to a window

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 27 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 3.6 ms, worst 3.6 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.breezyweather density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 13 widget provider(s) drawing their iPhone widgets
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouForecastProvider-small drawn 510x510 px, 0 place(s) to tap, in 45 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouForecastProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 23 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouForecastProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouCurrentProvider-small drawn 510x510 px, 0 place(s) to tap, in 18 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouCurrentProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouCurrentProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayHorizontalProvider-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayHorizontalProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayHorizontalProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetWeekProvider-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetWeekProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetWeekProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayWeekProvider-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayWeekProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayWeekProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayDetailsProvider-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayDetailsProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayDetailsProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTextProvider-small drawn 510x510 px, 0 place(s) to tap, in 8 ms

## Not covered yet: Android parts the app called while running (calls)
- android.widget.AnalogClock.<init> (1)

## Errors the runtime caught (the app kept going)
- layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{46d63dbb id 7f0a0242} is not attached to a window (2)
