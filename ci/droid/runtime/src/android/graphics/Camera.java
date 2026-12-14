package android.graphics;

/** 3D view transforms: kept flat (2D) on this runtime. */
public class Camera {
    public void save() {}
    public void restore() {}
    public void translate(float x, float y, float z) {}
    public void rotateX(float d) {}
    public void rotateY(float d) {}
    public void rotateZ(float d) {}
    public void rotate(float x, float y, float z) {}
    public void setLocation(float x, float y, float z) {}
    public void getMatrix(Matrix m) { m.reset(); }
    public void applyToCanvas(Canvas c) {}
}
