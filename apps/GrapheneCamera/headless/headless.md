SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.CamcorderProfile.getAll()
- android.hardware.camera2.CameraManager.getCameraExtensionCharacteristics()
- android.system.Os.write()
- android.view.PixelCopy.request()
- android.view.View.setRenderEffect()

## Exploring (taps on the app's screens)
- tap 'Capture' -> the screen changed
- tap 'Open gallery' -> opened InAppGallery
- tap 'VIDEO' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 54 views measured
- one-view relayout: 0.21 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 3.0 ms, worst 33.0 ms over 3 taps
- frame rate after taps: 58.4 fps (7 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:nv0-3e78aa4e-3480-451a-817c-dda95a9e98ce
D/CXCP: DynamicRangeResolver: Resolved dynamic range for use case nv0-3e78aa4e-3480-451a-817c-dda95a9e98ce to no compatible HDR dynamic ranges.
DynamicRange@3fc9504b{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}
D/CXCP: resolvedDynamicRanges = {qh1@4a3e3e8b=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, zg0@71104a4=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, ov0@4985cbcb=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}}
D/CXCP: getSuggestedStreamSpecifications: isPreviewStabilizationSupported = false, isFeatureComboInvocation = false
D/CXCP: resolveSpecsByCheckingMethod: checkingMethod = WITHOUT_FEATURE_COMBO
D/CXCP: resolveSpecsBySettings: featureSettings = FeatureSettings(cameraMode=0, requiredMaxBitDepth=8, hasVideoCapture=true, videoStabilization=OFF, isUltraHdrOn=false, isHighSpeedOn=false, isFeatureComboInvocation=false, requiresFeatureComboQuery=false, targetFpsRange=[0, 0], isStrictFpsRequired=false)
D/CameraQuirks: camera2 CameraQuirks = CloseCaptureSessionOnVideoQuirk | FinalizeSessionOnCloseQuirk
D/CameraQuirks: camera2 CameraQuirks = CloseCaptureSessionOnVideoQuirk | FinalizeSessionOnCloseQuirk
D/CameraQuirks: camera2 CameraQuirks = CloseCaptureSessionOnVideoQuirk | FinalizeSessionOnCloseQuirk
D/CXCP: resolveSpecsBySettings: bestSizesAndFps = BestSizesAndMaxFpsForConfigs(bestSizes=[1920x1080, 1920x1080, 1920x1080], bestSizesForStreamUseCase=null, maxFpsForBestSizes=30, maxFpsForStreamUseCase=2147483647, maxFpsForAllSizes=2147483647)
W/CXCP: Detaching [] from UseCaseManager<CameraGraphConfigProvider<CameraId-0>> (Ignored)
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = VideoCapture:oh1-118df15f-adbe-41b4-bb7d-3e835c4169f4
D/VideoCapture: Update custom order resolutions: requestedDynamicRange = DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType = 0, targetFrameRate = [0, 0]
D/VideoCapture: supportedQualities = []
W/VideoCapture: Can't find any supported quality on the device.
D/VideoCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1920x1080, originalConfiguredResolution=1920x1080, dynamicRange=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=ti@332a7fce, zslDisabled=true}, secondaryStreamSpec null
D/MediaConfigUtil: Resolving MediaInfo for MediaSpec: MediaSpec{videoSpec=VideoSpec{qualitySelector=QualitySelector{preferredQualities=[ConstantQuality{value=1, highSpeedValue=2001, name=HIGHEST, typicalSizes=[]}], fallbackStrategy=RuleStrategy{fallbackQuality=ConstantQuality{value=-1, highSpeedValue=-1, name=NONE, typicalSizes=[]}, fallbackRule=0}}, encodeFrameRate=0, bitrate=0, aspectRatio=-1, mimeType=<Unspecified>}, audioSpec=AudioSpec{bitrate=0, sourceFormat=-1, source=-1, sampleRate=0, channelCount=-1, mimeType=<Unspecified>}, outputFormat=-1}, DynamicRange: DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, EncoderProfiles: null
D/MediaConfigUtil: Resolved CompatibleProfiles: CompatibleProfiles(encoderProfiles=null, videoProfile=null, audioProfile=null)
D/MediaConfigUtil: resolveFormatCombo - supportedVideoEncoderMimes: [], supportedAudioEncoderMimes: []
D/MediaConfigUtil: eligibleFormatCombos: [FormatCombo(container=0, videoMime=video/avc, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/avc, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/avc, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/avc, audioMime=null), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=null), FormatCombo(container=0, videoMime=video/3gpp, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/3gpp, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/3gpp, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/3gpp, audioMime=null), FormatCombo(container=0, videoMime=video/hevc, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/hevc, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/hevc, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/hevc, audioMime=null), FormatCombo(container=0, videoMime=video/av01, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/av01, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/av01, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/av01, audioMime=null), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp8, audioMime=audio/vorbis), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp8, audioMime=audio/opus), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp8, audioMime=null), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp9, audioMime=audio/vorbis), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp9, audioMime=audio/opus), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp9, audioMime=null)]
D/MediaConfigUtil: Resolved FormatCombo: FormatCombo(container=0, videoMime=video/avc, audioMime=audio/mp4a-latm)
D/MediaConfigUtil: Resolved MediaInfo by FormatCombo: MediaInfo(containerInfo=ContainerInfo(outputFormat=0, compatibleEncoderProfiles=null), videoMimeInfo=VideoMimeInfo(mimeType=video/avc, profile=-1, compatibleVideoProfile=null), audioMimeInfo=AudioMimeInfo(mimeType=audio/mp4a-latm, profile=2, compatibleAudioProfile=null))
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:yg0-9cd02973-e3b6-4283-8030-ebfa00625750
D/SupportedOutputSizesCollector: useCaseConfig = zg0@192f2f27, candidateSizes = [4032x3024, 1920x1080, 1440x1080, 1280x720, 640x480]
D/ImageCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1920x1080, originalConfiguredResolution=1920x1080, dynamicRange=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=ti@8a589a2, zslDisabled=true}, secondaryStreamSpec null
D/ImageCapture: createPipeline(cameraId: 0, streamSpec: StreamSpec{resolution=1920x1080, originalConfiguredResolution=1920x1080, dynamicRange=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=ti@8a589a2, zslDisabled=true})
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](ei0@c65a5ef}
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:nv0-3e78aa4e-3480-451a-817c-dda95a9e98ce
D/Preview: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1920x1080, originalConfiguredResolution=1920x1080, dynamicRange=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=ti@b672aa8, zslDisabled=true}, secondaryStreamSpec null
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](da1@2fab4aff}
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=0](ei0@29cfd92b}
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=1](ei0@29cfd92b}
D/DeferrableSurface: use count+1, useCount=1 ei0@29cfd92b
D/CXCP: Attaching [VideoCapture:oh1-118df15f-adbe-41b4-bb7d-3e835c4169f4, ImageCapture:yg0-9cd02973-e3b6-4283-8030-ebfa00625750, Preview:nv0-3e78aa4e-3480-451a-817c-dda95a9e98ce] from UseCaseManager<CameraGraphConfigProvider<CameraId-0>>
D/VideoCapture: VideoCapture#onSessionStart: cameraID = 0
W/VideoEncoderInfoImpl: Unable to find a VideoEncoderInfoImpl
fj0: java.io.IOException: no encoder for video/avc
	at vt.a(Unknown Source)
	at bi1.a(Unknown Source)
	at oh1.U(Unknown Source)
	at oh1.y(Unknown Source)
	at bg1.d(Unknown Source)
	at yl.i(Unknown Source)
	at p2.i(Unknown Source)
	at wo.r(Unknown Source)
	at xk0.onStart(Unknown Source)
	at xk0.y(Unknown Source)
	at el0.n(Unknown Source)
	at el0.h(Unknown Source)
	at el0.a(Unknown Source)
	at bl0.b(Unknown Source)
	at bw0.b(Unknown Source)
	at ag.A(Unknown Source)
	at ag.D(Unknown Source)
	at ii0.run(Unknown Source)
	at lab.droid.Droid.guard(Droid.java:391)
	at android.view.View$26.run(View.java:1026)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:237)
	at lab.droid.headless.Main.main(Main.java:98)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 25 more

W/VideoCapture: Can't find videoEncoderInfo
D/VideoCapture: expectedFrameRate = [30, 30], originalCropRect = Rect(0, 0 - 1920, 1080), mCropRect = Rect(0, 0 - 1920, 1080), nodeResolution = 1920x1080, mRotationDegrees = 0, isBufferRotationRequired = false, mHasCompensatingTransformation = false, camera timebase = UPTIME, hasGlProcessing = false, processing timebase = UPTIME
D/DeferrableSurface: Surface created[total_surfaces=4, used_surfaces=1](da1@74bdc168}
D/DeferrableSurface: Surface created[total_surfaces=5, used_surfaces=1](ei0@7bb3a9fe}
D/DeferrableSurface: New surface in use[total_surfaces=5, used_surfaces=2](ei0@7bb3a9fe}
D/DeferrableSurface: use count+1, useCount=1 ei0@7bb3a9fe
D/Recorder: Surface is requested in state: CONFIGURING, Current surface: 0
D/CXCP: Prepared UseCaseCameraContext (Deferred)
D/CXCP: Configured UseCaseCamera-7
D/CXCP: setFlashAsync: flashMode = 2, requestControl = k00@754777cd
D/CXCP: Notifying [] camera control ready
D/ImageCapture: onCameraControlReady
D/CXCP: setFlashAsync: flashMode = 2, requestControl = k00@754777cd
D/CXCP: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
W/CXCP: Expected stream use case for ei0@29cfd92b, null cannot be set!
W/CXCP: Expected stream use case for ei0@c65a5ef, null cannot be set!
W/CXCP: Expected stream use case for ei0@7bb3a9fe, null cannot be set!
I/TAG: Setting progress from setExposureConfig
D/SurfaceViewImpl: Safe to release surface.
D/StreamStateObserver: Update Preview stream state to IDLE
D/PreviewView: Surface requested by Preview.
I/CXCP: CameraGraph-7 (Camera 0)
  Facing:    Back (Physical, Limited)
  Mode:      Normal
Outputs:
  Stream-13   Output-13   1920x1080   PRIVATE          [DynamicRangeProfile(value=1)] [StreamUseHint(value=0)]
  Stream-14   Output-14   1920x1080   JPEG             [DynamicRangeProfile(value=1)] [StreamUseHint(value=0)]
  Stream-15   Output-15   1920x1080   PRIVATE          [DynamicRangeProfile(value=1)] [StreamUseHint(value=1)]
Session Template: TEMPLATE_RECORD
Session Parameters
  android.control.videoStabilizationMode             0
Default Template: TEMPLATE_PREVIEW
Default Parameters
  android.control.videoStabilizationMode             0
  androidx.camera.camera2.pipe.captureRequestTag: Object android.hardware.camera2.CaptureRequest.setTag.CX
Required Parameters: (None)

D/CXCP: Camera graph updated from null to CameraGraph-7
I/CXCP: Starting CameraGraph-7
D/CXCP: GraphProcessor(cameraGraph: CameraGraph-7) onGraphStarting
D/CXCP: CameraGraph-7 state updated to GRAPH_STARTING
D/SurfaceViewImpl: Surface destroyed.
D/CXCP: Updated current camera internal state: OPENING to CombinedCameraState(state=OPENING, error=null)
D/SurfaceViewImpl: Surface closed la1@4052274f
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
D/CXCP: Started Camera2CameraController(CameraGraph-7)
D/CXCP: Setting up Surfaces with UseCaseSurfaceManager
D/VideoCapture: Stream info update: old: StreamInfo{id=0, streamState=INACTIVE, inProgressTransformationInfo=null} new: StreamInfo{id=0, streamState=INACTIVE, inProgressTransformationInfo=null}
D/DeferrableSurface: use count+1, useCount=2 ei0@29cfd92b
D/DeferrableSurface: New surface in use[total_surfaces=5, used_surfaces=3](ei0@c65a5ef}
D/DeferrableSurface: use count+1, useCount=1 ei0@c65a5ef
D/DeferrableSurface: use count+1, useCount=2 ei0@7bb3a9fe
D/CXCP: Configured of1@56c04aac
D/CXCP: UseCaseCameraRequestControlImpl#setParametersAsync: [DEFAULT] values = {CaptureRequest.Key(android.control.zoomRatio)=1.0}, optionPriority = OPTIONAL
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=1)
D/CXCP: UseCaseCameraRequestControlImpl#updateCamera2ConfigAsync
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=1)
D/CXCP: UseCaseCameraRequestControlImpl: Building SessionConfig...
D/CXCP: UseCaseCameraRequestControlImpl: SessionConfig built. Updating state...
D/Recorder: Video source has transitioned to state: CONFIGURING
D/CXCP: UseCaseCameraRequestControlImpl: State update processing.
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = [Stream-13], template = RequestTemplate(value=3)
D/Recorder: resolvedEncoderProfiles = null
D/CXCP: Update RepeatingRequest: Request(streams=[Stream-13], template=RequestTemplate(value=3))@11b0f4eb
D/MediaConfigUtil: Resolving MediaInfo for MediaSpec: MediaSpec{videoSpec=VideoSpec{qualitySelector=QualitySelector{preferredQualities=[ConstantQuality{value=1, highSpeedValue=2001, name=HIGHEST, typicalSizes=[]}], fallbackStrategy=RuleStrategy{fallbackQuality=ConstantQuality{value=-1, highSpeedValue=-1, name=NONE, typicalSizes=[]}, fallbackRule=0}}, encodeFrameRate=0, bitrate=0, aspectRatio=-1, mimeType=<Unspecified>}, audioSpec=AudioSpec{bitrate=0, sourceFormat=-1, source=-1, sampleRate=0, channelCount=-1, mimeType=<Unspecified>}, outputFormat=-1}, DynamicRange: DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, EncoderProfiles: null
D/CXCP: UseCaseCameraRequestControlImpl#updateCamera2ConfigAsync
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=3)
D/CXCP: Update RepeatingRequest: Request(streams=[Stream-13], template=RequestTemplate(value=3))@45f1495b
D/CXCP: State3AControl.getFinalPreferredAeMode: preferAeMode = 1
D/CXCP: UseCaseCameraRequestControlImpl#setParametersAsync: [DEFAULT] values = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1}, optionPriority = OPTIONAL
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1, CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=3)
D/CXCP: Update RepeatingRequest: Request(streams=[Stream-13], template=RequestTemplate(value=3))@ea2d082
D/CXCP: UseCaseCameraState: Updating 3A modes: AE(AeMode(value=1), changed=true), AF(AfMode(value=3), changed=true), AWB(AwbMode(value=1), changed=true)
D/CXCP: Controller3A#update3A: cancelling previous request null
droid: SurfaceView 1920x1080 attached, 1 callbacks: surface created
D/MediaConfigUtil: Resolved CompatibleProfiles: CompatibleProfiles(encoderProfiles=null, videoProfile=null, audioProfile=null)
D/MediaConfigUtil: resolveFormatCombo - supportedVideoEncoderMimes: [], supportedAudioEncoderMimes: []
D/MediaConfigUtil: eligibleFormatCombos: [FormatCombo(container=0, videoMime=video/avc, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/avc, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/avc, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/avc, audioMime=null), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/mp4v-es, audioMime=null), FormatCombo(container=0, videoMime=video/3gpp, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/3gpp, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/3gpp, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/3gpp, audioMime=null), FormatCombo(container=0, videoMime=video/hevc, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/hevc, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/hevc, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/hevc, audioMime=null), FormatCombo(container=0, videoMime=video/av01, audioMime=audio/mp4a-latm), FormatCombo(container=0, videoMime=video/av01, audioMime=audio/3gpp), FormatCombo(container=0, videoMime=video/av01, audioMime=audio/amr-wb), FormatCombo(container=0, videoMime=video/av01, audioMime=null), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp8, audioMime=audio/vorbis), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp8, audioMime=audio/opus), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp8, audioMime=null), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp9, audioMime=audio/vorbis), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp9, audioMime=audio/opus), FormatCombo(container=1, videoMime=video/x-vnd.on2.vp9, audioMime=null)]
D/MediaConfigUtil: Resolved FormatCombo: FormatCombo(container=0, videoMime=video/avc, audioMime=audio/mp4a-latm)
D/MediaConfigUtil: Resolved MediaInfo by FormatCombo: MediaInfo(containerInfo=ContainerInfo(outputFormat=0, compatibleEncoderProfiles=null), videoMimeInfo=VideoMimeInfo(mimeType=video/avc, profile=-1, compatibleVideoProfile=null), audioMimeInfo=AudioMimeInfo(mimeType=audio/mp4a-latm, profile=2, compatibleAudioProfile=null))
D/Recorder: resolvedMediaInfo = MediaInfo(containerInfo=ContainerInfo(outputFormat=0, compatibleEncoderProfiles=null), videoMimeInfo=VideoMimeInfo(mimeType=video/avc, profile=-1, compatibleVideoProfile=null), audioMimeInfo=AudioMimeInfo(mimeType=audio/mp4a-latm, profile=2, compatibleAudioProfile=null))
D/Recorder: Try to safely release video encoder: null
D/Recorder: Video source has transitioned to state: ACTIVE_NON_STREAMING
D/VideoConfigUtil: Resolved capture/encode frame rate 30fps/30fps, [Expected operating range: [30, 30]]
D/VidEncCfgDefaultRslvr: Resolved VIDEO frame rates: Capture frame rate = 30fps. Encode frame rate = 30fps.
D/VidEncCfgDefaultRslvr: Using fallback VIDEO bitrate
D/VideoConfigUtil: Base Bitrate(4000000bps) * Bit Depth Ratio (8 / 8) * Frame Rate Ratio(30 / 30) * Width Ratio(1920 / 1280) * Height Ratio(1080 / 720) = 9000000
W/VideoConfigUtil: Unsupported mime type video/avc or profile level -1. Data space is unspecified.
D/VideoEncoderSession: Create VideoEncoderSession: VideoEncoderSession@1429992492 for la1@611f8234
E/VideoEncoderSession: Unable to initialize video encoder.
fj0: java.io.IOException: no encoder for video/avc
	at j50.<init>(Unknown Source)
	at uv0.h(Unknown Source)
	at ho0.w(Unknown Source)
	at dj.run(Unknown Source)
	at da.a(Unknown Source)
	at da.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 9 more

W/VideoEncoderSession: VideoEncoder configuration failed.
fj0: java.io.IOException: no encoder for video/avc
	at j50.<init>(Unknown Source)
	at uv0.h(Unknown Source)
	at ho0.w(Unknown Source)
	at dj.run(Unknown Source)
	at da.a(Unknown Source)
	at da.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 9 more

W/VideoEncoderSession: There's no VideoEncoder to release! Finish release completer.
W/Recorder: VideoEncoder Setup error: fj0: java.io.IOException: no encoder for video/avc
fj0: java.io.IOException: no encoder for video/avc
	at j50.<init>(Unknown Source)
	at uv0.h(Unknown Source)
	at ho0.w(Unknown Source)
	at dj.run(Unknown Source)
	at da.a(Unknown Source)
	at da.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 9 more

D/StreamStateObserver: Update Preview stream state to IDLE
D/CXCP: PruningProcessingQueue: Pruning [RequestOpen(virtualCamera=VirtualCamera-7, sharedCameraIds=[], graphListener=GraphProcessor(cameraGraph: CameraGraph-7), isPrewarm=false, isForegroundObserver=og@7d10fb01)]
D/CXCP: PruningProcessingQueue: Processing RequestOpen(virtualCamera=VirtualCamera-7, sharedCameraIds=[], graphListener=GraphProcessor(cameraGraph: CameraGraph-7), isPrewarm=false, isForegroundObserver=og@7d10fb01)
D/CXCP: Camera2DeviceManagerImpl#processRequestOpen(CameraId-0)
droid-missing: android.view.View.setRenderEffect()
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 0 - 1920, 1080), getRotationDegrees=0, getTargetRotation=1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.47619054, -0.0, -5.8128728E-5, -0.0, 0.47619054, -180.00003, 0.0, 0.0, 1.0], isMirroring=false}
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 0 - 1920, 1080), getRotationDegrees=0, getTargetRotation=1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.47619054, -0.0, -5.8128728E-5, -0.0, 0.47619054, -180.00003, 0.0, 0.0, 1.0], isMirroring=false} 1920x1080 false
D/StreamStateObserver: Update Preview stream state to IDLE
D/DeferrableSurface: surface closed,  useCount=0 closed=true da1@2fab4aff
D/DeferrableSurface: Surface terminated[total_surfaces=4, used_surfaces=3](da1@2fab4aff}
D/DeferrableSurface: use count-1,  useCount=1 closed=false ei0@29cfd92b
D/DeferrableSurface: surface closed,  useCount=1 closed=true ei0@29cfd92b
D/DeferrableSurface: Surface created[total_surfaces=5, used_surfaces=3](da1@12cd9150}
D/CXCP: Prepared UseCaseCameraContext (Deferred)
D/CXCP: Configured UseCaseCamera-8
D/CXCP: setFlashAsync: flashMode = 2, requestControl = k00@f415a95
D/CXCP: Notifying [] camera control ready
D/CXCP: UseCaseCameraRequestControl: closed
D/CXCP: Closing UseCaseCamera-7
I/CXCP: Closing CameraGraph-7
D/CXCP: Closed Camera2CameraController(CameraGraph-7)
D/CXCP: fg1@25c13b5f remove surface listener
D/CXCP: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
W/CXCP: Expected stream use case for ei0@29cfd92b, null cannot be set!
W/CXCP: Expected stream use case for ei0@c65a5ef, null cannot be set!
W/CXCP: Expected stream use case for ei0@7bb3a9fe, null cannot be set!
D/CXCP: GraphProcessor(cameraGraph: CameraGraph-7) onGraphStopping
D/CXCP: CameraGraph-7 state updated to GRAPH_STOPPING
W/CXCP: Impermissible state transition: current camera internal state: CLOSED, received graph state: GRAPH_STOPPING
D/CXCP: GraphProcessor(cameraGraph: CameraGraph-7) onGraphStopped
D/CXCP: CameraGraph-7 state updated to GRAPH_STOPPED
W/CXCP: Impermissible state transition: current camera internal state: CLOSED, received graph state: GRAPH_STOPPED
D/CXCP: Graph CameraGraph-7 is stopped and closed, clearing references.
D/CXCP: Finalizing CaptureSessionState-7
D/CXCP: Disconnecting VirtualCamera-7
I/CXCP: CameraGraph-8 (Camera 0)
  Facing:    Back (Physical, Limited)
  Mode:      Normal
Outputs:
  Stream-16   Output-16   1920x1080   PRIVATE          [DynamicRangeProfile(value=1)] [StreamUseHint(value=0)]
  Stream-17   Output-17   1920x1080   JPEG             [DynamicRangeProfile(value=1)] [StreamUseHint(value=0)]
  Stream-18   Output-18   1920x1080   PRIVATE          [DynamicRangeProfile(value=1)] [StreamUseHint(value=1)]
Session Template: TEMPLATE_RECORD
Session Parameters
  android.control.videoStabilizationMode             0
Default Template: TEMPLATE_PREVIEW
Default Parameters
  android.control.videoStabilizationMode             0
  androidx.camera.camera2.pipe.captureRequestTag: Object android.hardware.camera2.CaptureRequest.setTag.CX
Required Parameters: (None)

D/CXCP: Camera2CameraController(CameraGraph-7) is closed
D/CXCP: Camera graph updated from null to CameraGraph-8
I/CXCP: Starting CameraGraph-8
D/CXCP: GraphProcessor(cameraGraph: CameraGraph-8) onGraphStarting
D/CXCP: CameraGraph-8 state updated to GRAPH_STARTING
D/CXCP: Updated current camera internal state: OPENING to CombinedCameraState(state=OPENING, error=null)
D/CXCP: Started Camera2CameraController(CameraGraph-8)
D/CXCP: Setting up Surfaces with UseCaseSurfaceManager
D/DeferrableSurface: use count+1, useCount=2 ei0@29cfd92b
D/DeferrableSurface: use count+1, useCount=2 ei0@c65a5ef
D/DeferrableSurface: use count+1, useCount=3 ei0@7bb3a9fe
D/CXCP: PruningProcessingQueue: Pruning [RequestOpen(virtualCamera=VirtualCamera-8, sharedCameraIds=[], graphListener=GraphProcessor(cameraGraph: CameraGraph-8), isPrewarm=false, isForegroundObserver=og@f609814)]
D/CXCP: Configured of1@5bea0e18
D/CXCP: State3AControl.getFinalPreferredAeMode: preferAeMode = 1
D/CXCP: UseCaseCameraRequestControlImpl#setParametersAsync: [DEFAULT] values = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1}, optionPriority = OPTIONAL
D/CXCP: PruningProcessingQueue: Processing RequestOpen(virtualCamera=VirtualCamera-8, sharedCameraIds=[], graphListener=GraphProcessor(cameraGraph: CameraGraph-8), isPrewarm=false, isForegroundObserver=og@f609814)
D/CXCP: Camera2DeviceManagerImpl#processRequestOpen(CameraId-0)
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=1)
D/CXCP: UseCaseCameraRequestControlImpl#setParametersAsync: [DEFAULT] values = {CaptureRequest.Key(android.control.zoomRatio)=1.0}, optionPriority = OPTIONAL
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1, CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=1)
D/CXCP: Camera2CameraController(CameraGraph-7) finalized
D/CXCP: UseCaseCameraRequestControlImpl#updateCamera2ConfigAsync
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1, CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = null, template = RequestTemplate(value=1)
D/CXCP: UseCaseCameraRequestControlImpl: Building SessionConfig...
D/DeferrableSurface: use count-1,  useCount=1 closed=true ei0@29cfd92b
D/DeferrableSurface: use count-1,  useCount=1 closed=false ei0@c65a5ef
D/DeferrableSurface: use count-1,  useCount=2 closed=false ei0@7bb3a9fe
D/CXCP: UseCaseCameraRequestControlImpl: SessionConfig built. Updating state...
D/CXCP: UseCaseCameraRequestControlImpl: State update processing.
D/CXCP: UseCaseCameraState#updateState: parameters = {CaptureRequest.Key(android.control.aeMode)=1, CaptureRequest.Key(android.control.afMode)=3, CaptureRequest.Key(android.control.awbMode)=1, CaptureRequest.Key(android.control.zoomRatio)=1.0}, internalParameters = {camerax.tag_bundle: kb1=android.hardware.camera2.CaptureRequest.setTag.CX}, streams = [Stream-16], template = RequestTemplate(value=3)
D/CXCP: Update RepeatingRequest: Request(streams=[Stream-16], template=RequestTemplate(value=3))@30b847b9
D/CXCP: UseCaseCameraState: Updating 3A modes: AE(AeMode(value=1), changed=true), AF(AfMode(value=3), changed=true), AWB(AwbMode(value=1), changed=true)
D/CXCP: Controller3A#update3A: cancelling previous request null
W/CXCP: Surface setup was cancelled
droid: SurfaceView 1920x1080 attached, 1 callbacks: surface created
D/SurfaceViewImpl: Surface created.
D/SurfaceViewImpl: Surface changed. Size: 1920x1080
D/Recorder: Retry setupVideo #1
D/Recorder: Try to safely release video encoder: null
D/VideoEncoderSession: closeInternal in RELEASED state, No-op
D/VideoConfigUtil: Resolved capture/encode frame rate 30fps/30fps, [Expected operating range: [30, 30]]
D/VidEncCfgDefaultRslvr: Resolved VIDEO frame rates: Capture frame rate = 30fps. Encode frame rate = 30fps.
D/VidEncCfgDefaultRslvr: Using fallback VIDEO bitrate
D/VideoConfigUtil: Base Bitrate(4000000bps) * Bit Depth Ratio (8 / 8) * Frame Rate Ratio(30 / 30) * Width Ratio(1920 / 1280) * Height Ratio(1080 / 720) = 9000000
W/VideoConfigUtil: Unsupported mime type video/avc or profile level -1. Data space is unspecified.
D/VideoEncoderSession: Create VideoEncoderSession: VideoEncoderSession@427145303 for la1@611f8234
E/VideoEncoderSession: Unable to initialize video encoder.
fj0: java.io.IOException: no encoder for video/avc
	at j50.<init>(Unknown Source)
	at uv0.h(Unknown Source)
	at ho0.w(Unknown Source)
	at dj.run(Unknown Source)
	at da.a(Unknown Source)
	at da.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 9 more

W/VideoEncoderSession: VideoEncoder configuration failed.
fj0: java.io.IOException: no encoder for video/avc
	at j50.<init>(Unknown Source)
	at uv0.h(Unknown Source)
	at ho0.w(Unknown Source)
	at dj.run(Unknown Source)
	at da.a(Unknown Source)
	at da.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 9 more

W/VideoEncoderSession: There's no VideoEncoder to release! Finish release completer.
W/Recorder: VideoEncoder Setup error: fj0: java.io.IOException: no encoder for video/avc
fj0: java.io.IOException: no encoder for video/avc
	at j50.<init>(Unknown Source)
	at uv0.h(Unknown Source)
	at ho0.w(Unknown Source)
	at dj.run(Unknown Source)
	at da.a(Unknown Source)
	at da.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 9 more

```
