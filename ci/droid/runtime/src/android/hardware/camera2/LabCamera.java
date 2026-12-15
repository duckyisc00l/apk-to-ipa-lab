package android.hardware.camera2;

import android.graphics.Rect;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import lab.droid.Av;
import lab.droid.Droid;

/**
 * camera2 on the platform camera (lab.droid.Av.Camera). A session starts the camera with its preview surfaces (shown by
 * the platform's own preview layer) and gets every camera frame: each frame copies into the ImageReaders the current
 * request targets and gives the app its onCaptureStarted / onCaptureCompleted, with auto focus, exposure and white
 * balance reported as apps expect (a focus trigger locks focus, an exposure precapture runs for a few frames). Still
 * captures to a JPEG ImageReader take a real photo. Zoom and torch follow the request.
 */
final class LabCamera {
    private LabCamera() {}

    /** where callbacks run: the app's Handler (or this thread's looper, else the main one), or its Executor */
    static final class Post {
        final Handler h; final Executor e;
        Post(Handler handler) { e = null; h = handler != null ? handler : new Handler(Looper.myLooper()); }
        Post(Executor executor) { e = executor; h = null; }
        void run(Runnable r) { if (e != null) e.execute(r); else h.post(r); }
    }

    static Device sOpen;   // one camera open at a time, as on most phones: opening another disconnects it

    static void torch(final String id, final boolean on) {
        Device d = sOpen;
        if (d != null && d.mCam != null) { d.mCam.setTorch(on); return; }
        Droid.missing("CameraManager.setTorchMode without an open camera");
    }

    static final class Device extends CameraDevice {
        final String mId; final Av.CameraInfo mInfo; final CameraCharacteristics mChars; final StateCallback mCb; final Post mPost;
        volatile Av.Camera mCam; Session mSession; volatile boolean mClosed, mOpened;
        Device(String id, Av.CameraInfo info, CameraCharacteristics chars, StateCallback cb, Post post) { mId = id; mInfo = info; mChars = chars; mCb = cb; mPost = post; }

        void open() {
            final Device old = sOpen;
            if (old != null && !old.mClosed) {
                old.shut();
                old.mPost.run(new Runnable() { public void run() { old.mCb.onDisconnected(old); } });
            }
            sOpen = this;
            mCam = Droid.be.av().openCamera(mId, new Runnable() { public void run() {
                if (mClosed) return;
                mOpened = true;
                Droid.log("camera2: camera " + mId + (mInfo.testPattern ? " (test pattern)" : "") + " opened");
                mPost.run(new Runnable() { public void run() { if (!mClosed) mCb.onOpened(Device.this); } });
            } }, new Av.Failure() { public void failed(final String why) {
                Droid.log("camera2: camera " + mId + " failed to open: " + why);
                final int err = why != null && (why.contains("ermission") || why.contains("enied") || why.contains("uthoriz")) ? StateCallback.ERROR_CAMERA_DISABLED : StateCallback.ERROR_CAMERA_DEVICE;
                shut();
                mPost.run(new Runnable() { public void run() { mCb.onError(Device.this, err); } });
            } });
            if (mCam == null) Droid.log("camera2: no camera " + mId);
        }
        private void shut() {
            mClosed = true;
            Session s = mSession; mSession = null;
            if (s != null) s.closeQuietly(true);
            Av.Camera c = mCam; mCam = null;
            if (c != null) try { c.close(); } catch (Throwable t) { Droid.log("camera2: close: " + t); }
            if (sOpen == this) sOpen = null;
        }

        public String getId() { return mId; }
        public void close() {
            if (mClosed) return;
            shut();
            mPost.run(new Runnable() { public void run() { mCb.onClosed(Device.this); } });
        }
        private void check() throws CameraAccessException { if (mClosed) throw new IllegalStateException("CameraDevice was already closed"); }

        public CaptureRequest.Builder createCaptureRequest(int template) throws CameraAccessException {
            check();
            if (template < TEMPLATE_PREVIEW || template > TEMPLATE_MANUAL) throw new IllegalArgumentException("Unknown template " + template);
            CaptureRequest.Builder b = new CaptureRequest.Builder(template);
            boolean video = template == TEMPLATE_RECORD || template == TEMPLATE_VIDEO_SNAPSHOT;
            b.set(CaptureRequest.CONTROL_CAPTURE_INTENT, template);
            b.set(CaptureRequest.CONTROL_MODE, CameraMetadata.CONTROL_MODE_AUTO);
            b.set(CaptureRequest.CONTROL_AF_MODE, mInfo.front ? CameraMetadata.CONTROL_AF_MODE_OFF : video ? CameraMetadata.CONTROL_AF_MODE_CONTINUOUS_VIDEO : CameraMetadata.CONTROL_AF_MODE_CONTINUOUS_PICTURE);
            b.set(CaptureRequest.CONTROL_AF_TRIGGER, CameraMetadata.CONTROL_AF_TRIGGER_IDLE);
            b.set(CaptureRequest.CONTROL_AE_MODE, CameraMetadata.CONTROL_AE_MODE_ON);
            b.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, CameraMetadata.CONTROL_AE_PRECAPTURE_TRIGGER_IDLE);
            b.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, 0);
            b.set(CaptureRequest.CONTROL_AE_LOCK, false);
            b.set(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, CameraMetadata.CONTROL_AE_ANTIBANDING_MODE_AUTO);
            b.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, video ? new Range<Integer>(30, 30) : new Range<Integer>(15, 30));
            b.set(CaptureRequest.CONTROL_AWB_MODE, CameraMetadata.CONTROL_AWB_MODE_AUTO);
            b.set(CaptureRequest.CONTROL_AWB_LOCK, false);
            b.set(CaptureRequest.CONTROL_SCENE_MODE, CameraMetadata.CONTROL_SCENE_MODE_DISABLED);
            b.set(CaptureRequest.CONTROL_EFFECT_MODE, CameraMetadata.CONTROL_EFFECT_MODE_OFF);
            b.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, CameraMetadata.CONTROL_VIDEO_STABILIZATION_MODE_OFF);
            b.set(CaptureRequest.CONTROL_ZOOM_RATIO, 1f);
            b.set(CaptureRequest.SCALER_CROP_REGION, mChars.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
            b.set(CaptureRequest.FLASH_MODE, CameraMetadata.FLASH_MODE_OFF);
            b.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, CameraMetadata.LENS_OPTICAL_STABILIZATION_MODE_OFF);
            b.set(CaptureRequest.NOISE_REDUCTION_MODE, CameraMetadata.NOISE_REDUCTION_MODE_FAST);
            b.set(CaptureRequest.EDGE_MODE, CameraMetadata.EDGE_MODE_FAST);
            b.set(CaptureRequest.COLOR_CORRECTION_ABERRATION_MODE, CameraMetadata.COLOR_CORRECTION_ABERRATION_MODE_FAST);
            b.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, CameraMetadata.STATISTICS_FACE_DETECT_MODE_OFF);
            b.set(CaptureRequest.JPEG_QUALITY, (byte) 95);
            b.set(CaptureRequest.JPEG_ORIENTATION, 0);
            return b;
        }
        public CaptureRequest.Builder createReprocessCaptureRequest(TotalCaptureResult r) throws CameraAccessException {
            throw new IllegalArgumentException("This camera can't reprocess");
        }
        public void createCaptureSession(List<Surface> outputs, CameraCaptureSession.StateCallback cb, Handler handler) throws CameraAccessException {
            List<OutputConfiguration> o = new ArrayList<OutputConfiguration>();
            for (Surface s : outputs) o.add(new OutputConfiguration(s));
            session(o, cb, new Post(handler), true);
        }
        public void createCaptureSessionByOutputConfigurations(List<OutputConfiguration> outputs, CameraCaptureSession.StateCallback cb, Handler handler) throws CameraAccessException {
            session(outputs, cb, new Post(handler), true);
        }
        public void createConstrainedHighSpeedCaptureSession(List<Surface> outputs, CameraCaptureSession.StateCallback cb, Handler handler) throws CameraAccessException {
            Droid.log("camera2: high-speed (slow motion) sessions aren't supported");
            session(new ArrayList<OutputConfiguration>(), cb, new Post(handler), false);
        }
        public void createReprocessableCaptureSession(InputConfiguration input, List<Surface> outputs, CameraCaptureSession.StateCallback cb, Handler handler) throws CameraAccessException {
            Droid.log("camera2: reprocessable sessions aren't supported");
            session(new ArrayList<OutputConfiguration>(), cb, new Post(handler), false);
        }
        public void createReprocessableCaptureSessionByConfigurations(InputConfiguration input, List<OutputConfiguration> outputs, CameraCaptureSession.StateCallback cb, Handler handler) throws CameraAccessException {
            createReprocessableCaptureSession(input, null, cb, handler);
        }
        public void createCaptureSession(SessionConfiguration config) throws CameraAccessException {
            Post p = config.getExecutor() != null ? new Post(config.getExecutor()) : new Post((Handler) null);
            boolean ok = config.getSessionType() == SessionConfiguration.SESSION_REGULAR;
            if (!ok) Droid.log("camera2: high-speed (slow motion) sessions aren't supported");
            session(ok ? config.getOutputConfigurations() : new ArrayList<OutputConfiguration>(), config.getStateCallback(), p, ok);
        }
        private void session(List<OutputConfiguration> outputs, final CameraCaptureSession.StateCallback cb, Post post, boolean ok) throws CameraAccessException {
            check();
            Session old = mSession;
            if (old != null) old.closeQuietly(false);
            final Session s = new Session(this, outputs, cb, post);
            if (!ok || outputs == null || outputs.isEmpty()) {
                post.run(new Runnable() { public void run() { cb.onConfigureFailed(s); } });
                return;
            }
            mSession = s;
            Droid.log("camera2: session with " + s.describe());
            post.run(new Runnable() { public void run() { if (!s.mClosed) { cb.onConfigured(s); cb.onReady(s); } } });
        }
    }

    /** a capture request waiting for its frame (or photo), with its callback */
    static final class Job {
        final CaptureRequest req; final CameraCaptureSession.CaptureCallback cb; final Post post; final int seq; final boolean last;
        Job(CaptureRequest req, CameraCaptureSession.CaptureCallback cb, Post post, int seq, boolean last) { this.req = req; this.cb = cb; this.post = post; this.seq = seq; this.last = last; }
    }

    static final class Session extends CameraCaptureSession {
        final Device mDev; final List<OutputConfiguration> mOutputs; final StateCallback mCb; final Post mPost;
        volatile boolean mClosed; boolean mActive, mStarted;
        int mSeq; long mFrame;
        Job mRep; long mRepFrames; CaptureRequest mRepApplied;
        final List<Job> mPending = new ArrayList<Job>();
        // what the camera was started with, so a new repeating request (a zoom step) doesn't restart it
        List<Av.Sink> mSinks = new ArrayList<Av.Sink>();
        // 3A as reported in results
        boolean mAfLocked; int mPrecapture; float mZoom = 1; boolean mTorch;
        final Av.Frames mFrames = new Av.Frames() { public void frame(Av.Frame f) { onFrame(f); } };

        Session(Device dev, List<OutputConfiguration> outputs, StateCallback cb, Post post) { mDev = dev; mOutputs = new ArrayList<OutputConfiguration>(outputs); mCb = cb; mPost = post; }

        String describe() {
            StringBuilder b = new StringBuilder();
            for (Surface s : surfaces()) {
                if (b.length() > 0) b.append(", ");
                Object r = s.lab$reader();
                if (r instanceof ImageReader) { ImageReader ir = (ImageReader) r; b.append("reader ").append(ir.getWidth()).append('x').append(ir.getHeight()).append(" format 0x").append(Integer.toHexString(ir.getImageFormat())); }
                else if (r instanceof lab.droid.FrameTarget) b.append("recorder ").append(((lab.droid.FrameTarget) r).width()).append('x').append(((lab.droid.FrameTarget) r).height());
                else if (s.lab$sink() != null) b.append("preview");
                else b.append("surface");
            }
            for (OutputConfiguration o : mOutputs) if (o.getSurfaces().isEmpty()) b.append(b.length() > 0 ? ", " : "").append("deferred ").append(o.lab$size());
            return b.toString();
        }
        List<Surface> surfaces() {
            List<Surface> l = new ArrayList<Surface>();
            synchronized (mOutputs) { for (OutputConfiguration o : mOutputs) for (Surface s : o.getSurfaces()) if (!l.contains(s)) l.add(s); }
            return l;
        }
        /** the frame size the camera should give: the largest YUV reader, else the largest preview buffer, else 1280x720 */
        int[] frameSize() {
            int w = 0, h = 0, pw = 0, ph = 0;
            for (Surface s : surfaces()) {
                Object r = s.lab$reader();
                if (r instanceof ImageReader) { ImageReader ir = (ImageReader) r; if (ir.lab$wantsFrames() && ir.getWidth() * ir.getHeight() > w * h) { w = ir.getWidth(); h = ir.getHeight(); } continue; }
                if (r instanceof lab.droid.FrameTarget) { lab.droid.FrameTarget t = (lab.droid.FrameTarget) r; if (t.width() * t.height() > w * h) { w = t.width(); h = t.height(); } continue; }
                int[] b = s.lab$bufferSize();
                if (b != null && b[0] * b[1] > pw * ph) { pw = b[0]; ph = b[1]; }
            }
            synchronized (mOutputs) { for (OutputConfiguration o : mOutputs) if (o.lab$size() != null && o.lab$size().getWidth() * o.lab$size().getHeight() > pw * ph) { pw = o.lab$size().getWidth(); ph = o.lab$size().getHeight(); } }
            if (w * h >= pw * ph && w > 0) return new int[] { w, h };
            if (pw > 0) return new int[] { pw, ph };
            return new int[] { 1280, 720 };
        }

        public CameraDevice getDevice() { return mDev; }
        private void check(CaptureRequest r) throws CameraAccessException {
            if (mClosed) throw new IllegalStateException("Session has been closed; further changes are illegal.");
            if (r == null) throw new IllegalArgumentException("request must not be null");
            if (r.lab$targets.isEmpty()) throw new IllegalArgumentException("Each request must have at least one Surface target");
            List<Surface> out = surfaces();
            for (Surface s : r.lab$targets) if (!out.contains(s)) throw new IllegalArgumentException("CaptureRequest contains unconfigured Input/Output Surface!");
        }

        public int setRepeatingRequest(CaptureRequest r, CaptureCallback cb, Handler h) throws CameraAccessException { return repeat(r, cb, new Post(h)); }
        public int setSingleRepeatingRequest(CaptureRequest r, Executor e, CaptureCallback cb) throws CameraAccessException { return repeat(r, cb, new Post(e)); }
        public int setRepeatingBurst(List<CaptureRequest> rs, CaptureCallback cb, Handler h) throws CameraAccessException { return repeat(rs.get(rs.size() - 1), cb, new Post(h)); }
        public int setRepeatingBurstRequests(List<CaptureRequest> rs, Executor e, CaptureCallback cb) throws CameraAccessException { return repeat(rs.get(rs.size() - 1), cb, new Post(e)); }
        private int repeat(CaptureRequest r, CaptureCallback cb, Post p) throws CameraAccessException {
            check(r);
            Job old; int seq;
            synchronized (this) { old = mRep; seq = mSeq++; mRep = new Job(r, cb, p, seq, true); mRepFrames = 0; }
            endSequence(old);
            apply(r, true);
            start(r);
            if (!mActive) { mActive = true; mPost.run(new Runnable() { public void run() { if (!mClosed) mCb.onActive(Session.this); } }); }
            return seq;
        }
        public void stopRepeating() throws CameraAccessException {
            if (mClosed) throw new IllegalStateException("Session has been closed; further changes are illegal.");
            Job old; synchronized (this) { old = mRep; mRep = null; }
            endSequence(old);
            idle();
        }
        private void endSequence(final Job old) {
            if (old == null || old.cb == null) return;
            final long frames, last; synchronized (this) { frames = mRepFrames; last = mFrame; }
            old.post.run(new Runnable() { public void run() {
                if (frames > 0) old.cb.onCaptureSequenceCompleted(Session.this, old.seq, last); else old.cb.onCaptureSequenceAborted(Session.this, old.seq);
            } });
        }
        private void idle() {
            boolean idle; synchronized (this) { idle = mRep == null && mPending.isEmpty(); }
            if (idle && mActive) { mActive = false; mPost.run(new Runnable() { public void run() { if (!mClosed) { mCb.onCaptureQueueEmpty(Session.this); mCb.onReady(Session.this); } } }); }
        }

        public int capture(CaptureRequest r, CaptureCallback cb, Handler h) throws CameraAccessException { return single(Collections.singletonList(r), cb, new Post(h)); }
        public int captureSingleRequest(CaptureRequest r, Executor e, CaptureCallback cb) throws CameraAccessException { return single(Collections.singletonList(r), cb, new Post(e)); }
        public int captureBurst(List<CaptureRequest> rs, CaptureCallback cb, Handler h) throws CameraAccessException { return single(rs, cb, new Post(h)); }
        public int captureBurstRequests(List<CaptureRequest> rs, Executor e, CaptureCallback cb) throws CameraAccessException { return single(rs, cb, new Post(e)); }
        private int single(List<CaptureRequest> rs, CaptureCallback cb, Post p) throws CameraAccessException {
            if (rs == null || rs.isEmpty()) throw new IllegalArgumentException("Requests must have at least one element");
            for (CaptureRequest r : rs) check(r);
            int seq; synchronized (this) { seq = mSeq++; }
            for (int i = 0; i < rs.size(); i++) {
                CaptureRequest r = rs.get(i);
                Job j = new Job(r, cb, p, seq, i == rs.size() - 1);
                apply(r, false);
                if (wantsPhoto(r)) photo(j);
                else {
                    synchronized (this) { mPending.add(j); }
                    start(r);
                }
            }
            if (!mActive) { mActive = true; mPost.run(new Runnable() { public void run() { if (!mClosed) mCb.onActive(Session.this); } }); }
            return seq;
        }
        static boolean wantsPhoto(CaptureRequest r) {
            for (Surface s : r.lab$targets) { Object o = s.lab$reader(); if (o instanceof ImageReader && !((ImageReader) o).lab$wantsFrames()) return true; }
            return false;
        }

        /** start the camera (or show it in new previews); a request that only changes settings doesn't restart it */
        private void start(CaptureRequest r) {
            Av.Camera cam = mDev.mCam; if (cam == null) return;
            List<Av.Sink> sinks = new ArrayList<Av.Sink>();
            for (Surface s : r.lab$targets) { Av.Sink k = s.lab$sink(); if (k != null && !sinks.contains(k)) sinks.add(k); }
            boolean need;
            synchronized (this) { need = !mStarted || !mSinks.containsAll(sinks); if (need) { for (Av.Sink k : sinks) if (!mSinks.contains(k)) mSinks.add(k); mStarted = true; } }
            if (!need) return;
            int[] fs = frameSize();
            int pw = 0, ph = 0;
            for (Surface s : surfaces()) { Object o = s.lab$reader(); if (o instanceof ImageReader && !((ImageReader) o).lab$wantsFrames() && ((ImageReader) o).getWidth() * ((ImageReader) o).getHeight() > pw * ph) { pw = ((ImageReader) o).getWidth(); ph = ((ImageReader) o).getHeight(); } }
            if (pw > 0) cam.setPhotoSize(pw, ph);
            Droid.log("camera2: camera " + mDev.mId + " streaming " + fs[0] + "x" + fs[1] + " to " + mSinks.size() + " preview(s)");
            cam.start(mSinks.toArray(new Av.Sink[0]), fs[0], fs[1], mFrames);
        }

        /** settings that act on the camera: zoom, torch, focus and exposure triggers */
        private void apply(CaptureRequest r, boolean repeating) {
            Av.Camera cam = mDev.mCam;
            float zoom = r.lab$value(CaptureRequest.CONTROL_ZOOM_RATIO.getName(), 1f);
            Rect crop = r.lab$value(CaptureRequest.SCALER_CROP_REGION.getName(), null);
            Rect active = mDev.mChars.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (zoom == 1f && crop != null && active != null && crop.width() > 0) zoom = (float) active.width() / crop.width();
            if (Math.abs(zoom - mZoom) > 0.001f) { mZoom = zoom; if (cam != null) cam.setZoom(zoom); }
            if (repeating) {
                boolean torch = r.lab$value(CaptureRequest.FLASH_MODE.getName(), 0) == CameraMetadata.FLASH_MODE_TORCH;
                if (torch != mTorch) { mTorch = torch; if (cam != null && mDev.mInfo.flash) cam.setTorch(torch); }
            }
            if (repeating && r == mRepApplied) return;
            if (repeating) mRepApplied = r;
            int af = r.lab$value(CaptureRequest.CONTROL_AF_TRIGGER.getName(), 0);
            if (af == CameraMetadata.CONTROL_AF_TRIGGER_START) {
                float x = 0.5f, y = 0.5f;
                MeteringRectangle[] reg = r.lab$value(CaptureRequest.CONTROL_AF_REGIONS.getName(), null);
                if (reg != null && reg.length > 0 && active != null && active.width() > 0 && reg[0].getMeteringWeight() > 0) {
                    x = (reg[0].getX() + reg[0].getWidth() / 2f) / active.width(); y = (reg[0].getY() + reg[0].getHeight() / 2f) / active.height();
                }
                if (cam != null) cam.focus(Math.max(0, Math.min(1, x)), Math.max(0, Math.min(1, y)));
                synchronized (this) { mAfLocked = true; }
            } else if (af == CameraMetadata.CONTROL_AF_TRIGGER_CANCEL) synchronized (this) { mAfLocked = false; }
            int ae = r.lab$value(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER.getName(), 0);
            if (ae == CameraMetadata.CONTROL_AE_PRECAPTURE_TRIGGER_START) synchronized (this) { mPrecapture = 3; }
            else if (ae == CameraMetadata.CONTROL_AE_PRECAPTURE_TRIGGER_CANCEL) synchronized (this) { mPrecapture = 0; }
        }

        /** a frame from the camera (camera thread): into the readers its requests target, then the results */
        void onFrame(Av.Frame f) {
            if (mClosed) return;
            long ts = f.timeNs > 0 ? f.timeNs : System.nanoTime();
            Job rep; List<Job> singles; long fn;
            synchronized (this) {
                rep = mRep;
                singles = mPending.isEmpty() ? null : new ArrayList<Job>(mPending);
                mPending.clear();
                fn = ++mFrame;
                if (rep != null) mRepFrames++;
            }
            if (singles != null) for (Job j : singles) { deliver(j.req, f, ts); report(j, fn, ts); }
            else if (rep != null) { deliver(rep.req, f, ts); report(rep, fn, ts); }
            synchronized (this) { if (mPrecapture > 0) mPrecapture--; }
            if (singles != null) idle();
        }
        private void deliver(CaptureRequest r, Av.Frame f, long ts) {
            for (Surface s : r.lab$targets) {
                Object o = s.lab$reader();
                if (o instanceof ImageReader && ((ImageReader) o).lab$wantsFrames()) ((ImageReader) o).lab$offer(f, ts);
                else if (o instanceof lab.droid.FrameTarget) ((lab.droid.FrameTarget) o).frame(f);
                else s.lab$frameShown();
            }
        }
        private TotalCaptureResult result(Job j, long fn, long ts) {
            TotalCaptureResult res = new TotalCaptureResult();
            CaptureRequest r = j.req;
            res.lab$echo(r);
            res.mRequest = r; res.mFrame = fn; res.mSeq = j.seq; res.mCamera = mDev.mId;
            int afMode = r.lab$value(CaptureRequest.CONTROL_AF_MODE.getName(), 0), aeMode = r.lab$value(CaptureRequest.CONTROL_AE_MODE.getName(), 1);
            int awbMode = r.lab$value(CaptureRequest.CONTROL_AWB_MODE.getName(), 1);
            boolean locked; int pre; synchronized (this) { locked = mAfLocked; pre = mPrecapture; }
            int afState;
            if (afMode == CameraMetadata.CONTROL_AF_MODE_OFF || afMode == CameraMetadata.CONTROL_AF_MODE_EDOF) afState = locked ? CameraMetadata.CONTROL_AF_STATE_FOCUSED_LOCKED : CameraMetadata.CONTROL_AF_STATE_INACTIVE;
            else if (locked) afState = CameraMetadata.CONTROL_AF_STATE_FOCUSED_LOCKED;
            else if (afMode == CameraMetadata.CONTROL_AF_MODE_CONTINUOUS_PICTURE || afMode == CameraMetadata.CONTROL_AF_MODE_CONTINUOUS_VIDEO) afState = CameraMetadata.CONTROL_AF_STATE_PASSIVE_FOCUSED;
            else afState = CameraMetadata.CONTROL_AF_STATE_INACTIVE;
            int aeState = aeMode == CameraMetadata.CONTROL_AE_MODE_OFF ? CameraMetadata.CONTROL_AE_STATE_INACTIVE : pre > 0 ? CameraMetadata.CONTROL_AE_STATE_PRECAPTURE : CameraMetadata.CONTROL_AE_STATE_CONVERGED;
            res.lab$set(CaptureResult.CONTROL_AF_STATE, afState);
            res.lab$set(CaptureResult.CONTROL_AE_STATE, aeState);
            res.lab$set(CaptureResult.CONTROL_AWB_STATE, awbMode == CameraMetadata.CONTROL_AWB_MODE_OFF ? CameraMetadata.CONTROL_AWB_STATE_INACTIVE : CameraMetadata.CONTROL_AWB_STATE_CONVERGED);
            res.lab$set(CaptureResult.FLASH_STATE, !mDev.mInfo.flash ? CameraMetadata.FLASH_STATE_UNAVAILABLE : mTorch ? CameraMetadata.FLASH_STATE_FIRED : CameraMetadata.FLASH_STATE_READY);
            res.lab$set(CaptureResult.LENS_STATE, CameraMetadata.LENS_STATE_STATIONARY);
            res.lab$set(CaptureResult.SENSOR_TIMESTAMP, ts);
            res.lab$set(CaptureResult.SENSOR_EXPOSURE_TIME, 16666666L);
            res.lab$set(CaptureResult.SENSOR_FRAME_DURATION, 33333333L);
            res.lab$set(CaptureResult.SENSOR_SENSITIVITY, 100);
            res.lab$set(CaptureResult.LENS_APERTURE, 1.8f);
            res.lab$set(CaptureResult.LENS_FOCAL_LENGTH, mDev.mInfo.focalLength);
            res.lab$set(CaptureResult.REQUEST_PIPELINE_DEPTH, (byte) 3);
            res.lab$set(CaptureResult.CONTROL_ZOOM_RATIO, mZoom);
            res.lab$set(CaptureResult.STATISTICS_FACES, new android.hardware.camera2.params.Face[0]);
            return res;
        }
        private void report(final Job j, final long fn, final long ts) {
            if (j.cb == null) return;
            final TotalCaptureResult res = result(j, fn, ts);
            j.post.run(new Runnable() { public void run() {
                if (mClosed) return;
                j.cb.onCaptureStarted(Session.this, j.req, ts, fn);
                j.cb.onCaptureCompleted(Session.this, j.req, res);
                if (j.last && j != mRep) j.cb.onCaptureSequenceCompleted(Session.this, j.seq, fn);
            } });
        }
        /** a still capture to a JPEG reader: a real photo from the camera */
        private void photo(final Job j) {
            Av.Camera cam = mDev.mCam;
            final long ts = System.nanoTime(); final long fn; synchronized (this) { fn = ++mFrame; }
            if (j.cb != null) j.post.run(new Runnable() { public void run() { if (!mClosed) j.cb.onCaptureStarted(Session.this, j.req, ts, fn); } });
            if (cam == null) { fail(j, fn); return; }
            start(j.req);
            int ae = j.req.lab$value(CaptureRequest.CONTROL_AE_MODE.getName(), 1), fl = j.req.lab$value(CaptureRequest.FLASH_MODE.getName(), 0);
            cam.setPhotoRotation(j.req.lab$value(CaptureRequest.JPEG_ORIENTATION.getName(), 0));
            cam.setPhotoFlash(!mDev.mInfo.flash ? 0 : ae == CameraMetadata.CONTROL_AE_MODE_ON_ALWAYS_FLASH || fl == CameraMetadata.FLASH_MODE_SINGLE ? 2
                : ae == CameraMetadata.CONTROL_AE_MODE_ON_AUTO_FLASH || ae == CameraMetadata.CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE ? 1 : 0);
            final long t0 = System.currentTimeMillis();
            cam.takePicture(new Av.Jpeg() { public void taken(byte[] jpeg, int w, int h) {
                Droid.log("perf: camera2 photo " + w + "x" + h + " in " + (System.currentTimeMillis() - t0) + " ms");
                for (Surface s : j.req.lab$targets) {
                    Object o = s.lab$reader();
                    if (o instanceof ImageReader && !((ImageReader) o).lab$wantsFrames()) ((ImageReader) o).lab$offerJpeg(jpeg, ts);
                }
                if (j.cb != null) {
                    final TotalCaptureResult res = result(j, fn, ts);
                    j.post.run(new Runnable() { public void run() {
                        if (mClosed) return;
                        j.cb.onCaptureCompleted(Session.this, j.req, res);
                        if (j.last) j.cb.onCaptureSequenceCompleted(Session.this, j.seq, fn);
                    } });
                }
                idle();
            } }, new Av.Failure() { public void failed(String why) { Droid.log("camera2: photo failed: " + why); fail(j, fn); idle(); } });
        }
        private void fail(final Job j, final long fn) {
            if (j.cb == null) return;
            j.post.run(new Runnable() { public void run() {
                j.cb.onCaptureFailed(Session.this, j.req, new CaptureFailure(j.req, fn, CaptureFailure.REASON_ERROR, j.seq));
                if (j.last) j.cb.onCaptureSequenceAborted(Session.this, j.seq);
            } });
        }

        public void abortCaptures() throws CameraAccessException {
            if (mClosed) throw new IllegalStateException("Session has been closed; further changes are illegal.");
            List<Job> drop; Job rep;
            synchronized (this) { drop = new ArrayList<Job>(mPending); mPending.clear(); rep = mRep; mRep = null; }
            for (final Job j : drop) if (j.cb != null) j.post.run(new Runnable() { public void run() {
                j.cb.onCaptureFailed(Session.this, j.req, new CaptureFailure(j.req, 0, CaptureFailure.REASON_FLUSHED, j.seq));
                if (j.last) j.cb.onCaptureSequenceAborted(Session.this, j.seq);
            } });
            endSequence(rep);
            idle();
        }
        public void prepare(final Surface surface) throws CameraAccessException {
            mPost.run(new Runnable() { public void run() { if (!mClosed) mCb.onSurfacePrepared(Session.this, surface); } });
        }
        public void finalizeOutputConfigurations(List<OutputConfiguration> configs) throws CameraAccessException {
            if (configs == null) return;
            synchronized (mOutputs) { for (OutputConfiguration o : configs) if (!mOutputs.contains(o)) mOutputs.add(o); }
            synchronized (this) { mStarted = false; }
            Job rep = mRep; if (rep != null) start(rep.req);
        }
        public void updateOutputConfiguration(OutputConfiguration config) throws CameraAccessException { finalizeOutputConfigurations(Arrays.asList(config)); }
        public boolean isReprocessable() { return false; }
        public Surface getInputSurface() { return null; }
        public void close() { closeQuietly(false); if (mDev.mSession == this) mDev.mSession = null; }
        void closeQuietly(boolean deviceClosing) {
            if (mClosed) return;
            Job rep; synchronized (this) { rep = mRep; mRep = null; mPending.clear(); }
            endSequence(rep);
            mClosed = true;
            mPost.run(new Runnable() { public void run() { mCb.onClosed(Session.this); } });
        }
    }
}
