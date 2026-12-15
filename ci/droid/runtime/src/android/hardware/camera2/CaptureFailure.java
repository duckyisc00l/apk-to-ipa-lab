package android.hardware.camera2;

public class CaptureFailure {
    public static final int REASON_ERROR = 0, REASON_FLUSHED = 1;
    final CaptureRequest mRequest; final long mFrame; final int mReason, mSeq;
    CaptureFailure(CaptureRequest r, long frame, int reason, int seq) { mRequest = r; mFrame = frame; mReason = reason; mSeq = seq; }
    public CaptureRequest getRequest() { return mRequest; }
    public long getFrameNumber() { return mFrame; }
    public int getReason() { return mReason; }
    public boolean wasImageCaptured() { return false; }
    public int getSequenceId() { return mSeq; }
    public String getPhysicalCameraId() { return null; }
}
