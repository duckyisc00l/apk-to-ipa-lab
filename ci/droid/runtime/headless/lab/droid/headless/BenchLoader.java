package lab.droid.headless;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;

/**
 * The class loader the app runs under when its native code runs on the test bench (-Djava.system.class.loader). Native
 * code calls loadClass and findClass itself, by JNI's spelling ("com/epicgames/unreal/GameActivity") and for classes
 * that are loaded already; Android's loader takes both, Java's own refuses both.
 */
public final class BenchLoader extends URLClassLoader {
    static { registerAsParallelCapable(); }
    public BenchLoader(ClassLoader standard) { super(path(), standard.getParent()); }
    private static URL[] path() {
        List<URL> l = new ArrayList<URL>();
        for (String p : System.getProperty("java.class.path").split(File.pathSeparator)) try { if (!p.isEmpty()) l.add(new File(p).toURI().toURL()); } catch (java.net.MalformedURLException e) { /* not a place */ }
        return l.toArray(new URL[0]);
    }
    private static String dots(String n) { return n.indexOf('/') < 0 ? n : n.replace('/', '.'); }
    @Override protected Class<?> loadClass(String n, boolean resolve) throws ClassNotFoundException { return super.loadClass(dots(n), resolve); }
    @Override protected Class<?> findClass(String n) throws ClassNotFoundException {
        String d = dots(n);
        synchronized (getClassLoadingLock(d)) { Class<?> c = findLoadedClass(d); return c != null ? c : super.findClass(d); }
    }
}
