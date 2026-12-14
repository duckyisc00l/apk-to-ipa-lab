package lab.nio.file;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.*;

/** A path on the device's own (Unix) file system: the stand-in for the JDK's UnixPath. Same rules: '/' separates names,
 *  repeated and trailing slashes are dropped, the empty path is "" (the current directory). */
final class LabPath implements Path {
    final String path;
    private String[] names;
    LabPath(String p) { this.path = clean(p); }
    static String clean(String p) {
        if (p.indexOf('\0') >= 0) throw new InvalidPathException(p, "Nul character not allowed");
        StringBuilder b = new StringBuilder(p.length()); char prev = 0;
        for (int i = 0; i < p.length(); i++) { char c = p.charAt(i); if (c == '/' && prev == '/') continue; b.append(c); prev = c; }
        if (b.length() > 1 && b.charAt(b.length() - 1) == '/') b.setLength(b.length() - 1);
        return b.toString();
    }
    String[] names() {
        if (names == null) {
            if (path.isEmpty()) names = new String[] { "" };
            else { String s = path.startsWith("/") ? path.substring(1) : path; names = s.isEmpty() ? new String[0] : s.split("/"); }
        }
        return names;
    }
    static LabPath cast(Path p) { if (p == null) throw new NullPointerException(); if (!(p instanceof LabPath)) throw new ProviderMismatchException(); return (LabPath) p; }
    public FileSystem getFileSystem() { return LabFileSystem.INSTANCE; }
    public boolean isAbsolute() { return path.startsWith("/"); }
    public Path getRoot() { return isAbsolute() ? new LabPath("/") : null; }
    public Path getFileName() {
        if (path.isEmpty()) return this;
        if (path.equals("/")) return null;
        String[] n = names(); return n.length == 1 && !isAbsolute() ? this : new LabPath(n[n.length - 1]);
    }
    public Path getParent() {
        String[] n = names();
        if (path.equals("/") || path.isEmpty()) return null;
        if (n.length == 1) return isAbsolute() ? getRoot() : null;
        int i = path.lastIndexOf('/');
        return new LabPath(i == 0 ? "/" : path.substring(0, i));
    }
    public int getNameCount() { return names().length; }
    public Path getName(int index) { String[] n = names(); if (index < 0 || index >= n.length) throw new IllegalArgumentException(); return new LabPath(n[index]); }
    public Path subpath(int b, int e) {
        String[] n = names(); if (b < 0 || b >= n.length || e > n.length || b >= e) throw new IllegalArgumentException();
        StringBuilder s = new StringBuilder(); for (int i = b; i < e; i++) { if (i > b) s.append('/'); s.append(n[i]); }
        return new LabPath(s.toString());
    }
    public boolean startsWith(Path other) {
        LabPath o = cast(other);
        if (o.isAbsolute() != isAbsolute()) return false;
        if (o.path.isEmpty()) return path.isEmpty();
        String[] a = names(), b = o.names(); if (b.length > a.length) return false;
        for (int i = 0; i < b.length; i++) if (!a[i].equals(b[i])) return false;
        return true;
    }
    public boolean startsWith(String other) { return startsWith(new LabPath(other)); }
    public boolean endsWith(Path other) {
        LabPath o = cast(other);
        if (o.isAbsolute()) return o.path.equals(path);
        if (o.path.isEmpty()) return path.isEmpty();
        String[] a = names(), b = o.names(); if (b.length > a.length) return false;
        for (int i = 0; i < b.length; i++) if (!a[a.length - b.length + i].equals(b[i])) return false;
        return true;
    }
    public boolean endsWith(String other) { return endsWith(new LabPath(other)); }
    public Path normalize() {
        if (path.isEmpty()) return this;
        Deque<String> out = new ArrayDeque<String>();
        for (String s : names()) {
            if (s.equals(".")) continue;
            if (s.equals("..")) { if (!out.isEmpty() && !out.peekLast().equals("..")) { out.pollLast(); continue; } if (isAbsolute()) continue; }
            out.add(s);
        }
        StringBuilder b = new StringBuilder(isAbsolute() ? "/" : "");
        boolean first = true; for (String s : out) { if (!first) b.append('/'); b.append(s); first = false; }
        return new LabPath(b.toString());
    }
    public Path resolve(Path other) {
        LabPath o = cast(other);
        if (o.isAbsolute()) return o;
        if (o.path.isEmpty()) return this;
        if (path.isEmpty()) return o;
        return new LabPath(path.equals("/") ? "/" + o.path : path + "/" + o.path);
    }
    public Path resolve(String other) { return resolve(new LabPath(other)); }
    public Path resolveSibling(Path other) { if (other == null) throw new NullPointerException(); Path p = getParent(); return p == null ? other : p.resolve(other); }
    public Path resolveSibling(String other) { return resolveSibling(new LabPath(other)); }
    public Path relativize(Path other) {
        LabPath o = cast(other);
        if (o.isAbsolute() != isAbsolute()) throw new IllegalArgumentException("'other' is different type of Path");
        if (o.path.equals(path)) return new LabPath("");
        String[] a = path.isEmpty() ? new String[0] : names(), b = o.path.isEmpty() ? new String[0] : o.names();
        int i = 0; while (i < a.length && i < b.length && a[i].equals(b[i])) i++;
        StringBuilder s = new StringBuilder();
        for (int k = i; k < a.length; k++) { if (s.length() > 0) s.append('/'); s.append(".."); }
        for (int k = i; k < b.length; k++) { if (s.length() > 0) s.append('/'); s.append(b[k]); }
        return new LabPath(s.toString());
    }
    public URI toUri() { return toFile().getAbsoluteFile().toURI(); }
    public Path toAbsolutePath() { return isAbsolute() ? this : new LabPath(new File(path.isEmpty() ? "." : path).getAbsolutePath()).normalizeDots(); }
    LabPath normalizeDots() { return path.endsWith("/.") ? new LabPath(path.substring(0, path.length() - 2)) : this; }
    public Path toRealPath(LinkOption... options) throws IOException {
        File f = toFile(); if (!f.exists()) throw new NoSuchFileException(path);
        return new LabPath(f.getCanonicalPath());
    }
    public File toFile() { return new File(path.isEmpty() ? "" : path); }
    public WatchKey register(WatchService w, WatchEvent.Kind<?>[] events, WatchEvent.Modifier... m) throws IOException { throw new UnsupportedOperationException("file watching"); }
    public WatchKey register(WatchService w, WatchEvent.Kind<?>... events) throws IOException { throw new UnsupportedOperationException("file watching"); }
    public Iterator<Path> iterator() {
        List<Path> l = new ArrayList<Path>(); if (!path.equals("/")) for (String n : names()) l.add(new LabPath(n));
        return l.iterator();
    }
    public int compareTo(Path other) { return path.compareTo(cast(other).path); }
    @Override public boolean equals(Object o) { return o instanceof LabPath && ((LabPath) o).path.equals(path); }
    @Override public int hashCode() { return path.hashCode(); }
    @Override public String toString() { return path; }
}
