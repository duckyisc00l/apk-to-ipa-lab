package android.hardware.camera2;

public class CameraAccessException extends android.util.AndroidException {
    public static final int CAMERA_IN_USE = 4, MAX_CAMERAS_IN_USE = 5, CAMERA_DISABLED = 1, CAMERA_DISCONNECTED = 2, CAMERA_ERROR = 3;
    private final int mReason;
    public CameraAccessException(int problem) { this(problem, "camera error " + problem); }
    public CameraAccessException(int problem, String message) { super(message); mReason = problem; }
    public CameraAccessException(int problem, String message, Throwable cause) { super(message, cause); mReason = problem; }
    public CameraAccessException(int problem, Throwable cause) { super("camera error " + problem, cause); mReason = problem; }
    public final int getReason() { return mReason; }
}
