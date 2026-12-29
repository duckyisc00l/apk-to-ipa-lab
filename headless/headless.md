SUMMARY: FAIL (app errors logged)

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
- android.icu.number.NumberFormatter.with()
- android.media.ThumbnailUtils.extractThumbnail()

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-4: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
- droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
- droid-crash: uncaught on DefaultDispatcher-worker-8: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
- droid-crash: uncaught on DefaultDispatcher-worker-7: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null

## Exploring (taps on the app's screens)
- tap 'Add a new location' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{5b275174 id 7f0a019f} is not attached to a window

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 29 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 71.1 ms, worst 71.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.breezyweather density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 13 widget provider(s) drawing their iPhone widgets
droid-missing: android.icu.number.NumberFormatter.with()
droid-missing: android.media.ThumbnailUtils.extractThumbnail()
droid-crash: uncaught on DefaultDispatcher-worker-4: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
	at t4.h(Unknown Source)
	at cw5.a(Unknown Source)
	at ud5.o(Unknown Source)
	at a81.c0(Unknown Source)
	at a81.f0(Unknown Source)
	at tp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@50682b64, Dispatchers.IO]

droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
	at t4.h(Unknown Source)
	at cw5.a(Unknown Source)
	at ud5.o(Unknown Source)
	at y71.c0(Unknown Source)
	at y71.d0(Unknown Source)
	at vp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@617c55ba, Dispatchers.IO]

droid-crash: uncaught on DefaultDispatcher-worker-8: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
	at t4.h(Unknown Source)
	at cw5.a(Unknown Source)
	at ud5.o(Unknown Source)
	at mo0.c0(Unknown Source)
	at pp6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@4396b301, Dispatchers.IO]

droid-crash: uncaught on DefaultDispatcher-worker-7: java.lang.NullPointerException: Cannot invoke "android.icu.number.UnlocalizedNumberFormatter.usage(String)" because the return value of "android.icu.number.NumberFormatter.with()" is null
	at t4.h(Unknown Source)
	at cw5.a(Unknown Source)
	at ud5.o(Unknown Source)
	at qs3.c0(Unknown Source)
	at qs3.d0(Unknown Source)
	at cq6.invokeSuspend(Unknown Source)
	at uw.resumeWith(Unknown Source)
	at tk1.run(Unknown Source)
	at j6.run(Unknown Source)
	at vv5.run(Unknown Source)
	at l31.run(Unknown Source)
	Suppressed: ri1: [om5{Cancelling}@1e5fcd06, Dispatchers.IO]

droid: widget org_breezyweather_background_receiver_widget_WidgetWeekProvider-small drawn 510x510 px, 0 place(s) to tap, in 54 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetWeekProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 24 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetWeekProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouCurrentProvider-small drawn 510x510 px, 0 place(s) to tap, in 167 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouCurrentProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 23 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouCurrentProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 46 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayDetailsProvider-small drawn 510x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayDetailsProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 28 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayDetailsProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 58 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayHorizontalProvider-small drawn 510x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayHorizontalProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 22 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayHorizontalProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouForecastProvider-small drawn 510x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouForecastProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 22 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetMaterialYouForecastProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 52 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayWeekProvider-small drawn 510x510 px, 0 place(s) to tap, in 16 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayWeekProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 25 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetClockDayWeekProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTextProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTextProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTextProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendDailyProvider-small drawn 510x510 px, 0 place(s) to tap, in 14 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendDailyProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendDailyProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendHourlyProvider-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendHourlyProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_breezyweather_background_receiver_widget_WidgetTrendHourlyProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{5b275174 id 7f0a019f} is not attached to a window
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
	at lab.droid.Droid.layoutNow0(Droid.java:367)
	at lab.droid.Droid.layoutNow(Droid.java:353)
	at lab.droid.Frames.frame(Frames.java:66)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:130)
	at lab.droid.headless.Main.explore(Main.java:262)
	at lab.droid.headless.Main.main(Main.java:94)

```
