package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import lab.droid.*;

/**
 * Android's number wheel, built from plain views: the value before (tap to step down),
 * the current value in an EditText with Android's id numberpicker_input, and the value after
 * (tap to step up). A vertical drag over the picker turns the wheel one step per row.
 */
public class NumberPicker extends LinearLayout {
    public interface OnValueChangeListener { void onValueChange(NumberPicker picker, int oldVal, int newVal); }
    public interface OnScrollListener {
        int SCROLL_STATE_IDLE = 0, SCROLL_STATE_TOUCH_SCROLL = 1, SCROLL_STATE_FLING = 2;
        void onScrollStateChange(NumberPicker view, int scrollState);
    }
    public interface Formatter { String format(int value); }

    private int mMin = 0, mMax = 0, mValue = 0;
    private boolean mWrap = true;
    private String[] mDisplayed;
    private Formatter mFormatter;
    private OnValueChangeListener mOnChange;
    private OnScrollListener mOnScroll;
    private final TextView mPrev, mNext;
    private final EditText mInput;
    private int mTextColor = 0xDE000000;
    private float mTextSizePx;
    private int mDividerHeight;

    public NumberPicker(Context c) { this(c, null); }
    public NumberPicker(Context c, AttributeSet a) { this(c, a, 0); }
    public NumberPicker(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public NumberPicker(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER_HORIZONTAL);
        float d = Droid.res.density();
        mDividerHeight = Math.round(2 * d);
        mTextSizePx = 18 * d;
        int row = Math.round(48 * d), w = Math.round(64 * d);
        mPrev = row(c); mNext = row(c);
        mInput = new EditText(c);
        mInput.setId(Framework.id("id", "numberpicker_input"));
        mInput.setGravity(Gravity.CENTER); mInput.setSingleLine(true); mInput.setBackground(null);
        mInput.setTextSize(20); mInput.setTextColor(mTextColor);
        mInput.setFocusable(false); mInput.setPadding(0, 0, 0, 0);
        mPrev.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { step(-1); } });
        mNext.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { step(1); } });
        addView(mPrev, new LinearLayout.LayoutParams(w, row));
        View top = divider(c); addView(top, new LinearLayout.LayoutParams(w, mDividerHeight));
        addView(mInput, new LinearLayout.LayoutParams(w, row));
        View bottom = divider(c); addView(bottom, new LinearLayout.LayoutParams(w, mDividerHeight));
        addView(mNext, new LinearLayout.LayoutParams(w, row));
        lab$show();
    }
    private TextView row(Context c) {
        TextView t = new TextView(c); t.setGravity(Gravity.CENTER); t.setTextSize(16); t.setTextColor(0x61000000); t.setSingleLine(true);
        return t;
    }
    private View divider(Context c) { View v = new View(c); v.setBackgroundColor(Droid.accent()); return v; }

    private boolean wraps() { return mWrap && mMax - mMin + 1 >= 3; }
    private int around(int v) {
        if (v > mMax) return wraps() ? mMin + (v - mMax - 1) % (mMax - mMin + 1) : mMax;
        if (v < mMin) return wraps() ? mMax - (mMin - v - 1) % (mMax - mMin + 1) : mMin;
        return v;
    }
    private String label(int v) {
        if (mDisplayed != null) { int i = v - mMin; return i >= 0 && i < mDisplayed.length ? mDisplayed[i] : ""; }
        if (mFormatter != null) { String s = mFormatter.format(v); return s == null ? "" : s; }
        return String.valueOf(v);
    }
    private void lab$show() {
        if (mInput == null) return;
        mInput.setText(label(mValue));
        boolean hasPrev = wraps() || mValue > mMin, hasNext = wraps() || mValue < mMax;
        mPrev.setText(hasPrev && mMax > mMin ? label(around(mValue - 1)) : "");
        mNext.setText(hasNext && mMax > mMin ? label(around(mValue + 1)) : "");
    }
    /** a user step: changes the value and tells the listener, as Android's wheel does */
    void step(int by) {
        if (!isEnabled() || mMax <= mMin) return;
        int nv = around(mValue + by);
        if (!wraps()) nv = Math.max(mMin, Math.min(mMax, mValue + by));
        if (nv == mValue) return;
        int old = mValue; mValue = nv; lab$show();
        if (mOnChange != null) mOnChange.onValueChange(this, old, nv);
    }

    // ---- dragging the wheel ----
    private float mDownY; private int mDragged;
    @Override public boolean onInterceptTouchEvent(MotionEvent e) {
        if (e.getAction() == MotionEvent.ACTION_DOWN) { mDownY = e.getY(); mDragged = 0; return false; }
        return e.getAction() == MotionEvent.ACTION_MOVE && Math.abs(e.getY() - mDownY) > 8 * Droid.res.density();
    }
    @Override public boolean onTouchEvent(MotionEvent e) {
        if (!isEnabled()) return false;
        float row = 48 * Droid.res.density();
        switch (e.getAction()) {
            case MotionEvent.ACTION_DOWN: mDownY = e.getY(); mDragged = 0; return true;
            case MotionEvent.ACTION_MOVE: {
                int rows = (int) ((mDownY - e.getY()) / row);
                if (rows != mDragged) {
                    if (mDragged == 0 && mOnScroll != null) mOnScroll.onScrollStateChange(this, OnScrollListener.SCROLL_STATE_TOUCH_SCROLL);
                    step(rows - mDragged); mDragged = rows;
                }
                return true;
            }
            case MotionEvent.ACTION_UP: case MotionEvent.ACTION_CANCEL:
                if (mDragged != 0 && mOnScroll != null) mOnScroll.onScrollStateChange(this, OnScrollListener.SCROLL_STATE_IDLE);
                mDragged = 0; return true;
        }
        return true;
    }

    // ---- Android's API ----
    public void setOnValueChangedListener(OnValueChangeListener l) { mOnChange = l; }
    public void setOnScrollListener(OnScrollListener l) { mOnScroll = l; }
    public void setFormatter(Formatter f) { mFormatter = f; lab$show(); }
    public void setValue(int v) { mValue = Math.max(mMin, Math.min(mMax, v)); lab$show(); }
    public int getValue() { return mValue; }
    public int getMinValue() { return mMin; }
    public void setMinValue(int v) {
        if (v < 0) throw new IllegalArgumentException("minValue must be >= 0");
        mMin = v; if (mMax < mMin) mMax = mMin; if (mValue < mMin) mValue = mMin; lab$show();
    }
    public int getMaxValue() { return mMax; }
    public void setMaxValue(int v) {
        if (v < 0) throw new IllegalArgumentException("maxValue must be >= 0");
        mMax = v; if (mMin > mMax) mMin = mMax; if (mValue > mMax) mValue = mMax; lab$show();
    }
    public String[] getDisplayedValues() { return mDisplayed; }
    public void setDisplayedValues(String[] v) { mDisplayed = v; lab$show(); }
    public boolean getWrapSelectorWheel() { return wraps(); }
    public void setWrapSelectorWheel(boolean w) { mWrap = w; lab$show(); }
    public void setOnLongPressUpdateInterval(long ms) {}
    @Override public void setEnabled(boolean e) { super.setEnabled(e); if (mPrev == null) return; mPrev.setEnabled(e); mNext.setEnabled(e); mInput.setEnabled(e); }
    @Override public boolean performClick() { step(1); return true; }
    @Override public boolean performLongClick() { return super.performLongClick(); }
    public void setTextColor(int c) { mTextColor = c; mInput.setTextColor(c); mPrev.setTextColor((c & 0xFFFFFF) | 0x61000000); mNext.setTextColor((c & 0xFFFFFF) | 0x61000000); }
    public int getTextColor() { return mTextColor; }
    public void setTextSize(float px) { mTextSizePx = px; mInput.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX, px); }
    public float getTextSize() { return mTextSizePx; }
    public void setSelectionDividerHeight(int h) { mDividerHeight = h; getChildAt(1).getLayoutParams().height = h; getChildAt(3).getLayoutParams().height = h; requestLayout(); }
    public int getSelectionDividerHeight() { return mDividerHeight; }
    public int getSolidColor() { return 0; }
    @Override public CharSequence getAccessibilityClassName() { return NumberPicker.class.getName(); }
}
