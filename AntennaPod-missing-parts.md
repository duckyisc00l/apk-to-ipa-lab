# Missing parts: AntennaPod

de.danoeh.antennapod 3.13.0 · converted 2026-12-15 02:39 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49448324831)

**0 Android parts called but not translated; 1 native libraries; 99.4% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.media.audiofx.AudioEffect.setEnabled()` from de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.initLoudnessEnhancer, de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.setVolume
- `android.media.audiofx.LoudnessEnhancer.setTargetGain()` from de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.initLoudnessEnhancer, de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.setVolume
- `android.service.media.MediaBrowserService$Result.detach()` from androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$5.detach, androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1.detach
- `android.transition.Transition.addListener()` from androidx.fragment.app.FragmentTransitionCompat21$2.onTransitionStart, androidx.fragment.app.FragmentTransitionCompat21.scheduleHideFragmentView
- `android.transition.Transition.getTargets()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.media.audiofx.AudioEffect.release()` from de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.initLoudnessEnhancer, de.danoeh.antennapod.playback.service.Media3PlaybackService.initLoudnessEnhancer
- `android.transition.Transition.addTarget()` from androidx.fragment.app.FragmentTransitionCompat21.addTarget, androidx.fragment.app.FragmentTransitionCompat21.addTargets
- `android.transition.Transition.removeListener()` from androidx.fragment.app.FragmentTransitionCompat21$2.onTransitionEnd, androidx.fragment.app.FragmentTransitionCompat21$2.onTransitionStart
- `android.transition.TransitionSet.addTransition()` from androidx.fragment.app.FragmentTransitionCompat21.mergeTransitionsInSequence, androidx.fragment.app.FragmentTransitionCompat21.mergeTransitionsTogether
- `android.view.ViewAnimationUtils.createCircularReveal()` from com.bytehamster.lib.preferencesearch.ui.AnimationUtils$1.onLayoutChange, com.skydoves.balloon.Balloon$dismiss$$inlined$circularUnRevealed$1.run
- `android.view.inputmethod.InputConnectionWrapper.<init>` from androidx.emoji2.viewsintegration.EmojiInputConnection.<init>, androidx.core.view.inputmethod.InputConnectionCompat$1.<init>
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.a, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.b
- `android.content.Context.checkCallingOrSelfUriPermission()` from androidx.documentfile.provider.DocumentsContractApi19.canWrite, androidx.documentfile.provider.TreeDocumentFile.canRead
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.drawable.Drawable.createFromXmlInner()` from com.google.android.material.focus.FocusRingDrawable.inflate, androidx.appcompat.resources.Compatibility$Api21Impl.createFromXmlInner
- `android.media.MediaDrm.getPropertyString()` from androidx.media3.exoplayer.drm.FrameworkMediaDrm.getKeyRequest, androidx.media3.exoplayer.drm.FrameworkMediaDrm.requiresSecureDecoder
- `android.media.MediaDrm.release()` from androidx.media3.exoplayer.drm.FrameworkMediaDrm.release, android.support.v4.media.a.g
- `android.media.MediaDrm$MediaDrmStateException.getDiagnosticInfo()` from androidx.media3.exoplayer.drm.DefaultDrmSession.d, androidx.media3.exoplayer.analytics.a.invoke
- `android.media.audiofx.AudioEffect.getEnabled()` from de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.initLoudnessEnhancer, de.danoeh.antennapod.playback.service.Media3PlaybackService.initLoudnessEnhancer
- `android.media.audiofx.LoudnessEnhancer.<init>` from de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.initLoudnessEnhancer, de.danoeh.antennapod.playback.service.Media3PlaybackService.initLoudnessEnhancer
- `android.media.audiofx.LoudnessEnhancer.getTargetGain()` from de.danoeh.antennapod.playback.service.internal.ExoPlayerWrapper.initLoudnessEnhancer, de.danoeh.antennapod.playback.service.Media3PlaybackService.initLoudnessEnhancer
- `android.media.browse.MediaBrowser.getSessionToken()` from androidx.media3.session.legacy.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackImpl.onConnected, androidx.media3.session.legacy.MediaBrowserCompat.getSessionToken
- `android.media.metrics.TrackChangeEvent$Builder.setTrackState()` from j0.c.h, c1.z.k
- `android.security.NetworkSecurityPolicy.getInstance()` from okhttp3.internal.platform.Android10Platform.isCleartextTrafficPermitted, okhttp3.internal.platform.AndroidPlatform.isCleartextTrafficPermitted
- `android.service.media.MediaBrowserService.setSessionToken()` from androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1.run, androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1.run
- `android.service.media.MediaBrowserService$BrowserRoot.<init>` from androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23.onGetRoot, androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23.onGetRoot
- `android.service.media.MediaBrowserService$Result.sendResult()` from androidx.media3.session.legacy.MediaBrowserServiceCompat$ResultWrapper.sendResult, androidx.media.MediaBrowserServiceCompat$ResultWrapper.sendResult
- `android.service.quicksettings.TileService.requestListeningState()` from de.danoeh.antennapod.playback.service.QuickSettingsTileService.onBind, a.d.m
- `android.transition.TransitionSet.getTransitionAt()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.transition.TransitionSet.getTransitionCount()` from androidx.fragment.app.FragmentTransitionCompat21.addTargets, androidx.fragment.app.FragmentTransitionCompat21.replaceTargets
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.b, androidx.appcompat.view.menu.MenuBuilder.c
- `android.view.View.dispatchGenericMotionEvent()` from androidx.drawerlayout.widget.DrawerLayout.dispatchTransformedGenericPointerEvent, androidx.drawerlayout.widget.DrawerLayout.dispatchGenericMotionEvent
- `android.view.ViewGroup.getLayoutMode()` from androidx.gridlayout.widget.GridLayout$Bounds.getOffset, androidx.gridlayout.widget.GridLayout$Axis.getGroupBounds
- `android.view.WindowInsets.getRoundedCorner()` from c1.w.d, c1.d.f
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatEditText.getTextClassifier, androidx.appcompat.widget.AppCompatTextView.access$501
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatEditText.setTextClassifier, androidx.appcompat.widget.AppCompatTextView.access$901
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from com.google.android.material.textfield.MaterialAutoCompleteTextView.c
- `android.animation.LayoutTransition.isChangingLayout()` from androidx.viewpager2.widget.AnimateLayoutChangeDetector.a
- `android.animation.ObjectAnimator.ofObject()` from androidx.transition.ChangeBounds.createAnimator
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.ComponentActivity.onMultiWindowModeChanged
- ... and 249 more (all in gaps.json)

## Android classes the runtime lacks

- android.transition.Transition (22)
- android.media.MediaDrm (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.audiofx.AudioEffect (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (14)
- android.service.media.MediaBrowserService$Result (12)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.media.audiofx.LoudnessEnhancer (8)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.security.NetworkSecurityPolicy (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.LoudnessCodecController (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.ViewAnimationUtils (3)
- android.window.SurfaceSyncGroup (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.media.AudioDescriptor (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.service.media.MediaBrowserService$BrowserRoot (2)
- android.service.quicksettings.Tile (2)
- ... and 23 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- NO HELPER  java/security/cert/CertPathValidator.getRevocationChecker()Ljava/security/cert/CertPathChecker;  x1
- NO HELPER  javax/net/ssl/SSLParameters.getEndpointIdentificationAlgorithm()Ljava/lang/String;  x1
- class not in rt  java/security/cert/PKIXRevocationChecker  x2

## Native libraries

- `libconscrypt_jni.so`

## iPhone build

IPA built.

## Called but missing in the Simulator

- `BitmapShader` (2x)
- `android.content.Context.registerDeviceIdChangeListener()` (2x)
- `android.media.audiofx.AudioEffect.queryEffects()` (2x)
- `android.graphics.Bitmap.asShared()` (2x)
- `android.media.AudioManager.getAudioDevicesForAttributes()` (2x)
- `android.media.AudioManager.getDirectPlaybackSupport()` (2x)
- `android.media.AudioTrack.addOnRoutingChangedListener()` (2x)
- `android.os.SharedMemory.create()` (2x)
- `android.media.AudioTrack.removeOnRoutingChangedListener()` (2x)

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0, steps 21 ok / 0 failed, expects 1 passed / 0 failed
    app: com.duckyisc00l.antennapod (AntennaPod)
    simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.antennapod: 35921
    launched (try 1)
    ## input steps
    input tool: axe v2.3.0-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    serve fixtures/podcast on port 8765
    trytap "Allow": not there
    shot home
    expect "Subscriptions": PASS
    tapon "Queue"
    tapon "Inbox"

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: AntennaPod | package de.danoeh.antennapod | version 3.13.0 | sdk 23-36
converter: 71bbc6b670 | 2026-12-15 02:39 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49448324831
summary: 0 Android parts called but not translated; 1 native libraries; 99.4% of Android uses covered; IPA built
reached-not-called:
  android.media.audiofx.AudioEffect.setEnabled()
  android.media.audiofx.LoudnessEnhancer.setTargetGain()
  android.service.media.MediaBrowserService$Result.detach()
  android.transition.Transition.addListener()
  android.transition.Transition.getTargets()
  android.media.audiofx.AudioEffect.release()
  android.transition.Transition.addTarget()
  android.transition.Transition.removeListener()
  android.transition.TransitionSet.addTransition()
  android.view.ViewAnimationUtils.createCircularReveal()
  android.view.inputmethod.InputConnectionWrapper.<init>
  android.app.Activity.requestDragAndDropPermissions()
  android.content.Context.checkCallingOrSelfUriPermission()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.drawable.Drawable.createFromXmlInner()
  android.media.MediaDrm.getPropertyString()
  android.media.MediaDrm.release()
  android.media.MediaDrm$MediaDrmStateException.getDiagnosticInfo()
  android.media.audiofx.AudioEffect.getEnabled()
  android.media.audiofx.LoudnessEnhancer.<init>
  android.media.audiofx.LoudnessEnhancer.getTargetGain()
  android.media.browse.MediaBrowser.getSessionToken()
  android.media.metrics.TrackChangeEvent$Builder.setTrackState()
  android.security.NetworkSecurityPolicy.getInstance()
  android.service.media.MediaBrowserService.setSessionToken()
  android.service.media.MediaBrowserService$BrowserRoot.<init>
  android.service.media.MediaBrowserService$Result.sendResult()
  android.service.quicksettings.TileService.requestListeningState()
  android.transition.TransitionSet.getTransitionAt()
  android.transition.TransitionSet.getTransitionCount()
  android.view.KeyEvent.getKeyData()
  android.view.View.dispatchGenericMotionEvent()
  android.view.ViewGroup.getLayoutMode()
  android.view.WindowInsets.getRoundedCorner()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.animation.LayoutTransition.isChangingLayout()
  android.animation.ObjectAnimator.ofObject()
  android.app.Activity.onMultiWindowModeChanged()
  ... and 249 more
missing-classes:
  android.transition.Transition (22)
  android.media.MediaDrm (18)
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.transition.TransitionSet (16)
  android.media.audiofx.AudioEffect (15)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.service.media.MediaBrowserService (14)
  android.service.media.MediaBrowserService$Result (12)
  android.view.inputmethod.InputConnectionWrapper (9)
  android.media.audiofx.LoudnessEnhancer (8)
  android.os.SharedMemory (7)
  android.media.browse.MediaBrowser (6)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.security.NetworkSecurityPolicy (5)
  android.text.PrecomputedText$Params$Builder (5)
  android.view.ContentInfo$Builder (5)
  android.view.inputmethod.InputContentInfo (5)
  android.graphics.drawable.AnimatedImageDrawable (4)
  android.media.LoudnessCodecController (4)
  android.media.browse.MediaBrowser$MediaItem (4)
  android.media.metrics.NetworkEvent$Builder (4)
  android.media.metrics.PlaybackStateEvent$Builder (4)
  android.text.PrecomputedText$Params (4)
  android.media.MediaDrm$KeyRequest (3)
  android.media.VolumeProvider (3)
  android.view.ContentInfo (3)
  android.view.ScrollFeedbackProvider (3)
  android.view.ViewAnimationUtils (3)
  android.window.SurfaceSyncGroup (3)
  ... and 33 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  NO HELPER  java/security/cert/CertPathValidator.getRevocationChecker()Ljava/security/cert/CertPathChecker;  x1
  NO HELPER  javax/net/ssl/SSLParameters.getEndpointIdentificationAlgorithm()Ljava/lang/String;  x1
  class not in rt  java/security/cert/PKIXRevocationChecker  x2
native:
  libconscrypt_jni.so
ios-called-missing:
  BitmapShader x2
  android.content.Context.registerDeviceIdChangeListener() x2
  android.media.audiofx.AudioEffect.queryEffects() x2
  android.graphics.Bitmap.asShared() x2
  android.media.AudioManager.getAudioDevicesForAttributes() x2
  android.media.AudioManager.getDirectPlaybackSupport() x2
  android.media.AudioTrack.addOnRoutingChangedListener() x2
  android.os.SharedMemory.create() x2
  android.media.AudioTrack.removeOnRoutingChangedListener() x2
end
```
