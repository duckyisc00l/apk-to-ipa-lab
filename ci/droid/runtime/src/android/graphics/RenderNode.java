package android.graphics;

import lab.droid.NCanvas;
import lab.droid.Recorder;

/**
 * A recorded display list with its own position, transform, alpha and clip (what Compose's graphics layers and
 * hardware-accelerated views draw into). Recording keeps the drawing calls; drawing the node replays them, so
 * moving, fading or scaling a layer doesn't re-run the app's drawing code.
 */
public final class RenderNode {
    private final String name; private final long id;
    private static long sId;
    private Recorder rec; private boolean recording;
    private int left, top, right, bottom;
    private float alpha = 1, tx, ty, tz, sx = 1, sy = 1, rot, rotX, rotY, px, py, elevation, camera = 8;
    private boolean pivotSet, clipToBounds = true, clipToOutline, overlapping = true, forceDark = true, compositing;
    private Rect clip; private Outline outline; private Matrix animMatrix;
    private int ambient = 0xFF000000, spot = 0xFF000000;
    public RenderNode(String name) { this.name = name; synchronized (RenderNode.class) { id = ++sId; } }
    public long getUniqueId() { return id; }

    private Recorder into;
    /** start a new display list; the old one keeps drawing until endRecording */
    public RecordingCanvas beginRecording(int w, int h) { into = new Recorder(); recording = true; return new RecordingCanvas(into, w, h); }
    public RecordingCanvas beginRecording() { return beginRecording(getWidth(), getHeight()); }
    public void endRecording() { if (into != null) rec = into; into = null; recording = false; }
    public boolean hasDisplayList() { return rec != null; }
    public void discardDisplayList() { rec = null; }
    public long computeApproximateMemoryUsage() { return 0; }

    public boolean setPosition(int l, int t, int r, int b) { if (l == left && t == top && r == right && b == bottom) return false; left = l; top = t; right = r; bottom = b; return true; }
    public boolean setPosition(Rect r) { return setPosition(r.left, r.top, r.right, r.bottom); }
    public boolean offsetLeftAndRight(int o) { if (o == 0) return false; left += o; right += o; return true; }
    public boolean offsetTopAndBottom(int o) { if (o == 0) return false; top += o; bottom += o; return true; }
    public int getLeft() { return left; } public int getTop() { return top; } public int getRight() { return right; } public int getBottom() { return bottom; }
    public int getWidth() { return right - left; } public int getHeight() { return bottom - top; }

    public boolean setAlpha(float a) { alpha = a; return true; } public float getAlpha() { return alpha; }
    public boolean setTranslationX(float v) { tx = v; return true; } public float getTranslationX() { return tx; }
    public boolean setTranslationY(float v) { ty = v; return true; } public float getTranslationY() { return ty; }
    public boolean setTranslationZ(float v) { tz = v; return true; } public float getTranslationZ() { return tz; }
    public boolean setScaleX(float v) { sx = v; return true; } public float getScaleX() { return sx; }
    public boolean setScaleY(float v) { sy = v; return true; } public float getScaleY() { return sy; }
    public boolean setRotationZ(float v) { rot = v; return true; } public float getRotationZ() { return rot; }
    public boolean setRotationX(float v) { rotX = v; return true; } public float getRotationX() { return rotX; }
    public boolean setRotationY(float v) { rotY = v; return true; } public float getRotationY() { return rotY; }
    public boolean setPivotX(float v) { px = v; pivotSet = true; return true; } public float getPivotX() { return pivotSet ? px : getWidth() / 2f; }
    public boolean setPivotY(float v) { py = v; pivotSet = true; return true; } public float getPivotY() { return pivotSet ? py : getHeight() / 2f; }
    public boolean resetPivot() { pivotSet = false; return true; } public boolean isPivotExplicitlySet() { return pivotSet; }
    public boolean setElevation(float e) { elevation = e; return true; } public float getElevation() { return elevation; }
    public boolean setCameraDistance(float d) { camera = d; return true; } public float getCameraDistance() { return camera; }
    public boolean setClipToBounds(boolean c) { clipToBounds = c; return true; } public boolean getClipToBounds() { return clipToBounds; }
    public boolean setClipToOutline(boolean c) { clipToOutline = c; return true; } public boolean getClipToOutline() { return clipToOutline; }
    public boolean setClipRect(Rect r) { clip = r == null ? null : new Rect(r); return true; }
    public boolean setOutline(Outline o) { outline = o; return true; }
    public boolean hasShadow() { return outline != null && elevation + tz > 0; }
    public boolean setAmbientShadowColor(int c) { ambient = c; return true; } public int getAmbientShadowColor() { return ambient; }
    public boolean setSpotShadowColor(int c) { spot = c; return true; } public int getSpotShadowColor() { return spot; }
    public boolean setHasOverlappingRendering(boolean o) { overlapping = o; return true; } public boolean hasOverlappingRendering() { return overlapping; }
    public boolean setForceDarkAllowed(boolean a) { forceDark = a; return true; } public boolean isForceDarkAllowed() { return forceDark; }
    public boolean setUseCompositingLayer(boolean c, Paint p) { compositing = c; return true; } public boolean getUseCompositingLayer() { return compositing; }
    public boolean setRenderEffect(Object e) { return true; }
    public boolean setProjectBackwards(boolean b) { return true; }
    public boolean setProjectionReceiver(boolean b) { return true; }
    public boolean setAnimationMatrix(Matrix m) { animMatrix = m; return true; } public Matrix getAnimationMatrix() { return animMatrix; }
    public boolean hasIdentityMatrix() { return tx == 0 && ty == 0 && sx == 1 && sy == 1 && rot == 0 && rotX == 0 && rotY == 0 && animMatrix == null; }
    public void getMatrix(Matrix m) {
        m.reset(); float cx = getPivotX(), cy = getPivotY();
        m.postScale(sx, sy, cx, cy); m.postRotate(rot, cx, cy); m.postTranslate(tx, ty);
        if (animMatrix != null) m.postConcat(animMatrix);
    }
    public void getInverseMatrix(Matrix m) { Matrix f = new Matrix(); getMatrix(f); if (!f.invert(m)) m.reset(); }

    /** draw onto a native canvas: position, transform, alpha, clip, then the recording */
    void lab$draw(NCanvas c) {
        Recorder r = rec;
        if (r == null || alpha <= 0) return;
        c.save();
        c.translate(left + tx, top + ty);
        if (sx != 1 || sy != 1 || rot != 0) {
            float cx = getPivotX(), cy = getPivotY();
            c.translate(cx, cy); if (rot != 0) c.rotate(rot); if (sx != 1 || sy != 1) c.scale(sx, sy); c.translate(-cx, -cy);
        }
        if (animMatrix != null) { float[] v = new float[9]; animMatrix.getValues(v); c.concat(v[0], v[3], v[1], v[4], v[2], v[5]); }
        if (alpha < 1) c.setAlpha(alpha);
        if (clip != null) c.clipRect(clip.left, clip.top, clip.right, clip.bottom);
        else if (clipToBounds) c.clipRect(0, 0, getWidth(), getHeight());
        r.replay(c);
        c.restore();
    }
    public String toString() { return "RenderNode(" + name + ")"; }
}
