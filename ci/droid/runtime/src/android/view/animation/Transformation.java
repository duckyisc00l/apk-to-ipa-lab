package android.view.animation;

public class Transformation {
    public static final int TYPE_IDENTITY = 0, TYPE_ALPHA = 1, TYPE_MATRIX = 2, TYPE_BOTH = 3;
    protected android.graphics.Matrix mMatrix = new android.graphics.Matrix();
    protected float mAlpha = 1;
    public void clear() { mMatrix.reset(); mAlpha = 1; }
    public android.graphics.Matrix getMatrix() { return mMatrix; }
    public void setAlpha(float a) { mAlpha = a; }
    public float getAlpha() { return mAlpha; }
    public int getTransformationType() { return TYPE_BOTH; }
}
