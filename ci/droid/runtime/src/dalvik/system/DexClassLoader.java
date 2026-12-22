package dalvik.system;

/** Android's loader for code fetched at run time: on iPhone no new code can be loaded, so it only finds the app's own. */
public class DexClassLoader extends BaseDexClassLoader {
    public DexClassLoader(String dexPath, String optimizedDirectory, String librarySearchPath, ClassLoader parent) { super(dexPath, null, librarySearchPath, parent); }
}
