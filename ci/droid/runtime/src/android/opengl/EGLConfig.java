package android.opengl;

public class EGLConfig extends EGLObjectHandle {
    /** the runtime's own object behind the handle */
    public final Object lab$obj;
    public EGLConfig(long handle, Object obj) { super(handle); lab$obj = obj; }
}
