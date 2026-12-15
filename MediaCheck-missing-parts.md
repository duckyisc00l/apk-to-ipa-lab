# Missing parts: Media Check

lab.droid.media 1.0 · converted 2026-12-15 15:15 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49573097670)

**5 Android parts called but not translated; 96.5% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `android.media.AudioManager.getAudioDevicesForAttributes()` (2x)
- `android.media.AudioManager.getPlaybackOffloadSupport()` (2x)
- `android.media.AudioTrack.addOnRoutingChangedListener()` (2x)
- `android.media.AudioTrack.removeOnRoutingChangedListener()` (2x)
- `audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet` (1x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.net.http.UrlResponseInfo.getHeaders()` from androidx.media3.datasource.HttpEngineDataSource.isCompressed, androidx.media3.datasource.HttpEngineDataSource.getResponseHeaders
- `android.location.GpsStatus.getSatellites()` from androidx.core.location.GpsStatusWrapper.<init>, androidx.core.location.GpsStatusWrapper.getSatellite
- `android.media.MediaParser.advance()` from androidx.media3.exoplayer.source.MediaParserExtractorAdapter.init, androidx.media3.exoplayer.source.MediaParserExtractorAdapter.read
- `android.media.MediaParser$SeekMap.getSeekPoints()` from androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30$SeekMapAdapter.getSeekPoints, androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30.getSeekPoints
- `android.net.http.HeaderBlock.getAsMap()` from androidx.media3.datasource.HttpEngineDataSource.getResponseHeaders, androidx.media3.datasource.HttpEngineDataSource.open
- `android.net.http.UrlResponseInfo.getHttpStatusCode()` from androidx.media3.datasource.HttpEngineDataSource.getResponseCode, androidx.media3.datasource.HttpEngineDataSource.open
- `android.content.ClipData.newIntent()` from androidx.core.app.RemoteInput.addDataResultToIntent, androidx.core.app.RemoteInput.setResultsSource
- `android.content.ClipData$Item.getHtmlText()` from androidx.core.content.IntentSanitizer$Api16Impl.checkOtherMembers, androidx.core.content.IntentSanitizer$Api16Impl$Api31Impl.checkOtherMembers
- `android.graphics.Paint.isElegantTextHeight()` from androidx.core.text.PrecomputedTextCompat$Params.hashCode, androidx.core.text.PrecomputedTextCompat$Params.toString
- `android.location.GpsSatellite.getPrn()` from androidx.core.location.GpsStatusWrapper.getConstellationType, androidx.core.location.GpsStatusWrapper.getSvid
- `android.media.AudioTrack.isDirectPlaybackSupported()` from androidx.media3.exoplayer.audio.AudioCapabilities$Api29.getDirectPlaybackSupportedEncodings, androidx.media3.exoplayer.audio.AudioCapabilities$Api29.getMaxSupportedChannelCountForPassthrough
- `android.media.MediaDrm.setPropertyString()` from androidx.media3.exoplayer.drm.FrameworkMediaDrm.forceWidevineL3, androidx.media3.exoplayer.drm.FrameworkMediaDrm.setPropertyString
- `android.media.MediaDrm$MediaDrmStateException.getDiagnosticInfo()` from androidx.media3.exoplayer.analytics.MediaMetricsListener.getErrorInfo, androidx.media3.exoplayer.drm.DrmUtil$Api21.mediaDrmStateExceptionToErrorCode
- `android.media.MediaParser.release()` from androidx.media3.exoplayer.source.MediaParserExtractorAdapter.release, androidx.media3.exoplayer.source.chunk.MediaParserChunkExtractor.release
- `android.media.MediaParser.seek()` from androidx.media3.exoplayer.source.MediaParserExtractorAdapter.seek, androidx.media3.exoplayer.source.chunk.MediaParserChunkExtractor.maybeExecutePendingSeek
- `android.media.MediaParser.setParameter()` from androidx.media3.exoplayer.source.MediaParserExtractorAdapter.<init>, androidx.media3.exoplayer.source.chunk.MediaParserChunkExtractor.<init>
- `android.media.MediaParser$SeekMap.getDurationMicros()` from androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30$SeekMapAdapter.getDurationUs, androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30.onSeekMapFound
- `android.net.http.UrlRequest.cancel()` from androidx.media3.datasource.HttpEngineDataSource$UrlRequestWrapper.close, androidx.media3.datasource.HttpEngineDataSource$UrlRequestCallback.onRedirectReceived
- `android.net.http.UrlResponseInfo.getHttpStatusText()` from androidx.media3.datasource.HttpEngineDataSource.open, androidx.media3.datasource.HttpEngineDataSource$UrlRequestCallback.onRedirectReceived
- `android.os.ParcelFileDescriptor.fromDatagramSocket()` from androidx.core.net.TrafficStatsCompat.tagDatagramSocket, androidx.core.net.TrafficStatsCompat.untagDatagramSocket
- `android.view.ContentInfo.getClip()` from androidx.core.view.ContentInfoCompat$Api31Impl.partition, androidx.core.view.ContentInfoCompat$Compat31Impl.getClip
- `android.view.ContentInfo$Builder.<init>` from androidx.core.view.ContentInfoCompat$Api31Impl.partition, androidx.core.view.ContentInfoCompat$BuilderCompat31Impl.<init>
- `android.view.ContentInfo$Builder.build()` from androidx.core.view.ContentInfoCompat$Api31Impl.partition, androidx.core.view.ContentInfoCompat$BuilderCompat31Impl.build
- `android.view.ContentInfo$Builder.setClip()` from androidx.core.view.ContentInfoCompat$Api31Impl.partition, androidx.core.view.ContentInfoCompat$BuilderCompat31Impl.setClip
- `android.view.Window.removeOnFrameMetricsAvailableListener()` from androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.remove, androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.stop
- `android.widget.RemoteViews.addView()` from androidx.core.app.NotificationCompat$DecoratedCustomViewStyle.createRemoteViews, androidx.core.app.NotificationCompat$Style.buildIntoRemoteViews
- `android.widget.RemoteViews.removeAllViews()` from androidx.core.app.NotificationCompat$DecoratedCustomViewStyle.createRemoteViews, androidx.core.app.NotificationCompat$Style.buildIntoRemoteViews
- `android.widget.RemoteViews.setViewPadding()` from androidx.core.app.NotificationCompat$Style.applyStandardTemplate, androidx.core.app.NotificationCompat$Style.buildIntoRemoteViews
- `android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.getCapabilities
- `android.accessibilityservice.AccessibilityServiceInfo.loadDescription()` from androidx.core.accessibilityservice.AccessibilityServiceInfoCompat.loadDescription
- `android.app.Activity.isLaunchedFromBubble()` from androidx.core.app.ActivityCompat$Api31Impl.isLaunchedFromBubble
- `android.app.Activity.requestDragAndDropPermissions()` from androidx.core.view.DragAndDropPermissionsCompat$Api24Impl.requestDragAndDropPermissions
- `android.app.Activity.setEnterSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setEnterSharedElementCallback
- `android.app.Activity.setExitSharedElementCallback()` from androidx.core.app.ActivityCompat$Api21Impl.setExitSharedElementCallback
- `android.app.Activity.setLocusContext()` from androidx.core.app.ActivityCompat$Api30Impl.setLocusContext
- `android.app.ActivityManager.getLauncherLargeIconSize()` from androidx.core.graphics.drawable.IconCompat.addToShortcutIntent
- `android.app.AppComponentFactory.instantiateActivity()` from androidx.core.app.CoreComponentFactory.instantiateActivity
- `android.app.AppComponentFactory.instantiateApplication()` from androidx.core.app.CoreComponentFactory.instantiateApplication
- `android.app.AppComponentFactory.instantiateProvider()` from androidx.core.app.CoreComponentFactory.instantiateProvider
- `android.app.AppComponentFactory.instantiateReceiver()` from androidx.core.app.CoreComponentFactory.instantiateReceiver
- ... and 260 more (all in gaps.json)

## Android classes the runtime lacks

- android.media.MediaParser (25)
- android.media.MediaDrm (24)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.ContentInfo$Builder (14)
- android.net.http.UrlResponseInfo (12)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.net.http.UrlRequest$Builder (8)
- android.app.AppComponentFactory (7)
- android.net.http.UrlRequest (7)
- android.text.PrecomputedText (7)
- android.media.MediaParser$SeekMap (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.ContentInfo (6)
- android.media.MediaParser$SeekPoint (5)
- android.media.MediaParser$TrackData (5)
- android.net.http.HeaderBlock (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.media.DrmInitData$SchemeInitData (3)
- android.media.MediaDrm$KeyRequest (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.location.GnssStatus$Callback (2)
- android.media.AudioRouting (2)
- android.media.MediaDrm$KeyStatus (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.media.MediaParser$InputReader (2)
- android.net.http.UploadDataSink (2)
- ... and 16 more (all in gaps.json)

## iPhone build

IPA built.

## Called but missing in the Simulator

- `android.media.AudioManager.getAudioDevicesForAttributes()` (2x)
- `android.media.AudioManager.getPlaybackOffloadSupport()` (2x)
- `android.media.AudioTrack.addOnRoutingChangedListener()` (2x)
- `android.media.AudioTrack.removeOnRoutingChangedListener()` (2x)
- `audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet` (2x)

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0
    app: com.duckyisc00l.mediacheck (MediaCheck)
    simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
    Mach-O 64-bit executable arm64
    com.duckyisc00l.mediacheck: 8781
    launched (try 1)
    RESULT: still running after 30s
    ## first distinct errors (app output, then system log)
    sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
    sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
    sim-console.log:17: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
    sim-console.log:21: droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()   [x2 similar]
    sim-console.log:26: av: video sample: org.robovm.apple.corefoundation.OSStatusException: -12705   [x4 similar]
    sim-console.log:35: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
    sim-console.log:54: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Media Check | package lab.droid.media | version 1.0 | sdk 21-34
converter: 81718fb992 | 2026-12-15 15:15 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/49573097670
summary: 5 Android parts called but not translated; 96.5% of Android uses covered; IPA built
called-missing:
  android.media.AudioManager.getAudioDevicesForAttributes() x2
  android.media.AudioManager.getPlaybackOffloadSupport() x2
  android.media.AudioTrack.addOnRoutingChangedListener() x2
  android.media.AudioTrack.removeOnRoutingChangedListener() x2
  audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet x1
reached-not-called:
  android.net.http.UrlResponseInfo.getHeaders()
  android.location.GpsStatus.getSatellites()
  android.media.MediaParser.advance()
  android.media.MediaParser$SeekMap.getSeekPoints()
  android.net.http.HeaderBlock.getAsMap()
  android.net.http.UrlResponseInfo.getHttpStatusCode()
  android.content.ClipData.newIntent()
  android.content.ClipData$Item.getHtmlText()
  android.graphics.Paint.isElegantTextHeight()
  android.location.GpsSatellite.getPrn()
  android.media.AudioTrack.isDirectPlaybackSupported()
  android.media.MediaDrm.setPropertyString()
  android.media.MediaDrm$MediaDrmStateException.getDiagnosticInfo()
  android.media.MediaParser.release()
  android.media.MediaParser.seek()
  android.media.MediaParser.setParameter()
  android.media.MediaParser$SeekMap.getDurationMicros()
  android.net.http.UrlRequest.cancel()
  android.net.http.UrlResponseInfo.getHttpStatusText()
  android.os.ParcelFileDescriptor.fromDatagramSocket()
  android.view.ContentInfo.getClip()
  android.view.ContentInfo$Builder.<init>
  android.view.ContentInfo$Builder.build()
  android.view.ContentInfo$Builder.setClip()
  android.view.Window.removeOnFrameMetricsAvailableListener()
  android.widget.RemoteViews.addView()
  android.widget.RemoteViews.removeAllViews()
  android.widget.RemoteViews.setViewPadding()
  android.accessibilityservice.AccessibilityServiceInfo.getCapabilities()
  android.accessibilityservice.AccessibilityServiceInfo.loadDescription()
  android.app.Activity.isLaunchedFromBubble()
  android.app.Activity.requestDragAndDropPermissions()
  android.app.Activity.setEnterSharedElementCallback()
  android.app.Activity.setExitSharedElementCallback()
  android.app.Activity.setLocusContext()
  android.app.ActivityManager.getLauncherLargeIconSize()
  android.app.AppComponentFactory.instantiateActivity()
  android.app.AppComponentFactory.instantiateApplication()
  android.app.AppComponentFactory.instantiateProvider()
  android.app.AppComponentFactory.instantiateReceiver()
  ... and 260 more
missing-classes:
  android.media.MediaParser (25)
  android.media.MediaDrm (24)
  android.media.metrics.TrackChangeEvent$Builder (17)
  android.location.GnssStatus (15)
  android.media.metrics.PlaybackMetrics$Builder (14)
  android.view.ContentInfo$Builder (14)
  android.net.http.UrlResponseInfo (12)
  android.view.WindowInsetsAnimationController (10)
  android.app.RemoteAction (9)
  android.location.GpsSatellite (9)
  android.view.FrameMetrics (9)
  android.net.http.UrlRequest$Builder (8)
  android.app.AppComponentFactory (7)
  android.net.http.UrlRequest (7)
  android.text.PrecomputedText (7)
  android.media.MediaParser$SeekMap (6)
  android.media.metrics.PlaybackErrorEvent$Builder (6)
  android.media.metrics.PlaybackSession (6)
  android.view.ContentInfo (6)
  android.media.MediaParser$SeekPoint (5)
  android.media.MediaParser$TrackData (5)
  android.net.http.HeaderBlock (5)
  android.text.PrecomputedText$Params$Builder (5)
  android.content.pm.PermissionInfo (4)
  android.location.GpsStatus (4)
  android.media.metrics.NetworkEvent$Builder (4)
  android.media.metrics.PlaybackStateEvent$Builder (4)
  android.text.PrecomputedText$Params (4)
  android.media.DrmInitData$SchemeInitData (3)
  android.media.MediaDrm$KeyRequest (3)
  ... and 26 more
ios-called-missing:
  android.media.AudioManager.getAudioDevicesForAttributes() x2
  android.media.AudioManager.getPlaybackOffloadSupport() x2
  android.media.AudioTrack.addOnRoutingChangedListener() x2
  android.media.AudioTrack.removeOnRoutingChangedListener() x2
  audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet x2
end
```
