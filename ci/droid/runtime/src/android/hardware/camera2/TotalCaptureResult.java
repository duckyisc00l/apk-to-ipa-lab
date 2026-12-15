package android.hardware.camera2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TotalCaptureResult extends CaptureResult {
    TotalCaptureResult() {}
    public List<CaptureResult> getPartialResults() { return new ArrayList<CaptureResult>(); }
    public Map<String, CaptureResult> getPhysicalCameraResults() { return new HashMap<String, CaptureResult>(); }
    public Map<String, TotalCaptureResult> getPhysicalCameraTotalResults() { return new HashMap<String, TotalCaptureResult>(); }
}
