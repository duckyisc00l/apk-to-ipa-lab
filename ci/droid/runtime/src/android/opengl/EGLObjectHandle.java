package android.opengl;

public abstract class EGLObjectHandle {
    private final long mHandle;
    @Deprecated protected EGLObjectHandle(int handle) { mHandle = handle; }
    protected EGLObjectHandle(long handle) { mHandle = handle; }
    @Deprecated public int getHandle() { return (int) mHandle; }
    public long getNativeHandle() { return mHandle; }
    @Override public int hashCode() { return (int) (mHandle ^ (mHandle >>> 32)); }
    @Override public boolean equals(Object o) { return o != null && o.getClass() == getClass() && ((EGLObjectHandle) o).mHandle == mHandle; }
}
