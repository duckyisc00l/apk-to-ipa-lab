# Missing parts: Ads Check

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

lab.adscheck 1.0 · converted 2026-12-29 08:19 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52480181370)

**0 Android parts called but not translated; 98.3% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.adservices.common.AdTechIdentifier.fromString()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig, androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertBuyers
- `android.graphics.Region.<init>` from androidx.core.graphics.RegionKt.and, androidx.core.graphics.RegionKt.minus
- `android.graphics.RegionIterator.next()` from androidx.core.graphics.RegionKt.forEach, androidx.core.graphics.RegionKt$iterator$1.<init>
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.adservices.common.AdSelectionSignals.fromString()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionSignals, androidx.privacysandbox.ads.adservices.customaudience.CustomAudienceManager$Api33Ext4Impl.convertBiddingSignals
- `android.adservices.topics.GetTopicsRequest$Builder.build()` from androidx.privacysandbox.ads.adservices.topics.TopicsManagerApi33Ext5Impl.convertRequest$ads_adservices_release, androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon.convertRequest$ads_adservices_release
- `android.adservices.topics.GetTopicsRequest$Builder.setAdsSdkName()` from androidx.privacysandbox.ads.adservices.topics.TopicsManagerApi33Ext5Impl.convertRequest$ads_adservices_release, androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon.convertRequest$ads_adservices_release
- `android.content.ClipData.newIntent()` from androidx.core.app.RemoteInput.addDataResultToIntent, androidx.core.app.RemoteInput.setResultsSource
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer$Api16Impl.checkOtherMembers, androidx.core.content.IntentSanitizer$Api16Impl$Api31Impl.checkOtherMembers
- `android.content.pm.PackageManager.hasSigningCertificate()` from androidx.core.content.pm.PackageInfoCompat$Api28Impl.hasSigningCertificate, androidx.browser.trusted.PackageIdentityUtils$Api28Implementation.packageMatchesToken
- `android.content.res.Resources.getValue()` from com.google.android.gms.common.internal.ViewUtils.getXmlAttributeString, androidx.appcompat.widget.ResourcesWrapper.getValue
- `android.database.CursorWindow.getLong()` from com.google.android.gms.common.data.DataHolder.getBoolean, com.google.android.gms.common.data.DataHolder.getLong
- `android.graphics.Color.convert()` from androidx.core.graphics.ColorUtils$Api26Impl.compositeColors, androidx.core.graphics.ColorKt.convertTo
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.RegionIterator.<init>` from androidx.core.graphics.RegionKt.forEach, androidx.core.graphics.RegionKt$iterator$1.<init>
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.webkit.ServiceWorkerController.setServiceWorkerClient()` from androidx.webkit.internal.ApiHelperForN.setServiceWorkerClient, androidx.webkit.internal.ApiHelperForN.setServiceWorkerClientCompat
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- `android.accessibilityservice.AccessibilityServiceInfo.loadDescription()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription
- `android.adservices.adid.AdId.getAdId()` from androidx.privacysandbox.ads.adservices.adid.AdIdManager$Api33Ext4Impl.convertResponse
- `android.adservices.adid.AdId.isLimitAdTrackingEnabled()` from androidx.privacysandbox.ads.adservices.adid.AdIdManager$Api33Ext4Impl.convertResponse
- `android.adservices.adid.AdIdManager.getAdId()` from androidx.privacysandbox.ads.adservices.adid.AdIdManager$Api33Ext4Impl.getAdIdAsyncInternal
- `android.adservices.adselection.AdSelectionConfig$Builder.build()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setAdSelectionSignals()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setCustomAudienceBuyers()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setDecisionLogicUri()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setPerBuyerSignals()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setSeller()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setSellerSignals()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionConfig$Builder.setTrustedScoringSignalsUri()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertAdSelectionConfig
- `android.adservices.adselection.AdSelectionManager.reportImpression()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.reportImpression
- `android.adservices.adselection.AdSelectionManager.selectAds()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.selectAdsInternal
- `android.adservices.adselection.AdSelectionOutcome.getAdSelectionId()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertResponse
- `android.adservices.adselection.AdSelectionOutcome.getRenderUri()` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertResponse
- `android.adservices.adselection.ReportImpressionRequest.<init>` from androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl.convertReportImpressionRequest
- `android.adservices.appsetid.AppSetId.getId()` from androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager$Api33Ext4Impl.convertResponse
- `android.adservices.appsetid.AppSetId.getScope()` from androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager$Api33Ext4Impl.convertResponse
- `android.adservices.appsetid.AppSetIdManager.getAppSetId()` from androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager$Api33Ext4Impl.getAppSetIdAsyncInternal
- `android.adservices.common.AdData$Builder.build()` from androidx.privacysandbox.ads.adservices.customaudience.CustomAudienceManager$Api33Ext4Impl.convertAdData
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.adservices.adselection.AdSelectionConfig$Builder (9)
- android.adservices.customaudience.CustomAudience$Builder (9)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.adservices.topics.GetTopicsRequest$Builder (7)
- android.app.AppComponentFactory (7)
- android.database.AbstractWindowedCursor (7)
- android.adservices.measurement.DeletionRequest$Builder (6)
- android.adservices.measurement.MeasurementManager (6)
- android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
- android.graphics.RegionIterator (5)
- android.webkit.TracingConfig$Builder (5)
- android.adservices.common.AdData$Builder (4)
- android.adservices.common.AdTechIdentifier (4)
- android.adservices.customaudience.LeaveCustomAudienceRequest$Builder (4)
- android.adservices.customaudience.TrustedBiddingData$Builder (4)
- android.location.GpsStatus (4)
- android.webkit.ServiceWorkerController (4)
- android.webkit.TracingController (4)
- android.webkit.WebMessagePort (4)
- android.adservices.appsetid.AppSetId (3)
- android.adservices.customaudience.JoinCustomAudienceRequest$Builder (3)
- android.adservices.measurement.WebSourceParams$Builder (3)
- android.adservices.measurement.WebTriggerParams$Builder (3)
- android.adservices.topics.Topic (3)
- android.telephony.mbms.ServiceInfo (3)
- android.webkit.SafeBrowsingResponse (3)
- android.webkit.WebMessage (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.adservices.adid.AdId (2)
- android.adservices.adselection.AdSelectionManager (2)
- android.adservices.adselection.AdSelectionOutcome (2)
- android.adservices.common.AdSelectionSignals (2)
- android.adservices.customaudience.CustomAudienceManager (2)
- android.adservices.measurement.WebTriggerRegistrationRequest$Builder (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- ... and 24 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- class not in rt  java/lang/instrument/Instrumentation  x1
- class not in rt  javax/annotation/MatchesPattern  x2
- class not in rt  javax/annotation/MatchesPattern$Checker  x1
- class not in rt  javax/annotation/Nonnegative$Checker  x1
- class not in rt  javax/annotation/Nonnull$Checker  x1
- class not in rt  javax/annotation/RegEx$Checker  x1
- class not in rt  javax/annotation/meta/When  x4

## Google Play services

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Ads Check | package lab.adscheck | version 1.0 | sdk 24-36
converter: 424db16c2e | 2026-12-29 08:19 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52480181370
summary: 0 Android parts called but not translated; 98.3% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.adservices.common.AdTechIdentifier.fromString()
  android.graphics.Region.<init>
  android.graphics.RegionIterator.next()
  android.location.GpsStatus.getSatellites()
  android.adservices.common.AdSelectionSignals.fromString()
  android.adservices.topics.GetTopicsRequest$Builder.build()
  android.adservices.topics.GetTopicsRequest$Builder.setAdsSdkName()
  android.content.ClipData.newIntent()
  android.content.ClipData$Item.getHtmlText()
  android.content.pm.PackageManager.hasSigningCertificate()
  android.content.res.Resources.getValue()
  android.database.CursorWindow.getLong()
  android.graphics.Color.convert()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.RegionIterator.<init>
  android.location.GpsSatellite.getPrn()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.webkit.ServiceWorkerController.setServiceWorkerClient()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  android.accessibilityservice.AccessibilityServiceInfo.loadDescription()
  android.adservices.adid.AdId.getAdId()
  android.adservices.adid.AdId.isLimitAdTrackingEnabled()
  android.adservices.adid.AdIdManager.getAdId()
  android.adservices.adselection.AdSelectionConfig$Builder.build()
  android.adservices.adselection.AdSelectionConfig$Builder.setAdSelectionSignals()
  android.adservices.adselection.AdSelectionConfig$Builder.setCustomAudienceBuyers()
  android.adservices.adselection.AdSelectionConfig$Builder.setDecisionLogicUri()
  android.adservices.adselection.AdSelectionConfig$Builder.setPerBuyerSignals()
  android.adservices.adselection.AdSelectionConfig$Builder.setSeller()
  android.adservices.adselection.AdSelectionConfig$Builder.setSellerSignals()
  android.adservices.adselection.AdSelectionConfig$Builder.setTrustedScoringSignalsUri()
  android.adservices.adselection.AdSelectionManager.reportImpression()
  android.adservices.adselection.AdSelectionManager.selectAds()
  android.adservices.adselection.AdSelectionOutcome.getAdSelectionId()
  android.adservices.adselection.AdSelectionOutcome.getRenderUri()
  android.adservices.adselection.ReportImpressionRequest.<init>
  android.adservices.appsetid.AppSetId.getId()
  android.adservices.appsetid.AppSetId.getScope()
  android.adservices.appsetid.AppSetIdManager.getAppSetId()
  android.adservices.common.AdData$Builder.build()
  ... and 260 more
missing-classes:
  android.location.GnssStatus (15)
  android.view.WindowInsetsAnimationController (10)
  android.adservices.adselection.AdSelectionConfig$Builder (9)
  android.adservices.customaudience.CustomAudience$Builder (9)
  android.app.RemoteAction (9)
  android.view.FrameMetrics (9)
  android.location.GpsSatellite (8)
  android.webkit.ServiceWorkerWebSettings (8)
  android.adservices.topics.GetTopicsRequest$Builder (7)
  android.app.AppComponentFactory (7)
  android.database.AbstractWindowedCursor (7)
  android.adservices.measurement.DeletionRequest$Builder (6)
  android.adservices.measurement.MeasurementManager (6)
  android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
  android.graphics.RegionIterator (5)
  android.webkit.TracingConfig$Builder (5)
  android.adservices.common.AdData$Builder (4)
  android.adservices.common.AdTechIdentifier (4)
  android.adservices.customaudience.LeaveCustomAudienceRequest$Builder (4)
  android.adservices.customaudience.TrustedBiddingData$Builder (4)
  android.location.GpsStatus (4)
  android.webkit.ServiceWorkerController (4)
  android.webkit.TracingController (4)
  android.webkit.WebMessagePort (4)
  android.adservices.appsetid.AppSetId (3)
  android.adservices.customaudience.JoinCustomAudienceRequest$Builder (3)
  android.adservices.measurement.WebSourceParams$Builder (3)
  android.adservices.measurement.WebTriggerParams$Builder (3)
  android.adservices.topics.Topic (3)
  android.telephony.mbms.ServiceInfo (3)
  ... and 34 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  class not in rt  java/lang/instrument/Instrumentation  x1
  class not in rt  javax/annotation/MatchesPattern  x2
  class not in rt  javax/annotation/MatchesPattern$Checker  x1
  class not in rt  javax/annotation/Nonnegative$Checker  x1
  class not in rt  javax/annotation/Nonnull$Checker  x1
  class not in rt  javax/annotation/RegEx$Checker  x1
  class not in rt  javax/annotation/meta/When  x4
end
```
