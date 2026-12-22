package dalvik.system;

/** Android's class loader for an app's own code. Here every class is already compiled into the app, so it only hands
 *  each request to the loader that holds them. findLibrary gives the place Android would unpack a native library:
 *  GameActivity (Unity 2022+, the Android Game Development Kit) asks it before System.loadLibrary and stops when
 *  it answers null. */
public class BaseDexClassLoader extends ClassLoader {
    public BaseDexClassLoader(String dexPath, java.io.File optimizedDirectory, String librarySearchPath, ClassLoader parent) { super(parent); }
    public BaseDexClassLoader(String dexPath, String librarySearchPath, ClassLoader parent) { super(parent); }
    // the app's nativeLibraryDir, where each library's ELF head sits (engines open the file before they load it)
    static String dir() { return lab.droid.Droid.be != null ? lab.droid.Droid.be.bundleDir().getPath() : "/data/app/lib/arm64"; }
    public String findLibrary(String name) { return dir() + "/" + System.mapLibraryName(name).replace(".dylib", ".so"); }
    public String getLdLibraryPath() { return dir(); }
    /** native code asks by JNI's spelling ("com/unity3d/player/UnityPlayer"), which Android's loader takes; Java's own may refuse it */
    @Override protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException { return super.loadClass(name.indexOf('/') < 0 ? name : name.replace('/', '.'), resolve); }
    @Override public String toString() { return getClass().getName() + "[app]"; }
}
