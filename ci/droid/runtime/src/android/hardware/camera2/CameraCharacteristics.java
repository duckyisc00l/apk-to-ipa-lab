package android.hardware.camera2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** What a camera can do: built by CameraManager from the platform camera (lab.droid.Av.CameraInfo). */
public final class CameraCharacteristics extends CameraMetadata<CameraCharacteristics.Key<?>> {
    public static final class Key<T> {
        private final String mName; private final Class<T> mType;
        public Key(String name, Class<T> type) { if (name == null) throw new NullPointerException("name"); mName = name; mType = type; }
        public String getName() { return mName; }
        public Class<T> lab$type() { return mType; }
        public int hashCode() { return mName.hashCode(); }
        public boolean equals(Object o) { return o instanceof Key && ((Key<?>) o).mName.equals(mName); }
        public String toString() { return "CameraCharacteristics.Key(" + mName + ")"; }
    }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> AUTOMOTIVE_LENS_FACING = new Key<int[]>("android.automotive.lensFacing", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> AUTOMOTIVE_LOCATION = new Key<Integer>("android.automotive.location", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> COLOR_CORRECTION_AVAILABLE_ABERRATION_MODES = new Key<int[]>("android.color.correctionAvailableAberrationModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AE_AVAILABLE_ANTIBANDING_MODES = new Key<int[]>("android.control.aeAvailableAntibandingModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AE_AVAILABLE_MODES = new Key<int[]>("android.control.aeAvailableModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Integer>[]> CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES = new Key<android.util.Range<Integer>[]>("android.control.aeAvailableTargetFpsRanges", (Class) android.util.Range[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Integer>> CONTROL_AE_COMPENSATION_RANGE = new Key<android.util.Range<Integer>>("android.control.aeCompensationRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Rational> CONTROL_AE_COMPENSATION_STEP = new Key<android.util.Rational>("android.control.aeCompensationStep", android.util.Rational.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_AE_LOCK_AVAILABLE = new Key<Boolean>("android.control.aeLockAvailable", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AF_AVAILABLE_MODES = new Key<int[]>("android.control.afAvailableModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_AUTOFRAMING_AVAILABLE = new Key<Boolean>("android.control.autoframingAvailable", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AVAILABLE_EFFECTS = new Key<int[]>("android.control.availableEffects", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> CONTROL_AVAILABLE_EXTENDED_SCENE_MODE_CAPABILITIES = new Key<Object>("android.control.availableExtendedSceneModeCapabilities", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AVAILABLE_MODES = new Key<int[]>("android.control.availableModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AVAILABLE_SCENE_MODES = new Key<int[]>("android.control.availableSceneModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AVAILABLE_SETTINGS_OVERRIDES = new Key<int[]>("android.control.availableSettingsOverrides", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES = new Key<int[]>("android.control.availableVideoStabilizationModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> CONTROL_AWB_AVAILABLE_MODES = new Key<int[]>("android.control.awbAvailableModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_AWB_LOCK_AVAILABLE = new Key<Boolean>("android.control.awbLockAvailable", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_MAX_REGIONS_AE = new Key<Integer>("android.control.maxRegionsAe", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_MAX_REGIONS_AF = new Key<Integer>("android.control.maxRegionsAf", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_MAX_REGIONS_AWB = new Key<Integer>("android.control.maxRegionsAwb", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Integer>> CONTROL_POST_RAW_SENSITIVITY_BOOST_RANGE = new Key<android.util.Range<Integer>>("android.control.postRawSensitivityBoostRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Float>> CONTROL_ZOOM_RATIO_RANGE = new Key<android.util.Range<Float>>("android.control.zoomRatioRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> DEPTH_DEPTH_IS_EXCLUSIVE = new Key<Boolean>("android.depth.depthIsExclusive", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> DISTORTION_CORRECTION_AVAILABLE_MODES = new Key<int[]>("android.distortion.correctionAvailableModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> EDGE_AVAILABLE_EDGE_MODES = new Key<int[]>("android.edge.availableEdgeModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> FLASH_INFO_AVAILABLE = new Key<Boolean>("android.flash.infoAvailable", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> FLASH_INFO_STRENGTH_DEFAULT_LEVEL = new Key<Integer>("android.flash.infoStrengthDefaultLevel", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> FLASH_INFO_STRENGTH_MAXIMUM_LEVEL = new Key<Integer>("android.flash.infoStrengthMaximumLevel", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> HOT_PIXEL_AVAILABLE_HOT_PIXEL_MODES = new Key<int[]>("android.hot.pixelAvailableHotPixelModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> INFO_DEVICE_STATE_SENSOR_ORIENTATION_MAP = new Key<Object>("android.info.deviceStateSensorOrientationMap", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> INFO_SUPPORTED_HARDWARE_LEVEL = new Key<Integer>("android.info.supportedHardwareLevel", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<String> INFO_VERSION = new Key<String>("android.info.version", String.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size[]> JPEG_AVAILABLE_THUMBNAIL_SIZES = new Key<android.util.Size[]>("android.jpeg.availableThumbnailSizes", android.util.Size[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_DISTORTION = new Key<float[]>("android.lens.distortion", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_DISTORTION_MAXIMUM_RESOLUTION = new Key<float[]>("android.lens.distortionMaximumResolution", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LENS_FACING = new Key<Integer>("android.lens.facing", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_INFO_AVAILABLE_APERTURES = new Key<float[]>("android.lens.infoAvailableApertures", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_INFO_AVAILABLE_FILTER_DENSITIES = new Key<float[]>("android.lens.infoAvailableFilterDensities", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_INFO_AVAILABLE_FOCAL_LENGTHS = new Key<float[]>("android.lens.infoAvailableFocalLengths", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION = new Key<int[]>("android.lens.infoAvailableOpticalStabilization", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LENS_INFO_FOCUS_DISTANCE_CALIBRATION = new Key<Integer>("android.lens.infoFocusDistanceCalibration", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_INFO_HYPERFOCAL_DISTANCE = new Key<Float>("android.lens.infoHyperfocalDistance", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_INFO_MINIMUM_FOCUS_DISTANCE = new Key<Float>("android.lens.infoMinimumFocusDistance", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_INTRINSIC_CALIBRATION = new Key<float[]>("android.lens.intrinsicCalibration", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_INTRINSIC_CALIBRATION_MAXIMUM_RESOLUTION = new Key<float[]>("android.lens.intrinsicCalibrationMaximumResolution", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LENS_POSE_REFERENCE = new Key<Integer>("android.lens.poseReference", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_POSE_ROTATION = new Key<float[]>("android.lens.poseRotation", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_POSE_TRANSLATION = new Key<float[]>("android.lens.poseTranslation", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_RADIAL_DISTORTION = new Key<float[]>("android.lens.radialDistortion", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LOGICAL_MULTI_CAMERA_SENSOR_SYNC_TYPE = new Key<Integer>("android.logical.multiCameraSensorSyncType", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES = new Key<int[]>("android.noise.reductionAvailableNoiseReductionModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> REPROCESS_MAX_CAPTURE_STALL = new Key<Integer>("android.reprocess.maxCaptureStall", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> REQUEST_AVAILABLE_CAPABILITIES = new Key<int[]>("android.request.availableCapabilities", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> REQUEST_AVAILABLE_COLOR_SPACE_PROFILES = new Key<Object>("android.request.availableColorSpaceProfiles", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES = new Key<Object>("android.request.availableDynamicRangeProfiles", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> REQUEST_MAX_NUM_INPUT_STREAMS = new Key<Integer>("android.request.maxNumInputStreams", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> REQUEST_MAX_NUM_OUTPUT_PROC = new Key<Integer>("android.request.maxNumOutputProc", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> REQUEST_MAX_NUM_OUTPUT_PROC_STALLING = new Key<Integer>("android.request.maxNumOutputProcStalling", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> REQUEST_MAX_NUM_OUTPUT_RAW = new Key<Integer>("android.request.maxNumOutputRaw", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> REQUEST_PARTIAL_RESULT_COUNT = new Key<Integer>("android.request.partialResultCount", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> REQUEST_PIPELINE_MAX_DEPTH = new Key<Byte>("android.request.pipelineMaxDepth", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE = new Key<Long>("android.request.recommendedTenBitDynamicRangeProfile", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> SCALER_AVAILABLE_MAX_DIGITAL_ZOOM = new Key<Float>("android.scaler.availableMaxDigitalZoom", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> SCALER_AVAILABLE_ROTATE_AND_CROP_MODES = new Key<int[]>("android.scaler.availableRotateAndCropModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<long[]> SCALER_AVAILABLE_STREAM_USE_CASES = new Key<long[]>("android.scaler.availableStreamUseCases", long[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SCALER_CROPPING_TYPE = new Key<Integer>("android.scaler.croppingType", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size> SCALER_DEFAULT_SECURE_IMAGE_SIZE = new Key<android.util.Size>("android.scaler.defaultSecureImageSize", android.util.Size.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MANDATORY_CONCURRENT_STREAM_COMBINATIONS = new Key<Object>("android.scaler.mandatoryConcurrentStreamCombinations", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MANDATORY_MAXIMUM_RESOLUTION_STREAM_COMBINATIONS = new Key<Object>("android.scaler.mandatoryMaximumResolutionStreamCombinations", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MANDATORY_PREVIEW_STABILIZATION_OUTPUT_STREAM_COMBINATIONS = new Key<Object>("android.scaler.mandatoryPreviewStabilizationOutputStreamCombinations", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MANDATORY_STREAM_COMBINATIONS = new Key<Object>("android.scaler.mandatoryStreamCombinations", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MANDATORY_TEN_BIT_OUTPUT_STREAM_COMBINATIONS = new Key<Object>("android.scaler.mandatoryTenBitOutputStreamCombinations", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MANDATORY_USE_CASE_STREAM_COMBINATIONS = new Key<Object>("android.scaler.mandatoryUseCaseStreamCombinations", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SCALER_MULTI_RESOLUTION_STREAM_CONFIGURATION_MAP = new Key<Object>("android.scaler.multiResolutionStreamConfigurationMap", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.StreamConfigurationMap> SCALER_STREAM_CONFIGURATION_MAP = new Key<android.hardware.camera2.params.StreamConfigurationMap>("android.scaler.streamConfigurationMap", android.hardware.camera2.params.StreamConfigurationMap.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.StreamConfigurationMap> SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION = new Key<android.hardware.camera2.params.StreamConfigurationMap>("android.scaler.streamConfigurationMapMaximumResolution", android.hardware.camera2.params.StreamConfigurationMap.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> SENSOR_AVAILABLE_TEST_PATTERN_MODES = new Key<int[]>("android.sensor.availableTestPatternModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_BLACK_LEVEL_PATTERN = new Key<Object>("android.sensor.blackLevelPattern", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_CALIBRATION_TRANSFORM1 = new Key<Object>("android.sensor.calibrationTransform1", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_CALIBRATION_TRANSFORM2 = new Key<Object>("android.sensor.calibrationTransform2", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_COLOR_TRANSFORM1 = new Key<Object>("android.sensor.colorTransform1", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_COLOR_TRANSFORM2 = new Key<Object>("android.sensor.colorTransform2", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_FORWARD_MATRIX1 = new Key<Object>("android.sensor.forwardMatrix1", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_FORWARD_MATRIX2 = new Key<Object>("android.sensor.forwardMatrix2", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SENSOR_INFO_ACTIVE_ARRAY_SIZE = new Key<android.graphics.Rect>("android.sensor.infoActiveArraySize", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SENSOR_INFO_ACTIVE_ARRAY_SIZE_MAXIMUM_RESOLUTION = new Key<android.graphics.Rect>("android.sensor.infoActiveArraySizeMaximumResolution", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size> SENSOR_INFO_BINNING_FACTOR = new Key<android.util.Size>("android.sensor.infoBinningFactor", android.util.Size.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_INFO_COLOR_FILTER_ARRANGEMENT = new Key<Integer>("android.sensor.infoColorFilterArrangement", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Long>> SENSOR_INFO_EXPOSURE_TIME_RANGE = new Key<android.util.Range<Long>>("android.sensor.infoExposureTimeRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> SENSOR_INFO_LENS_SHADING_APPLIED = new Key<Boolean>("android.sensor.infoLensShadingApplied", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_INFO_MAX_FRAME_DURATION = new Key<Long>("android.sensor.infoMaxFrameDuration", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.SizeF> SENSOR_INFO_PHYSICAL_SIZE = new Key<android.util.SizeF>("android.sensor.infoPhysicalSize", android.util.SizeF.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size> SENSOR_INFO_PIXEL_ARRAY_SIZE = new Key<android.util.Size>("android.sensor.infoPixelArraySize", android.util.Size.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size> SENSOR_INFO_PIXEL_ARRAY_SIZE_MAXIMUM_RESOLUTION = new Key<android.util.Size>("android.sensor.infoPixelArraySizeMaximumResolution", android.util.Size.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE = new Key<android.graphics.Rect>("android.sensor.infoPreCorrectionActiveArraySize", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE_MAXIMUM_RESOLUTION = new Key<android.graphics.Rect>("android.sensor.infoPreCorrectionActiveArraySizeMaximumResolution", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Integer>> SENSOR_INFO_SENSITIVITY_RANGE = new Key<android.util.Range<Integer>>("android.sensor.infoSensitivityRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_INFO_TIMESTAMP_SOURCE = new Key<Integer>("android.sensor.infoTimestampSource", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_INFO_WHITE_LEVEL = new Key<Integer>("android.sensor.infoWhiteLevel", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_MAX_ANALOG_SENSITIVITY = new Key<Integer>("android.sensor.maxAnalogSensitivity", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect[]> SENSOR_OPTICAL_BLACK_REGIONS = new Key<android.graphics.Rect[]>("android.sensor.opticalBlackRegions", android.graphics.Rect[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_ORIENTATION = new Key<Integer>("android.sensor.orientation", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_READOUT_TIMESTAMP = new Key<Integer>("android.sensor.readoutTimestamp", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_REFERENCE_ILLUMINANT1 = new Key<Integer>("android.sensor.referenceIlluminant1", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> SENSOR_REFERENCE_ILLUMINANT2 = new Key<Byte>("android.sensor.referenceIlluminant2", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> SHADING_AVAILABLE_MODES = new Key<int[]>("android.shading.availableModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES = new Key<int[]>("android.statistics.infoAvailableFaceDetectModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<boolean[]> STATISTICS_INFO_AVAILABLE_HOT_PIXEL_MAP_MODES = new Key<boolean[]>("android.statistics.infoAvailableHotPixelMapModes", boolean[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> STATISTICS_INFO_AVAILABLE_LENS_SHADING_MAP_MODES = new Key<int[]>("android.statistics.infoAvailableLensShadingMapModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> STATISTICS_INFO_AVAILABLE_OIS_DATA_MODES = new Key<int[]>("android.statistics.infoAvailableOisDataModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_INFO_MAX_FACE_COUNT = new Key<Integer>("android.statistics.infoMaxFaceCount", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SYNC_MAX_LATENCY = new Key<Integer>("android.sync.maxLatency", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> TONEMAP_AVAILABLE_TONE_MAP_MODES = new Key<int[]>("android.tonemap.availableToneMapModes", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> TONEMAP_MAX_CURVE_POINTS = new Key<Integer>("android.tonemap.maxCurvePoints", Integer.class);

    CameraCharacteristics() {}
    @SuppressWarnings("unchecked") public <T> T get(Key<T> key) { return key == null ? null : (T) lab$copy(lab$get(key.getName())); }
    <T> void lab$set(Key<T> key, T v) { lab$put(key, key.getName(), v); }
    List<CaptureRequest.Key<?>> lab$reqKeys = new ArrayList<CaptureRequest.Key<?>>();
    List<CaptureResult.Key<?>> lab$resKeys = new ArrayList<CaptureResult.Key<?>>();
    public List<CaptureRequest.Key<?>> getAvailableCaptureRequestKeys() { return Collections.unmodifiableList(lab$reqKeys); }
    public List<CaptureResult.Key<?>> getAvailableCaptureResultKeys() { return Collections.unmodifiableList(lab$resKeys); }
    public List<CaptureRequest.Key<?>> getAvailableSessionKeys() { return Collections.<CaptureRequest.Key<?>>emptyList(); }
    public List<CaptureRequest.Key<?>> getAvailablePhysicalCameraRequestKeys() { return null; }
    public List<CameraCharacteristics.Key<?>> getKeysNeedingPermission() { return Collections.<CameraCharacteristics.Key<?>>emptyList(); }
    public Set<String> getPhysicalCameraIds() { return new HashSet<String>(); }
}
