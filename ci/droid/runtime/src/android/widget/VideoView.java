package android.widget;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.util.Map;
import lab.droid.Droid;

/** Android's VideoView: a MediaPlayer showing in this view (AVPlayer on iPhone), sized to the video's shape, with an optional MediaController. */
public class VideoView extends SurfaceView implements MediaController.MediaPlayerControl {
    private Uri mUri; private Map<String, String> mHeaders;
    private MediaPlayer mMp; private boolean mPrepared, mStartWhenPrepared; private int mSeekWhenPrepared, mVw, mVh, mBuffer;
    private MediaController mMc;
    private MediaPlayer.OnPreparedListener mOnPrepared; private MediaPlayer.OnCompletionListener mOnCompletion;
    private MediaPlayer.OnErrorListener mOnError; private MediaPlayer.OnInfoListener mOnInfo;

    public VideoView(Context c) { this(c, null); }
    public VideoView(Context c, AttributeSet a) { this(c, a, 0); }
    public VideoView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public VideoView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); setFocusable(true); }

    @Override protected void onMeasure(int ws, int hs) {
        int w = getDefaultSize(mVw, ws), h = getDefaultSize(mVh, hs);
        if (mVw > 0 && mVh > 0) {
            int wm = MeasureSpec.getMode(ws), hm = MeasureSpec.getMode(hs), wsz = MeasureSpec.getSize(ws), hsz = MeasureSpec.getSize(hs);
            if (wm == MeasureSpec.EXACTLY && hm == MeasureSpec.EXACTLY) { w = wsz; h = hsz; if (mVw * h < w * mVh) w = h * mVw / mVh; else if (mVw * h > w * mVh) h = w * mVh / mVw; }
            else if (wm == MeasureSpec.EXACTLY) { w = wsz; h = w * mVh / mVw; if (hm == MeasureSpec.AT_MOST && h > hsz) h = hsz; }
            else if (hm == MeasureSpec.EXACTLY) { h = hsz; w = h * mVw / mVh; if (wm == MeasureSpec.AT_MOST && w > wsz) w = wsz; }
            else { w = mVw; h = mVh; if (hm == MeasureSpec.AT_MOST && h > hsz) { h = hsz; w = h * mVw / mVh; } if (wm == MeasureSpec.AT_MOST && w > wsz) { w = wsz; h = w * mVh / mVw; } }
        }
        setMeasuredDimension(w, h);
    }
    @Override public CharSequence getAccessibilityClassName() { return VideoView.class.getName(); }

    public void setVideoPath(String path) { setVideoURI(Uri.parse(path)); }
    public void setVideoURI(Uri u) { setVideoURI(u, null); }
    public void setVideoURI(Uri u, Map<String, String> headers) { mUri = u; mHeaders = headers; mSeekWhenPrepared = 0; openVideo(); requestLayout(); invalidate(); }
    public void setAudioFocusRequest(int focusGain) {}
    public void setAudioAttributes(AudioAttributes a) {}

    private void openVideo() {
        if (mUri == null) return;
        release(false);
        mMp = new MediaPlayer();
        mMp.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { public void onPrepared(MediaPlayer mp) {
            mPrepared = true;
            mVw = mp.getVideoWidth(); mVh = mp.getVideoHeight();
            if (mMc != null) mMc.setEnabled(true);
            if (mOnPrepared != null) mOnPrepared.onPrepared(mp);
            if (mSeekWhenPrepared != 0) seekTo(mSeekWhenPrepared);
            if (mVw > 0) requestLayout();
            if (mStartWhenPrepared) { start(); if (mMc != null) mMc.show(); }
            else if (mMc != null && !isPlaying() && (mSeekWhenPrepared != 0 || getCurrentPosition() > 0)) mMc.show(0);
        } });
        mMp.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { public void onVideoSizeChanged(MediaPlayer mp, int w, int h) { mVw = w; mVh = h; requestLayout(); } });
        mMp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { public void onCompletion(MediaPlayer mp) {
            mStartWhenPrepared = false; if (mMc != null) mMc.hide();
            if (mOnCompletion != null) mOnCompletion.onCompletion(mp);
        } });
        mMp.setOnErrorListener(new MediaPlayer.OnErrorListener() { public boolean onError(MediaPlayer mp, int what, int extra) {
            Droid.log("VideoView: can't play " + mUri);
            mStartWhenPrepared = false; if (mMc != null) mMc.hide();
            if (mOnError != null && mOnError.onError(mp, what, extra)) return true;
            if (getWindowToken() != null) Toast.makeText(getContext(), "Can't play this video.", Toast.LENGTH_SHORT).show();
            if (mOnCompletion != null) mOnCompletion.onCompletion(mp);
            return true;
        } });
        mMp.setOnInfoListener(new MediaPlayer.OnInfoListener() { public boolean onInfo(MediaPlayer mp, int what, int extra) { return mOnInfo != null && mOnInfo.onInfo(mp, what, extra); } });
        mMp.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { public void onBufferingUpdate(MediaPlayer mp, int p) { mBuffer = p; } });
        try {
            mMp.setDataSource(getContext(), mUri, mHeaders);
            mMp.setDisplay(getHolder());
            mMp.setScreenOnWhilePlaying(true);
            mMp.prepareAsync();
            attachController();
        } catch (Throwable t) {
            Droid.log("VideoView: " + t);
            if (mOnError != null) mOnError.onError(mMp, MediaPlayer.MEDIA_ERROR_UNKNOWN, 0);
        }
    }
    private void release(boolean clearTarget) {
        if (mMp != null) { mMp.release(); mMp = null; }
        mPrepared = false;
        if (clearTarget) mStartWhenPrepared = false;
    }
    public void stopPlayback() { release(true); mUri = null; }
    public void suspend() { release(false); }
    public void resume() { openVideo(); }

    public void setMediaController(MediaController c) { if (mMc != null) mMc.hide(); mMc = c; attachController(); }
    private void attachController() {
        if (mMc == null) return;
        mMc.setMediaPlayer(this);
        mMc.setAnchorView(getParent() instanceof android.view.View ? (android.view.View) getParent() : this);
        mMc.setEnabled(mPrepared);
    }
    @Override public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() == MotionEvent.ACTION_UP && mMc != null && mPrepared) { if (mMc.isShowing()) mMc.hide(); else mMc.show(); }
        return true;
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener l) { mOnPrepared = l; }
    public void setOnCompletionListener(MediaPlayer.OnCompletionListener l) { mOnCompletion = l; }
    public void setOnErrorListener(MediaPlayer.OnErrorListener l) { mOnError = l; }
    public void setOnInfoListener(MediaPlayer.OnInfoListener l) { mOnInfo = l; }

    // ---- MediaPlayerControl ----
    public void start() { if (mPrepared && mMp != null) mMp.start(); mStartWhenPrepared = true; }
    public void pause() { if (mPrepared && mMp != null && mMp.isPlaying()) mMp.pause(); mStartWhenPrepared = false; }
    public int getDuration() { return mPrepared && mMp != null ? Math.max(-1, mMp.getDuration()) : -1; }
    public int getCurrentPosition() { return mPrepared && mMp != null ? mMp.getCurrentPosition() : 0; }
    public void seekTo(int ms) { if (mPrepared && mMp != null) { mMp.seekTo(ms); mSeekWhenPrepared = 0; } else mSeekWhenPrepared = ms; }
    public boolean isPlaying() { return mPrepared && mMp != null && mMp.isPlaying(); }
    public int getBufferPercentage() { return mMp != null ? mBuffer : 0; }
    public boolean canPause() { return true; }
    public boolean canSeekBackward() { return true; }
    public boolean canSeekForward() { return true; }
    public int getAudioSessionId() { return mMp != null ? mMp.getAudioSessionId() : 0; }
}
