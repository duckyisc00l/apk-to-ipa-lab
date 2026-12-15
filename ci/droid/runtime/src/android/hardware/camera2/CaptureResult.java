package android.hardware.camera2;

import java.util.Map;

/** What the camera did for a request: the request's settings echoed, plus focus, exposure and timing states. */
public class CaptureResult extends CameraMetadata<CaptureResult.Key<?>> {
    public static final class Key<T> {
        private final String mName; private final Class<T> mType;
        public Key(String name, Class<T> type) { if (name == null) throw new NullPointerException("name"); mName = name; mType = type; }
        public String getName() { return mName; }
        public Class<T> lab$type() { return mType; }
        public int hashCode() { return mName.hashCode(); }
        public boolean equals(Object o) { return o instanceof Key && ((Key<?>) o).mName.equals(mName); }
        public String toString() { return "CaptureResult.Key(" + mName + ")"; }
    }
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> BLACK_LEVEL_LOCK = new Key<Boolean>("android.black.levelLock", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> COLOR_CORRECTION_ABERRATION_MODE = new Key<Integer>("android.color.correctionAberrationMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> COLOR_CORRECTION_GAINS = new Key<Object>("android.color.correctionGains", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> COLOR_CORRECTION_MODE = new Key<Integer>("android.color.correctionMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> COLOR_CORRECTION_TRANSFORM = new Key<Object>("android.color.correctionTransform", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AE_ANTIBANDING_MODE = new Key<Integer>("android.control.aeAntibandingMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AE_EXPOSURE_COMPENSATION = new Key<Integer>("android.control.aeExposureCompensation", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_AE_LOCK = new Key<Boolean>("android.control.aeLock", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AE_MODE = new Key<Integer>("android.control.aeMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AE_PRECAPTURE_TRIGGER = new Key<Integer>("android.control.aePrecaptureTrigger", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.MeteringRectangle[]> CONTROL_AE_REGIONS = new Key<android.hardware.camera2.params.MeteringRectangle[]>("android.control.aeRegions", android.hardware.camera2.params.MeteringRectangle[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AE_STATE = new Key<Integer>("android.control.aeState", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Integer>> CONTROL_AE_TARGET_FPS_RANGE = new Key<android.util.Range<Integer>>("android.control.aeTargetFpsRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AF_MODE = new Key<Integer>("android.control.afMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.MeteringRectangle[]> CONTROL_AF_REGIONS = new Key<android.hardware.camera2.params.MeteringRectangle[]>("android.control.afRegions", android.hardware.camera2.params.MeteringRectangle[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AF_SCENE_CHANGE = new Key<Integer>("android.control.afSceneChange", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AF_STATE = new Key<Integer>("android.control.afState", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AF_TRIGGER = new Key<Integer>("android.control.afTrigger", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AUTOFRAMING = new Key<Integer>("android.control.autoframing", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AUTOFRAMING_STATE = new Key<Integer>("android.control.autoframingState", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_AWB_LOCK = new Key<Boolean>("android.control.awbLock", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AWB_MODE = new Key<Integer>("android.control.awbMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.MeteringRectangle[]> CONTROL_AWB_REGIONS = new Key<android.hardware.camera2.params.MeteringRectangle[]>("android.control.awbRegions", android.hardware.camera2.params.MeteringRectangle[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AWB_STATE = new Key<Integer>("android.control.awbState", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_CAPTURE_INTENT = new Key<Integer>("android.control.captureIntent", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_EFFECT_MODE = new Key<Integer>("android.control.effectMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_ENABLE_ZSL = new Key<Boolean>("android.control.enableZsl", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_EXTENDED_SCENE_MODE = new Key<Integer>("android.control.extendedSceneMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_MODE = new Key<Integer>("android.control.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_POST_RAW_SENSITIVITY_BOOST = new Key<Integer>("android.control.postRawSensitivityBoost", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_SCENE_MODE = new Key<Integer>("android.control.sceneMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_SETTINGS_OVERRIDE = new Key<Integer>("android.control.settingsOverride", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_VIDEO_STABILIZATION_MODE = new Key<Integer>("android.control.videoStabilizationMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> CONTROL_ZOOM_RATIO = new Key<Float>("android.control.zoomRatio", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> DISTORTION_CORRECTION_MODE = new Key<Integer>("android.distortion.correctionMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> EDGE_MODE = new Key<Integer>("android.edge.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> EXTENSION_CURRENT_TYPE = new Key<Integer>("android.extension.currentType", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> EXTENSION_STRENGTH = new Key<Integer>("android.extension.strength", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> FLASH_MODE = new Key<Integer>("android.flash.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> FLASH_STATE = new Key<Integer>("android.flash.state", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> HOT_PIXEL_MODE = new Key<Integer>("android.hot.pixelMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> JPEG_GPS_LOCATION = new Key<Object>("android.jpeg.gpsLocation", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> JPEG_ORIENTATION = new Key<Integer>("android.jpeg.orientation", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> JPEG_QUALITY = new Key<Byte>("android.jpeg.quality", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> JPEG_THUMBNAIL_QUALITY = new Key<Byte>("android.jpeg.thumbnailQuality", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size> JPEG_THUMBNAIL_SIZE = new Key<android.util.Size>("android.jpeg.thumbnailSize", android.util.Size.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_APERTURE = new Key<Float>("android.lens.aperture", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_DISTORTION = new Key<float[]>("android.lens.distortion", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_FILTER_DENSITY = new Key<Float>("android.lens.filterDensity", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_FOCAL_LENGTH = new Key<Float>("android.lens.focalLength", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_FOCUS_DISTANCE = new Key<Float>("android.lens.focusDistance", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> LENS_FOCUS_RANGE = new Key<Object>("android.lens.focusRange", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_INTRINSIC_CALIBRATION = new Key<float[]>("android.lens.intrinsicCalibration", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LENS_OPTICAL_STABILIZATION_MODE = new Key<Integer>("android.lens.opticalStabilizationMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_POSE_ROTATION = new Key<float[]>("android.lens.poseRotation", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_POSE_TRANSLATION = new Key<float[]>("android.lens.poseTranslation", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> LENS_RADIAL_DISTORTION = new Key<float[]>("android.lens.radialDistortion", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LENS_STATE = new Key<Integer>("android.lens.state", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<String> LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID = new Key<String>("android.logical.multiCameraActivePhysicalId", String.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> NOISE_REDUCTION_MODE = new Key<Integer>("android.noise.reductionMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> REPROCESS_EFFECTIVE_EXPOSURE_FACTOR = new Key<Float>("android.reprocess.effectiveExposureFactor", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> REQUEST_PIPELINE_DEPTH = new Key<Byte>("android.request.pipelineDepth", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SCALER_CROP_REGION = new Key<android.graphics.Rect>("android.scaler.cropRegion", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SCALER_RAW_CROP_REGION = new Key<android.graphics.Rect>("android.scaler.rawCropRegion", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SCALER_ROTATE_AND_CROP = new Key<Integer>("android.scaler.rotateAndCrop", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<float[]> SENSOR_DYNAMIC_BLACK_LEVEL = new Key<float[]>("android.sensor.dynamicBlackLevel", float[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_DYNAMIC_WHITE_LEVEL = new Key<Integer>("android.sensor.dynamicWhiteLevel", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_EXPOSURE_TIME = new Key<Long>("android.sensor.exposureTime", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_FRAME_DURATION = new Key<Long>("android.sensor.frameDuration", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> SENSOR_GREEN_SPLIT = new Key<Float>("android.sensor.greenSplit", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Rational[]> SENSOR_NEUTRAL_COLOR_POINT = new Key<android.util.Rational[]>("android.sensor.neutralColorPoint", android.util.Rational[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> SENSOR_NOISE_PROFILE = new Key<Object>("android.sensor.noiseProfile", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_PIXEL_MODE = new Key<Integer>("android.sensor.pixelMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> SENSOR_RAW_BINNING_FACTOR_USED = new Key<Boolean>("android.sensor.rawBinningFactorUsed", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_ROLLING_SHUTTER_SKEW = new Key<Long>("android.sensor.rollingShutterSkew", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_SENSITIVITY = new Key<Integer>("android.sensor.sensitivity", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> SENSOR_TEST_PATTERN_DATA = new Key<int[]>("android.sensor.testPatternData", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_TEST_PATTERN_MODE = new Key<Integer>("android.sensor.testPatternMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_TIMESTAMP = new Key<Long>("android.sensor.timestamp", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SHADING_MODE = new Key<Integer>("android.shading.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> STATISTICS_FACES = new Key<Object>("android.statistics.faces", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_FACE_DETECT_MODE = new Key<Integer>("android.statistics.faceDetectMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> STATISTICS_HOT_PIXEL_MAP = new Key<Object>("android.statistics.hotPixelMap", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> STATISTICS_HOT_PIXEL_MAP_MODE = new Key<Boolean>("android.statistics.hotPixelMapMode", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> STATISTICS_LENS_SHADING_CORRECTION_MAP = new Key<Object>("android.statistics.lensShadingCorrectionMap", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_LENS_SHADING_MAP_MODE = new Key<Integer>("android.statistics.lensShadingMapMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_OIS_DATA_MODE = new Key<Integer>("android.statistics.oisDataMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> STATISTICS_OIS_SAMPLES = new Key<Object>("android.statistics.oisSamples", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_SCENE_FLICKER = new Key<Integer>("android.statistics.sceneFlicker", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> TONEMAP_CURVE = new Key<Object>("android.tonemap.curve", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> TONEMAP_GAMMA = new Key<Float>("android.tonemap.gamma", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> TONEMAP_MODE = new Key<Integer>("android.tonemap.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> TONEMAP_PRESET_CURVE = new Key<Integer>("android.tonemap.presetCurve", Integer.class);

    CaptureRequest mRequest; long mFrame; int mSeq; String mCamera;
    CaptureResult() {}
    public String getCameraId() { return mCamera; }
    @SuppressWarnings("unchecked") public <T> T get(Key<T> key) { return key == null ? null : (T) lab$copy(lab$get(key.getName())); }
    public CaptureRequest getRequest() { return mRequest; }
    public long getFrameNumber() { return mFrame; }
    public int getSequenceId() { return mSeq; }
    <T> void lab$set(Key<T> key, T v) { lab$put(key, key.getName(), v); }
    /** the request's settings, under the result's keys of the same names */
    void lab$echo(CaptureRequest r) {
        for (Map.Entry<String, Object> e : r.lab$values.entrySet()) lab$put(new Key<Object>(e.getKey(), Object.class), e.getKey(), e.getValue());
    }
}
