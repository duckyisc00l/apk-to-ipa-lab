package android.graphics.drawable;

import android.content.res.*;
import android.graphics.*;
import android.util.AttributeSet;
import java.io.InputStream;
import lab.droid.*;

/** Base drawable. lab$bg() tells a native view how to show it as a background; draw(Canvas) paints it for custom views. */
public abstract class Drawable {
    public interface Callback { void invalidateDrawable(Drawable who); void scheduleDrawable(Drawable who, Runnable what, long when); void unscheduleDrawable(Drawable who, Runnable what); }
    public static abstract class ConstantState { public abstract Drawable newDrawable(); public Drawable newDrawable(Resources r) { return newDrawable(); } public Drawable newDrawable(Resources r, Resources.Theme t) { return newDrawable(); } public int getChangingConfigurations() { return 0; } public boolean canApplyTheme() { return false; } }
    private final Rect mBounds = new Rect();
    private int[] mState = new int[0];
    private int mLevel, mAlpha = 255;
    private boolean mVisible = true;
    protected int lab$tint;
    private Callback mCallback;
    private ColorFilter mColorFilter;

    public Drawable() {}
    public abstract void draw(Canvas canvas);
    public abstract void setAlpha(int alpha);
    public abstract void setColorFilter(ColorFilter cf);
    public abstract int getOpacity();
    public int getAlpha() { return mAlpha; }
    protected void lab$alpha(int a) { mAlpha = a; }
    public void setColorFilter(int color, PorterDuff.Mode mode) { boolean ch = lab$tint != color; lab$tint = color; setColorFilter(new PorterDuffColorFilter(color, mode)); if (ch) invalidateSelf(); }
    public ColorFilter getColorFilter() { return mColorFilter; }
    public void clearColorFilter() { boolean ch = lab$tint != 0; lab$tint = 0; setColorFilter(null); if (ch) invalidateSelf(); }
    public void setTint(int tint) { if (lab$tint != tint) { lab$tint = tint; invalidateSelf(); } }
    /** the tint the native side should paint this drawable's image with, 0 = none */
    public int lab$tintColor() { return lab$tint; }
    private boolean lab$filterTinted;
    /** A colour filter (how Material and AppCompat tint icons) acts as this drawable's tint; clearing it clears only a tint it set. */
    protected final void lab$filterTint(ColorFilter cf) {
        if (cf instanceof PorterDuffColorFilter) { lab$tint = ((PorterDuffColorFilter) cf).lab$color(); lab$filterTinted = true; }
        else if (cf == null && lab$filterTinted) { lab$tint = 0; lab$filterTinted = false; }
        else return;
        invalidateSelf();
    }
    private ColorStateList mTintList;
    private static final int[] LAB_ENABLED = { 16842910 };   // android.R.attr.state_enabled
    /** keeps the list and re-picks on state changes, as Android does; before any state is set the drawable is taken to be on an enabled view */
    public void setTintList(ColorStateList t) { mTintList = t; if (t != null) setTint(t.getColorForState(mState.length == 0 ? LAB_ENABLED : mState, t.getDefaultColor())); }
    public void setTintMode(PorterDuff.Mode m) {}
    public void setTintBlendMode(BlendMode m) {}
    public void setBounds(int l, int t, int r, int b) { if (mBounds.left != l || mBounds.top != t || mBounds.right != r || mBounds.bottom != b) { mBounds.set(l, t, r, b); onBoundsChange(mBounds); } }
    public void setBounds(Rect b) { setBounds(b.left, b.top, b.right, b.bottom); }
    public final void copyBounds(Rect out) { out.set(mBounds); }
    public final Rect copyBounds() { return new Rect(mBounds); }
    public final Rect getBounds() { return mBounds; }
    public Rect getDirtyBounds() { return mBounds; }
    protected void onBoundsChange(Rect b) {}
    public int getIntrinsicWidth() { return -1; }
    public int getIntrinsicHeight() { return -1; }
    public int getMinimumWidth() { int w = getIntrinsicWidth(); return w > 0 ? w : 0; }
    public int getMinimumHeight() { int h = getIntrinsicHeight(); return h > 0 ? h : 0; }
    public boolean getPadding(Rect padding) { padding.set(0, 0, 0, 0); return false; }
    public Insets getOpticalInsets() { return Insets.NONE; }
    public void getOutline(Outline o) { o.setRect(mBounds); }
    public boolean isStateful() { return false; }
    public boolean setState(int[] stateSet) { if (java.util.Arrays.equals(mState, stateSet)) return false; mState = stateSet == null ? new int[0] : stateSet; boolean c = onStateChange(stateSet); if (mTintList != null && mTintList.isStateful()) { setTintList(mTintList); c = true; } return c; }
    public int[] getState() { return mState; }
    protected boolean onStateChange(int[] state) { return false; }
    public void jumpToCurrentState() {}
    public Drawable getCurrent() { return this; }
    public final boolean setLevel(int level) { if (mLevel == level) return false; mLevel = level; return onLevelChange(level); }
    public final int getLevel() { return mLevel; }
    protected boolean onLevelChange(int level) { return false; }
    public boolean setVisible(boolean visible, boolean restart) { boolean c = mVisible != visible; mVisible = visible; return c; }
    public final boolean isVisible() { return mVisible; }
    public void setAutoMirrored(boolean m) {}
    public boolean isAutoMirrored() { return false; }
    public void setDither(boolean d) {}
    public void setFilterBitmap(boolean f) {}
    public boolean isFilterBitmap() { return true; }
    public void setHotspot(float x, float y) {}
    private android.graphics.Rect lab$hotspot;
    public void setHotspotBounds(int l, int t, int r, int b) { if (lab$hotspot == null) lab$hotspot = new android.graphics.Rect(); lab$hotspot.set(l, t, r, b); }
    public void getHotspotBounds(android.graphics.Rect out) { out.set(lab$hotspot != null ? lab$hotspot : getBounds()); }
    public boolean setLayoutDirection(int d) { return false; }
    public int getLayoutDirection() { return 0; }
    public int getChangingConfigurations() { return 0; }
    public void setChangingConfigurations(int c) {}
    public final void setCallback(Callback cb) { mCallback = cb; }
    public Callback getCallback() { return mCallback; }
    public void invalidateSelf() { if (mCallback != null) mCallback.invalidateDrawable(this); }
    public void scheduleSelf(Runnable what, long when) { if (mCallback != null) mCallback.scheduleDrawable(this, what, when); }
    public void unscheduleSelf(Runnable what) { if (mCallback != null) mCallback.unscheduleDrawable(this, what); }
    public Drawable mutate() { return this; }
    public ConstantState getConstantState() { final Drawable self = this; return new ConstantState() { public Drawable newDrawable() { return self; } }; }
    public boolean canApplyTheme() { return false; }
    public void applyTheme(Resources.Theme t) {}
    public void inflate(Resources r, org.xmlpull.v1.XmlPullParser p, AttributeSet a) {}
    public void inflate(Resources r, org.xmlpull.v1.XmlPullParser p, AttributeSet a, Resources.Theme t) {}
    public Region getTransparentRegion() { return null; }
    public static int resolveOpacity(int a, int b) { return a == b ? a : PixelFormat.TRANSLUCENT; }
    public static Drawable createFromPath(String path) { int[] wh = Droid.be.imageSize(path); return wh == null ? null : new BitmapDrawable(null, Bitmap.lab$file(path, wh[0], wh[1])); }
    public static Drawable createFromStream(InputStream is, String srcName) { Bitmap b = BitmapFactory.decodeStream(is); return b == null ? null : new BitmapDrawable(null, b); }
    public static Drawable createFromXml(Resources r, org.xmlpull.v1.XmlPullParser p) { Droid.missing("Drawable.createFromXml"); return new ColorDrawable(0); }
    /** how a native view shows this drawable as its background (null = nothing) */
    public Bg lab$bg() { return null; }
    /** state ids of the drawable's current state */
    protected int[] lab$state() { return mState; }
}
