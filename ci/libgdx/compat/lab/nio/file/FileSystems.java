package lab.nio.file;

/** java.nio.file.FileSystems, which MobiVM's runtime lacks (Rewrite points apps here): the device's own file system only. */
public final class FileSystems {
    private FileSystems() {}
    public static FileSystem getDefault() { return LabFileSystem.INSTANCE; }
    public static FileSystem getFileSystem(java.net.URI uri) {
        if ("file".equalsIgnoreCase(uri.getScheme())) return LabFileSystem.INSTANCE;
        throw new ProviderNotFoundException("Provider \"" + uri.getScheme() + "\" not found");
    }
    public static FileSystem newFileSystem(java.net.URI uri, java.util.Map<String, ?> env) throws java.io.IOException {
        throw new ProviderNotFoundException("Provider \"" + uri.getScheme() + "\" not found");
    }
    public static FileSystem newFileSystem(Path path, ClassLoader loader) throws java.io.IOException { throw new ProviderNotFoundException("Provider not found"); }
    public static FileSystem newFileSystem(Path path) throws java.io.IOException { throw new ProviderNotFoundException("Provider not found"); }
}
