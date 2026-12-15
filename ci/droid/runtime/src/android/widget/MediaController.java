package android.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.Droid;

/** Android's play/pause bar for a video: rewind, play/pause, fast forward and a seek bar with times, shown over the bottom of the anchor view. */
public class MediaController extends FrameLayout {
    public interface MediaPlayerControl {
        void start(); void pause(); int getDuration(); int getCurrentPosition(); void seekTo(int pos); boolean isPlaying(); int getBufferPercentage();
        boolean canPause(); boolean canSeekBackward(); boolean canSeekForward(); int getAudioSessionId();
    }
    private MediaPlayerControl mPlayer; private View mAnchor; private PopupWindow mPopup; private final boolean mFfwd;
    private LinearLayout mBar; private TextView mPlay, mNow, mEnd, mPrev, mNext; private SeekBar mSeek; private boolean mDragging, mEnabled = true;
    private View.OnClickListener mPrevL, mNextL;
    private final Runnable mHide = new Runnable() { public void run() { hide(); } };
    private final Runnable mTick = new Runnable() { public void run() { if (isShowing()) { update(); if (mPlayer != null && mPlayer.isPlaying()) Droid.be.post(this, 500); } } };

    public MediaController(Context c) { this(c, true); }
    public MediaController(Context c, AttributeSet a) { super(c, a); mFfwd = true; }
    public MediaController(Context c, boolean useFastForward) { super(c); mFfwd = useFastForward; }

    public void setMediaPlayer(MediaPlayerControl p) { mPlayer = p; update(); }
    public void setAnchorView(View v) { mAnchor = v; }
    private float dp(float v) { return v * getResources().getDisplayMetrics().density; }
    private TextView button(String label, View.OnClickListener l) {
        TextView b = new TextView(getContext()); b.setText(label); b.setTextColor(0xFFFFFFFF); b.setTextSize(22); b.setGravity(Gravity.CENTER);
        b.setPadding((int) dp(14), (int) dp(6), (int) dp(14), (int) dp(6)); b.setOnClickListener(l); b.setContentDescription(label);
        return b;
    }
    private void build() {
        if (mBar != null) return;
        mBar = new LinearLayout(getContext()); mBar.setOrientation(LinearLayout.VERTICAL); mBar.setBackground(new ColorDrawable(0xCC000000));
        LinearLayout row = new LinearLayout(getContext()); row.setGravity(Gravity.CENTER);
        if (mPrevL != null) row.addView(mPrev = button("⏮", mPrevL));
        if (mFfwd) row.addView(button("⏪", new View.OnClickListener() { public void onClick(View v) { if (mPlayer != null) { mPlayer.seekTo(Math.max(0, mPlayer.getCurrentPosition() - 5000)); update(); show(); } } }));
        row.addView(mPlay = button("▶", new View.OnClickListener() { public void onClick(View v) { doPauseResume(); show(); } }));
        if (mFfwd) row.addView(button("⏩", new View.OnClickListener() { public void onClick(View v) { if (mPlayer != null) { mPlayer.seekTo(mPlayer.getCurrentPosition() + 15000); update(); show(); } } }));
        if (mNextL != null) row.addView(mNext = button("⏭", mNextL));
        mBar.addView(row, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout times = new LinearLayout(getContext()); times.setGravity(Gravity.CENTER_VERTICAL); times.setPadding((int) dp(8), 0, (int) dp(8), (int) dp(6));
        mNow = new TextView(getContext()); mNow.setTextColor(0xFFFFFFFF); mNow.setTextSize(13);
        mEnd = new TextView(getContext()); mEnd.setTextColor(0xFFFFFFFF); mEnd.setTextSize(13);
        mSeek = new SeekBar(getContext()); mSeek.setMax(1000);
        mSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean user) { if (user && mPlayer != null) { int d = mPlayer.getDuration(); if (d > 0) { mPlayer.seekTo((int) ((long) d * p / 1000)); mNow.setText(time((int) ((long) d * p / 1000))); } } }
            public void onStartTrackingTouch(SeekBar s) { mDragging = true; show(3600000); }
            public void onStopTrackingTouch(SeekBar s) { mDragging = false; update(); show(); }
        });
        times.addView(mNow); times.addView(mSeek, new LinearLayout.LayoutParams(0, -2, 1)); times.addView(mEnd);
        mBar.addView(times, new LinearLayout.LayoutParams(-1, -2));
        update();
    }
    static String time(int ms) {
        int s = Math.max(0, ms) / 1000, h = s / 3600, m = s / 60 % 60; s %= 60;
        return h > 0 ? String.format("%d:%02d:%02d", h, m, s) : String.format("%02d:%02d", m, s);
    }
    private void update() {
        if (mBar == null || mPlayer == null) return;
        mPlay.setText(mPlayer.isPlaying() ? "⏸" : "▶");
        int pos = mPlayer.getCurrentPosition(), d = mPlayer.getDuration();
        if (!mDragging && d > 0) mSeek.setProgress((int) (1000L * pos / d));
        mSeek.setSecondaryProgress(mPlayer.getBufferPercentage() * 10);
        mNow.setText(time(pos)); mEnd.setText(time(d));
    }
    private void doPauseResume() { if (mPlayer == null) return; if (mPlayer.isPlaying()) mPlayer.pause(); else mPlayer.start(); update(); }

    public void show() { show(3000); }
    public void show(int timeout) {
        if (mAnchor == null || !mEnabled) return;
        build();
        if (mPopup == null || !mPopup.isShowing()) {
            int w = Math.max(1, mAnchor.getWidth());
            mBar.measure(MeasureSpec.makeMeasureSpec(w, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
            mPopup = new PopupWindow(mBar, w, ViewGroup.LayoutParams.WRAP_CONTENT);
            mPopup.showAsDropDown(mAnchor, 0, -mBar.getMeasuredHeight());
        }
        update();
        Droid.be.post(mTick, 500);
        removeCallbacks(mHide);
        if (timeout > 0) postDelayed(mHide, timeout);
    }
    public boolean isShowing() { return mPopup != null && mPopup.isShowing(); }
    public void hide() { removeCallbacks(mHide); if (mPopup != null) { mPopup.dismiss(); mPopup = null; } }
    @Override public void setEnabled(boolean e) { mEnabled = e; super.setEnabled(e); if (!e) hide(); }
    public void setPrevNextListeners(View.OnClickListener next, View.OnClickListener prev) { mNextL = next; mPrevL = prev; mBar = null; }
    @Override public CharSequence getAccessibilityClassName() { return MediaController.class.getName(); }
}
