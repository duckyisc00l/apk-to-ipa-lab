package android.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.Droid;

/** The row of tab labels in a TabHost: the selected one is underlined in the accent colour. */
public class TabWidget extends LinearLayout {
    interface OnTabSelectionChanged { void onTabSelectionChanged(int index, boolean clicked); }
    private int mSelected = -1;
    private boolean mStrip = true;
    private Drawable mLeft, mRight;
    OnTabSelectionChanged lab$listener;

    public TabWidget(Context c) { this(c, null); }
    public TabWidget(Context c, AttributeSet a) { this(c, a, 0); }
    public TabWidget(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public TabWidget(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        setOrientation(HORIZONTAL);
        if (a == null || a.getAttributeValue("http://schemas.android.com/apk/res/android", "id") == null) setId(0x01020013);
    }
    public View getChildTabViewAt(int i) { return i < 0 || i >= getChildCount() ? null : getChildAt(i); }
    public int getTabCount() { return getChildCount(); }
    public void setDividerDrawable(int resId) {}
    public void setLeftStripDrawable(Drawable d) { mLeft = d; }
    public void setLeftStripDrawable(int resId) {}
    public Drawable getLeftStripDrawable() { return mLeft; }
    public void setRightStripDrawable(Drawable d) { mRight = d; }
    public void setRightStripDrawable(int resId) {}
    public Drawable getRightStripDrawable() { return mRight; }
    public void setStripEnabled(boolean e) { mStrip = e; lab$mark(); }
    public boolean isStripEnabled() { return mStrip; }
    public void setCurrentTab(int i) {
        if (i < 0 || i >= getChildCount() || i == mSelected) return;
        if (mSelected >= 0 && mSelected < getChildCount()) getChildAt(mSelected).setSelected(false);
        mSelected = i;
        getChildAt(i).setSelected(true);
        lab$mark();
    }
    public void focusCurrentTab(int i) { setCurrentTab(i); if (i >= 0 && i < getChildCount()) getChildAt(i).requestFocus(); }

    @Override public void addView(View child) {
        if (child.getLayoutParams() == null) child.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        child.setFocusable(true); child.setClickable(true);
        super.addView(child);
        final int index = getChildCount() - 1;
        child.setOnClickListener(new OnClickListener() { public void onClick(View v) { if (lab$listener != null) lab$listener.onTabSelectionChanged(index, true); } });
        lab$mark();
    }
    @Override public void removeAllViews() { super.removeAllViews(); mSelected = -1; }

    /** Android draws a strip under the selected tab; here each tab view carries it as its own bottom bar. */
    private void lab$mark() {
        for (int i = 0; i < getChildCount(); i++) {
            View v = getChildAt(i);
            if (v instanceof TextView && v.getTag(0x7d01fff1) != null) {
                TextView t = (TextView) v;
                boolean on = mStrip && i == mSelected;
                t.setTextColor(i == mSelected ? Droid.accent() : 0x99000000);
                t.setBackground(new Strip(on));
            }
        }
    }

    /** White with the accent bar along the bottom when selected. */
    static final class Strip extends Drawable {
        private final boolean on;
        Strip(boolean on) { this.on = on; }
        @Override public void draw(android.graphics.Canvas c) {
            android.graphics.Rect r = getBounds();
            android.graphics.Paint p = new android.graphics.Paint();
            p.setColor(0xFFFFFFFF); c.drawRect(r.left, r.top, r.right, r.bottom, p);
            if (on) { p.setColor(Droid.accent()); c.drawRect(r.left, r.bottom - 2 * Droid.res.density(), r.right, r.bottom, p); }
        }
        @Override public void setAlpha(int a) {}
        @Override public void setColorFilter(android.graphics.ColorFilter f) {}
        @Override public int getOpacity() { return -1; }
    }
}
