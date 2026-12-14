package lab.droid.gl;

import lab.droid.Extras;

/** the platform's GL functions (android.opengl.GLES* call through gl); NoGl until a platform part is installed */
public final class GlHolder {
    public static Gl gl = new NoGl();
    /** called by the platform part when it installs */
    public static void set(Gl g) { if (g != null) gl = g; }
    static { Extras e = Extras.Holder.extras; if (e != null && e.gl() != null) gl = e.gl(); }
    private GlHolder() {}
}
