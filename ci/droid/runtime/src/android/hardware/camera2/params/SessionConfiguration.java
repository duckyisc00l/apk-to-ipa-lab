package android.hardware.camera2.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

public final class SessionConfiguration implements android.os.Parcelable {
    public static final int SESSION_REGULAR = 0, SESSION_HIGH_SPEED = 1;
    public static final android.os.Parcelable.Creator<SessionConfiguration> CREATOR = new android.os.Parcelable.Creator<SessionConfiguration>() {
        public SessionConfiguration createFromParcel(android.os.Parcel p) { return null; }
        public SessionConfiguration[] newArray(int n) { return new SessionConfiguration[n]; }
    };
    private final int mType; private final List<OutputConfiguration> mOutputs; private final Executor mExecutor; private final CameraCaptureSession.StateCallback mCb;
    private CaptureRequest mParams;
    public SessionConfiguration(int sessionType, List<OutputConfiguration> outputs, Executor executor, CameraCaptureSession.StateCallback cb) { mType = sessionType; mOutputs = outputs; mExecutor = executor; mCb = cb; }
    public int getSessionType() { return mType; }
    public List<OutputConfiguration> getOutputConfigurations() { return mOutputs; }
    public CameraCaptureSession.StateCallback getStateCallback() { return mCb; }
    public Executor getExecutor() { return mExecutor; }
    public void setSessionParameters(CaptureRequest params) { mParams = params; }
    public CaptureRequest getSessionParameters() { return mParams; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel dest, int flags) {}
}
