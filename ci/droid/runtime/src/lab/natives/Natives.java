package lab.natives;

/**
 * Native code an app's own Java calls through JNI, done in Java over what iPhone has. At prep, NativeFix gives every
 * native method of an app class C a body that calls lab.natives.C_with_underscores (same name; an instance method
 * passes the object first), when that class is here. Calls to System.loadLibrary and System.load go through
 * {@link #loadLibrary} and {@link #load}, which skip the libraries those classes stand in for.
 */
public final class Natives {
    private Natives() {}
    /** library names (as passed to System.loadLibrary) whose native methods are all stood in for here */
    private static final String[] BRIDGED = { "sqliteJni",
        // Android's own system libraries, which the lx shim stands in for: games load them by name to check the phone
        // has them (Unreal 5 loads GLESv3 and logs "Couldn't load GLESv3" when it fails)
        "GLESv1_CM", "GLESv2", "GLESv3", "EGL", "vulkan", "android", "log", "c", "m", "dl", "z", "OpenSLES", "aaudio",
        "mediandk", "jnigraphics", "camera2ndk", "nativewindow", "sync" };
    /** the app's own libraries that are already running (the Linux bench's native mode); null on iPhone, where they are linked in */
    public static java.util.Set<String> linked;
    public static boolean bridged(String lib) {
        if (lib == null) return false;
        String n = lib; int s = n.lastIndexOf('/'); if (s >= 0) n = n.substring(s + 1);
        if (n.startsWith("lib")) n = n.substring(3);
        int d = n.indexOf('.'); if (d >= 0) n = n.substring(0, d);
        for (String b : BRIDGED) if (b.equals(n)) return true;
        if (linked != null && linked.contains(n)) return true;
        return false;
    }
    public static void loadLibrary(String lib) { if (!bridged(lib)) System.loadLibrary(lib); }
    /** by its path (Unity's native code loads its Burst library so): on iPhone the app's libraries are linked in, which only loadLibrary knows */
    public static void load(String path) {
        if (bridged(path)) return;
        String n = path.substring(path.lastIndexOf('/') + 1);
        if (n.startsWith("lib") && n.endsWith(".so")) { try { System.loadLibrary(n.substring(3, n.length() - 3)); return; } catch (UnsatisfiedLinkError e) { /* not one of the app's own */ } }
        System.load(path);
    }
}
