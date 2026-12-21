# Missing parts: Ads Check

lab.adscheck 1.0 · converted 2026-12-21 16:36 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50847651192)

**0 Android parts called but not translated; 3 errors caught; 99.1% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Errors the runtime caught

- start lab.adscheck.MainActivity: android.view.InflateException: Error inflating class com.google.android.gms.ads.AdView: java.lang.NoClassDefFoundError: com/google/android/gms/ads/VideoController (3x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.content.pm.PackageManager.requestChecksums()` from com.google.android.gms.internal.ads.kf.A, com.google.android.gms.internal.ads.kf.D
- `dalvik.system.DexClassLoader.<init>` from com.google.android.gms.internal.ads.zx0.a, com.google.android.gms.internal.ads.tg.a
- `android.media.metrics.PlaybackMetrics$Builder.addExperimentId()` from com.google.android.gms.internal.ads.qs1.f, com.google.android.gms.internal.ads.qs1.x
- `android.media.metrics.TrackChangeEvent$Builder.setTrackState()` from com.google.android.gms.internal.ads.qs1.o, com.google.android.gms.internal.ads.qs1.u
- `android.view.View.getDrawingCache()` from com.google.android.gms.ads.internal.webview.i.t, com.google.android.gms.internal.ads.lq.c
- `android.webkit.WebViewClient.onRenderProcessGone()` from com.google.android.gms.internal.ads.gt0.onRenderProcessGone, com.google.android.gms.internal.ads.f1.z
- `android.webkit.WebViewClient.onSafeBrowsingHit()` from com.google.android.gms.internal.ads.gt0.onSafeBrowsingHit, com.google.android.gms.internal.ads.ft0.e
- `android.adservices.measurement.MeasurementManager.getMeasurementApiStatus()` from com.google.android.gms.internal.ads.jb.t
- `android.adservices.measurement.MeasurementManager.registerSource()` from com.google.android.gms.internal.ads.jb.r
- `android.adservices.measurement.MeasurementManager.registerTrigger()` from com.google.android.gms.internal.ads.jb.s
- `android.adservices.topics.GetTopicsRequest$Builder.build()` from com.google.android.gms.internal.ads.jb.i
- `android.adservices.topics.GetTopicsRequest$Builder.setAdsSdkName()` from com.google.android.gms.internal.ads.jb.g
- `android.adservices.topics.GetTopicsRequest$Builder.setShouldRecordObservation()` from com.google.android.gms.internal.ads.jb.h
- `android.adservices.topics.GetTopicsResponse.getTopics()` from com.google.android.gms.internal.ads.jb.p
- `android.adservices.topics.Topic.getModelVersion()` from com.google.android.gms.internal.ads.jb.y
- `android.adservices.topics.Topic.getTaxonomyVersion()` from com.google.android.gms.internal.ads.jb.c
- `android.adservices.topics.Topic.getTopicId()` from com.google.android.gms.internal.ads.jb.a
- `android.adservices.topics.TopicsManager.getTopics()` from com.google.android.gms.internal.ads.jb.u
- `android.app.AppOpsManager.noteProxyOp()` from i.a.b
- `android.app.ApplicationExitInfo.getReason()` from t0.e.a
- `android.app.Fragment.dump()` from f2.w.dump
- `android.app.Notification$Builder.setLocusId()` from i.u.d
- `android.app.sdksandbox.sdkprovider.SdkSandboxController.getClientPackageName()` from com.google.android.gms.internal.ads.kb.b
- `android.content.ClipData.newIntent()` from com.google.android.gms.internal.ads.z01.<clinit>
- `android.content.Context.bindService()` from com.google.android.gms.internal.ads.k60.q
- `android.content.pm.ApkChecksum.getType()` from com.google.android.gms.internal.ads.kf.a
- `android.content.pm.ApkChecksum.getValue()` from com.google.android.gms.internal.ads.kf.z
- `android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()` from l.e.a
- `android.graphics.drawable.Icon.getResPackage()` from l.d.b
- `android.graphics.drawable.Icon.getUri()` from l.d.d
- `android.graphics.drawable.Icon.setTintMode()` from l.b.c
- `android.media.AudioDescriptor.getDescriptor()` from com.google.android.gms.internal.ads.rs1.x
- `android.media.AudioDescriptor.getStandard()` from com.google.android.gms.internal.ads.rs1.a
- `android.media.AudioDeviceInfo.getAudioDescriptors()` from com.google.android.gms.internal.ads.rs1.p
- `android.media.AudioDeviceInfo.getSpeakerLayoutChannelMask()` from com.google.android.gms.internal.ads.u0.a
- `android.media.AudioManager.getAudioDevicesForAttributes()` from com.google.android.gms.internal.ads.y1.g
- `android.media.AudioManager.getDirectPlaybackSupport()` from com.google.android.gms.internal.ads.y1.a
- `android.media.AudioManager.getDirectProfilesForAttributes()` from com.google.android.gms.internal.ads.y1.l
- `android.media.AudioManager.getPlaybackOffloadSupport()` from com.google.android.gms.internal.ads.rs1.b
- `android.media.AudioRouting.getRoutedDevice()` from com.google.android.gms.internal.ads.ni0.run
- ... and 104 more (all in gaps.json)

## Android classes the runtime lacks

- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (16)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.adservices.topics.GetTopicsRequest$Builder (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.adservices.measurement.MeasurementManager (3)
- android.adservices.topics.Topic (3)
- android.media.MediaPlayer$TrackInfo (3)
- android.renderscript.Allocation (3)
- dalvik.system.DexClassLoader (3)
- android.content.pm.ApkChecksum (2)
- android.media.AudioDescriptor (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.webkit.RenderProcessGoneDetail (2)
- android.webkit.WebStorage$QuotaUpdater (2)
- android.adservices.measurement.DeletionRequest$Builder (1)
- android.adservices.topics.GetTopicsResponse (1)
- android.adservices.topics.TopicsManager (1)
- android.app.ApplicationExitInfo (1)
- android.app.sdksandbox.sdkprovider.SdkSandboxController (1)
- android.media.AudioRouting (1)
- android.media.MediaDrm$MediaDrmStateException (1)
- android.media.metrics.MediaMetricsManager (1)
- android.renderscript.Element (1)
- android.renderscript.RenderScript (1)
- android.telephony.TelephonyDisplayInfo (1)
- android.view.Choreographer$FrameTimeline (1)
- android.view.Display$HdrCapabilities (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassifier (1)
- dalvik.system.DelegateLastClassLoader (1)
- dalvik.system.PathClassLoader (1)

## Java parts missing on iPhone

- class not in rt  javax/microedition/khronos/egl/EGL10  x12
- class not in rt  javax/microedition/khronos/egl/EGLContext  x1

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
converter: 6c452d7d63 | 2026-12-21 16:36 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/50847651192
summary: 0 Android parts called but not translated; 3 errors caught; 99.1% of Android uses covered
errors:
  start lab.adscheck.MainActivity: android.view.InflateException: Error inflating class com.google.android.gms.ads.AdView: java.lang.NoClassDefFoundError: com/google/android/gms/ads/VideoController x3
reached-not-called:
  android.content.pm.PackageManager.requestChecksums()
  dalvik.system.DexClassLoader.<init>
  android.media.metrics.PlaybackMetrics$Builder.addExperimentId()
  android.media.metrics.TrackChangeEvent$Builder.setTrackState()
  android.view.View.getDrawingCache()
  android.webkit.WebViewClient.onRenderProcessGone()
  android.webkit.WebViewClient.onSafeBrowsingHit()
  android.adservices.measurement.MeasurementManager.getMeasurementApiStatus()
  android.adservices.measurement.MeasurementManager.registerSource()
  android.adservices.measurement.MeasurementManager.registerTrigger()
  android.adservices.topics.GetTopicsRequest$Builder.build()
  android.adservices.topics.GetTopicsRequest$Builder.setAdsSdkName()
  android.adservices.topics.GetTopicsRequest$Builder.setShouldRecordObservation()
  android.adservices.topics.GetTopicsResponse.getTopics()
  android.adservices.topics.Topic.getModelVersion()
  android.adservices.topics.Topic.getTaxonomyVersion()
  android.adservices.topics.Topic.getTopicId()
  android.adservices.topics.TopicsManager.getTopics()
  android.app.AppOpsManager.noteProxyOp()
  android.app.ApplicationExitInfo.getReason()
  android.app.Fragment.dump()
  android.app.Notification$Builder.setLocusId()
  android.app.sdksandbox.sdkprovider.SdkSandboxController.getClientPackageName()
  android.content.ClipData.newIntent()
  android.content.Context.bindService()
  android.content.pm.ApkChecksum.getType()
  android.content.pm.ApkChecksum.getValue()
  android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()
  android.graphics.drawable.Icon.getResPackage()
  android.graphics.drawable.Icon.getUri()
  android.graphics.drawable.Icon.setTintMode()
  android.media.AudioDescriptor.getDescriptor()
  android.media.AudioDescriptor.getStandard()
  android.media.AudioDeviceInfo.getAudioDescriptors()
  android.media.AudioDeviceInfo.getSpeakerLayoutChannelMask()
  android.media.AudioManager.getAudioDevicesForAttributes()
  android.media.AudioManager.getDirectPlaybackSupport()
  android.media.AudioManager.getDirectProfilesForAttributes()
  android.media.AudioManager.getPlaybackOffloadSupport()
  android.media.AudioRouting.getRoutedDevice()
  ... and 104 more
missing-classes:
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.media.metrics.PlaybackMetrics$Builder (16)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.adservices.topics.GetTopicsRequest$Builder (4)
  android.media.LoudnessCodecController (4)
  android.media.metrics.NetworkEvent$Builder (4)
  android.media.metrics.PlaybackStateEvent$Builder (4)
  android.renderscript.ScriptIntrinsicBlur (4)
  android.adservices.measurement.MeasurementManager (3)
  android.adservices.topics.Topic (3)
  android.media.MediaPlayer$TrackInfo (3)
  android.renderscript.Allocation (3)
  dalvik.system.DexClassLoader (3)
  android.content.pm.ApkChecksum (2)
  android.media.AudioDescriptor (2)
  android.media.RouteDiscoveryPreference$Builder (2)
  android.webkit.RenderProcessGoneDetail (2)
  android.webkit.WebStorage$QuotaUpdater (2)
  android.adservices.measurement.DeletionRequest$Builder (1)
  android.adservices.topics.GetTopicsResponse (1)
  android.adservices.topics.TopicsManager (1)
  android.app.ApplicationExitInfo (1)
  android.app.sdksandbox.sdkprovider.SdkSandboxController (1)
  android.media.AudioRouting (1)
  android.media.MediaDrm$MediaDrmStateException (1)
  android.media.metrics.MediaMetricsManager (1)
  android.renderscript.Element (1)
  android.renderscript.RenderScript (1)
  android.telephony.TelephonyDisplayInfo (1)
  ... and 6 more
java:
  class not in rt  javax/microedition/khronos/egl/EGL10  x12
  class not in rt  javax/microedition/khronos/egl/EGLContext  x1
end
```
