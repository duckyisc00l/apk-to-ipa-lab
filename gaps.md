# Missing parts: Package Manager

com.fengchengxiuyu.xapk.extractor.gp 1.2.6 · converted 2026-12-15 15:46 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49579221302)

**8 Android parts called but not translated; 5 errors caught; hung on the test run; 99.0% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `dalvik.system.BaseDexClassLoader.<init>` (1x)
- `dalvik.system.DexClassLoader.<init>` (1x)
- `android.app.AppOpsManager.startWatchingActive()` (1x)
- `android.content.pm.PackageManager.requestChecksums()` (1x)
- `bindService com.android.vending.licensing.ILicensingService com.android.vending` (1x)
- `android.webkit.WebSettings.setDatabasePath()` (1x)
- `WebView web page (shown as its address)` (1x)
- `android.content.Intent.toURI()` (1x)

## Errors the runtime caught

- Application.attachBaseContext: java.lang.StackOverflowError (1x)
- uncaught on AdWorker(Default) #6: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.I (1x)
- uncaught on AdWorker(Default) #3: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.I (1x)
- start com.fengchengxiuyu.tools.packagemanager.MainActivity: android.view.InflateException: Error inflating class androidx.appcompat.widget.ActionBarContextView: android.content.res.Resources$NotFoundException: Resource I (1x)
- uncaught on AdWorker(Default) #39: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal. (1x)

## Hung on the test run

```
droid-watch: step 'dump 01-launch' running 62 s, heap 539 of 2048 MB; main thread RUNNABLE
	at java.desktop@17.0.21.1/sun.java2d.loops.MaskFill.FillAAPgram(Native Method)
	at java.desktop@17.0.21.1/sun.java2d.pipe.AlphaColorPipe.fillParallelogram(AlphaColorPipe.java:75)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fillRectangle(PixelToParallelogramConverter.java:322)
	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fill(PixelToParallelogramConverter.java:159)
	at java.desktop@17.0.21.1/sun.java2d.pipe.ValidatePipe.fill(ValidatePipe.java:160)
	at java.desktop@17.0.21.1/sun.java2d.SunGraphics2D.fill(SunGraphics2D.java:2537)
	at app//lab.droid.headless.AwtCanvas.paint(AwtCanvas.java:30)
	at app//lab.droid.headless.AwtCanvas.rect(AwtCanvas.java:33)
	at app//lab.droid.Painter.paint(Painter.java:22)
	at app//lab.droid.headless.HNode.paint(HNode.java:46)
	at app//lab.droid.headless.HNode.paint(HNode.java:51)
```

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.transition.Transition.addListener()` from com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.setUpEnterTransform, com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.setUpReturnTransform
- `android.transition.Transition.getTargets()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.transition.Transition.removeListener()` from com.google.android.material.transition.platform.MaterialContainerTransform$2.onTransitionEnd, androidx.fragment.app.FragmentTransitionCompat21$3.onTransitionEnd
- `android.transition.TransitionSet.addTransition()` from com.google.android.material.transition.platform.TransitionUtils.maybeAddTransition, androidx.fragment.app.FragmentTransitionCompat21.mergeTransitionsInSequence
- `android.app.ActivityManager$AppTask.finishAndRemoveTask()` from com.pairip.licensecheck.LicenseActivity.closeAllTasks, com.fengchengxiuyu.tools.packagemanager.utils.Utils.hardRestartApp
- `android.app.Fragment.getTargetFragment()` from com.google.android.gms.dynamic.FragmentWrapper.zzi, androidx.preference.PreferenceDialogFragment.getPreference
- `android.content.ClipData.newIntent()` from com.google.android.gms.internal.ads.zzgrj.<clinit>, androidx.core.app.RemoteInput.addDataResultToIntent
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt.forEach, androidx.core.graphics.RegionKt$iterator$1.<init>
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutFinished()` from androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute, androidx.print.PrintHelper$PrintBitmapAdapter.onLayout
- `android.print.PrintDocumentInfo$Builder.<init>` from androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute, androidx.print.PrintHelper$PrintBitmapAdapter.onLayout
- `android.print.PrintDocumentInfo$Builder.build()` from androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute, androidx.print.PrintHelper$PrintBitmapAdapter.onLayout
- `android.print.PrintDocumentInfo$Builder.setContentType()` from androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute, androidx.print.PrintHelper$PrintBitmapAdapter.onLayout
- `android.print.PrintDocumentInfo$Builder.setPageCount()` from androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute, androidx.print.PrintHelper$PrintBitmapAdapter.onLayout
- `android.transition.Transition.addTarget()` from androidx.fragment.app.FragmentTransitionCompat21.addTarget, androidx.fragment.app.FragmentTransitionCompat21.addTargets
- `android.view.View.getDrawingCache()` from com.google.android.material.circularreveal.CircularRevealHelper.buildCircularRevealCache, com.google.android.gms.internal.ads.zzbys.zza
- `android.view.ViewParent.requestSendAccessibilityEvent()` from androidx.customview.widget.ExploreByTouchHelper.invalidateVirtualView, androidx.customview.widget.ExploreByTouchHelper.sendEventForVirtualView
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer$Api16Impl.checkOtherMembers, androidx.core.content.IntentSanitizer$Api16Impl$Api31Impl.checkOtherMembers
- `android.content.Context.checkCallingOrSelfUriPermission()` from androidx.documentfile.provider.DocumentsContractApi19.canRead, androidx.documentfile.provider.DocumentsContractApi19.canWrite
- `android.content.pm.PackageManager.hasSigningCertificate()` from androidx.browser.trusted.PackageIdentityUtils$Api28Implementation.packageMatchesToken, androidx.core.content.pm.PackageInfoCompat$Api28Impl.hasSigningCertificate
- `android.content.res.Resources.getValue()` from com.google.android.gms.common.internal.ViewUtils.getXmlAttributeString, androidx.appcompat.widget.ResourcesWrapper.getValue
- `android.content.res.Resources.parseBundleExtra()` from androidx.preference.PreferenceInflater.rInflate, androidx.appcompat.widget.ResourcesWrapper.parseBundleExtra
- `android.database.CursorWindow.getLong()` from com.google.android.gms.common.data.DataHolder.getBoolean, com.google.android.gms.common.data.DataHolder.getLong
- `android.graphics.Color.convert()` from androidx.core.graphics.a.j, androidx.core.graphics.ColorUtils$Api26Impl.compositeColors
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt.forEach, androidx.core.graphics.RegionKt$iterator$1.<init>
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.media.metrics.TrackChangeEvent$Builder.setTrackState()` from com.google.android.gms.internal.ads.e.A, com.google.android.gms.internal.ads.e.s
- `android.os.ParcelFileDescriptor.createPipe()` from com.google.android.gms.internal.ads.zzfmx.zza, com.google.android.gms.internal.ads.zzcbt.writeToParcel
- `android.print.PrintAttributes.getColorMode()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper$1.doInBackground
- `android.print.PrintAttributes.getMediaSize()` from androidx.print.PrintHelper$PrintUriAdapter$1.onPostExecute, androidx.print.PrintHelper.copyAttributes
- `android.print.PrintAttributes$Builder.build()` from androidx.print.PrintHelper.printBitmap, androidx.print.PrintHelper.writeBitmap
- `android.print.PrintAttributes$Builder.setColorMode()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper.printBitmap
- `android.print.PrintAttributes$Builder.setMediaSize()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper.printBitmap
- `android.print.PrintAttributes$Builder.setMinMargins()` from androidx.print.PrintHelper.copyAttributes, androidx.print.PrintHelper.writeBitmap
- `android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutCancelled()` from androidx.print.PrintHelper$PrintUriAdapter$1.onCancelled, androidx.print.PrintHelper$PrintUriAdapter.onLayout
- `android.transition.Transition.getDuration()` from com.google.android.material.transition.platform.TransitionUtils.maybeApplyThemeDuration, com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.updateBackgroundFadeDuration
- `android.transition.Transition.getPathMotion()` from com.google.android.material.transition.platform.MaterialContainerTransform.buildThresholdsGroup, com.google.android.material.transition.platform.MaterialContainerTransform.createAnimator
- `android.transition.Transition.removeTarget()` from androidx.fragment.app.FragmentTransitionCompat21.removeTarget, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.transition.Transition (47)
- android.transition.TransitionSet (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.ContentInfo$Builder (14)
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
- android.text.PrecomputedText (7)
- android.adservices.measurement.DeletionRequest$Builder (6)
- android.adservices.measurement.MeasurementManager (6)
- android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.view.ContentInfo (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.text.PrecomputedText$Params$Builder (5)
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
- ... and 80 more (all in gaps.json)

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
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Package Manager | package com.fengchengxiuyu.xapk.extractor.gp | version 1.2.6 | sdk 24-35
converter: a263fd25fe | 2026-12-15 15:46 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49579221302
summary: 8 Android parts called but not translated; 5 errors caught; hung on the test run; 99.0% of Android uses covered
called-missing:
  dalvik.system.BaseDexClassLoader.<init> x1
  dalvik.system.DexClassLoader.<init> x1
  android.app.AppOpsManager.startWatchingActive() x1
  android.content.pm.PackageManager.requestChecksums() x1
  bindService com.android.vending.licensing.ILicensingService com.android.vending x1
  android.webkit.WebSettings.setDatabasePath() x1
  WebView web page (shown as its address) x1
  android.content.Intent.toURI() x1
errors:
  Application.attachBaseContext: java.lang.StackOverflowError x1
  uncaught on AdWorker(Default) #6: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.I x1
  uncaught on AdWorker(Default) #3: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal.I x1
  start com.fengchengxiuyu.tools.packagemanager.MainActivity: android.view.InflateException: Error inflating class androidx.appcompat.widget.ActionBarContextView: android.content.res.Resources$NotFoundException: Resource I x1
  uncaught on AdWorker(Default) #39: java.lang.SecurityException: Binder invocation to an incorrect interface: com.google.android.gms.ads.identifier.internal.IAdvertisingIdService != com.google.android.gms.common.internal. x1
hung:
  droid-watch: step 'dump 01-launch' running 62 s, heap 539 of 2048 MB; main thread RUNNABLE
  	at java.desktop@17.0.21.1/sun.java2d.loops.MaskFill.FillAAPgram(Native Method)
  	at java.desktop@17.0.21.1/sun.java2d.pipe.AlphaColorPipe.fillParallelogram(AlphaColorPipe.java:75)
  	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fillRectangle(PixelToParallelogramConverter.java:322)
  	at java.desktop@17.0.21.1/sun.java2d.pipe.PixelToParallelogramConverter.fill(PixelToParallelogramConverter.java:159)
  	at java.desktop@17.0.21.1/sun.java2d.pipe.ValidatePipe.fill(ValidatePipe.java:160)
  	at java.desktop@17.0.21.1/sun.java2d.SunGraphics2D.fill(SunGraphics2D.java:2537)
  	at app//lab.droid.headless.AwtCanvas.paint(AwtCanvas.java:30)
  	at app//lab.droid.headless.AwtCanvas.rect(AwtCanvas.java:33)
  	at app//lab.droid.Painter.paint(Painter.java:22)
  	at app//lab.droid.headless.HNode.paint(HNode.java:46)
  	at app//lab.droid.headless.HNode.paint(HNode.java:51)
reached-not-called:
  android.graphics.Region.<init>
  android.transition.Transition.addListener()
  android.transition.Transition.getTargets()
  android.transition.Transition.removeListener()
  android.transition.TransitionSet.addTransition()
  android.app.ActivityManager$AppTask.finishAndRemoveTask()
  android.app.Fragment.getTargetFragment()
  android.content.ClipData.newIntent()
  android.graphics.RegionIterator.next()
  android.location.GpsStatus.getSatellites()
  android.print.PrintDocumentAdapter$LayoutResultCallback.onLayoutFinished()
  android.print.PrintDocumentInfo$Builder.<init>
  android.print.PrintDocumentInfo$Builder.build()
  android.print.PrintDocumentInfo$Builder.setContentType()
  android.print.PrintDocumentInfo$Builder.setPageCount()
  android.transition.Transition.addTarget()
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
  android.transition.Transition.getDuration()
  android.transition.Transition.getPathMotion()
  android.transition.Transition.removeTarget()
  ... and 260 more
missing-classes:
  android.transition.Transition (47)
  android.transition.TransitionSet (19)
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.print.PrintAttributes$Builder (17)
  android.transition.TransitionValues (16)
  android.location.GnssStatus (15)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.view.ContentInfo$Builder (14)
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
  android.text.PrecomputedText (7)
  android.adservices.measurement.DeletionRequest$Builder (6)
  android.adservices.measurement.MeasurementManager (6)
  android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.print.PrintDocumentAdapter$LayoutResultCallback (6)
  android.view.ContentInfo (6)
  android.graphics.RegionIterator (5)
  android.print.PrintAttributes$MediaSize (5)
  android.text.PrecomputedText$Params$Builder (5)
  android.webkit.TracingConfig$Builder (5)
  ... and 90 more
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
end
```
