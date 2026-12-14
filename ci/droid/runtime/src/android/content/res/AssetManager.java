package android.content.res;

import java.io.*;
import lab.droid.Droid;

/** The APK's assets/ folder, copied into the iPhone app as assets/. */
public final class AssetManager implements AutoCloseable {
    public static final int ACCESS_UNKNOWN = 0, ACCESS_RANDOM = 1, ACCESS_STREAMING = 2, ACCESS_BUFFER = 3;
    private File root() { return new File(Droid.be.bundleDir(), "assets"); }
    private File file(String name) { while (name.startsWith("/")) name = name.substring(1); return new File(root(), name); }
    public InputStream open(String name) throws IOException { File f = file(name); if (!f.isFile()) throw new FileNotFoundException(name); return new BufferedInputStream(new FileInputStream(f)); }
    public InputStream open(String name, int mode) throws IOException { return open(name); }
    public AssetFileDescriptor openFd(String name) throws IOException { File f = file(name); if (!f.isFile()) throw new FileNotFoundException(name); return new AssetFileDescriptor(f); }
    public String[] list(String path) throws IOException { String[] l = file(path).list(); if (l == null) return new String[0]; java.util.Arrays.sort(l); return l; }
    public XmlResourceParser openXmlResourceParser(String name) throws IOException { throw new FileNotFoundException(name); }
    public String[] getLocales() { return new String[] { "en" }; }
    public void close() {}
    /** for the runtime: the file behind an asset path */
    public File lab$file(String name) { return file(name); }
}
