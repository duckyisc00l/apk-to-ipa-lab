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
    public LayerDrawable(Drawable[] layers) { if (layers != null) for (Drawable d : layers) addLayer(d); }
    public int addLayer(Drawable d) { mLayers.add(d); mInsets.add(new int[4]); mIds.add(-1); if (d != null) d.setCallback(this); return mLayers.size() - 1; }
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
    public void setLayerGravity(int i, int g) {}
    public void setLayerSize(int i, int w, int h) {}
    public void setPaddingMode(int m) {}
    public void draw(Canvas c) {
        Rect b = getBounds();
        for (int i = 0; i < mLayers.size(); i++) { Drawable d = mLayers.get(i); if (d == null) continue; int[] in = mInsets.get(i); d.setBounds(b.left + in[0], b.top + in[1], b.right - in[2], b.bottom - in[3]); d.draw(c); }
    }
    public void setAlpha(int a) { for (Drawable d : mLayers) if (d != null) d.setAlpha(a); lab$alpha(a); }
    @Override public void setTint(int t) { for (Drawable d : mLayers) if (d != null) d.setTint(t); super.setTint(t); }
    /** more than one layer shows, or a layer is inset: one background or image can't show it, so the view draws it */
    public boolean lab$needsDraw() {
        int shown = 0; boolean inset = false;
        for (int i = 0; i < mLayers.size(); i++) {
            Drawable d = mLayers.get(i); Bg b = d == null ? null : d.lab$bg();
            if (b == null || b.image == null && (b.color >>> 24) == 0 && b.strokeWidth == 0) continue;
            shown++; int[] in = mInsets.get(i); if (in[0] != 0 || in[1] != 0 || in[2] != 0 || in[3] != 0) inset = true;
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
