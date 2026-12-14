package android.opengl;

public class EGLDisplay extends EGLObjectHandle {
    /** the runtime's own object behind the handle */
    public final Object lab$obj;
    public EGLDisplay(long handle, Object obj) { super(handle); lab$obj = obj; }
}
