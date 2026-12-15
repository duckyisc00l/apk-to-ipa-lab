package android.hardware.camera2.params;

import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** One output of a capture session: a surface, or (CameraX's deferred preview) a size whose surface comes later. */
public final class OutputConfiguration implements android.os.Parcelable {
    public static final int SURFACE_GROUP_ID_NONE = -1, MIRROR_MODE_AUTO = 0, MIRROR_MODE_NONE = 1, MIRROR_MODE_H = 2, MIRROR_MODE_V = 3,
            TIMESTAMP_BASE_DEFAULT = 0, TIMESTAMP_BASE_SENSOR = 1, TIMESTAMP_BASE_MONOTONIC = 2, TIMESTAMP_BASE_REALTIME = 3, TIMESTAMP_BASE_CHOREOGRAPHER_SYNCED = 4;
    public static final android.os.Parcelable.Creator<OutputConfiguration> CREATOR = new android.os.Parcelable.Creator<OutputConfiguration>() {
        public OutputConfiguration createFromParcel(android.os.Parcel p) { return null; }
        public OutputConfiguration[] newArray(int n) { return new OutputConfiguration[n]; }
    };
    private final List<Surface> mSurfaces = new ArrayList<Surface>();
    private final int mGroup; private Size mSize; private boolean mShared;
    private long mRange = 1, mUseCase; private int mTimestampBase, mMirror; private boolean mReadout; private String mPhysical;
    public OutputConfiguration(Surface surface) { this(SURFACE_GROUP_ID_NONE, surface); }
    public OutputConfiguration(int surfaceGroupId, Surface surface) { if (surface == null) throw new IllegalArgumentException("Surface must not be null"); mGroup = surfaceGroupId; mSurfaces.add(surface); }
    public <T> OutputConfiguration(Size surfaceSize, Class<T> klass) { mGroup = SURFACE_GROUP_ID_NONE; mSize = surfaceSize; }
    public void setDynamicRangeProfile(long profile) { mRange = profile; }
    public long getDynamicRangeProfile() { return mRange; }
    public void enableSurfaceSharing() { mShared = true; }
    public void setPhysicalCameraId(String id) { mPhysical = id; }
    public void addSensorPixelModeUsed(int mode) {}
    public void removeSensorPixelModeUsed(int mode) {}
    public void addSurface(Surface surface) { if (surface == null) throw new IllegalArgumentException("Surface must not be null"); if (!mSurfaces.contains(surface)) mSurfaces.add(surface); }
    public void removeSurface(Surface surface) { mSurfaces.remove(surface); }
    public void setStreamUseCase(long u) { mUseCase = u; }
    public long getStreamUseCase() { return mUseCase; }
    public void setTimestampBase(int b) { mTimestampBase = b; }
    public int getTimestampBase() { return mTimestampBase; }
    public void setMirrorMode(int m) { mMirror = m; }
    public int getMirrorMode() { return mMirror; }
    public void setReadoutTimestampEnabled(boolean on) { mReadout = on; }
    public boolean isReadoutTimestampEnabled() { return mReadout; }
    public int getMaxSharedSurfaceCount() { return 4; }
    public Surface getSurface() { return mSurfaces.isEmpty() ? null : mSurfaces.get(0); }
    public List<Surface> getSurfaces() { return Collections.unmodifiableList(new ArrayList<Surface>(mSurfaces)); }
    public int getSurfaceGroupId() { return mGroup; }
    public Size lab$size() { return mSize; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel dest, int flags) {}
}
