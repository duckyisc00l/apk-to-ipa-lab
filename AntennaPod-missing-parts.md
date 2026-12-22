# Missing parts: AntennaPod

Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.

de.danoeh.antennapod 3.13.0 · converted 2026-12-22 09:28 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/51021805273)

**1 Android part called but not translated; 1 native libraries; 99.6% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- Home screen widgets: iPhone widgets (small, medium, large). They show what the app last drew, refreshed when the app draws again or every 15 minutes; a tap opens the app at what was tapped (a button that works quietly on Android, like 'add one', opens the app too). Moving parts (lists that scroll, flipping pages, clocks that tick) show as a still picture. Needs a Mac build (the widget part is Swift).
- Share target: an entry in the iPhone share sheet, which runs the app's sharing screen. Work it starts after the sheet closes (a long upload) may be stopped by iPhone. It carries its own copy of the app's program (about 45 MB more in the IPA).

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Quick settings tile: iPhone's Control Center takes no tiles from this app.

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `android.view.Window.getNavigationBarDividerColor()` (1x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.service.media.MediaBrowserService$Result.detach()` from androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$5.detach, androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$1.detach
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.a, androidx.appcompat.widget.AppCompatReceiveContentHelper$OnDropApi24Impl.b
- `android.content.Context.checkCallingOrSelfUriPermission()` from androidx.documentfile.provider.DocumentsContractApi19.canWrite, androidx.documentfile.provider.TreeDocumentFile.canRead
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.graphics.drawable.Drawable.createFromXmlInner()` from com.google.android.material.focus.FocusRingDrawable.inflate, androidx.appcompat.resources.Compatibility$Api21Impl.createFromXmlInner
- `android.media.MediaDrm.getPropertyString()` from androidx.media3.exoplayer.drm.FrameworkMediaDrm.getKeyRequest, androidx.media3.exoplayer.drm.FrameworkMediaDrm.requiresSecureDecoder
- `android.media.MediaDrm.release()` from androidx.media3.exoplayer.drm.FrameworkMediaDrm.release, android.support.v4.media.a.g
- `android.media.MediaDrm$MediaDrmStateException.getDiagnosticInfo()` from androidx.media3.exoplayer.drm.DefaultDrmSession.d, androidx.media3.exoplayer.analytics.a.invoke
- `android.media.browse.MediaBrowser.getSessionToken()` from androidx.media3.session.legacy.MediaBrowserCompat.getSessionToken, androidx.media3.session.legacy.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackImpl.onConnected
- `android.media.metrics.TrackChangeEvent$Builder.setTrackState()` from j0.c.h, c1.z.k
- `android.service.media.MediaBrowserService.setSessionToken()` from androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$1.run, androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1.run
- `android.service.media.MediaBrowserService$BrowserRoot.<init>` from androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23.onGetRoot, androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23$MediaBrowserServiceApi23.onGetRoot
- `android.service.media.MediaBrowserService$Result.sendResult()` from androidx.media3.session.legacy.MediaBrowserServiceCompat$ResultWrapper.sendResult, androidx.media.MediaBrowserServiceCompat$ResultWrapper.sendResult
- `android.service.quicksettings.TileService.requestListeningState()` from de.danoeh.antennapod.playback.service.QuickSettingsTileService.onBind, a.d.m
- `android.view.KeyEvent.getKeyData()` from androidx.appcompat.view.menu.MenuBuilder.b, androidx.appcompat.view.menu.MenuBuilder.c
- `android.view.View.dispatchGenericMotionEvent()` from androidx.drawerlayout.widget.DrawerLayout.dispatchTransformedGenericPointerEvent, androidx.drawerlayout.widget.DrawerLayout.dispatchGenericMotionEvent
- `android.view.ViewGroup.getLayoutMode()` from androidx.gridlayout.widget.GridLayout$Bounds.getOffset, androidx.gridlayout.widget.GridLayout$Axis.getGroupBounds
- `android.view.WindowInsets.getRoundedCorner()` from c1.d.f, c1.w.d
- `android.widget.TextView.getTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$501, androidx.appcompat.widget.AppCompatEditText.getTextClassifier
- `android.widget.TextView.setTextClassifier()` from androidx.appcompat.widget.AppCompatTextView.access$901, androidx.appcompat.widget.AppCompatEditText.setTextClassifier
- `android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()` from com.google.android.material.textfield.MaterialAutoCompleteTextView.c
- `android.app.Activity.onMultiWindowModeChanged()` from androidx.activity.ComponentActivity.onMultiWindowModeChanged
- `android.app.Activity.onPictureInPictureModeChanged()` from androidx.activity.ComponentActivity.onPictureInPictureModeChanged
- `android.app.Activity.onPictureInPictureUiStateChanged()` from de.danoeh.antennapod.ui.screen.playback.video.VideoplayerActivity.onPictureInPictureUiStateChanged
- `android.app.Activity.setEnterSharedElementCallback()` from androidx.fragment.app.FragmentActivity.setEnterSharedElementCallback
- `android.app.Activity.setExitSharedElementCallback()` from androidx.fragment.app.FragmentActivity.setExitSharedElementCallback
- `android.app.ApplicationExitInfo.getReason()` from de.danoeh.antennapod.ui.glide.a.c
- `android.app.ApplicationExitInfo.getTimestamp()` from i0.a.c
- `android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()` from c1.b.j
- `android.app.PictureInPictureParams$Builder.setSourceRectHint()` from b2.a.e
- `android.app.PictureInPictureUiState.isTransitioningToPip()` from de.danoeh.antennapod.ui.screen.playback.video.f.a
- `android.app.job.JobInfo$Builder.setTraceTag()` from m0.a.b
- `android.content.ClipData$Item.<init>` from androidx.core.app.ShareCompat.a
- `android.content.Intent.fillIn()` from androidx.media3.session.MediaButtonReceiver.handleIntentAndMaybeStartTheService
- `android.content.Intent$ShortcutIconResource.fromContext()` from androidx.core.content.pm.ShortcutManagerCompat.createShortcutResultIntent
- `android.content.pm.ComponentInfo.getIconResource()` from androidx.appcompat.widget.SuggestionsAdapter.bindView
- `android.content.res.Resources.parseBundleExtra()` from androidx.preference.PreferenceInflater.c
- `android.database.AbstractWindowedCursor.hasWindow()` from okio.Options$Companion.query
- `android.database.DatabaseUtils.dumpCurrentRowToString()` from de.danoeh.antennapod.storage.database.PodDBAdapter.walCheckpoint
- `android.drm.DrmManagerClient.release()` from android.support.v4.media.a.g
- ... and 183 more (all in gaps.json)

## Android classes the runtime lacks

- android.media.MediaDrm (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (14)
- android.service.media.MediaBrowserService$Result (12)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.LoudnessCodecController (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ScrollFeedbackProvider (3)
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
- android.text.BidiFormatter (2)
- android.app.PictureInPictureUiState (1)
- android.content.Intent$ShortcutIconResource (1)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.AudioRouting (1)
- android.media.MediaDrm$PlaybackComponent (1)
- android.media.MediaDrmException (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.media.metrics.MediaMetricsManager (1)
- android.telephony.TelephonyDisplayInfo (1)
- android.text.method.MetaKeyKeyListener (1)
- ... and 7 more (all in gaps.json)

## Java parts missing on iPhone

- backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
- NO HELPER  java/security/cert/CertPathValidator.getRevocationChecker()Ljava/security/cert/CertPathChecker;  x1
- NO HELPER  javax/net/ssl/SSLParameters.getEndpointIdentificationAlgorithm()Ljava/lang/String;  x1
- class not in rt  java/security/cert/PKIXRevocationChecker  x2

## Native libraries

- `libconscrypt_jni.so`

```
libconscrypt_jni.so: code 1954 KB, data 107 KB, 8282 pointers, 3343 exports, ADRP re-aimed 3913, canary loads 0, thread pointer stubs 993, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
imports: 117 bound (83 shim), 0 missing
```

## iPhone build

IPA built.

## Called but missing in the Simulator

- `android.view.Window.getNavigationBarDividerColor()` (2x)
- `android.content.Context.registerDeviceIdChangeListener()` (2x)
- `audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet` (2x)
- `android.media.AudioManager.getAudioDevicesForAttributes()` (2x)
- `android.media.AudioManager.getDirectPlaybackSupport()` (2x)
- `android.media.AudioTrack.addOnRoutingChangedListener()` (2x)
- `android.media.AudioTrack.removeOnRoutingChangedListener()` (2x)

Simulator:

    SUMMARY: FAIL. launched, still running, crash reports 0, steps 19 ok / 1 failed, expects 1 passed / 0 failed
    app: com.duckyisc00l.antennapod (AntennaPod)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.antennapod: 42507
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
converter: 6a77b3ce4c | 2026-12-22 09:28 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/51021805273
summary: 1 Android part called but not translated; 1 native libraries; 99.6% of Android uses covered; IPA built
verdict: Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.
called-missing:
  android.view.Window.getNavigationBarDividerColor() x1
reached-not-called:
  android.service.media.MediaBrowserService$Result.detach()
  android.app.Activity.requestDragAndDropPermissions()
  android.content.Context.checkCallingOrSelfUriPermission()
  android.graphics.Paint.isElegantTextHeight()
  android.graphics.drawable.Drawable.createFromXmlInner()
  android.media.MediaDrm.getPropertyString()
  android.media.MediaDrm.release()
  android.media.MediaDrm$MediaDrmStateException.getDiagnosticInfo()
  android.media.browse.MediaBrowser.getSessionToken()
  android.media.metrics.TrackChangeEvent$Builder.setTrackState()
  android.service.media.MediaBrowserService.setSessionToken()
  android.service.media.MediaBrowserService$BrowserRoot.<init>
  android.service.media.MediaBrowserService$Result.sendResult()
  android.service.quicksettings.TileService.requestListeningState()
  android.view.KeyEvent.getKeyData()
  android.view.View.dispatchGenericMotionEvent()
  android.view.ViewGroup.getLayoutMode()
  android.view.WindowInsets.getRoundedCorner()
  android.widget.TextView.getTextClassifier()
  android.widget.TextView.setTextClassifier()
  android.accessibilityservice.AccessibilityServiceInfo.getSettingsActivityName()
  android.app.Activity.onMultiWindowModeChanged()
  android.app.Activity.onPictureInPictureModeChanged()
  android.app.Activity.onPictureInPictureUiStateChanged()
  android.app.Activity.setEnterSharedElementCallback()
  android.app.Activity.setExitSharedElementCallback()
  android.app.ApplicationExitInfo.getReason()
  android.app.ApplicationExitInfo.getTimestamp()
  android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()
  android.app.PictureInPictureParams$Builder.setSourceRectHint()
  android.app.PictureInPictureUiState.isTransitioningToPip()
  android.app.job.JobInfo$Builder.setTraceTag()
  android.content.ClipData$Item.<init>
  android.content.Intent.fillIn()
  android.content.Intent$ShortcutIconResource.fromContext()
  android.content.pm.ComponentInfo.getIconResource()
  android.content.res.Resources.parseBundleExtra()
  android.database.AbstractWindowedCursor.hasWindow()
  android.database.DatabaseUtils.dumpCurrentRowToString()
  android.drm.DrmManagerClient.release()
  ... and 183 more
missing-classes:
  android.media.MediaDrm (18)
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.service.media.MediaBrowserService (14)
  android.service.media.MediaBrowserService$Result (12)
  android.os.SharedMemory (7)
  android.media.browse.MediaBrowser (6)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.graphics.drawable.AnimatedImageDrawable (4)
  android.media.LoudnessCodecController (4)
  android.media.browse.MediaBrowser$MediaItem (4)
  android.media.metrics.NetworkEvent$Builder (4)
  android.media.metrics.PlaybackStateEvent$Builder (4)
  android.media.MediaDrm$KeyRequest (3)
  android.media.VolumeProvider (3)
  android.view.ScrollFeedbackProvider (3)
  android.window.SurfaceSyncGroup (3)
  android.accessibilityservice.AccessibilityServiceInfo (2)
  android.app.ApplicationExitInfo (2)
  android.database.AbstractWindowedCursor (2)
  android.graphics.drawable.AnimatedStateListDrawable (2)
  android.media.AudioDescriptor (2)
  android.media.MediaDrm$MediaDrmStateException (2)
  android.media.MediaDrm$ProvisionRequest (2)
  android.media.RouteDiscoveryPreference$Builder (2)
  android.service.media.MediaBrowserService$BrowserRoot (2)
  android.service.quicksettings.Tile (2)
  android.text.BidiFormatter (2)
  android.app.PictureInPictureUiState (1)
  ... and 17 more
java:
  backport  org/threeten/bp/ (java.time: the ThreeTen backport, BSD licence)
  NO HELPER  java/security/cert/CertPathValidator.getRevocationChecker()Ljava/security/cert/CertPathChecker;  x1
  NO HELPER  javax/net/ssl/SSLParameters.getEndpointIdentificationAlgorithm()Ljava/lang/String;  x1
  class not in rt  java/security/cert/PKIXRevocationChecker  x2
native:
  libconscrypt_jni.so
iphone-parts:
  Home screen widgets
  Share target
kept-to-apple:
  Quick settings tile
ios-called-missing:
  android.view.Window.getNavigationBarDividerColor() x2
  android.content.Context.registerDeviceIdChangeListener() x2
  audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet x2
  android.media.AudioManager.getAudioDevicesForAttributes() x2
  android.media.AudioManager.getDirectPlaybackSupport() x2
  android.media.AudioTrack.addOnRoutingChangedListener() x2
  android.media.AudioTrack.removeOnRoutingChangedListener() x2
end
```
