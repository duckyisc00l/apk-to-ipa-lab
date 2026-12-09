package android.widget;

import android.content.Context;
import android.view.*;
import lab.droid.Droid;

/** A toast: a rounded dark label near the bottom of the screen for 2 or 3.5 seconds. */
public class Toast {
    public static final int LENGTH_SHORT = 0, LENGTH_LONG = 1;
    private final Context mContext;
    private CharSequence mText;
    private int mDuration, mGravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL, mX, mY = -1;
    private View mView;
    private View mShown;
    private static Toast sCurrent;
    private final Runnable mHide = new Runnable() { public void run() { hide(); } };

    public Toast(Context context) { mContext = context; }
    public static Toast makeText(Context c, CharSequence text, int duration) { Toast t = new Toast(c); t.mText = text; t.mDuration = duration; return t; }
    public static Toast makeText(Context c, int resId, int duration) { return makeText(c, c.getResources().getText(resId), duration); }
    public void setText(CharSequence s) { mText = s; }
    public void setText(int resId) { mText = mContext.getResources().getText(resId); }
    public void setDuration(int d) { mDuration = d; }
    public int getDuration() { return mDuration; }
    public void setGravity(int g, int x, int y) { mGravity = g; mX = x; mY = y; }
    public int getGravity() { return mGravity; }
    public void setView(View v) { mView = v; }
    public View getView() { return mView; }
    public void setMargin(float h, float v) {}
    public void addCallback(Object cb) {}

    public void show() {
        Droid.log("droid-toast: " + mText);
        Droid.runOnMain(new Runnable() { public void run() {
            if (sCurrent != null) sCurrent.hide();
            sCurrent = Toast.this;
            float d = Droid.res.density();
            View content = mView;
            if (content == null) {
                TextView tv = new TextView(Droid.app);
                tv.setText(mText); tv.setTextColor(0xFFFFFFFF); tv.setTextSize(14);
                tv.setPadding(Math.round(16 * d), Math.round(10 * d), Math.round(16 * d), Math.round(10 * d));
                android.graphics.drawable.GradientDrawable bg = new android.graphics.drawable.GradientDrawable();
                bg.setColor(0xE6323232); bg.setCornerRadius(20 * d); tv.setBackground(bg);
                content = tv;
            }
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-2, -2, mGravity);
            lp.bottomMargin = mY >= 0 && (mGravity & Gravity.VERTICAL_GRAVITY_MASK) == Gravity.BOTTOM ? mY + Math.round(48 * d) : Math.round(64 * d);
            lp.topMargin = (mGravity & Gravity.VERTICAL_GRAVITY_MASK) == Gravity.TOP ? Math.max(mY, 0) + Math.round(24 * d) : 0;
            lp.leftMargin = lp.rightMargin = Math.round(24 * d);
            if (content.getParent() != null) ((ViewGroup) content.getParent()).removeView(content);
            mShown = content;
            Droid.addOverlay(content, lp);
            Droid.be.post(mHide, mDuration == LENGTH_LONG ? 3500 : 2000);
        }});
    }
    void hide() { if (mShown != null) { Droid.removeOverlay(mShown); mShown = null; } if (sCurrent == this) sCurrent = null; }
    public void cancel() { Droid.runOnMain(mHide); }
    public interface Callback {}
}
