SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.TextView.setTextClassifier()
- view class AdapterViewFlipper

## Exploring (taps on the app's screens)
- tap 'Suntimes' -> nothing changed
- tap 'Displays sunlight and moonlight times.' -> nothing changed
- tap 'ONLINE HELP' -> nothing changed
- tap 'Appearance' -> nothing changed
- tap 'Material You (System Default)' -> opened a dialog
- tap 'Text Size' -> nothing changed
- tap 'Small' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 181 views measured
- one-view relayout: 0.15 ms, 28 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 20.6 ms over 7 taps
- frame rate after taps: 59.2 fps (8 of 630 frames dropped)

## Notes (system actions)
- open https://forrestguice.codeberg.page/Suntimes/help/configuration/welcome

## Log (last 200 lines)
```
D/widgetSizeDp: 1: must fit:  [170, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: onReceive: ACTION_APPWIDGET_UPDATE :: class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721437
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(170) :: 1min
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721437
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(171) :: 1min
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721438
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(172) :: 1min
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/WidgetUpdate: onReceive: ACTION_APPWIDGET_UPDATE :: class com.forrestguice.suntimeswidget.widgets.DateWidget0
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798546261439
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 12:11:01 PM --> suntimes.DATE_WIDGET_UPDATE(180) :: 1h
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798546261440
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 12:11:01 PM --> suntimes.DATE_WIDGET_UPDATE(181) :: 1h
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798546261441
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 12:11:01 PM --> suntimes.DATE_WIDGET_UPDATE(182) :: 1h
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0-small drawn 510x510 px, 1 place(s) to tap, in 47 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 36 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0_2x1-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0_2x1-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0_2x1-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0_3x1-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0_3x1-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget0_3x1-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid-missing: view class AdapterViewFlipper
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget1-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget1-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget1-large drawn 1092x1146 px, 1 place(s) to tap, in 37 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2-small drawn 510x510 px, 1 place(s) to tap, in 18 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x1-small drawn 510x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x1-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x1-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x2-small drawn 510x510 px, 1 place(s) to tap, in 41 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x2-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x2-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x3-small drawn 510x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x3-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SuntimesWidget2_3x3-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SolsticeWidget0-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SolsticeWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_SolsticeWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0_2x1-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0_2x1-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0_2x1-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0_3x1-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0_3x1-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_forrestguice_suntimeswidget_widgets_MoonWidget0_3x1-large drawn 1092x1146 px, 1 place(s) to tap, in 37 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0_2x2-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0_2x2-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0_2x2-large drawn 1092x1146 px, 1 place(s) to tap, in 36 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0_3x2-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0_3x2-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_AlarmWidget0_3x2-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 72 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
droid: widget com_forrestguice_suntimeswidget_widgets_DateWidget0-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_DateWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_forrestguice_suntimeswidget_widgets_DateWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
headless: open https://forrestguice.codeberg.page/Suntimes/help/configuration/welcome
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(160): class com.forrestguice.suntimeswidget.widgets.ClockWidget0
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721769
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(160) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(161): class com.forrestguice.suntimeswidget.widgets.ClockWidget0
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721771
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(161) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(170): class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721772
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(170) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(171): class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721773
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(171) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(162): class com.forrestguice.suntimeswidget.widgets.ClockWidget0
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721774
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(162) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(172): class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721775
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(172) :: 1min
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
D/DEBUG: saveTextSizePref: SMALL
D/DEBUG: WelcomeAdapter.onSaveInstanceState
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048583
D/DEBUG: Appearance: initViews: monet_system, monet_system, SMALL, system .. com.forrestguice.suntimeswidget.welcome.WelcomeAppearanceView{3b718392}
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048584
D/DEBUG: onClick: initViews0
D/DEBUG: onClick: initViews1
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048585
D/DEBUG: initFragments: newInstance()
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048586
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048587
E/NotificationManager: areNotificationsPaused: successfully invoked: returned: false
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048588
D/DEBUG: WelcomeAdapter.onInstantiateItem: 1048589
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(160): class com.forrestguice.suntimeswidget.widgets.ClockWidget0
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721756
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(160) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(161): class com.forrestguice.suntimeswidget.widgets.ClockWidget0
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721758
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(161) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(170): class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/widgetSizeDp: width:  [170, 170]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [170, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721758
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(170) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(171): class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [170, 170]
D/widgetSizeDp: 1: must fit:  [364, 170]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721761
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(171) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(162): class com.forrestguice.suntimeswidget.widgets.ClockWidget0
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721763
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(162) :: 1min
D/WidgetUpdate: onReceive: suntimes.CLOCK_WIDGET_UPDATE(172): class com.forrestguice.suntimeswidget.widgets.ClockWidget0_3x1
D/widgetSizeDp: width:  [364, 364]
D/widgetSizeDp: height:  [382, 382]
D/widgetSizeDp: 1: must fit:  [364, 382]
D/DEBUG: getNowString: tz: sun.util.calendar.ZoneInfo[id="Etc/UTC",offset=0,dstSavings=0,useDaylight=false,transitions=0,lastRule=null]
D/WidgetUpdate: SuntimesWidget.getUpdateTimeMillis: next update is at: 1798542721766
D/WidgetUpdate: SuntimesWidget.setUpdateAlarm: December 29, 11:12:01 AM --> suntimes.CLOCK_WIDGET_UPDATE(172) :: 1min
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_forrestguice_suntimeswidget_widgets_ClockWidget0_3x1-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
```
