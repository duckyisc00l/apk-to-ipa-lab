package android.opengl;

public class EGLSync extends EGLObjectHandle {
    /** the runtime's own object behind the handle */
    public final Object lab$obj;
    public EGLSync(long handle, Object obj) { super(handle); lab$obj = obj; }
}
