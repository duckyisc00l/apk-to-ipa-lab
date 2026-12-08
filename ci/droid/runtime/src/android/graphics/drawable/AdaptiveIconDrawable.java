package android.graphics.drawable;

import android.graphics.*;

/** An app's adaptive launcher icon: background and foreground layers 108 units wide, of which the middle 72 show
 *  through the launcher's mask (a circle here, as on a Pixel). */
public class AdaptiveIconDrawable extends LayerDrawable {
    /** the layers reach this far past the shown area on each side, as a share of its width (18 of 72 units) */
    static final float EXTRA = 0.25f;
    private final Path mMask = new Path(); private int mMaskW = -1, mMaskH = -1;
    public AdaptiveIconDrawable(Drawable background, Drawable foreground) { this(background, foreground, null); }
    public AdaptiveIconDrawable(Drawable background, Drawable foreground, Drawable monochrome) { super(new Drawable[] { background, foreground }); }
    public Drawable getBackground() { return getDrawable(0); }
    public Drawable getForeground() { return getDrawable(1); }
    public Drawable getMonochrome() { return null; }
    public static float getExtraInsetFraction() { return EXTRA; }
    public Path getIconMask() { Rect b = getBounds(); mask(b.width(), b.height()); return mMask; }
    private void mask(int w, int h) {
        if (w == mMaskW && h == mMaskH) return;
        mMaskW = w; mMaskH = h; mMask.reset(); mMask.addOval(0, 0, w, h, Path.Direction.CW);
    }
    @Override public boolean lab$needsDraw() { return true; }
    @Override public void draw(Canvas c) {
        Rect b = getBounds(); int w = b.width(), h = b.height(); if (w <= 0 || h <= 0) return;
        mask(w, h);
        int s = c.save(); c.translate(b.left, b.top); c.clipPath(mMask);
        int ex = Math.round(w * EXTRA), ey = Math.round(h * EXTRA);
        for (int i = 0; i < mLayers.size(); i++) { Drawable d = mLayers.get(i); if (d == null) continue; d.setBounds(-ex, -ey, w + ex, h + ey); d.draw(c); }
        c.restoreToCount(s);
    }
    @Override public int getIntrinsicWidth() { int w = -1; for (Drawable d : mLayers) if (d != null) w = Math.max(w, d.getIntrinsicWidth()); return w <= 0 ? -1 : Math.round(w / (1 + 2 * EXTRA)); }
    @Override public int getIntrinsicHeight() { int h = -1; for (Drawable d : mLayers) if (d != null) h = Math.max(h, d.getIntrinsicHeight()); return h <= 0 ? -1 : Math.round(h / (1 + 2 * EXTRA)); }
}
