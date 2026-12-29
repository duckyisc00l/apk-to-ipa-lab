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
droid: widget org_breezyweather_background_receiver_widget_WidgetTextProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTextProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendDailyProvider-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendDailyProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendDailyProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendHourlyProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendHourlyProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendHourlyProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid-missing: android.widget.AnalogClock.<init>
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayVerticalProvider-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayVerticalProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayVerticalProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetDayProvider-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetDayProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetDayProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMultiCityProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMultiCityProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMultiCityProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetDayWeekProvider-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetDayWeekProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetDayWeekProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{46d63dbb id 7f0a0242} is not attached to a window
	at ao2.b(Unknown Source)
	at kt6.b(Unknown Source)
	at q1.k(Unknown Source)
	at q1.j(Unknown Source)
	at q1.g(Unknown Source)
	at q1.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at androidx.appcompat.widget.ContentFrameLayout.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:91)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:756)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:111)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:756)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:756)
	at lab.droid.Droid.layoutNow0(Droid.java:373)
	at lab.droid.Droid.layoutNow(Droid.java:359)
	at lab.droid.Frames.frame(Frames.java:66)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:268)
	at lab.droid.headless.Main.main(Main.java:98)

```
