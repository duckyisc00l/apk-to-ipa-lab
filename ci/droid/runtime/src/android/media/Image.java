package android.media;

import android.graphics.Rect;
import java.nio.ByteBuffer;

public abstract class Image implements AutoCloseable {
    public abstract static class Plane {
        protected Plane() {}
        public abstract int getRowStride();
        public abstract int getPixelStride();
        public abstract ByteBuffer getBuffer();
    }
    protected Image() {}
    public abstract int getFormat();
    public abstract int getWidth();
    public abstract int getHeight();
    public abstract long getTimestamp();
    public void setTimestamp(long timestamp) {}
    public abstract Plane[] getPlanes();
    public abstract void close();
    public Rect getCropRect() { return new Rect(0, 0, getWidth(), getHeight()); }
    public void setCropRect(Rect cropRect) {}
    public int getDataSpace() { return 0; }
    public void setDataSpace(int dataSpace) {}
}
