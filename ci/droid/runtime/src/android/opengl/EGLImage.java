package android.opengl;

public class EGLImage extends EGLObjectHandle {
    /** the runtime's own object behind the handle */
    public final Object lab$obj;
    public EGLImage(long handle, Object obj) { super(handle); lab$obj = obj; }
}
