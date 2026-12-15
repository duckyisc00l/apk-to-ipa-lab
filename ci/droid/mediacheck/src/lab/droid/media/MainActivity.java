package lab.droid.media;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.Size;
import android.view.Gravity;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlayer;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Media Check: runs every camera and video check by itself, one after another, and writes what happened on screen
 * (and to the log as "mediacheck: ..."), so the same build tells the story on the Linux bench and in the Simulator.
 * 1 ExoPlayer (Media3) on a SurfaceView  2 VideoView with its controls  3 MediaPlayer on a TextureView
 * 4 camera2: TextureView preview + YUV ImageReader + a JPEG still  5 the old Camera API: preview frames + a picture
 */
public class MainActivity extends Activity {
    private static final String TAG = "mediacheck";
    private final Handler h = new Handler(Looper.getMainLooper());
    private FrameLayout stage;
    private TextView log;
    private final StringBuilder lines = new StringBuilder();
    private final ArrayList<Runnable> cleanup = new ArrayList<>();

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        TextView title = new TextView(this);
        title.setText("Media Check");
        title.setTextSize(22);
        title.setTextColor(Color.BLACK);
        title.setPadding(24, 48, 24, 8);
        root.addView(title);
        stage = new FrameLayout(this);
        stage.setBackgroundColor(Color.BLACK);
        root.addView(stage, new LinearLayout.LayoutParams(-1, dp(220)));
        ScrollView sv = new ScrollView(this);
        log = new TextView(this);
        log.setTextSize(13);
        log.setTextColor(Color.DKGRAY);
        log.setPadding(24, 12, 24, 12);
        sv.addView(log);
        root.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1f));
        setContentView(root);
        if (android.os.Build.VERSION.SDK_INT >= 23 && (checkSelfPermission(android.Manifest.permission.CAMERA) != 0 || checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != 0))
            requestPermissions(new String[] { android.Manifest.permission.CAMERA, android.Manifest.permission.RECORD_AUDIO }, 1);
        h.postDelayed(new Runnable() { public void run() { exo(); } }, 500);
    }

    private int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    private void say(final String s) {
        Log.i(TAG, s);
        h.post(new Runnable() { public void run() { lines.append(s).append('\n'); log.setText(lines.toString()); } });
    }

    private void next(final Runnable r, long ms) {
        h.postDelayed(new Runnable() { public void run() {
            for (Runnable c : cleanup) { try { c.run(); } catch (Throwable t) { say("cleanup: " + t); } }
            cleanup.clear(); stage.removeAllViews(); r.run();
        } }, ms);
    }

    private Uri clip() { return Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.clip); }

    // ---- 1 ExoPlayer (Media3) ----
    private void exo() {
        final long t0 = SystemClock.uptimeMillis();
        try {
            final SurfaceView sv = new SurfaceView(this);
            stage.addView(sv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
            final ExoPlayer p = new ExoPlayer.Builder(this).build();
            cleanup.add(new Runnable() { public void run() { p.release(); } });
            p.setVideoSurfaceView(sv);
            p.addListener(new Player.Listener() {
                @Override public void onRenderedFirstFrame() { say("exo: first frame in " + (SystemClock.uptimeMillis() - t0) + " ms"); }
                @Override public void onVideoSizeChanged(VideoSize v) { if (v.width > 0) say("exo: video " + v.width + "x" + v.height); }
                @Override public void onPlaybackStateChanged(int st) {
                    if (st == Player.STATE_READY) say("exo: ready in " + (SystemClock.uptimeMillis() - t0) + " ms, " + p.getDuration() + " ms long");
                    if (st == Player.STATE_ENDED) {
                        DecoderCounters c = p.getVideoDecoderCounters();
                        long ms = SystemClock.uptimeMillis() - t0;
                        if (c != null) say("exo: rendered " + c.renderedOutputBufferCount + " frames, dropped " + c.droppedBufferCount + ", skipped " + c.skippedOutputBufferCount);
                        say("exo: ended after " + ms + " ms");
                    }
                }
                @Override public void onPlayerError(PlaybackException e) { say("exo error: " + e.getErrorCodeName() + " " + e.getMessage() + (e.getCause() != null ? " / " + e.getCause() : "")); }
            });
            p.setMediaItem(MediaItem.fromUri(clip()));
            p.prepare();
            p.play();
        } catch (Throwable t) { say("exo crashed: " + t); }
        next(new Runnable() { public void run() { videoView(); } }, 8500);
    }

    // ---- 2 VideoView ----
    private void videoView() {
        final long t0 = SystemClock.uptimeMillis();
        try {
            final VideoView vv = new VideoView(this);
            stage.addView(vv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
            MediaController mc = new MediaController(this);
            mc.setAnchorView(vv);
            vv.setMediaController(mc);
            vv.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { public void onPrepared(MediaPlayer mp) {
                say("videoview: prepared " + mp.getVideoWidth() + "x" + mp.getVideoHeight() + " in " + (SystemClock.uptimeMillis() - t0) + " ms");
                mp.setOnInfoListener(new MediaPlayer.OnInfoListener() { public boolean onInfo(MediaPlayer m, int what, int extra) {
                    if (what == MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START) say("videoview: first frame in " + (SystemClock.uptimeMillis() - t0) + " ms");
                    return false; } });
            } });
            vv.setOnErrorListener(new MediaPlayer.OnErrorListener() { public boolean onError(MediaPlayer mp, int w, int x) { say("videoview error " + w + "/" + x); return true; } });
            vv.setVideoURI(clip());
            vv.start();
            h.postDelayed(new Runnable() { public void run() { say("videoview: playing " + vv.isPlaying() + " at " + vv.getCurrentPosition() + " ms"); } }, 3000);
            cleanup.add(new Runnable() { public void run() { vv.stopPlayback(); } });
        } catch (Throwable t) { say("videoview crashed: " + t); }
        next(new Runnable() { public void run() { mediaPlayer(); } }, 4500);
    }

    // ---- 3 MediaPlayer on a TextureView ----
    private void mediaPlayer() {
        final long t0 = SystemClock.uptimeMillis();
        try {
            final TextureView tv = new TextureView(this);
            final int[] updates = new int[1];
            tv.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() {
                public void onSurfaceTextureAvailable(SurfaceTexture st, int w, int hh) {
                    try {
                        final MediaPlayer mp = new MediaPlayer();
                        cleanup.add(new Runnable() { public void run() { mp.release(); } });
                        mp.setSurface(new Surface(st));
                        mp.setDataSource(MainActivity.this, clip());
                        mp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { public void onPrepared(MediaPlayer m) {
                            say("mediaplayer: video " + m.getVideoWidth() + "x" + m.getVideoHeight() + ", ready in " + (SystemClock.uptimeMillis() - t0) + " ms");
                            m.start(); } });
                        mp.prepareAsync();
                    } catch (Throwable t) { say("mediaplayer crashed: " + t); }
                }
                public void onSurfaceTextureSizeChanged(SurfaceTexture st, int w, int hh) {}
                public boolean onSurfaceTextureDestroyed(SurfaceTexture st) { return true; }
                public void onSurfaceTextureUpdated(SurfaceTexture st) { updates[0]++; }
            });
            stage.addView(tv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
            h.postDelayed(new Runnable() { public void run() { say("mediaplayer: texture updated " + updates[0] + " times in 3 s"); } }, 4000);
        } catch (Throwable t) { say("mediaplayer crashed: " + t); }
        next(new Runnable() { public void run() { camera2(); } }, 4600);
    }

    // ---- 4 camera2 ----
    private CameraDevice dev;
    private void camera2() {
        final long t0 = SystemClock.uptimeMillis();
        try {
            final CameraManager cm = (CameraManager) getSystemService(CAMERA_SERVICE);
            String[] ids = cm.getCameraIdList();
            say("camera2: cameras " + Arrays.toString(ids));
            if (ids.length == 0) { next(new Runnable() { public void run() { oldCamera(); } }, 100); return; }
            final String id = ids[0];
            CameraCharacteristics cc = cm.getCameraCharacteristics(id);
            StreamConfigurationMap map = cc.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            Size[] jpeg = map.getOutputSizes(ImageFormat.JPEG);
            Size photo = new Size(1920, 1080);
            for (Size s : jpeg) if (s.getWidth() == 1920 && s.getHeight() == 1080) photo = s;
            say("camera2: facing " + cc.get(CameraCharacteristics.LENS_FACING) + ", " + jpeg.length + " photo sizes");
            final ImageReader yuv = ImageReader.newInstance(640, 480, ImageFormat.YUV_420_888, 3);
            final ImageReader still = ImageReader.newInstance(photo.getWidth(), photo.getHeight(), ImageFormat.JPEG, 2);
            final int[] frames = new int[1];
            yuv.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { public void onImageAvailable(ImageReader r) {
                Image im = r.acquireLatestImage(); if (im == null) return;
                if (frames[0]++ == 0) say("camera2: first frame " + im.getWidth() + "x" + im.getHeight() + " in " + (SystemClock.uptimeMillis() - t0) + " ms, " + im.getPlanes().length + " planes");
                im.close(); } }, h);
            still.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { public void onImageAvailable(ImageReader r) {
                Image im = r.acquireNextImage(); if (im == null) return;
                say("camera2: photo " + im.getWidth() + "x" + im.getHeight() + ", " + im.getPlanes()[0].getBuffer().remaining() + " bytes");
                im.close(); } }, h);
            final TextureView tv = new TextureView(this);
            stage.addView(tv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
            cleanup.add(new Runnable() { public void run() { if (dev != null) dev.close(); dev = null; yuv.close(); still.close(); say("camera2: preview frames in 4 s: " + frames[0]); } });
            tv.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() {
                public void onSurfaceTextureAvailable(final SurfaceTexture st, int w, int hh) {
                    st.setDefaultBufferSize(1280, 720);
                    try {
                        cm.openCamera(id, new CameraDevice.StateCallback() {
                            public void onOpened(CameraDevice d) {
                                dev = d; say("camera2: opened in " + (SystemClock.uptimeMillis() - t0) + " ms");
                                final Surface pv = new Surface(st);
                                try {
                                    d.createCaptureSession(Arrays.asList(pv, yuv.getSurface(), still.getSurface()), new CameraCaptureSession.StateCallback() {
                                        public void onConfigured(final CameraCaptureSession s) {
                                            try {
                                                CaptureRequest.Builder rb = dev.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW);
                                                rb.addTarget(pv); rb.addTarget(yuv.getSurface());
                                                rb.set(CaptureRequest.CONTROL_AF_MODE, CaptureRequest.CONTROL_AF_MODE_CONTINUOUS_PICTURE);
                                                s.setRepeatingRequest(rb.build(), null, h);
                                                h.postDelayed(new Runnable() { public void run() {
                                                    try {
                                                        if (dev == null) return;
                                                        CaptureRequest.Builder sb = dev.createCaptureRequest(CameraDevice.TEMPLATE_STILL_CAPTURE);
                                                        sb.addTarget(still.getSurface());
                                                        s.capture(sb.build(), null, h);
                                                    } catch (Throwable t) { say("camera2 still: " + t); }
                                                } }, 1500);
                                            } catch (Throwable t) { say("camera2 request: " + t); }
                                        }
                                        public void onConfigureFailed(CameraCaptureSession s) { say("camera2: session failed"); }
                                    }, h);
                                } catch (CameraAccessException e) { say("camera2 session: " + e); }
                            }
                            public void onDisconnected(CameraDevice d) { say("camera2: disconnected"); d.close(); }
                            public void onError(CameraDevice d, int e) { say("camera2: error " + e); d.close(); }
                        }, h);
                    } catch (Throwable t) { say("camera2 open: " + t); }
                }
                public void onSurfaceTextureSizeChanged(SurfaceTexture st, int w, int hh) {}
                public boolean onSurfaceTextureDestroyed(SurfaceTexture st) { return true; }
                public void onSurfaceTextureUpdated(SurfaceTexture st) {}
            });
        } catch (Throwable t) { say("camera2 crashed: " + t); }
        next(new Runnable() { public void run() { oldCamera(); } }, 4500);
    }

    // ---- 5 the old Camera API ----
    @SuppressWarnings("deprecation")
    private void oldCamera() {
        final long t0 = SystemClock.uptimeMillis();
        try {
            say("old camera: " + android.hardware.Camera.getNumberOfCameras() + " cameras");
            final android.hardware.Camera cam = android.hardware.Camera.open(0);
            cleanup.add(new Runnable() { public void run() { cam.release(); } });
            android.hardware.Camera.Parameters ps = cam.getParameters();
            ps.setPreviewSize(1280, 720);
            if (ps.getSupportedFocusModes().contains("continuous-picture")) ps.setFocusMode("continuous-picture");
            cam.setParameters(ps);
            final int[] frames = new int[1];
            final SurfaceView sv = new SurfaceView(this);
            sv.getHolder().addCallback(new SurfaceHolder.Callback() {
                public void surfaceCreated(SurfaceHolder holder) {
                    try {
                        cam.setPreviewDisplay(holder);
                        cam.setPreviewCallback(new android.hardware.Camera.PreviewCallback() { public void onPreviewFrame(byte[] data, android.hardware.Camera c) {
                            if (frames[0]++ == 0) say("old camera: first frame " + data.length + " bytes in " + (SystemClock.uptimeMillis() - t0) + " ms");
                        } });
                        cam.startPreview();
                        h.postDelayed(new Runnable() { public void run() {
                            say("old camera: preview frames in 2 s: " + frames[0]);
                            cam.setPreviewCallback(null);
                            cam.takePicture(null, null, new android.hardware.Camera.PictureCallback() { public void onPictureTaken(byte[] jpg, android.hardware.Camera c) {
                                say("old camera: photo " + jpg.length + " bytes");
                            } });
                        } }, 2000);
                    } catch (Throwable t) { say("old camera preview: " + t); }
                }
                public void surfaceChanged(SurfaceHolder holder, int f, int w, int hh) {}
                public void surfaceDestroyed(SurfaceHolder holder) {}
            });
            stage.addView(sv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        } catch (Throwable t) { say("old camera crashed: " + t); }
        next(new Runnable() { public void run() { extractor(); } }, 5000);
    }

    // ---- 6 MediaExtractor + MediaCodec, the do-it-yourself player many editors and players use ----
    private volatile boolean decoding;
    private void extractor() {
        final long t0 = SystemClock.uptimeMillis();
        final SurfaceView sv = new SurfaceView(this);
        sv.getHolder().addCallback(new SurfaceHolder.Callback() {
            public void surfaceCreated(final SurfaceHolder holder) {
                decoding = true;
                new Thread(new Runnable() { public void run() { decode(holder.getSurface(), t0); } }, "decode").start();
            }
            public void surfaceChanged(SurfaceHolder holder, int f, int w, int hh) {}
            public void surfaceDestroyed(SurfaceHolder holder) { decoding = false; }
        });
        stage.addView(sv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        cleanup.add(new Runnable() { public void run() { decoding = false; } });
        next(new Runnable() { public void run() { soundPool(); } }, 7500);
    }

    /** short sounds: load, how soon the first play starts, and a second play while the first still sounds */
    private void soundPool() {
        try {
            final long t0 = SystemClock.uptimeMillis();
            final android.media.SoundPool sp = new android.media.SoundPool.Builder().setMaxStreams(2)
                .setAudioAttributes(new android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_GAME).build()).build();
            cleanup.add(new Runnable() { public void run() { sp.release(); } });
            sp.setOnLoadCompleteListener(new android.media.SoundPool.OnLoadCompleteListener() { public void onLoadComplete(android.media.SoundPool p, int id, int status) {
                say("soundpool: loaded in " + (SystemClock.uptimeMillis() - t0) + " ms, status " + status);
                if (status != 0) return;
                long t1 = SystemClock.uptimeMillis();
                int a = p.play(id, 1f, 1f, 1, 0, 1f);
                int b = p.play(id, 0.5f, 0.5f, 1, 0, 1.5f);
                say("soundpool: two plays started in " + (SystemClock.uptimeMillis() - t1) + " ms, streams " + (a != 0) + " " + (b != 0));
            }});
            sp.load(this, R.raw.clip, 1);
        } catch (Throwable t) { say("soundpool crashed: " + t); }
        next(new Runnable() { public void run() { audioFx(); } }, 2500);
    }

    /** audio effects on a player's session, as music apps do: equalizer, bass boost, virtualizer and loudness on an AudioTrack, a second of tone through them */
    private void audioFx() {
        new Thread(new Runnable() { public void run() {
            try {
                int rate = 44100;
                android.media.AudioManager am = (android.media.AudioManager) getSystemService(AUDIO_SERVICE);
                int session = am.generateAudioSessionId();
                final android.media.AudioTrack t = new android.media.AudioTrack(new android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_MEDIA).build(),
                    new android.media.AudioFormat.Builder().setSampleRate(rate).setEncoding(android.media.AudioFormat.ENCODING_PCM_16BIT).setChannelMask(android.media.AudioFormat.CHANNEL_OUT_STEREO).build(),
                    rate, android.media.AudioTrack.MODE_STREAM, session);
                android.media.audiofx.Equalizer eq = new android.media.audiofx.Equalizer(0, session);
                eq.usePreset((short) 5);
                android.media.audiofx.BassBoost bb = new android.media.audiofx.BassBoost(0, session); bb.setStrength((short) 600);
                android.media.audiofx.Virtualizer vz = new android.media.audiofx.Virtualizer(0, session); vz.setStrength((short) 500);
                android.media.audiofx.LoudnessEnhancer le = new android.media.audiofx.LoudnessEnhancer(session); le.setTargetGain(300);
                eq.setEnabled(true); bb.setEnabled(true); vz.setEnabled(true); le.setEnabled(true);
                say("audiofx: session " + session + ", preset " + eq.getPresetName(eq.getCurrentPreset()) + ", bass " + bb.getRoundedStrength() + ", enabled " + (eq.getEnabled() && bb.getEnabled() && vz.getEnabled() && le.getEnabled()));
                t.play();
                short[] tone = new short[rate * 2]; // one second, stereo
                for (int i = 0; i < rate; i++) { short v = (short) (3000 * Math.sin(2 * Math.PI * 110 * i / rate)); tone[2 * i] = v; tone[2 * i + 1] = (short) (v / 2); }
                long w0 = SystemClock.uptimeMillis();
                int n = t.write(tone, 0, tone.length);
                say("audiofx: a second of tone through four effects, " + n + " samples taken in " + (SystemClock.uptimeMillis() - w0) + " ms");
                SystemClock.sleep(300);
                t.stop(); t.release(); eq.release(); bb.release(); vz.release(); le.release();
            } catch (Throwable t) { say("audiofx crashed: " + t); }
        } }, "audiofx").start();
        next(new Runnable() { public void run() { record(); } }, 1800);
    }

    /** the microphone: raw samples for a second (AudioRecord), then a short AAC file (MediaRecorder) played back */
    private void record() {
        new Thread(new Runnable() { public void run() {
            try {
                int rate = 16000, min = android.media.AudioRecord.getMinBufferSize(rate, android.media.AudioFormat.CHANNEL_IN_MONO, android.media.AudioFormat.ENCODING_PCM_16BIT);
                android.media.AudioRecord ar = new android.media.AudioRecord(android.media.MediaRecorder.AudioSource.MIC, rate, android.media.AudioFormat.CHANNEL_IN_MONO, android.media.AudioFormat.ENCODING_PCM_16BIT, min * 4);
                long t0 = SystemClock.uptimeMillis();
                ar.startRecording();
                say("audiorecord: state " + ar.getState() + ", recording " + (ar.getRecordingState() == android.media.AudioRecord.RECORDSTATE_RECORDING) + ", buffer " + min + " bytes");
                short[] b = new short[rate / 10]; int total = 0, peak = 0; long first = -1;
                while (SystemClock.uptimeMillis() - t0 < 1000 && ar.getRecordingState() == android.media.AudioRecord.RECORDSTATE_RECORDING) {
                    int n = ar.read(b, 0, b.length);
                    if (n <= 0) break;
                    if (first < 0) first = SystemClock.uptimeMillis() - t0;
                    total += n; for (int i = 0; i < n; i++) peak = Math.max(peak, Math.abs(b[i]));
                }
                ar.stop(); ar.release();
                say("audiorecord: " + total + " samples in 1 s (first after " + first + " ms), peak " + peak);
            } catch (Throwable t) { say("audiorecord crashed: " + t); }
            try {
                final java.io.File f = new java.io.File(getCacheDir(), "voice.m4a");
                final android.media.MediaRecorder mr = new android.media.MediaRecorder();
                mr.setAudioSource(android.media.MediaRecorder.AudioSource.MIC);
                mr.setOutputFormat(android.media.MediaRecorder.OutputFormat.MPEG_4);
                mr.setAudioEncoder(android.media.MediaRecorder.AudioEncoder.AAC);
                mr.setAudioSamplingRate(44100); mr.setAudioEncodingBitRate(96000);
                mr.setOutputFile(f.getAbsolutePath());
                mr.prepare();
                mr.start();
                Thread.sleep(1500);
                int amp = mr.getMaxAmplitude();
                mr.stop(); mr.release();
                say("mediarecorder: file " + f.length() + " bytes, amplitude " + amp);
                android.media.MediaMetadataRetriever r = new android.media.MediaMetadataRetriever();
                r.setDataSource(f.getAbsolutePath());
                say("mediarecorder: recording is " + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_DURATION) + " ms");
                r.release();
            } catch (Throwable t) { say("mediarecorder crashed: " + t); }
            next(new Runnable() { public void run() { video(); } }, 200);
        }}, "record").start();
    }

    /** video recording: the old camera API's preview into MediaRecorder (camera source) for 2 s, then the file is read back */
    private void video() {
        try {   // a thumbnail of the bundled clip, as gallery and video apps show them
            long tt = SystemClock.uptimeMillis();
            android.content.res.AssetFileDescriptor afd = getResources().openRawResourceFd(R.raw.clip);
            android.media.MediaMetadataRetriever r = new android.media.MediaMetadataRetriever();
            r.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            android.graphics.Bitmap th = r.getScaledFrameAtTime(2000000, android.media.MediaMetadataRetriever.OPTION_CLOSEST_SYNC, 320, 320);
            say("thumbnail: " + (th == null ? "none" : th.getWidth() + "x" + th.getHeight()) + " in " + (SystemClock.uptimeMillis() - tt) + " ms, video "
                + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH) + "x" + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
                + ", " + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_FRAME_COUNT) + " frames");
            r.release();
            if (th != null) { android.widget.ImageView iv = new android.widget.ImageView(this); iv.setImageBitmap(th); stage.addView(iv); }
        } catch (Throwable t) { say("thumbnail crashed: " + t); }
        try {
            final long t0 = SystemClock.uptimeMillis();
            final android.hardware.Camera cam = android.hardware.Camera.open();
            cam.setPreviewTexture(new android.graphics.SurfaceTexture(0));
            cam.startPreview();
            new Thread(new Runnable() { public void run() {
                try {
                    Thread.sleep(500);
                    cam.unlock();
                    final java.io.File f = new java.io.File(getCacheDir(), "clip.mp4");
                    android.media.MediaRecorder mr = new android.media.MediaRecorder();
                    mr.setCamera(cam);
                    mr.setAudioSource(android.media.MediaRecorder.AudioSource.CAMCORDER);
                    mr.setVideoSource(android.media.MediaRecorder.VideoSource.CAMERA);
                    boolean hd = android.media.CamcorderProfile.hasProfile(0, android.media.CamcorderProfile.QUALITY_720P);
                    say("videorecord: 720p profile " + hd);
                    mr.setProfile(android.media.CamcorderProfile.get(hd ? android.media.CamcorderProfile.QUALITY_720P : android.media.CamcorderProfile.QUALITY_HIGH));
                    mr.setOutputFile(f.getAbsolutePath());
                    mr.prepare();
                    long t1 = SystemClock.uptimeMillis();
                    mr.start();
                    say("videorecord: started in " + (SystemClock.uptimeMillis() - t1) + " ms");
                    Thread.sleep(2000);
                    long t2 = SystemClock.uptimeMillis();
                    mr.stop(); mr.release();
                    say("videorecord: file " + f.length() + " bytes, stop took " + (SystemClock.uptimeMillis() - t2) + " ms");
                    try {
                        android.media.MediaMetadataRetriever r = new android.media.MediaMetadataRetriever();
                        r.setDataSource(f.getAbsolutePath());
                        say("videorecord: clip " + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH) + "x"
                            + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT) + ", "
                            + r.extractMetadata(android.media.MediaMetadataRetriever.METADATA_KEY_DURATION) + " ms");
                        r.release();
                    } catch (Throwable t) { say("videorecord: can't read the clip back: " + t); }
                } catch (Throwable t) { say("videorecord crashed: " + t); }
                runOnUiThread(new Runnable() { public void run() { cam.release(); } });
                next(new Runnable() { public void run() { speech(); } }, 200);
            }}, "video").start();
        } catch (Throwable t) { say("videorecord crashed: " + t); next(new Runnable() { public void run() { say("all checks done"); } }, 200); }
    }
    /** text to speech: one sentence, timed from speak() to its start and end */
    private void speech() {
        final long t0 = SystemClock.uptimeMillis();
        final android.speech.tts.TextToSpeech[] tts = new android.speech.tts.TextToSpeech[1];
        tts[0] = new android.speech.tts.TextToSpeech(this, new android.speech.tts.TextToSpeech.OnInitListener() { public void onInit(int status) {
            say("tts: ready " + status + " in " + (SystemClock.uptimeMillis() - t0) + " ms, English " + tts[0].setLanguage(java.util.Locale.UK));
            final long t1 = SystemClock.uptimeMillis();
            tts[0].setOnUtteranceProgressListener(new android.speech.tts.UtteranceProgressListener() {
                public void onStart(String id) { say("tts: speaking after " + (SystemClock.uptimeMillis() - t1) + " ms"); }
                public void onDone(String id) {
                    say("tts: finished after " + (SystemClock.uptimeMillis() - t1) + " ms");
                    tts[0].shutdown();
                    next(new Runnable() { public void run() { say("all checks done"); } }, 200);
                }
                public void onError(String id) { say("tts: error"); }
            });
            tts[0].speak("Media check finished.", android.speech.tts.TextToSpeech.QUEUE_FLUSH, null, "end");
        } });
    }
    private void decode(Surface out, long t0) {
        android.media.MediaExtractor x = new android.media.MediaExtractor();
        android.media.MediaCodec vc = null;
        try {
            android.content.res.AssetFileDescriptor afd = getResources().openRawResourceFd(R.raw.clip);
            x.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            int vt = -1;
            for (int i = 0; i < x.getTrackCount(); i++) {
                android.media.MediaFormat f = x.getTrackFormat(i);
                say("extractor: track " + i + " " + f.getString(android.media.MediaFormat.KEY_MIME));
                if (vt < 0 && f.getString(android.media.MediaFormat.KEY_MIME).startsWith("video/")) vt = i;
            }
            x.selectTrack(vt);
            android.media.MediaFormat f = x.getTrackFormat(vt);
            vc = android.media.MediaCodec.createDecoderByType(f.getString(android.media.MediaFormat.KEY_MIME));
            vc.configure(f, out, null, 0);
            vc.start();
            android.media.MediaCodec.BufferInfo bi = new android.media.MediaCodec.BufferInfo();
            boolean inEnd = false; int shown = 0; long start = -1;
            while (decoding) {
                if (!inEnd) {
                    int ii = vc.dequeueInputBuffer(10000);
                    if (ii >= 0) {
                        java.nio.ByteBuffer b = vc.getInputBuffer(ii);
                        int n = x.readSampleData(b, 0);
                        if (n < 0) { vc.queueInputBuffer(ii, 0, 0, 0, android.media.MediaCodec.BUFFER_FLAG_END_OF_STREAM); inEnd = true; }
                        else { vc.queueInputBuffer(ii, 0, n, x.getSampleTime(), 0); x.advance(); }
                    }
                }
                int oi = vc.dequeueOutputBuffer(bi, 10000);
                if (oi >= 0) {
                    if (start < 0) { start = SystemClock.uptimeMillis(); say("extractor: first frame in " + (start - t0) + " ms"); }
                    long wait = bi.presentationTimeUs / 1000 - (SystemClock.uptimeMillis() - start);   // play at the clip's own speed
                    if (wait > 0) Thread.sleep(Math.min(wait, 100));
                    vc.releaseOutputBuffer(oi, bi.size > 0 || (bi.flags & 4) == 0);
                    if ((bi.flags & android.media.MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) break;
                    shown++;
                }
            }
            long ms = start < 0 ? 0 : SystemClock.uptimeMillis() - start;
            say("extractor: decoded " + shown + " frames in " + ms + " ms" + (ms > 0 ? ", " + Math.round(shown * 10000f / ms) / 10f + " fps" : ""));
        } catch (Throwable t) { say("extractor crashed: " + t); }
        finally { if (vc != null) try { vc.stop(); vc.release(); } catch (Throwable t) {} x.release(); }
    }

    @Override protected void onDestroy() { for (Runnable c : cleanup) try { c.run(); } catch (Throwable t) {} super.onDestroy(); }
}
