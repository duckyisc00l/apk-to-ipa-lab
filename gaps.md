# Missing parts: Package Manager

Stopped by: nothing; it runs, and 3 Android parts it used still do nothing. Fixable: yes, in the translator's Android runtime.

com.fengchengxiuyu.xapk.extractor.gp 1.2.6 · converted 2026-12-28 06:50 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52242088204)

**3 Android parts called but not translated; 99.2% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `bindService com.android.vending.licensing.ILicensingService com.android.vending` (2x)
- `app picture #0x7f080017 (not in this download: its screen-size split APK is missing)` (2x)
- `framework drawable @android:drawable/stat_notify_sync` (2x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.app.ActivityManager$AppTask.finishAndRemoveTask()` from com.fengchengxiuyu.tools.packagemanager.utils.Utils.hardRestartApp, com.fengchengxiuyu.tools.packagemanager.utils.Utils.softRestartApp
- `android.app.Fragment.getTargetFragment()` from com.google.android.gms.dynamic.FragmentWrapper.zzi, androidx.preference.PreferenceDialogFragment.getPreference
- `android.content.ClipData.newIntent()` from com.google.android.gms.internal.ads.zzgrj.<clinit>, androidx.core.app.RemoteInput.addDataResultToIntent
- `android.content.pm.PackageManager.requestChecksums()` from com.google.android.gms.internal.ads.c.p, androidx.core.app.c.s
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt.forEach, androidx.core.graphics.RegionKt$iterator$1.<init>
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutFinished()` from androidx.print.PrintHelper$PrintUriAdapter.onLayout, androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute
- `android.print.PrintDocumentInfo$Builder.<init>` from androidx.print.PrintHelper$PrintUriAdapter.onLayout, androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute
- `android.print.PrintDocumentInfo$Builder.build()` from androidx.print.PrintHelper$PrintUriAdapter.onLayout, androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute
- `android.print.PrintDocumentInfo$Builder.setContentType()` from androidx.print.PrintHelper$PrintUriAdapter.onLayout, androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute
- `android.print.PrintDocumentInfo$Builder.setPageCount()` from androidx.print.PrintHelper$PrintUriAdapter.onLayout, androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute
- `android.view.View.getDrawingCache()` from com.google.android.gms.internal.ads.zzcea.zzd, com.google.android.gms.internal.ads.zzbys.zza
- `android.view.ViewParent.requestSendAccessibilityEvent()` from androidx.core.view.ViewParentCompat.requestSendAccessibilityEvent, androidx.customview.widget.ExploreByTouchHelper.invalidateVirtualView
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer$Api16Impl.checkOtherMembers, androidx.core.content.IntentSanitizer$Api16Impl$Api31Impl.checkOtherMembers
- `android.content.Context.checkCallingOrSelfUriPermission()` from androidx.documentfile.provider.DocumentsContractApi19.canRead, androidx.documentfile.provider.DocumentsContractApi19.canWrite
- `android.content.pm.PackageManager.hasSigningCertificate()` from androidx.core.content.pm.PackageInfoCompat$Api28Impl.hasSigningCertificate, androidx.browser.trusted.PackageIdentityUtils$Api28Implementation.packageMatchesToken
- `android.content.res.Resources.getValue()` from com.google.android.gms.common.internal.ViewUtils.getXmlAttributeString, androidx.appcompat.widget.ResourcesWrapper.getValue
- `android.content.res.Resources.parseBundleExtra()` from androidx.preference.PreferenceInflater.rInflate, androidx.appcompat.widget.ResourcesWrapper.parseBundleExtra
- `android.database.CursorWindow.getLong()` from com.google.android.gms.common.data.DataHolder.getBoolean, com.google.android.gms.common.data.DataHolder.getLong
- `android.graphics.Color.convert()` from androidx.core.graphics.ColorUtils$Api26Impl.compositeColors, androidx.core.graphics.a.j
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt.forEach, androidx.core.graphics.RegionKt$iterator$1.<init>
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.media.metrics.TrackChangeEvent$Builder.setTrackState()` from com.google.android.gms.internal.ads.e.A, com.google.android.gms.internal.ads.e.s
- `android.os.ParcelFileDescriptor.createPipe()` from com.google.android.gms.internal.ads.zzcbt.writeToParcel, com.google.android.gms.internal.ads.zzfmx.zza
- `android.print.PrintAttributes.getColorMode()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper$1.doInBackground
- `android.print.PrintAttributes.getMediaSize()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute
- `android.print.PrintAttributes$Builder.build()` from androidx.print.PrintHelper.printBitmap, androidx.print.PrintHelper.writeBitmap
- `android.print.PrintAttributes$Builder.setColorMode()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper.printBitmap
- `android.print.PrintAttributes$Builder.setMediaSize()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper.printBitmap
- `android.print.PrintAttributes$Builder.setMinMargins()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper.writeBitmap
- `android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutCancelled()` from androidx.print.PrintHelper$PrintUriAdapter.onLayout, androidx.print.PrintHelper$PrintUriAdapter$1.onCancelled
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.findItemWithShortcutForKey, androidx.appcompat.view.menu.MenuBuilder.findItemsWithShortcutForKey
- `android.view.View.dispatchGenericMotionEvent()` from androidx.drawerlayout.widget.DrawerLayout.dispatchTransformedGenericPointerEvent, androidx.drawerlayout.widget.DrawerLayout.dispatchGenericMotionEvent
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.webkit.ServiceWorkerController.setServiceWorkerClient()` from androidx.webkit.internal.ApiHelperForN.setServiceWorkerClient, androidx.webkit.internal.ApiHelperForN.setServiceWorkerClientCompat
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatEditText.getTextClassifier, androidx.appcompat.widget.AppCompatTextView.getTextClassifier
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatEditText.setTextClassifier, androidx.appcompat.widget.AppCompatTextView.setTextClassifier
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.view.WindowInsetsAnimationController (10)
- android.adservices.adselection.AdSelectionConfig$Builder (9)
- android.adservices.customaudience.CustomAudience$Builder (9)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.graphics.pdf.PdfDocument (7)
- android.adservices.measurement.DeletionRequest$Builder (6)
- android.adservices.measurement.MeasurementManager (6)
- android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.webkit.TracingConfig$Builder (5)
- android.adservices.common.AdData$Builder (4)
- android.adservices.customaudience.LeaveCustomAudienceRequest$Builder (4)
- android.adservices.customaudience.TrustedBiddingData$Builder (4)
- android.adservices.topics.GetTopicsRequest$Builder (4)
- android.app.SharedElementCallback (4)
- android.content.pm.PermissionInfo (4)
- android.database.AbstractWindowedCursor (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.print.pdf.PrintedPdfDocument (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.webkit.ServiceWorkerController (4)
- android.webkit.TracingController (4)
- android.webkit.WebMessagePort (4)
- ... and 65 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- class not in rt  java/lang/instrument/Instrumentation  x1
- class not in rt  javax/annotation/MatchesPattern  x2
- class not in rt  javax/annotation/MatchesPattern$Checker  x1
- class not in rt  javax/annotation/Nonnegative$Checker  x1
- class not in rt  javax/annotation/Nonnull$Checker  x1
- class not in rt  javax/annotation/RegEx$Checker  x1
- class not in rt  javax/annotation/meta/When  x4
- class not in rt  javax/microedition/khronos/egl/EGL10  x12
- class not in rt  javax/microedition/khronos/egl/EGLContext  x1

## Google Play services

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |

## iPhone build

IPA built.

## Called but missing in the Simulator

- `bindService com.android.vending.licensing.ILicensingService com.android.vending` (2x)
- `app picture #0x7f080017 (not in this download: its screen-size split APK is missing)` (2x)
- `framework drawable @android:drawable/stat_notify_sync` (2x)

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0
    app: com.duckyisc00l.6apkpure (6APKPure)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.6apkpure: 59654
    launched (try 1)
    RESULT: still running after 30s
    ## first distinct errors (app output, then system log)
    sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
    sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
    sim-console.log:17: I/LicenseClient: Local install check failed due to wrong installer.   [x2 similar]
    sim-console.log:29: droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending   [x2 similar]
    sim-console.log:32: D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...   [x6 similar]
    sim-console.log:53: droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)   [x2 similar]
    sim-console.log:54: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Package Manager | package com.fengchengxiuyu.xapk.extractor.gp | version 1.2.6 | sdk 24-35
converter: 233a50ef98 | 2026-12-28 06:50 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52242088204
summary: 3 Android parts called but not translated; 99.2% of Android uses covered; IPA built
verdict: Stopped by: nothing; it runs, and 3 Android parts it used still do nothing. Fixable: yes, in the translator's Android runtime.
called-missing:
  bindService com.android.vending.licensing.ILicensingService com.android.vending x2
  app picture #0x7f080017 (not in this download: its screen-size split APK is missing) x2
  framework drawable @android:drawable/stat_notify_sync x2
reached-not-called:
  android.graphics.Region.<init>
  android.app.ActivityManager$AppTask.finishAndRemoveTask()
  android.app.Fragment.getTargetFragment()
  android.content.ClipData.newIntent()
  android.content.pm.PackageManager.requestChecksums()
  android.graphics.RegionIterator.next()
  android.location.GpsStatus.getSatellites()
  android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutFinished()
  android.print.PrintDocumentInfo$Builder.<init>
  android.print.PrintDocumentInfo$Builder.build()
  android.print.PrintDocumentInfo$Builder.setContentType()
  android.print.PrintDocumentInfo$Builder.setPageCount()
  android.view.View.getDrawingCache()
  android.view.ViewParent.requestSendAccessibilityEvent()
  android.content.ClipData$Item.getHtmlText()
  android.content.Context.checkCallingOrSelfUriPermission()
  android.content.pm.PackageManager.hasSigningCertificate()
  android.content.res.Resources.getValue()
  android.content.res.Resources.parseBundleExtra()
  android.database.CursorWindow.getLong()
  android.graphics.Color.convert()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.RegionIterator.<init>
  android.location.GpsSatellite.getPrn()
  android.media.metrics.TrackChangeEvent$Builder.setTrackState()
  android.os.ParcelFileDescriptor.createPipe()
  android.print.PrintAttributes.getColorMode()
  android.print.PrintAttributes.getMediaSize()
  android.print.PrintAttributes$Builder.build()
  android.print.PrintAttributes$Builder.setColorMode()
  android.print.PrintAttributes$Builder.setMediaSize()
  android.print.PrintAttributes$Builder.setMinMargins()
  android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutCancelled()
  android.view.KeyEvent.getKeyData()
  android.view.View.dispatchGenericMotionEvent()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.webkit.ServiceWorkerController.setServiceWorkerClient()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  ... and 260 more
missing-classes:
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.print.PrintAttributes$Builder (17)
  android.location.GnssStatus (15)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.print.PrintAttributes (12)
  android.print.PrintDocumentInfo$Builder (12)
  android.view.WindowInsetsAnimationController (10)
  android.adservices.adselection.AdSelectionConfig$Builder (9)
  android.adservices.customaudience.CustomAudience$Builder (9)
  android.app.RemoteAction (9)
  android.view.FrameMetrics (9)
  android.location.GpsSatellite (8)
  android.webkit.ServiceWorkerWebSettings (8)
  android.graphics.pdf.PdfDocument (7)
  android.adservices.measurement.DeletionRequest$Builder (6)
  android.adservices.measurement.MeasurementManager (6)
  android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.print.PrintDocumentAdapter$LayoutResultCallback (6)
  android.graphics.RegionIterator (5)
  android.print.PrintAttributes$MediaSize (5)
  android.webkit.TracingConfig$Builder (5)
  android.adservices.common.AdData$Builder (4)
  android.adservices.customaudience.LeaveCustomAudienceRequest$Builder (4)
  android.adservices.customaudience.TrustedBiddingData$Builder (4)
  android.adservices.topics.GetTopicsRequest$Builder (4)
  android.app.SharedElementCallback (4)
  android.content.pm.PermissionInfo (4)
  android.database.AbstractWindowedCursor (4)
  ... and 75 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  class not in rt  java/lang/instrument/Instrumentation  x1
  class not in rt  javax/annotation/MatchesPattern  x2
  class not in rt  javax/annotation/MatchesPattern$Checker  x1
  class not in rt  javax/annotation/Nonnegative$Checker  x1
  class not in rt  javax/annotation/Nonnull$Checker  x1
  class not in rt  javax/annotation/RegEx$Checker  x1
  class not in rt  javax/annotation/meta/When  x4
  class not in rt  javax/microedition/khronos/egl/EGL10  x12
  class not in rt  javax/microedition/khronos/egl/EGLContext  x1
iphone-parts:
  Share target
ios-called-missing:
  bindService com.android.vending.licensing.ILicensingService com.android.vending x2
  app picture #0x7f080017 (not in this download: its screen-size split APK is missing) x2
  framework drawable @android:drawable/stat_notify_sync x2
end
```
