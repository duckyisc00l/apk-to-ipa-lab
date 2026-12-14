package android.graphics.drawable;

import android.graphics.*;
import java.util.*;
import lab.droid.Bg;

/** Layers drawn on top of each other. As a background the first visible layer is shown, with a stroke layer's border if any. */
public class LayerDrawable extends Drawable implements Drawable.Callback {
    public static final int PADDING_MODE_NEST = 0, PADDING_MODE_STACK = 1, INSET_UNDEFINED = Integer.MIN_VALUE;
    final List<Drawable> mLayers = new ArrayList<Drawable>();
    final List<int[]> mInsets = new ArrayList<int[]>();
    final List<Integer> mIds = new ArrayList<Integer>();
    /** per layer: gravity, width, height (-1: from the container or the drawable), as Android's layer-list item */
    final List<int[]> mGeom = new ArrayList<int[]>();
    public LayerDrawable(Drawable[] layers) { if (layers != null) for (Drawable d : layers) addLayer(d); }
    public int addLayer(Drawable d) { mLayers.add(d); mInsets.add(new int[4]); mIds.add(-1); mGeom.add(new int[] { 0, -1, -1 }); if (d != null) d.setCallback(this); return mLayers.size() - 1; }
    public int getNumberOfLayers() { return mLayers.size(); }
    public Drawable getDrawable(int i) { return mLayers.get(i); }
    public void setDrawable(int i, Drawable d) { mLayers.set(i, d); invalidateSelf(); }
    public int getId(int i) { return mIds.get(i); }
    public void setId(int i, int id) { mIds.set(i, id); }
    public Drawable findDrawableByLayerId(int id) { for (int i = mIds.size() - 1; i >= 0; i--) if (mIds.get(i) == id) return mLayers.get(i); return null; }
    public boolean setDrawableByLayerId(int id, Drawable d) { for (int i = 0; i < mIds.size(); i++) if (mIds.get(i) == id) { mLayers.set(i, d); invalidateSelf(); return true; } return false; }
    public int findIndexByLayerId(int id) { return mIds.indexOf(id); }
    public void setLayerInset(int i, int l, int t, int r, int b) { mInsets.set(i, new int[]{ l, t, r, b }); }
    public void setLayerInsetLeft(int i, int v) { mInsets.get(i)[0] = v; }
    public void setLayerInsetTop(int i, int v) { mInsets.get(i)[1] = v; }
    public void setLayerInsetRight(int i, int v) { mInsets.get(i)[2] = v; }
    public void setLayerInsetBottom(int i, int v) { mInsets.get(i)[3] = v; }
    public void setLayerGravity(int i, int g) { mGeom.get(i)[0] = g; invalidateSelf(); }
    public int getLayerGravity(int i) { return mGeom.get(i)[0]; }
    public void setLayerSize(int i, int w, int h) { int[] g = mGeom.get(i); g[1] = w; g[2] = h; invalidateSelf(); }
    public void setLayerWidth(int i, int w) { mGeom.get(i)[1] = w; invalidateSelf(); }
    public int getLayerWidth(int i) { return mGeom.get(i)[1]; }
    public void setLayerHeight(int i, int h) { mGeom.get(i)[2] = h; invalidateSelf(); }
    public int getLayerHeight(int i) { return mGeom.get(i)[2]; }
    public int getLayerInsetLeft(int i) { return mInsets.get(i)[0]; }
    public int getLayerInsetTop(int i) { return mInsets.get(i)[1]; }
    public int getLayerInsetRight(int i) { return mInsets.get(i)[2]; }
    public int getLayerInsetBottom(int i) { return mInsets.get(i)[3]; }
    public int getLayerInsetStart(int i) { return mInsets.get(i)[0]; }
    public int getLayerInsetEnd(int i) { return mInsets.get(i)[2]; }
    public void setLayerInsetStart(int i, int v) { mInsets.get(i)[0] = v; }
    public void setLayerInsetEnd(int i, int v) { mInsets.get(i)[2] = v; }
    public void setLayerInsetRelative(int i, int s, int t, int e, int b) { setLayerInset(i, s, t, e, b); }
    /** as Android's LayerDrawable: the layer's box inside the insets, then its gravity and size within that box */
    private final Rect lab$box = new Rect(), lab$out = new Rect();
    private void lab$layerBounds(int i, Rect b) {
        Drawable d = mLayers.get(i); int[] in = mInsets.get(i), g = mGeom.get(i);
        lab$box.set(b.left + in[0], b.top + in[1], b.right - in[2], b.bottom - in[3]);
        if (g[0] == 0 && g[1] < 0 && g[2] < 0) { d.setBounds(lab$box); return; }
        int iw = d.getIntrinsicWidth(), ih = d.getIntrinsicHeight(), gr = g[0];
        if ((gr & android.view.Gravity.HORIZONTAL_GRAVITY_MASK) == 0) gr |= g[1] < 0 ? android.view.Gravity.FILL_HORIZONTAL : android.view.Gravity.LEFT;
        if ((gr & android.view.Gravity.VERTICAL_GRAVITY_MASK) == 0) gr |= g[2] < 0 ? android.view.Gravity.FILL_VERTICAL : android.view.Gravity.TOP;
        if (g[1] < 0 && iw < 0) gr |= android.view.Gravity.FILL_HORIZONTAL;
        if (g[2] < 0 && ih < 0) gr |= android.view.Gravity.FILL_VERTICAL;
        android.view.Gravity.apply(gr, g[1] < 0 ? iw : g[1], g[2] < 0 ? ih : g[2], lab$box, lab$out);
        d.setBounds(lab$out);
    }
    public void setPaddingMode(int m) {}
    public void draw(Canvas c) {
        Rect b = getBounds();
        for (int i = 0; i < mLayers.size(); i++) { Drawable d = mLayers.get(i); if (d == null) continue; lab$layerBounds(i, b); d.draw(c); }
    }
    public void setAlpha(int a) { for (Drawable d : mLayers) if (d != null) d.setAlpha(a); lab$alpha(a); }
    @Override public void setTint(int t) { for (Drawable d : mLayers) if (d != null) d.setTint(t); super.setTint(t); }
    /** more than one layer shows, or a layer is inset: one background or image can't show it, so the view draws it */
    public boolean lab$needsDraw() {
        int shown = 0; boolean inset = false;
        for (int i = 0; i < mLayers.size(); i++) {
            Drawable d = mLayers.get(i); Bg b = d == null ? null : d.lab$bg();
            if (b == null || b.image == null && (b.color >>> 24) == 0 && b.strokeWidth == 0) continue;
            shown++; int[] in = mInsets.get(i), g = mGeom.get(i); if (in[0] != 0 || in[1] != 0 || in[2] != 0 || in[3] != 0 || g[0] != 0 || g[1] >= 0 || g[2] >= 0) inset = true;
        }
        return shown > 1 || inset;
    }
    public void setColorFilter(ColorFilter cf) { for (Drawable d : mLayers) if (d != null) d.setColorFilter(cf); }
    public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    public int getIntrinsicWidth() { int w = -1; for (int i = 0; i < mLayers.size(); i++) if (mLayers.get(i) != null) w = Math.max(w, mLayers.get(i).getIntrinsicWidth() + mInsets.get(i)[0] + mInsets.get(i)[2]); return w; }
    public int getIntrinsicHeight() { int h = -1; for (int i = 0; i < mLayers.size(); i++) if (mLayers.get(i) != null) h = Math.max(h, mLayers.get(i).getIntrinsicHeight() + mInsets.get(i)[1] + mInsets.get(i)[3]); return h; }
    @Override public boolean isStateful() { for (Drawable d : mLayers) if (d != null && d.isStateful()) return true; return false; }
    @Override protected boolean onStateChange(int[] s) { boolean c = false; for (Drawable d : mLayers) if (d != null && d.setState(s)) c = true; return c; }
    @Override public Bg lab$bg() {
        Bg out = null;
        for (Drawable d : mLayers) {
            Bg b = d == null ? null : d.lab$bg(); if (b == null) continue;
            if (out == null) { out = b; continue; }
            if (b.image != null && out.image == null && (out.color >>> 24) == 0) { out.image = b.image; out.tint = b.tint; }
            if (b.strokeWidth > 0 && out.strokeWidth == 0) { out.strokeWidth = b.strokeWidth; out.strokeColor = b.strokeColor; }
            if ((out.color >>> 24) == 0 && (b.color >>> 24) != 0) out.color = b.color;
        }
        return out;
    }
    public void invalidateDrawable(Drawable who) { invalidateSelf(); }
    public void scheduleDrawable(Drawable who, Runnable what, long when) { scheduleSelf(what, when); }
    public void unscheduleDrawable(Drawable who, Runnable what) { unscheduleSelf(what); }
}
