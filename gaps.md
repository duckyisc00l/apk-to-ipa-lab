# Missing parts: Etar

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

ws.xsoh.etar 1.0.59 · converted 2026-12-29 20:25 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52606177840)

**0 Android parts called but not translated; 99.4% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Home screen widgets: iPhone widgets (small, medium, large). They show what the app last drew, refreshed when the app draws again or every 15 minutes; a tap opens the app at what was tapped (a button that works quietly on Android, like 'add one', opens the app too). Moving parts (lists that scroll, flipping pages, clocks that tick) show as a still picture. Needs a Mac build (the widget part is Swift).

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.graphics.drawable.Drawable.createFromXmlInner()` from com.google.android.material.focus.FocusRingDrawable.inflateChildDrawable, androidx.appcompat.graphics.drawable.StateListDrawableCompat.inflateChildElements
- `android.text.method.QwertyKeyListener.markAsReplaced()` from com.android.calendar.chips.RecipientEditTextView.commitChip, com.android.calendar.chips.RecipientEditTextView.handleEdit
- `android.text.util.Rfc822Token.<init>` from com.android.calendar.common.contacts.BaseEmailAddressAdapter.makeDisplayString, com.android.calendar.EventInfoFragment.showContactInfo
- `android.text.util.Rfc822Token.getAddress()` from com.android.calendar.CalendarEventModel.addAttendees, com.android.calendar.event.EditEventHelper.getAddressesFromList
- `android.text.util.Rfc822Tokenizer.tokenize()` from com.android.calendar.common.Rfc822Validator.fixText, com.android.calendar.common.Rfc822Validator.isValid
- `android.util.MonthDisplayHelper.isWithinCurrentMonth()` from com.android.calendar.DayOfMonthCursor.down, com.android.calendar.DayOfMonthCursor.getSelectedMonthOffset
- `android.view.ViewParent.requestSendAccessibilityEvent()` from com.android.calendar.chips.RecipientEditTextView.announceForAccessibilityCompat, androidx.customview.widget.ExploreByTouchHelper.invalidateVirtualView
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView
- `android.content.Loader.forceLoad()` from com.android.calendar.widget.CalendarAppWidgetService$CalendarFactory$1.run, com.android.calendar.widget.CalendarAppWidgetService$CalendarFactory$2.run
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt$iterator$1.next
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.util.MonthDisplayHelper.getColumnOf()` from com.android.calendar.DayOfMonthCursor.<init>, com.android.calendar.DayOfMonthCursor.left
- `android.util.MonthDisplayHelper.getRowOf()` from com.android.calendar.DayOfMonthCursor.<init>, com.android.calendar.DayOfMonthCursor.left
- `android.widget.ImageView.getImageTintMode()` from androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion.readProperties, androidx.appcompat.widget.AppCompatImageView$InspectionCompanion.readProperties
- `android.app.Fragment.getTargetFragment()` from androidx.preference.PreferenceDialogFragment.getPreference, androidx.preference.PreferenceDialogFragment.onCreate
- `android.app.Notification$ProgressStyle.addProgressPoint()` from androidx.core.app.NotificationCompat$ProgressStyle$Api36Impl.setProgressPoints, androidx.core.app.NotificationCompat$ProgressStyle$Api37Impl.setProgressPoints
- `android.app.Notification$ProgressStyle.addProgressSegment()` from androidx.core.app.NotificationCompat$ProgressStyle$Api36Impl.setProgressSegments, androidx.core.app.NotificationCompat$ProgressStyle$Api37Impl.setProgressSegments
- `android.content.ClipData.newIntent()` from androidx.core.app.RemoteInput.addDataResultToIntent, androidx.core.app.RemoteInput.setResultsSource
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer.checkOtherMembers, androidx.core.content.IntentSanitizer$Api31Impl.checkOtherMembers
- `android.content.Loader.registerListener()` from com.android.calendar.widget.CalendarAppWidgetService$CalendarFactory.initLoader, com.android.calendar.CalendarViewAdapter.<init>
- `android.content.Loader.reset()` from com.android.calendar.widget.CalendarAppWidgetService$CalendarFactory.onDestroy, com.android.calendar.LunarUtils$LunarInfoLoader.load
- `android.content.Loader.startLoading()` from com.android.calendar.widget.CalendarAppWidgetService$CalendarFactory.initLoader, com.android.calendar.LunarUtils$LunarInfoLoader.load
- `android.content.res.Resources.parseBundleExtra()` from androidx.appcompat.widget.ResourcesWrapper.parseBundleExtra, androidx.preference.PreferenceInflater.rInflate
- `android.graphics.Color.convert()` from androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0.m, androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt.forEach
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.os.flagging.AconfigPackage.getBooleanFlagValue()` from androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0.m, androidx.core.flagging.AconfigPackageCompatApi36Impl.getBooleanFlagValue
- `android.text.util.Rfc822Token.getName()` from com.android.calendar.CalendarEventModel.addAttendees, com.android.calendar.chips.RecipientEditTextView.createTokenizedEntry
- `android.util.MonthDisplayHelper.nextMonth()` from com.android.calendar.DayOfMonthCursor.down, com.android.calendar.DayOfMonthCursor.right
- `android.util.MonthDisplayHelper.previousMonth()` from com.android.calendar.DayOfMonthCursor.left, com.android.calendar.DayOfMonthCursor.up
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.widget.EditText.onTextContextMenuItem()` from com.android.calendar.chips.RecipientEditTextView.onTextContextMenuItem, androidx.appcompat.widget.AppCompatEditText.onTextContextMenuItem
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$501, androidx.appcompat.widget.AppCompatEditText.access$001
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$901, androidx.appcompat.widget.AppCompatEditText.access$101
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from com.google.android.material.textfield.MaterialAutoCompleteTextView.isSwitchAccessEnabled
- `android.accessibilityservice.AccessibilityServiceInfo.loadDescription()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.text.util.Rfc822Token (28)
- android.util.MonthDisplayHelper (21)
- android.location.GnssStatus (15)
- android.content.AsyncTaskLoader (13)
- android.app.Notification$ProgressStyle (11)
- android.text.util.Rfc822Tokenizer (11)
- android.view.WindowInsetsAnimationController (10)
- android.content.CursorLoader (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (9)
- android.location.GpsSatellite (8)
- android.view.inspector.PropertyReader (8)
- android.widget.QuickContactBadge (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.accessibility.AccessibilityNodeInfo$StructuredDataInfo (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.text.DynamicLayout (5)
- android.view.accessibility.AccessibilityNodeInfo$Selection (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.Notification$ProgressStyle$Point (4)
- android.app.Notification$ProgressStyle$Segment (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.view.RoundedCorner (4)
- android.view.ScrollFeedbackProvider (4)
- android.app.Notification$MetricStyle (3)
- android.database.AbstractWindowedCursor (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.os.flagging.AconfigPackage (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.ApplicationExitInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.app.Notification$Metric$TimeDifference (2)
- android.app.PictureInPictureUiState (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.icu.text.DateTimePatternGenerator (2)
- ... and 26 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- class not in rt  java/lang/instrument/Instrumentation  x1

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Etar | package ws.xsoh.etar | version 1.0.59 | sdk 24-37
converter: ea1452c1e1 | 2026-12-29 20:25 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52606177840
summary: 0 Android parts called but not translated; 99.4% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.graphics.Region.<init>
  android.graphics.drawable.Drawable.createFromXmlInner()
  android.text.method.QwertyKeyListener.markAsReplaced()
  android.text.util.Rfc822Token.<init>
  android.text.util.Rfc822Token.getAddress()
  android.text.util.Rfc822Tokenizer.tokenize()
  android.util.MonthDisplayHelper.isWithinCurrentMonth()
  android.view.ViewParent.requestSendAccessibilityEvent()
  android.app.Activity.requestDragAndDropPermissions()
  android.content.Loader.forceLoad()
  android.graphics.RegionIterator.next()
  android.location.GpsStatus.getSatellites()
  android.util.MonthDisplayHelper.getColumnOf()
  android.util.MonthDisplayHelper.getRowOf()
  android.widget.ImageView.getImageTintMode()
  android.app.Fragment.getTargetFragment()
  android.app.Notification$ProgressStyle.addProgressPoint()
  android.app.Notification$ProgressStyle.addProgressSegment()
  android.content.ClipData.newIntent()
  android.content.ClipData$Item.getHtmlText()
  android.content.Loader.registerListener()
  android.content.Loader.reset()
  android.content.Loader.startLoading()
  android.content.res.Resources.parseBundleExtra()
  android.graphics.Color.convert()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.RegionIterator.<init>
  android.location.GpsSatellite.getPrn()
  android.os.flagging.AconfigPackage.getBooleanFlagValue()
  android.text.util.Rfc822Token.getName()
  android.util.MonthDisplayHelper.nextMonth()
  android.util.MonthDisplayHelper.previousMonth()
  android.view.KeyEvent.getKeyData()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.widget.EditText.onTextContextMenuItem()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.accessibilityservice.AccessibilityServiceInfo.loadDescription()
  ... and 260 more
missing-classes:
  android.text.util.Rfc822Token (28)
  android.util.MonthDisplayHelper (21)
  android.location.GnssStatus (15)
  android.content.AsyncTaskLoader (13)
  android.app.Notification$ProgressStyle (11)
  android.text.util.Rfc822Tokenizer (11)
  android.view.WindowInsetsAnimationController (10)
  android.content.CursorLoader (9)
  android.view.DisplayCutout$Builder (9)
  android.view.FrameMetrics (9)
  android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (9)
  android.location.GpsSatellite (8)
  android.view.inspector.PropertyReader (8)
  android.widget.QuickContactBadge (8)
  android.icu.text.DateFormat$HourCycle (7)
  android.view.accessibility.AccessibilityNodeInfo$StructuredDataInfo (6)
  android.view.inspector.PropertyMapper (6)
  android.graphics.RegionIterator (5)
  android.text.DynamicLayout (5)
  android.view.accessibility.AccessibilityNodeInfo$Selection (5)
  android.accessibilityservice.AccessibilityServiceInfo (4)
  android.app.Notification$ProgressStyle$Point (4)
  android.app.Notification$ProgressStyle$Segment (4)
  android.app.SharedElementCallback (4)
  android.location.GpsStatus (4)
  android.view.RoundedCorner (4)
  android.view.ScrollFeedbackProvider (4)
  android.app.Notification$MetricStyle (3)
  android.database.AbstractWindowedCursor (3)
  android.location.GnssMeasurementsEvent$Callback (3)
  ... and 36 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  class not in rt  java/lang/instrument/Instrumentation  x1
iphone-parts:
  Home screen widgets
end
```
