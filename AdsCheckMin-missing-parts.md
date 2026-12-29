# Missing parts: Ads Check

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

lab.adscheck 1.0 · converted 2026-12-29 09:38 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52492492212)

**0 Android parts called but not translated; 99.1% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.content.pm.PackageManager.requestChecksums()` from com.google.android.gms.internal.ads.lf.A, com.google.android.gms.internal.ads.lf.D
- `android.media.metrics.PlaybackMetrics$Builder.addExperimentId()` from com.google.android.gms.internal.ads.rs1.f, com.google.android.gms.internal.ads.rs1.x
- `android.media.metrics.TrackChangeEvent$Builder.setTrackState()` from com.google.android.gms.internal.ads.rs1.o, com.google.android.gms.internal.ads.rs1.u
- `android.view.View.getDrawingCache()` from com.google.android.gms.ads.internal.webview.i.t, com.google.android.gms.internal.ads.nq.e
- `android.webkit.WebViewClient.onRenderProcessGone()` from com.google.android.gms.internal.ads.f1.z, com.google.android.gms.internal.ads.ht0.onRenderProcessGone
- `android.webkit.WebViewClient.onSafeBrowsingHit()` from com.google.android.gms.internal.ads.gt0.e, com.google.android.gms.internal.ads.ht0.onSafeBrowsingHit
- `android.adservices.measurement.MeasurementManager.getMeasurementApiStatus()` from com.google.android.gms.internal.ads.kb.t
- `android.adservices.measurement.MeasurementManager.registerSource()` from com.google.android.gms.internal.ads.kb.r
- `android.adservices.measurement.MeasurementManager.registerTrigger()` from com.google.android.gms.internal.ads.kb.s
- `android.adservices.topics.GetTopicsRequest$Builder.build()` from com.google.android.gms.internal.ads.kb.i
- `android.adservices.topics.GetTopicsRequest$Builder.setAdsSdkName()` from com.google.android.gms.internal.ads.kb.g
- `android.adservices.topics.GetTopicsRequest$Builder.setShouldRecordObservation()` from com.google.android.gms.internal.ads.kb.h
- `android.adservices.topics.GetTopicsResponse.getTopics()` from com.google.android.gms.internal.ads.kb.p
- `android.adservices.topics.Topic.getModelVersion()` from com.google.android.gms.internal.ads.kb.y
- `android.adservices.topics.Topic.getTaxonomyVersion()` from com.google.android.gms.internal.ads.kb.c
- `android.adservices.topics.Topic.getTopicId()` from com.google.android.gms.internal.ads.kb.a
- `android.adservices.topics.TopicsManager.getTopics()` from com.google.android.gms.internal.ads.kb.u
- `android.app.AppOpsManager.noteProxyOp()` from i.a.b
- `android.app.ApplicationExitInfo.getReason()` from t0.e.a
- `android.app.Fragment.dump()` from f2.w.dump
- `android.app.Notification$Builder.setLocusId()` from i.u.d
- `android.app.sdksandbox.sdkprovider.SdkSandboxController.getClientPackageName()` from com.google.android.gms.internal.ads.lb.b
- `android.content.ClipData.newIntent()` from com.google.android.gms.internal.ads.b11.<clinit>
- `android.content.Context.bindService()` from com.google.android.gms.internal.ads.l60.q
- `android.content.pm.ApkChecksum.getType()` from com.google.android.gms.internal.ads.lf.a
- `android.content.pm.ApkChecksum.getValue()` from com.google.android.gms.internal.ads.lf.z
- `android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri()` from l.e.a
- `android.graphics.drawable.Icon.getResPackage()` from l.d.b
- `android.graphics.drawable.Icon.getUri()` from l.d.d
- `android.graphics.drawable.Icon.setTintMode()` from l.b.c
- `android.media.AudioDescriptor.getDescriptor()` from com.google.android.gms.internal.ads.ss1.x
- `android.media.AudioDescriptor.getStandard()` from com.google.android.gms.internal.ads.ss1.a
- `android.media.AudioDeviceInfo.getAudioDescriptors()` from com.google.android.gms.internal.ads.ss1.p
- `android.media.AudioDeviceInfo.getSpeakerLayoutChannelMask()` from com.google.android.gms.internal.ads.u0.a
- `android.media.AudioManager.getAudioDevicesForAttributes()` from com.google.android.gms.internal.ads.y1.g
- `android.media.AudioManager.getDirectPlaybackSupport()` from com.google.android.gms.internal.ads.y1.a
- `android.media.AudioManager.getDirectProfilesForAttributes()` from com.google.android.gms.internal.ads.y1.l
- `android.media.AudioManager.getPlaybackOffloadSupport()` from com.google.android.gms.internal.ads.ss1.b
- `android.media.AudioRouting.getRoutedDevice()` from com.google.android.gms.internal.ads.oi0.run
- `android.media.AudioTrack.addOnRoutingChangedListener()` from com.google.android.gms.internal.ads.s91.<init>
- ... and 98 more (all in gaps.json)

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
- android.renderscript.Allocation (3)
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

## Java parts missing on iPhone

- class not in rt  javax/microedition/khronos/egl/EGL10  x12
- class not in rt  javax/microedition/khronos/egl/EGLContext  x1

## Google Play services

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | not swapped: the app was shrunk (R8) and most of Google's ads classes were renamed, so its ads don't show | convert a build that keeps them: -keep class com.google.android.gms.ads.** { *; } in the app's ProGuard rules |

## iPhone build

IPA built.

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 5 passed / 0 failed
    app: com.duckyisc00l.adscheckmin (AdsCheckMin)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.adscheckmin: 24496
    launched (try 1)
    ## input steps
    input tool: axe v2.4.1-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    shot start
    ui start: (no text in the accessibility tree: a game view, or not loaded yet)
    expect "Banner loaded": PASS
    tapon "Interstitial" (at 77 107)
    shot interstitial
    ui interstitial: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode | Close Advertisement

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Ads Check | package lab.adscheck | version 1.0 | sdk 24-36
converter: 52edb62cd1 | 2026-12-29 09:38 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52492492212
summary: 0 Android parts called but not translated; 99.1% of Android uses covered; IPA built
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.content.pm.PackageManager.requestChecksums()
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
  android.media.AudioTrack.addOnRoutingChangedListener()
  ... and 98 more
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
  android.renderscript.Allocation (3)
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
  android.view.Choreographer$FrameTimeline (1)
  android.view.Display$HdrCapabilities (1)
  ... and 3 more
java:
  class not in rt  javax/microedition/khronos/egl/EGL10  x12
  class not in rt  javax/microedition/khronos/egl/EGLContext  x1
end
```
