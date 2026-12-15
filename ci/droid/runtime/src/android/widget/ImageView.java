package android.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.*;
import android.graphics.drawable.*;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import lab.droid.*;

public class ImageView extends View {
    public enum ScaleType { MATRIX, FIT_XY, FIT_START, FIT_CENTER, FIT_END, CENTER, CENTER_CROP, CENTER_INSIDE }
    private Drawable mDrawable;
    private ScaleType mScale = ScaleType.FIT_CENTER;
    private boolean mAdjust;
    private int mMaxW = Integer.MAX_VALUE, mMaxH = Integer.MAX_VALUE, mAlpha = 255;

    public ImageView(Context c) { this(c, null); }
    public ImageView(Context c, AttributeSet a) { this(c, a, 0); }
    public ImageView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ImageView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a == null && lab$defAttrs != null) a = lab$defAttrs;
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            String src = at.get("src"); if (src == null) src = at.get("srcCompat");
            if (src != null) { mDrawable = Drawables.from(src, c.getTheme().lab$style); if (mDrawable != null) mDrawable.setState(getDrawableState()); }
            Object st = at.resolved("scaleType");
            if (st != null) mScale = lab$scale(st.toString());
            mAdjust = at.bool("adjustViewBounds", false);
            if (at.has("maxWidth")) mMaxW = Math.round(at.dimen("maxWidth", 0));
            if (at.has("maxHeight")) mMaxH = Math.round(at.dimen("maxHeight", 0));
            if (at.has("tint") && mDrawable != null) { String tv = at.get("tint"); int tc = tv != null && tv.startsWith("?") ? Drawables.themeColor(tv, c.getTheme().lab$style) : at.color("tint", 0); mDrawable.setTint(tc); }
        }
    }
    static ScaleType lab$scale(String s) {
        String[] names = { "matrix", "fitXY", "fitStart", "fitCenter", "fitEnd", "center", "centerCrop", "centerInside" };
        for (int i = 0; i < names.length; i++) if (names[i].equals(s) || String.valueOf(i).equals(s)) return ScaleType.values()[i];
        return ScaleType.FIT_CENTER;
    }
    @Override protected String lab$kind() { return "image"; }
    @Override protected void lab$initNative(NView n) { super.lab$initNative(n); lab$pushImage(); }
    /** the drawable is layered (a shape behind an icon, an inset dot): drawn by onDraw, not as one image */
    private boolean lab$drawn;
    void lab$pushImage() {
        if (!lab$hasNative()) return;
        lab$pushedTint = mDrawable == null ? 0 : mDrawable.lab$tintColor();
        Bg bg = Drawables.toBg(mDrawable);
        // layered, or a drawable only its own draw() knows (an app's letter avatar, a built-in icon): drawn by onDraw
        boolean drawn = mDrawable instanceof LayerDrawable && ((LayerDrawable) mDrawable).lab$needsDraw() || mDrawable != null && bg == null;
        if (drawn || lab$drawn) { lab$drawn = drawn; nv().setOwnerDraws(drawn); }
        if (drawn) { nv().setImage(null, 0, 0); nv().invalidate(); if (mAlpha != 255) nv().setAlpha(mAlpha / 255f); return; }
        if (bg != null && bg.image != null) nv().setImage(bg.image, mScale.ordinal(), bg.tint);
        else { nv().setImage(null, 0, 0); if (bg != null && getBackground() == null) nv().setBackground(bg); }
        if (mAlpha != 255) nv().setAlpha(mAlpha / 255f);
    }

    public void setImageResource(int resId) { setImageDrawable(resId == 0 ? null : getContext().getResources().getDrawable(resId)); }
    public void setImageDrawable(Drawable d) { if (mDrawable != null && mDrawable != d && mDrawable.getCallback() == this) mDrawable.setCallback(null); mDrawable = d; if (d != null) d.setCallback(this); if (d != null && lab$tintList != null) d.setTint(lab$tintList.getColorForState(getDrawableState(), lab$tintList.getDefaultColor())); if (d != null && d.isStateful()) d.setState(getDrawableState()); lab$pushImage(); requestLayout(); }
    // a selector src (state_enabled / state_pressed items) follows the view's state, as on Android
    @Override protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (mDrawable != null && mDrawable.isStateful() && mDrawable.setState(getDrawableState())) { lab$pushImage(); requestLayout(); }
        if (lab$tintList != null && lab$tintList.isStateful() && mDrawable != null && lab$tintList.getColorForState(getDrawableState(), lab$tintList.getDefaultColor()) != mDrawable.lab$tintColor()) setImageTintList(lab$tintList);
    }
    public void setImageBitmap(Bitmap bm) { setImageDrawable(bm == null ? null : new BitmapDrawable(getResources(), bm)); }
    public void setImageURI(Uri uri) { if (uri != null && "file".equals(uri.getScheme())) setImageDrawable(Drawable.createFromPath(uri.getPath())); else Droid.missing("ImageView.setImageURI " + uri); }
    public void setImageIcon(Icon icon) { Droid.missing("ImageView.setImageIcon"); }
    public Drawable getDrawable() { return mDrawable; }
    public void setImageLevel(int level) {}
    public void setImageState(int[] state, boolean merge) {}
    public void setScaleType(ScaleType s) { mScale = s; lab$pushImage(); }
    public ScaleType getScaleType() { return mScale; }
    public void setAdjustViewBounds(boolean a) { mAdjust = a; requestLayout(); }
    public boolean getAdjustViewBounds() { return mAdjust; }
    public void setMaxWidth(int w) { mMaxW = w; requestLayout(); }
    public void setMaxHeight(int h) { mMaxH = h; requestLayout(); }
    public void setColorFilter(int color) { if (mDrawable != null) { mDrawable.setTint(color); lab$pushImage(); } }
    public final void setColorFilter(int color, PorterDuff.Mode m) { setColorFilter(color); }
    public void setColorFilter(ColorFilter cf) { if (cf instanceof PorterDuffColorFilter) setColorFilter(((PorterDuffColorFilter) cf).lab$color()); else if (cf == null) clearColorFilter(); }
    public void clearColorFilter() { if (mDrawable != null && mDrawable.lab$tintColor() != 0) { mDrawable.setTint(0); lab$pushImage(); } }
    @Override protected boolean verifyDrawable(Drawable who) { return who == mDrawable || super.verifyDrawable(who); }
    @Override public void invalidateDrawable(Drawable who) { if (who == mDrawable && who != null && who.lab$tintColor() != lab$pushedTint) lab$pushImage(); super.invalidateDrawable(who); }
    private int lab$pushedTint;
    private ColorStateList lab$tintList;
    /** the tint for the view's current state (a selector's default colour is its disabled one, as on Android) */
    public void setImageTintList(ColorStateList t) { lab$tintList = t; if (t != null) setColorFilter(t.getColorForState(getDrawableState(), t.getDefaultColor())); else clearColorFilter(); }
    public ColorStateList getImageTintList() { return lab$tintList; }
    public void setImageTintMode(PorterDuff.Mode m) {}
    public void setImageAlpha(int a) { mAlpha = a; lab$pushImage(); }
    @Deprecated public void setAlpha(int a) { setImageAlpha(a); }
    public void setImageMatrix(Matrix m) {}
    public Matrix getImageMatrix() { return new Matrix(); }
    public void setCropToPadding(boolean c) {}
    public void setBaseline(int b) {}

    /** as Android's ImageView: the drawable placed by the scale type inside the padding (layered and self-drawing drawables come here) */
    @Override protected void onDraw(Canvas c) {
        if (!lab$drawn || mDrawable == null) return;
        int l = getPaddingLeft(), t = getPaddingTop(), aw = getWidth() - l - getPaddingRight(), ah = getHeight() - t - getPaddingBottom();
        if (aw <= 0 || ah <= 0) return;
        int iw = mDrawable.getIntrinsicWidth(), ih = mDrawable.getIntrinsicHeight();
        float dw = aw, dh = ah;
        if (iw > 0 && ih > 0 && mScale != ScaleType.FIT_XY) {
            float fx = aw / (float) iw, fy = ah / (float) ih, sc;
            switch (mScale) {
                case MATRIX: case CENTER: sc = 1; break;
                case CENTER_CROP: sc = Math.max(fx, fy); break;
                case CENTER_INSIDE: sc = Math.min(1, Math.min(fx, fy)); break;
                default: sc = Math.min(fx, fy);
            }
            dw = iw * sc; dh = ih * sc;
        }
        boolean start = mScale == ScaleType.FIT_START || mScale == ScaleType.MATRIX, end = mScale == ScaleType.FIT_END;
        float x = l + (start ? 0 : end ? aw - dw : (aw - dw) / 2), y = t + (start ? 0 : end ? ah - dh : (ah - dh) / 2);
        int save = c.save(); c.clipRect(l, t, l + aw, t + ah);
        mDrawable.setBounds(Math.round(x), Math.round(y), Math.round(x + dw), Math.round(y + dh));
        mDrawable.draw(c);
        c.restoreToCount(save);
    }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int dw = mDrawable == null ? 0 : Math.max(0, mDrawable.getIntrinsicWidth()), dh = mDrawable == null ? 0 : Math.max(0, mDrawable.getIntrinsicHeight());
        int pw = getPaddingLeft() + getPaddingRight(), ph = getPaddingTop() + getPaddingBottom();
        int w = dw + pw, h = dh + ph;
        int wMode = MeasureSpec.getMode(widthSpec), hMode = MeasureSpec.getMode(heightSpec);
        if (mAdjust && dw > 0 && dh > 0) {
            float ratio = dw / (float) dh;
            boolean resizeW = wMode != MeasureSpec.EXACTLY, resizeH = hMode != MeasureSpec.EXACTLY;
            int ws = resolveAdj(w, mMaxW, widthSpec), hs = resolveAdj(h, mMaxH, heightSpec);
            if (resizeW && !resizeH) { w = Math.round((hs - ph) * ratio) + pw; w = resolveAdj(w, mMaxW, widthSpec); h = hs; }
            else if (resizeH && !resizeW) { h = Math.round((ws - pw) / ratio) + ph; h = resolveAdj(h, mMaxH, heightSpec); w = ws; }
            else { w = ws; h = hs; if (resizeW && resizeH) { float sw = (w - pw) / (float) dw, sh = (h - ph) / (float) dh, sc = Math.min(sw, sh); w = Math.round(dw * sc) + pw; h = Math.round(dh * sc) + ph; } }
            setMeasuredDimension(w, h); return;
        }
        w = Math.max(w, getSuggestedMinimumWidth()); h = Math.max(h, getSuggestedMinimumHeight());
        setMeasuredDimension(resolveSizeAndState(Math.min(w, mMaxW), widthSpec, 0), resolveSizeAndState(Math.min(h, mMaxH), heightSpec, 0));
    }
    private static int resolveAdj(int desired, int max, int spec) {
        int mode = MeasureSpec.getMode(spec), size = MeasureSpec.getSize(spec);
        if (mode == MeasureSpec.AT_MOST) return Math.min(Math.min(desired, size), max);
        if (mode == MeasureSpec.EXACTLY) return size;
        return Math.min(desired, max);
    }
}
