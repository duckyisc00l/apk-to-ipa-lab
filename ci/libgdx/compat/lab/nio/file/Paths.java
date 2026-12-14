package lab.nio.file;

import java.net.URI;

/** java.nio.file.Paths, which MobiVM's runtime lacks (Rewrite points apps here). */
public final class Paths {
    private Paths() {}
    public static Path get(String first, String... more) { return FileSystems.getDefault().getPath(first, more); }
    public static Path get(URI uri) {
        if (!"file".equalsIgnoreCase(uri.getScheme())) throw new FileSystemNotFoundException("Provider \"" + uri.getScheme() + "\" not installed");
        return new LabPath(new java.io.File(uri).getPath());
    }
}
