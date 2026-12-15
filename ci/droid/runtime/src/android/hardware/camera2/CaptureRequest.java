package android.hardware.camera2;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** One set of camera settings and the surfaces its frames go to. */
public final class CaptureRequest extends CameraMetadata<CaptureRequest.Key<?>> implements android.os.Parcelable {
    public static final class Key<T> {
        private final String mName; private final Class<T> mType;
        public Key(String name, Class<T> type) { if (name == null) throw new NullPointerException("name"); mName = name; mType = type; }
        public String getName() { return mName; }
        public Class<T> lab$type() { return mType; }
        public int hashCode() { return mName.hashCode(); }
        public boolean equals(Object o) { return o instanceof Key && ((Key<?>) o).mName.equals(mName); }
        public String toString() { return "CaptureRequest.Key(" + mName + ")"; }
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
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Range<Integer>> CONTROL_AE_TARGET_FPS_RANGE = new Key<android.util.Range<Integer>>("android.control.aeTargetFpsRange", (Class) android.util.Range.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AF_MODE = new Key<Integer>("android.control.afMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.MeteringRectangle[]> CONTROL_AF_REGIONS = new Key<android.hardware.camera2.params.MeteringRectangle[]>("android.control.afRegions", android.hardware.camera2.params.MeteringRectangle[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AF_TRIGGER = new Key<Integer>("android.control.afTrigger", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AUTOFRAMING = new Key<Integer>("android.control.autoframing", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> CONTROL_AWB_LOCK = new Key<Boolean>("android.control.awbLock", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> CONTROL_AWB_MODE = new Key<Integer>("android.control.awbMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.hardware.camera2.params.MeteringRectangle[]> CONTROL_AWB_REGIONS = new Key<android.hardware.camera2.params.MeteringRectangle[]>("android.control.awbRegions", android.hardware.camera2.params.MeteringRectangle[].class);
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
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> EXTENSION_STRENGTH = new Key<Integer>("android.extension.strength", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> FLASH_MODE = new Key<Integer>("android.flash.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> HOT_PIXEL_MODE = new Key<Integer>("android.hot.pixelMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> JPEG_GPS_LOCATION = new Key<Object>("android.jpeg.gpsLocation", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> JPEG_ORIENTATION = new Key<Integer>("android.jpeg.orientation", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> JPEG_QUALITY = new Key<Byte>("android.jpeg.quality", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Byte> JPEG_THUMBNAIL_QUALITY = new Key<Byte>("android.jpeg.thumbnailQuality", Byte.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.util.Size> JPEG_THUMBNAIL_SIZE = new Key<android.util.Size>("android.jpeg.thumbnailSize", android.util.Size.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_APERTURE = new Key<Float>("android.lens.aperture", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_FILTER_DENSITY = new Key<Float>("android.lens.filterDensity", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_FOCAL_LENGTH = new Key<Float>("android.lens.focalLength", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> LENS_FOCUS_DISTANCE = new Key<Float>("android.lens.focusDistance", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> LENS_OPTICAL_STABILIZATION_MODE = new Key<Integer>("android.lens.opticalStabilizationMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> NOISE_REDUCTION_MODE = new Key<Integer>("android.noise.reductionMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> REPROCESS_EFFECTIVE_EXPOSURE_FACTOR = new Key<Float>("android.reprocess.effectiveExposureFactor", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<android.graphics.Rect> SCALER_CROP_REGION = new Key<android.graphics.Rect>("android.scaler.cropRegion", android.graphics.Rect.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SCALER_ROTATE_AND_CROP = new Key<Integer>("android.scaler.rotateAndCrop", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_EXPOSURE_TIME = new Key<Long>("android.sensor.exposureTime", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Long> SENSOR_FRAME_DURATION = new Key<Long>("android.sensor.frameDuration", Long.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_PIXEL_MODE = new Key<Integer>("android.sensor.pixelMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_SENSITIVITY = new Key<Integer>("android.sensor.sensitivity", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<int[]> SENSOR_TEST_PATTERN_DATA = new Key<int[]>("android.sensor.testPatternData", int[].class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SENSOR_TEST_PATTERN_MODE = new Key<Integer>("android.sensor.testPatternMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> SHADING_MODE = new Key<Integer>("android.shading.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_FACE_DETECT_MODE = new Key<Integer>("android.statistics.faceDetectMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Boolean> STATISTICS_HOT_PIXEL_MAP_MODE = new Key<Boolean>("android.statistics.hotPixelMapMode", Boolean.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_LENS_SHADING_MAP_MODE = new Key<Integer>("android.statistics.lensShadingMapMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> STATISTICS_OIS_DATA_MODE = new Key<Integer>("android.statistics.oisDataMode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Object> TONEMAP_CURVE = new Key<Object>("android.tonemap.curve", Object.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Float> TONEMAP_GAMMA = new Key<Float>("android.tonemap.gamma", Float.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> TONEMAP_MODE = new Key<Integer>("android.tonemap.mode", Integer.class);
    @SuppressWarnings({"unchecked", "rawtypes"}) public static final Key<Integer> TONEMAP_PRESET_CURVE = new Key<Integer>("android.tonemap.presetCurve", Integer.class);
    public static final android.os.Parcelable.Creator<CaptureRequest> CREATOR = new android.os.Parcelable.Creator<CaptureRequest>() {
        public CaptureRequest createFromParcel(android.os.Parcel p) { return new CaptureRequest(); }
        public CaptureRequest[] newArray(int n) { return new CaptureRequest[n]; }
    };

    final List<Surface> lab$targets = new ArrayList<Surface>();
    Object mTag; int lab$template;
    CaptureRequest() {}
    @SuppressWarnings("unchecked") public <T> T get(Key<T> key) { return key == null ? null : (T) lab$copy(lab$get(key.getName())); }
    public Object getTag() { return mTag; }
    public boolean isReprocess() { return false; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel dest, int flags) {}
    /** the surfaces this request sends frames to */
    public List<Surface> lab$targets() { return Collections.unmodifiableList(lab$targets); }
    @SuppressWarnings("unchecked") <T> T lab$value(String name, T dflt) { Object v = lab$get(name); return v == null ? dflt : (T) v; }

    public static final class Builder {
        private final CaptureRequest r = new CaptureRequest();
        Builder(int template) { r.lab$template = template; }
        Builder(CaptureRequest from) {
            r.lab$template = from.lab$template; r.mTag = from.mTag; r.lab$targets.addAll(from.lab$targets);
            r.lab$values.putAll(from.lab$values); r.lab$keys.addAll(from.lab$keys);
        }
        public void addTarget(Surface s) { if (s == null) throw new IllegalArgumentException("Surface may not be null"); if (!r.lab$targets.contains(s)) r.lab$targets.add(s); }
        public void removeTarget(Surface s) { r.lab$targets.remove(s); }
        public <T> void set(Key<T> key, T value) { if (key != null) r.lab$put(key, key.getName(), value); }
        @SuppressWarnings("unchecked") public <T> T get(Key<T> key) { return key == null ? null : (T) r.lab$get(key.getName()); }
        public <T> Builder setPhysicalCameraKey(Key<T> key, T value, String physicalCameraId) { set(key, value); return this; }
        public <T> T getPhysicalCameraKey(Key<T> key, String physicalCameraId) { return get(key); }
        public void setTag(Object tag) { r.mTag = tag; }
        public CaptureRequest build() {
            CaptureRequest c = new CaptureRequest();
            c.lab$template = r.lab$template; c.mTag = r.mTag; c.lab$targets.addAll(r.lab$targets);
            c.lab$values.putAll(r.lab$values); c.lab$keys.addAll(r.lab$keys);
            return c;
        }
    }
}
