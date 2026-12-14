package android.opengl;

public class EGLContext extends EGLObjectHandle {
    /** the runtime's own object behind the handle */
    public final Object lab$obj;
    public EGLContext(long handle, Object obj) { super(handle); lab$obj = obj; }
}
