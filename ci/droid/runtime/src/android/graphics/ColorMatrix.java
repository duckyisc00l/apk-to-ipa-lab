package android.graphics;

public class ColorMatrix {
    private final float[] mArray = new float[20];
    public ColorMatrix() { reset(); }
    public ColorMatrix(float[] src) { System.arraycopy(src, 0, mArray, 0, 20); }
    public ColorMatrix(ColorMatrix src) { System.arraycopy(src.mArray, 0, mArray, 0, 20); }
    public final float[] getArray() { return mArray; }
    public void reset() { java.util.Arrays.fill(mArray, 0); mArray[0] = mArray[6] = mArray[12] = mArray[18] = 1; }
    public void set(ColorMatrix src) { System.arraycopy(src.mArray, 0, mArray, 0, 20); }
    public void set(float[] src) { System.arraycopy(src, 0, mArray, 0, 20); }
    public void setScale(float r, float g, float b, float a) { reset(); mArray[0] = r; mArray[6] = g; mArray[12] = b; mArray[18] = a; }
    public void setSaturation(float sat) { reset(); float i = 1 - sat, r = 0.213f * i, g = 0.715f * i, b = 0.072f * i; mArray[0] = r + sat; mArray[1] = g; mArray[2] = b; mArray[5] = r; mArray[6] = g + sat; mArray[7] = b; mArray[10] = r; mArray[11] = g; mArray[12] = b + sat; }
    public void setRotate(int axis, float degrees) {}
    public void setConcat(ColorMatrix a, ColorMatrix b) {}
    public void preConcat(ColorMatrix p) {}
    public void postConcat(ColorMatrix p) {}
    public void setRGB2YUV() {}
    public void setYUV2RGB() {}
}
