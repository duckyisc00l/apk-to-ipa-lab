# Missing parts: Feat Check

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

lab.featcheck 1.0 · converted 2026-12-29 21:45 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52619939889)

**0 Android parts called but not translated; 98.3% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Quick settings tile: iPhone's Control Center takes no tiles from this app.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.view.inspector.PropertyMapper.mapInt()` from androidx.appcompat.widget.SearchView$InspectionCompanion.mapProperties, androidx.appcompat.widget.SwitchCompat$InspectionCompanion.mapProperties
- `android.view.inspector.PropertyMapper.mapObject()` from androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion.mapProperties, androidx.appcompat.widget.AppCompatCheckBox$InspectionCompanion.mapProperties
- `android.view.inspector.PropertyReader.readInt()` from androidx.appcompat.widget.SearchView$InspectionCompanion.readProperties, androidx.appcompat.widget.SwitchCompat$InspectionCompanion.readProperties
- `android.view.inspector.PropertyReader.readObject()` from androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion.readProperties, androidx.appcompat.widget.AppCompatCheckBox$InspectionCompanion.readProperties
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForTextView, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.onDropForView
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt$iterator$1.next
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.view.inspector.PropertyMapper.mapBoolean()` from androidx.appcompat.widget.SearchView$InspectionCompanion.mapProperties, androidx.appcompat.widget.SwitchCompat$InspectionCompanion.mapProperties
- `android.view.inspector.PropertyReader.readBoolean()` from androidx.appcompat.widget.SearchView$InspectionCompanion.readProperties, androidx.appcompat.widget.SwitchCompat$InspectionCompanion.readProperties
- `android.view.inspector.PropertyReader.readIntEnum()` from androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion.readProperties, androidx.appcompat.widget.AppCompatButton$InspectionCompanion.readProperties
- `android.widget.ImageView.getImageTintMode()` from androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion.readProperties, androidx.appcompat.widget.AppCompatImageView$InspectionCompanion.readProperties
- `android.content.ClipData.newIntent()` from androidx.core.app.RemoteInput.addDataResultToIntent, androidx.core.app.RemoteInput.setResultsSource
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer.checkOtherMembers, androidx.core.content.IntentSanitizer$Api31Impl.checkOtherMembers
- `android.graphics.Color.convert()` from androidx.core.graphics.ColorKt.convertTo, androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt$iterator$1.<init>, androidx.core.graphics.RegionKt.forEach
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.os.ParcelFileDescriptor.fromDatagramSocket()` from androidx.core.net.TrafficStatsCompat.tagDatagramSocket, androidx.core.net.TrafficStatsCompat.untagDatagramSocket
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$501, androidx.appcompat.widget.AppCompatEditText.access$001
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$901, androidx.appcompat.widget.AppCompatEditText.access$101
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- `android.accessibilityservice.AccessibilityServiceInfo.loadDescription()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription
- `android.app.Activity.isLaunchedFromBubble()` from androidx.core.app.ActivityCompat$Api31Impl.isLaunchedFromBubble
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.ComponentActivity.onMultiWindowModeChanged
- `android.app.Activity.setEnterSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setEnterSharedElementCallback
- `android.app.Activity.setExitSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setExitSharedElementCallback
- `android.app.Activity.setLocusContext()` from androidx.core.app.ActivityCompat$Api30Impl.setLocusContext
- `android.app.ActivityManager.getLauncherLargeIconSize()` from androidx.core.graphics.drawable.IconCompat.addToShortcutIntent
- `android.app.AppComponentFactory.instantiateActivity()` from androidx.core.app.CoreComponentFactory.instantiateActivity
- `android.app.AppComponentFactory.instantiateApplication()` from androidx.core.app.CoreComponentFactory.instantiateApplication
- `android.app.AppComponentFactory.instantiateProvider()` from androidx.core.app.CoreComponentFactory.instantiateProvider
- `android.app.AppComponentFactory.instantiateReceiver()` from androidx.core.app.CoreComponentFactory.instantiateReceiver
- `android.app.AppComponentFactory.instantiateService()` from androidx.core.app.CoreComponentFactory.instantiateService
- `android.app.AppOpsManager.noteProxyOp()` from androidx.core.app.AppOpsManagerCompat$Api23Impl.noteProxyOp
- `android.app.ApplicationExitInfo.getReason()` from androidx.work.impl.utils.ForceStopRunnable.isForceStopped
- `android.app.ApplicationExitInfo.getTimestamp()` from androidx.work.impl.utils.ForceStopRunnable.isForceStopped
- `android.app.GrammaticalInflectionManager.getApplicationGrammaticalGender()` from androidx.core.app.GrammaticalInflectionManagerCompat$Api34Impl.getApplicationGrammaticalGender
- ... and 163 more (all in gaps.json)

## Android classes the runtime lacks

- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (16)
- android.location.GnssStatus (15)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.location.GpsStatus (4)
- android.database.AbstractWindowedCursor (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.hardware.HardwareBuffer (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
- android.text.method.Touch (1)
- android.view.DragAndDropPermissions (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- class not in rt  java/lang/instrument/Instrumentation  x1

## iPhone build

IPA built.

Simulator:

    SUMMARY: FAIL. launched, still running, crash reports 0, steps 12 ok / 1 failed, expects 0 passed / 0 failed
    app: com.duckyisc00l.featcheckintel (FeatCheckIntel)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.featcheckintel: 34703
    launched (try 1)
    ## input steps
    input tool: axe v2.4.1-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    grant contacts
    grant calendar
    grant microphone
    face enroll
    relaunch
    trytap "Allow" (at 255 401)

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Feat Check | package lab.featcheck | version 1.0 | sdk 23-35
converter: 44bde8a6e4 | 2026-12-29 21:45 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52619939889
summary: 0 Android parts called but not translated; 98.3% of Android uses covered; IPA built
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.graphics.Region.<init>
  android.view.inspector.PropertyMapper.mapInt()
  android.view.inspector.PropertyMapper.mapObject()
  android.view.inspector.PropertyReader.readInt()
  android.view.inspector.PropertyReader.readObject()
  android.app.Activity.requestDragAndDropPermissions()
  android.graphics.RegionIterator.next()
  android.location.GpsStatus.getSatellites()
  android.view.inspector.PropertyMapper.mapBoolean()
  android.view.inspector.PropertyReader.readBoolean()
  android.view.inspector.PropertyReader.readIntEnum()
  android.widget.ImageView.getImageTintMode()
  android.content.ClipData.newIntent()
  android.content.ClipData$Item.getHtmlText()
  android.graphics.Color.convert()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.RegionIterator.<init>
  android.location.GpsSatellite.getPrn()
  android.os.ParcelFileDescriptor.fromDatagramSocket()
  android.view.KeyEvent.getKeyData()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  android.accessibilityservice.AccessibilityServiceInfo.loadDescription()
  android.app.Activity.isLaunchedFromBubble()
  android.app.Activity.onMultiWindowModeChanged()
  android.app.Activity.setEnterSharedElementCallback()
  android.app.Activity.setExitSharedElementCallback()
  android.app.Activity.setLocusContext()
  android.app.ActivityManager.getLauncherLargeIconSize()
  android.app.AppComponentFactory.instantiateActivity()
  android.app.AppComponentFactory.instantiateApplication()
  android.app.AppComponentFactory.instantiateProvider()
  android.app.AppComponentFactory.instantiateReceiver()
  android.app.AppComponentFactory.instantiateService()
  android.app.AppOpsManager.noteProxyOp()
  android.app.ApplicationExitInfo.getReason()
  android.app.ApplicationExitInfo.getTimestamp()
  android.app.GrammaticalInflectionManager.getApplicationGrammaticalGender()
  ... and 163 more
missing-classes:
  android.view.inspector.PropertyReader (106)
  android.view.inspector.PropertyMapper (102)
  android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (16)
  android.location.GnssStatus (15)
  android.icu.text.DateFormat$HourCycle (10)
  android.view.WindowInsetsAnimationController (10)
  android.location.GpsSatellite (9)
  android.view.FrameMetrics (9)
  android.app.AppComponentFactory (7)
  android.graphics.RegionIterator (5)
  android.location.GpsStatus (4)
  android.database.AbstractWindowedCursor (3)
  android.location.GnssMeasurementsEvent$Callback (3)
  android.telephony.mbms.ServiceInfo (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.app.ApplicationExitInfo (2)
  android.app.GrammaticalInflectionManager (2)
  android.icu.text.DateTimePatternGenerator (2)
  android.location.GnssStatus$Callback (2)
  android.text.method.SingleLineTransformationMethod (2)
  android.app.SharedElementCallback (1)
  android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
  android.content.Intent$ShortcutIconResource (1)
  android.hardware.HardwareBuffer (1)
  android.os.NetworkOnMainThreadException (1)
  android.telephony.SubscriptionManager (1)
  android.text.method.Touch (1)
  android.view.DragAndDropPermissions (1)
  android.view.SoundEffectConstants (1)
  android.view.textclassifier.TextClassificationManager (1)
  ... and 1 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  class not in rt  java/lang/instrument/Instrumentation  x1
kept-to-apple:
  Quick settings tile
end
```
