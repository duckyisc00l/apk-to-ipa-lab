package lab.droid.gl;

/** the platform's GL functions (android.opengl.GLES* call through gl); NoGl until a platform part is installed */
public final class GlHolder {
    public static Gl gl = new NoGl();
    /** called by the platform part when it installs */
    public static void set(Gl g) { if (g != null) gl = g; }
    static { GlPlatform p = GlPlatform.Holder.platform; if (p != null && p.gl() != null) gl = p.gl(); }
    private GlHolder() {}
}
