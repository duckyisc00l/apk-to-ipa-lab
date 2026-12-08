package javax.microedition.khronos.egl;

public abstract class EGLContext {
    private static final EGL EGL_INSTANCE = new lab.droid.gl.Egl10();
    public EGLContext() {}
    public static EGL getEGL() { return EGL_INSTANCE; }
    public abstract javax.microedition.khronos.opengles.GL getGL();
}
