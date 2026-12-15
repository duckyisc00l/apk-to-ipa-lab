package lab.droid;

import java.nio.ByteBuffer;

/**
 * Video and camera for the Android-lite runtime. iPhone: AVFoundation (AVPlayerLayer, AVSampleBufferDisplayLayer,
 * AVCaptureSession). Linux test bench: stand-ins that count frames and a moving test pattern for the camera.
 * Sizes are pixels; callbacks may come on any thread unless said otherwise.
 */
public interface Av {
    /** where video and camera frames show on screen: the native view of one SurfaceView or TextureView */
    interface Sink {
        /** the size of what is shown (video or preview size), for its aspect */
        void setContentSize(int w, int h);
        /** take away whatever video or camera picture shows (a released player or a stopped camera) */
        void clear();
        /** frames shown since the sink was made (the lab's frame-rate numbers) */
        long frames();
    }
    /** the sink of a view made with Backend.create("surface", ...) */
    Sink sink(NView surfaceView);

    /** compressed video shown in a sink: H.264 or HEVC access units in decode order, each shown when the app says */
    interface VideoDecoder {
        /** one access unit, Annex B (start codes) as MediaCodec gets it; parameter sets in it replace the earlier ones */
        void queue(byte[] data, int off, int len, long ptsUs);
        /** show the frame with this presentation time now (MediaCodec.releaseOutputBuffer with render) */
        void show(long ptsUs);
        /** drop everything queued (a seek) */
        void flush();
        void setSink(Sink s);
        /** {width, height} from the parameter sets, or null until they came */
        int[] size();
        void release();
    }
    /** mime video/avc or video/hevc; csd: the parameter sets MediaCodec got as csd-0, csd-1... (Annex B). Null when the platform can't play it. */
    VideoDecoder openVideoDecoder(String mime, byte[][] csd, Sink sink);
    /** whether openVideoDecoder can take this mime */
    boolean canDecodeVideo(String mime);

    // ---- cameras ----
    final class CameraInfo {
        public String id; public boolean front; public int orientation = 90;
        /** sizes the camera can give, {w, h} pairs, largest first (landscape, as Android reports them) */
        public int[] sizes = { 1920, 1080, 1440, 1080, 1280, 720, 640, 480 };
        public int[] photoSizes = { 4032, 3024, 1920, 1080 };
        public boolean flash; public float maxZoom = 1; public float focalLength = 4.25f;
        /** a moving test picture stands in (Simulator, Linux bench): no real camera here */
        public boolean testPattern;
    }
    /** one YUV 4:2:0 frame, laid out as Android's YUV_420_888: u and v share an interleaved buffer when uvPixel is 2 */
    final class Frame {
        public int width, height, yRow, uvRow, uvPixel; public long timeNs;
        public ByteBuffer y, u, v;
    }
    interface Frames { void frame(Frame f); }
    interface Jpeg { void taken(byte[] jpeg, int w, int h); }
    interface Camera {
        /** start (or restart) the picture: previews show it, frames (or null) gets frames of about frameW x frameH */
        void start(Sink[] previews, int frameW, int frameH, Frames frames);
        void stop();
        void takePicture(Jpeg done, Failure failed);
        /** the photo size the app wants (its JPEG reader or picture-size), so the platform picks a fitting mode; call before start */
        void setPhotoSize(int w, int h);
        void setTorch(boolean on);
        /** the flash for the next photos: 0 off, 1 auto, 2 always */
        void setPhotoFlash(int mode);
        /** how the app wants the next photos turned (Android's JPEG rotation: 0, 90, 180 or 270 from the sensor), written into the photo */
        void setPhotoRotation(int degrees);
        /** 1 = no zoom */
        void setZoom(float ratio);
        /** tap to focus, x and y 0..1 across the picture */
        void focus(float x, float y);
        void close();
    }
    interface Failure { void failed(String why); }

    // ---- video recording ----
    /** camera frames into a video file (H.264 in MP4), with the microphone's sound when asked */
    interface VideoWriter {
        /** copy one frame in (the frame is only valid during the call); the first frame sets the video's size */
        void frame(Frame f);
        void pause();
        void resume();
        /** finish the file; done runs (any thread) once it is complete, with null or what went wrong */
        void finish(Failure done);
        void release();
    }
    /** null when the platform can't write video; rotation is the player's turn in degrees (MediaRecorder.setOrientationHint) */
    VideoWriter openVideoWriter(String path, int fps, int bitRate, boolean sound, int rotation);

    /** one picture from a video file as JPEG (turned upright), near timeUs, at most maxW x maxH (0 = full size); null if it can't */
    byte[] videoFrame(String path, long timeUs, int maxW, int maxH);

    CameraInfo[] cameras();
    /** opened tells the camera is ready (main thread); failed when it can't open (no permission, busy) */
    Camera openCamera(String id, Runnable opened, Failure failed);
}
