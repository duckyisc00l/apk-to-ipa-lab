package android.opengl;

public class EGLSurface extends EGLObjectHandle {
    /** the runtime's own object behind the handle */
    public final Object lab$obj;
    public EGLSurface(long handle, Object obj) { super(handle); lab$obj = obj; }
}
