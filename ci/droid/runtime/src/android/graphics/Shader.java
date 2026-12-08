package android.graphics;

/** Gradients and bitmap shaders draw as their main colour for now. */
public class Shader {
    public enum TileMode { CLAMP, REPEAT, MIRROR, DECAL }
    private Matrix mLocal;
    public Shader() {}
    public boolean getLocalMatrix(Matrix m) { if (mLocal == null) return false; m.set(mLocal); return true; }
    public void setLocalMatrix(Matrix m) { mLocal = m == null ? null : new Matrix(m); }
    /** the colour this shader draws as (0 = use the paint's colour) */
    public int lab$color() { return 0; }
}
