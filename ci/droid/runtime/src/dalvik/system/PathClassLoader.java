package dalvik.system;

/** Android's loader for an installed app's classes (see BaseDexClassLoader). */
public class PathClassLoader extends BaseDexClassLoader {
    public PathClassLoader(String dexPath, ClassLoader parent) { super(dexPath, null, null, parent); }
    public PathClassLoader(String dexPath, String librarySearchPath, ClassLoader parent) { super(dexPath, null, librarySearchPath, parent); }
    private static PathClassLoader sApp;
    /** the loader Context.getClassLoader() answers with: it hands every class to the one the app's code is in */
    public static synchronized PathClassLoader app() {
        if (sApp == null) sApp = new PathClassLoader("", PathClassLoader.class.getClassLoader());
        return sApp;
    }
}
