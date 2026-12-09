package android.widget;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.util.AttributeSet;

/** The overscroll glow/stretch. iOS draws its own bounce, so this keeps the pull state and draws nothing. */
public class EdgeEffect {
    public static final BlendMode DEFAULT_BLEND_MODE = BlendMode.SRC_ATOP;
    public static final int TYPE_GLOW = 0, TYPE_STRETCH = 1;
    private float mDistance; private int mColor = 0x33000000, mType = TYPE_GLOW, mW, mH; private BlendMode mBlend = DEFAULT_BLEND_MODE;
    public EdgeEffect(Context c) {}
    public EdgeEffect(Context c, AttributeSet a) {}
    public void setSize(int w, int h) { mW = w; mH = h; }
    public boolean isFinished() { return mDistance == 0; }
    public void finish() { mDistance = 0; }
    public void onPull(float d) { onPull(d, 0.5f); }
    public void onPull(float d, float displacement) { mDistance = Math.max(0, Math.min(1, mDistance + d)); }
    public float onPullDistance(float d, float displacement) { float before = mDistance; mDistance = Math.max(0, Math.min(1, mDistance + d)); return mDistance - before; }
    public float getDistance() { return mDistance; }
    public void onRelease() { mDistance = 0; }
    public void onAbsorb(int velocity) { mDistance = 0; }
    public void setColor(int c) { mColor = c; }
    public int getColor() { return mColor; }
    public void setType(int t) { mType = t; }
    public int getType() { return mType; }
    public void setBlendMode(BlendMode m) { mBlend = m; }
    public BlendMode getBlendMode() { return mBlend; }
    public boolean draw(Canvas c) { return false; }
    public int getMaxHeight() { return mH; }
}
