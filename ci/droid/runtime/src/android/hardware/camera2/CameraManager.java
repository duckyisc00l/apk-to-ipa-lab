package android.hardware.camera2;

import android.graphics.Rect;
import android.hardware.camera2.params.SessionConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SizeF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import lab.droid.Av;
import lab.droid.Droid;

/**
 * The phone's cameras for camera2 apps (and CameraX, which is built on it). Ids, sizes and abilities come from the
 * platform camera (iPhone: AVCaptureDevice; Simulator and Linux bench: a moving test pattern). The camera reports
 * itself as a LIMITED-level device: auto focus, exposure and white balance, zoom, torch, YUV frames and JPEG photos.
 */
public final class CameraManager {
    public abstract static class AvailabilityCallback {
        public AvailabilityCallback() {}
        public void onCameraAvailable(String cameraId) {}
        public void onCameraUnavailable(String cameraId) {}
        public void onCameraAccessPrioritiesChanged() {}
        public void onPhysicalCameraAvailable(String cameraId, String physicalCameraId) {}
        public void onPhysicalCameraUnavailable(String cameraId, String physicalCameraId) {}
    }
    public abstract static class TorchCallback {
        public TorchCallback() {}
        public void onTorchModeUnavailable(String cameraId) {}
        public void onTorchModeChanged(String cameraId, boolean enabled) {}
        public void onTorchStrengthLevelChanged(String cameraId, int newStrengthLevel) {}
    }

    private final Map<String, CameraCharacteristics> mChars = new HashMap<String, CameraCharacteristics>();
    private final List<AvailabilityCallback> mAvail = new ArrayList<AvailabilityCallback>();
    CameraManager() {}
    public static CameraManager lab$create() { return new CameraManager(); }

    static Av.CameraInfo[] infos() { Av.CameraInfo[] c = Droid.be.av().cameras(); return c == null ? new Av.CameraInfo[0] : c; }
    static Av.CameraInfo info(String id) { for (Av.CameraInfo i : infos()) if (i.id.equals(id)) return i; return null; }

    public String[] getCameraIdList() throws CameraAccessException {
        Av.CameraInfo[] c = infos(); String[] ids = new String[c.length];
        for (int i = 0; i < c.length; i++) ids[i] = c[i].id;
        return ids;
    }
    public Set<Set<String>> getConcurrentCameraIds() throws CameraAccessException { return new HashSet<Set<String>>(); }
    public boolean isConcurrentSessionConfigurationSupported(Map<String, SessionConfiguration> cfg) throws CameraAccessException { return false; }

    public void registerAvailabilityCallback(AvailabilityCallback cb, Handler handler) { register(cb, new LabCamera.Post(handler)); }
    public void registerAvailabilityCallback(Executor executor, AvailabilityCallback cb) { register(cb, new LabCamera.Post(executor)); }
    private void register(final AvailabilityCallback cb, LabCamera.Post post) {
        synchronized (mAvail) { if (mAvail.contains(cb)) return; mAvail.add(cb); }
        for (final Av.CameraInfo i : infos()) post.run(new Runnable() { public void run() { cb.onCameraAvailable(i.id); } });
    }
    public void unregisterAvailabilityCallback(AvailabilityCallback cb) { synchronized (mAvail) { mAvail.remove(cb); } }
    public void registerTorchCallback(final TorchCallback cb, Handler handler) { torch(cb, new LabCamera.Post(handler)); }
    public void registerTorchCallback(Executor executor, TorchCallback cb) { torch(cb, new LabCamera.Post(executor)); }
    private void torch(final TorchCallback cb, LabCamera.Post post) {
        for (final Av.CameraInfo i : infos()) post.run(new Runnable() { public void run() { if (i.flash) cb.onTorchModeChanged(i.id, false); else cb.onTorchModeUnavailable(i.id); } });
    }
    public void unregisterTorchCallback(TorchCallback cb) {}

    public synchronized CameraCharacteristics getCameraCharacteristics(String id) throws CameraAccessException {
        if (id == null) throw new IllegalArgumentException("cameraId was null");
        CameraCharacteristics c = mChars.get(id);
        if (c != null) return c;
        Av.CameraInfo i = info(id);
        if (i == null) throw new IllegalArgumentException("getCameraCharacteristics:" + id + ": unknown camera id");
        mChars.put(id, c = characteristics(i));
        return c;
    }

    public void openCamera(String id, CameraDevice.StateCallback cb, Handler handler) throws CameraAccessException { open(id, cb, new LabCamera.Post(handler)); }
    public void openCamera(String id, Executor executor, CameraDevice.StateCallback cb) throws CameraAccessException {
        if (executor == null) throw new IllegalArgumentException("executor was null");
        open(id, cb, new LabCamera.Post(executor));
    }
    private void open(String id, CameraDevice.StateCallback cb, LabCamera.Post post) throws CameraAccessException {
        if (id == null) throw new IllegalArgumentException("cameraId was null");
        if (cb == null) throw new IllegalArgumentException("callback was null");
        Av.CameraInfo i = info(id);
        if (i == null) throw new IllegalArgumentException("openCamera:" + id + ": unknown camera id");
        new LabCamera.Device(id, i, getCameraCharacteristics(id), cb, post).open();
    }

    /** torch without a session: opens the camera just for its light */
    public void setTorchMode(String id, final boolean enabled) throws CameraAccessException {
        Av.CameraInfo i = info(id);
        if (i == null) throw new IllegalArgumentException("setTorchMode: unknown camera id " + id);
        if (!i.flash) throw new CameraAccessException(CameraAccessException.CAMERA_ERROR, "This camera has no flash unit");
        LabCamera.torch(id, enabled);
    }
    public void turnOnTorchWithStrengthLevel(String id, int level) throws CameraAccessException { setTorchMode(id, true); }
    public int getTorchStrengthLevel(String id) throws CameraAccessException { return 1; }

    static CameraCharacteristics characteristics(Av.CameraInfo i) {
        CameraCharacteristics c = new CameraCharacteristics();
        int[] ph = i.photoSizes != null && i.photoSizes.length >= 2 ? i.photoSizes : i.sizes;
        int aw = ph[0], ah = ph[1];
        c.lab$set(CameraCharacteristics.LENS_FACING, i.front ? CameraMetadata.LENS_FACING_FRONT : CameraMetadata.LENS_FACING_BACK);
        c.lab$set(CameraCharacteristics.SENSOR_ORIENTATION, i.front ? 270 : i.orientation);
        c.lab$set(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL, CameraMetadata.INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED);
        c.lab$set(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES, new int[] { CameraMetadata.REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE });
        c.lab$set(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP, new StreamConfigurationMap(i.sizes, ph));
        c.lab$set(CameraCharacteristics.FLASH_INFO_AVAILABLE, i.flash);
        c.lab$set(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES, i.front ? new int[] { CameraMetadata.CONTROL_AF_MODE_OFF }
                : new int[] { CameraMetadata.CONTROL_AF_MODE_OFF, CameraMetadata.CONTROL_AF_MODE_AUTO, CameraMetadata.CONTROL_AF_MODE_CONTINUOUS_VIDEO, CameraMetadata.CONTROL_AF_MODE_CONTINUOUS_PICTURE });
        c.lab$set(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES, i.flash ? new int[] { CameraMetadata.CONTROL_AE_MODE_ON, CameraMetadata.CONTROL_AE_MODE_ON_AUTO_FLASH, CameraMetadata.CONTROL_AE_MODE_ON_ALWAYS_FLASH }
                : new int[] { CameraMetadata.CONTROL_AE_MODE_ON });
        c.lab$set(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES, new int[] { CameraMetadata.CONTROL_AWB_MODE_AUTO });
        c.lab$set(CameraCharacteristics.CONTROL_AVAILABLE_MODES, new int[] { CameraMetadata.CONTROL_MODE_AUTO });
        c.lab$set(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES, new int[] { CameraMetadata.CONTROL_AE_ANTIBANDING_MODE_AUTO });
        @SuppressWarnings("unchecked") Range<Integer>[] fps = new Range[] { new Range<Integer>(15, 30), new Range<Integer>(30, 30) };
        c.lab$set(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES, fps);
        c.lab$set(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE, new Range<Integer>(0, 0));
        c.lab$set(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP, new Rational(1, 3));
        c.lab$set(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE, false);
        c.lab$set(CameraCharacteristics.CONTROL_AWB_LOCK_AVAILABLE, false);
        c.lab$set(CameraCharacteristics.CONTROL_MAX_REGIONS_AF, i.front ? 0 : 1);
        c.lab$set(CameraCharacteristics.CONTROL_MAX_REGIONS_AE, 0);
        c.lab$set(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB, 0);
        c.lab$set(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES, new int[] { CameraMetadata.CONTROL_SCENE_MODE_DISABLED });
        c.lab$set(CameraCharacteristics.CONTROL_AVAILABLE_EFFECTS, new int[] { CameraMetadata.CONTROL_EFFECT_MODE_OFF });
        c.lab$set(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, new int[] { CameraMetadata.CONTROL_VIDEO_STABILIZATION_MODE_OFF });
        c.lab$set(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION, new int[] { CameraMetadata.LENS_OPTICAL_STABILIZATION_MODE_OFF });
        float zoom = Math.max(1, i.maxZoom);
        c.lab$set(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM, zoom);
        c.lab$set(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE, new Range<Float>(1f, zoom));
        c.lab$set(CameraCharacteristics.SCALER_CROPPING_TYPE, CameraMetadata.SCALER_CROPPING_TYPE_CENTER_ONLY);
        c.lab$set(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE, new Rect(0, 0, aw, ah));
        c.lab$set(CameraCharacteristics.SENSOR_INFO_PRE_CORRECTION_ACTIVE_ARRAY_SIZE, new Rect(0, 0, aw, ah));
        c.lab$set(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE, new Size(aw, ah));
        c.lab$set(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE, new SizeF(5.6f, 5.6f * ah / aw));
        c.lab$set(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE, CameraMetadata.SENSOR_INFO_TIMESTAMP_SOURCE_UNKNOWN);
        c.lab$set(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS, new float[] { i.focalLength });
        c.lab$set(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES, new float[] { 1.8f });
        c.lab$set(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE, i.front ? 0f : 10f);
        c.lab$set(CameraCharacteristics.LENS_INFO_HYPERFOCAL_DISTANCE, i.front ? 0f : 0.2f);
        c.lab$set(CameraCharacteristics.LENS_INFO_FOCUS_DISTANCE_CALIBRATION, CameraMetadata.LENS_INFO_FOCUS_DISTANCE_CALIBRATION_APPROXIMATE);
        c.lab$set(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES, new int[] { 0, 1 });
        c.lab$set(CameraCharacteristics.EDGE_AVAILABLE_EDGE_MODES, new int[] { 0, 1 });
        c.lab$set(CameraCharacteristics.COLOR_CORRECTION_AVAILABLE_ABERRATION_MODES, new int[] { 0, 1 });
        c.lab$set(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES, new int[] { CameraMetadata.STATISTICS_FACE_DETECT_MODE_OFF });
        c.lab$set(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT, 0);
        c.lab$set(CameraCharacteristics.JPEG_AVAILABLE_THUMBNAIL_SIZES, new Size[] { new Size(0, 0), new Size(320, 240) });
        c.lab$set(CameraCharacteristics.REQUEST_PARTIAL_RESULT_COUNT, 1);
        c.lab$set(CameraCharacteristics.REQUEST_PIPELINE_MAX_DEPTH, (byte) 4);
        c.lab$set(CameraCharacteristics.REQUEST_MAX_NUM_OUTPUT_PROC, 3);
        c.lab$set(CameraCharacteristics.REQUEST_MAX_NUM_OUTPUT_PROC_STALLING, 1);
        c.lab$set(CameraCharacteristics.REQUEST_MAX_NUM_OUTPUT_RAW, 0);
        c.lab$set(CameraCharacteristics.REQUEST_MAX_NUM_INPUT_STREAMS, 0);
        c.lab$set(CameraCharacteristics.SYNC_MAX_LATENCY, CameraMetadata.SYNC_MAX_LATENCY_UNKNOWN);
        c.lab$set(CameraCharacteristics.SCALER_AVAILABLE_ROTATE_AND_CROP_MODES, new int[] { CameraMetadata.SCALER_ROTATE_AND_CROP_NONE });
        c.lab$set(CameraCharacteristics.DISTORTION_CORRECTION_AVAILABLE_MODES, new int[] { 0 });
        for (CaptureRequest.Key<?> k : new CaptureRequest.Key<?>[] { CaptureRequest.CONTROL_MODE, CaptureRequest.CONTROL_AF_MODE, CaptureRequest.CONTROL_AF_TRIGGER,
                CaptureRequest.CONTROL_AF_REGIONS, CaptureRequest.CONTROL_AE_MODE, CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE,
                CaptureRequest.CONTROL_AWB_MODE, CaptureRequest.CONTROL_ZOOM_RATIO, CaptureRequest.SCALER_CROP_REGION, CaptureRequest.FLASH_MODE, CaptureRequest.JPEG_ORIENTATION,
                CaptureRequest.JPEG_QUALITY, CaptureRequest.CONTROL_CAPTURE_INTENT })
            c.lab$reqKeys.add(k);
        for (CaptureResult.Key<?> k : new CaptureResult.Key<?>[] { CaptureResult.CONTROL_AF_STATE, CaptureResult.CONTROL_AE_STATE, CaptureResult.CONTROL_AWB_STATE,
                CaptureResult.FLASH_STATE, CaptureResult.SENSOR_TIMESTAMP, CaptureResult.LENS_STATE, CaptureResult.CONTROL_AF_MODE, CaptureResult.CONTROL_AE_MODE, CaptureResult.CONTROL_ZOOM_RATIO })
            c.lab$resKeys.add(k);
        return c;
    }
}
