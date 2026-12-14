package lab.nio.file;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.*;
import java.util.*;
import lab.j8.function.BiPredicate;
import lab.j8.stream.Stream;
import lab.j8.stream.StreamSupport;
import lab.j8.Spliterators;
import lab.nio.channels.SeekableByteChannel;
import lab.nio.file.attribute.*;

/** java.nio.file.Files, which MobiVM's runtime lacks (Rewrite points apps here). Built on java.io.File and its
 *  streams, which the iPhone runtime has; it throws the same exceptions the JDK does for the common mistakes
 *  (missing file, file already there, folder not empty). Symbolic links and file watching are not offered. */
public final class Files {
    private Files() {}
    private static final int BUF = 8192;

    static File f(Path p) { if (p == null) throw new NullPointerException(); return p.toFile(); }
    static boolean isLink(File f) {
        try {
            File parent = f.getAbsoluteFile().getParentFile();
            if (parent == null) return false;
            File inCanon = new File(parent.getCanonicalFile(), f.getName());
            return !inCanon.getCanonicalFile().equals(inCanon.getAbsoluteFile());
        } catch (IOException e) { return false; }
    }
    private static boolean follow(LinkOption[] o) { for (LinkOption l : o) if (l == LinkOption.NOFOLLOW_LINKS) return false; return true; }
    private static boolean has(Object[] opts, Object o) { for (Object x : opts) if (x == o) return true; return false; }

    // ---- tests
    public static boolean exists(Path p, LinkOption... o) { File f = f(p); return f.exists() || (!follow(o) && isLink(f)); }
    public static boolean notExists(Path p, LinkOption... o) { return !exists(p, o); }
    public static boolean isDirectory(Path p, LinkOption... o) { File f = f(p); return f.isDirectory() && (follow(o) || !isLink(f)); }
    public static boolean isRegularFile(Path p, LinkOption... o) { File f = f(p); return f.isFile() && (follow(o) || !isLink(f)); }
    public static boolean isSymbolicLink(Path p) { return isLink(f(p)); }
    public static boolean isReadable(Path p) { return f(p).canRead(); }
    public static boolean isWritable(Path p) { return f(p).canWrite(); }
    public static boolean isExecutable(Path p) { return f(p).canExecute(); }
    public static boolean isHidden(Path p) throws IOException { return f(p).getName().startsWith("."); }
    public static boolean isSameFile(Path a, Path b) throws IOException {
        if (a.equals(b)) return true;
        File fa = f(a), fb = f(b);
        if (!fa.exists()) throw new NoSuchFileException(a.toString());
        if (!fb.exists()) throw new NoSuchFileException(b.toString());
        return fa.getCanonicalFile().equals(fb.getCanonicalFile());
    }
    public static long size(Path p) throws IOException { File f = need(p); return f.length(); }
    private static File need(Path p) throws IOException { File f = f(p); if (!f.exists()) throw new NoSuchFileException(p.toString()); return f; }

    // ---- create and delete
    public static Path createFile(Path p, FileAttribute<?>... a) throws IOException {
        File f = f(p);
        if (f.exists()) throw new FileAlreadyExistsException(p.toString());
        parentMustExist(p);
        if (!f.createNewFile()) throw new FileAlreadyExistsException(p.toString());
        return p;
    }
    private static void parentMustExist(Path p) throws IOException {
        File par = f(p).getAbsoluteFile().getParentFile();
        if (par != null && !par.isDirectory()) throw new NoSuchFileException(p.toString());
    }
    public static Path createDirectory(Path p, FileAttribute<?>... a) throws IOException {
        File f = f(p);
        if (f.exists()) throw new FileAlreadyExistsException(p.toString());
        parentMustExist(p);
        if (!f.mkdir()) throw new FileSystemException(p.toString(), null, "could not create directory");
        return p;
    }
    public static Path createDirectories(Path p, FileAttribute<?>... a) throws IOException {
        File f = f(p);
        if (f.isDirectory()) return p;
        if (f.exists()) throw new FileAlreadyExistsException(p.toString());
        if (!f.mkdirs() && !f.isDirectory()) throw new FileSystemException(p.toString(), null, "could not create directories");
        return p;
    }
    private static final Random RNG = new Random();
    private static Path temp(Path dir, String prefix, String suffix, boolean directory) throws IOException {
        File d = dir == null ? new File(System.getProperty("java.io.tmpdir", "/tmp")) : f(dir);
        if (!d.isDirectory()) throw new NoSuchFileException(d.getPath());
        for (int i = 0; i < 1000; i++) {
            long n = RNG.nextLong(); if (n == Long.MIN_VALUE) n = 0; n = Math.abs(n);
            String name = (prefix == null ? "" : prefix) + n + (suffix == null ? (directory ? "" : ".tmp") : suffix);
            File f = new File(d, name);
            if (directory ? f.mkdir() : f.createNewFile()) return dir == null ? Paths.get(f.getPath()) : dir.resolve(name);
        }
        throw new IOException("could not create a temporary " + (directory ? "directory" : "file") + " in " + d);
    }
    public static Path createTempFile(Path dir, String prefix, String suffix, FileAttribute<?>... a) throws IOException { return temp(dir, prefix, suffix, false); }
    public static Path createTempFile(String prefix, String suffix, FileAttribute<?>... a) throws IOException { return temp(null, prefix, suffix, false); }
    public static Path createTempDirectory(Path dir, String prefix, FileAttribute<?>... a) throws IOException { return temp(dir, prefix, null, true); }
    public static Path createTempDirectory(String prefix, FileAttribute<?>... a) throws IOException { return temp(null, prefix, null, true); }
    public static Path createSymbolicLink(Path link, Path target, FileAttribute<?>... a) throws IOException { throw new UnsupportedOperationException("symbolic links"); }
    public static Path createLink(Path link, Path existing) throws IOException { throw new UnsupportedOperationException("hard links"); }
    public static Path readSymbolicLink(Path link) throws IOException {
        File f = f(link);
        if (!isLink(f)) throw new NotLinkException(link.toString());
        return Paths.get(f.getCanonicalPath());
    }
    public static void delete(Path p) throws IOException {
        File f = f(p);
        if (!f.exists() && !isLink(f)) throw new NoSuchFileException(p.toString());
        if (f.isDirectory() && !isLink(f)) { String[] l = f.list(); if (l != null && l.length > 0) throw new DirectoryNotEmptyException(p.toString()); }
        if (!f.delete()) throw new AccessDeniedException(p.toString());
    }
    public static boolean deleteIfExists(Path p) throws IOException {
        File f = f(p);
        if (!f.exists() && !isLink(f)) return false;
        delete(p); return true;
    }

    // ---- copy and move
    public static Path copy(Path src, Path dst, CopyOption... o) throws IOException {
        File s = need(src), d = f(dst);
        if (s.getCanonicalFile().equals(d.getCanonicalFile()) && d.exists()) return dst;
        if (d.exists()) {
            if (!has(o, StandardCopyOption.REPLACE_EXISTING)) throw new FileAlreadyExistsException(dst.toString());
            delete(dst);
        }
        if (s.isDirectory()) { if (!d.mkdir()) throw new FileSystemException(dst.toString(), null, "could not create directory"); }
        else {
            InputStream in = new FileInputStream(s);
            try { copyTo(in, d); } finally { in.close(); }
        }
        if (has(o, StandardCopyOption.COPY_ATTRIBUTES)) d.setLastModified(s.lastModified());
        return dst;
    }
    private static long copyTo(InputStream in, File d) throws IOException {
        OutputStream out = new FileOutputStream(d);
        try { return pump(in, out); } finally { out.close(); }
    }
    private static long pump(InputStream in, OutputStream out) throws IOException {
        byte[] b = new byte[BUF]; long n = 0; int r;
        while ((r = in.read(b)) > 0) { out.write(b, 0, r); n += r; }
        return n;
    }
    public static long copy(InputStream in, Path dst, CopyOption... o) throws IOException {
        if (in == null) throw new NullPointerException();
        File d = f(dst);
        if (d.exists()) {
            if (!has(o, StandardCopyOption.REPLACE_EXISTING)) throw new FileAlreadyExistsException(dst.toString());
            delete(dst);
        }
        parentMustExist(dst);
        return copyTo(in, d);
    }
    public static long copy(Path src, OutputStream out) throws IOException {
        if (out == null) throw new NullPointerException();
        InputStream in = new FileInputStream(need(src));
        try { return pump(in, out); } finally { in.close(); }
    }
    public static Path move(Path src, Path dst, CopyOption... o) throws IOException {
        File s = f(src), d = f(dst);
        if (!s.exists() && !isLink(s)) throw new NoSuchFileException(src.toString());
        if (d.exists() && !s.getCanonicalFile().equals(d.getCanonicalFile())) {
            if (!has(o, StandardCopyOption.REPLACE_EXISTING)) throw new FileAlreadyExistsException(dst.toString());
            delete(dst);
        }
        if (s.renameTo(d)) return dst;
        if (has(o, StandardCopyOption.ATOMIC_MOVE)) throw new AtomicMoveNotSupportedException(src.toString(), dst.toString(), "rename failed");
        if (s.isDirectory()) { String[] l = s.list(); if (l != null && l.length > 0) throw new DirectoryNotEmptyException(src.toString()); }
        copy(src, dst, StandardCopyOption.COPY_ATTRIBUTES);
        delete(src);
        return dst;
    }

    // ---- whole-file reading and writing
    public static byte[] readAllBytes(Path p) throws IOException {
        File f = need(p);
        if (f.isDirectory()) throw new IOException("Is a directory");
        InputStream in = new FileInputStream(f);
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream((int) Math.max(32, Math.min(f.length(), Integer.MAX_VALUE - 8)));
            pump(in, out); return out.toByteArray();
        } finally { in.close(); }
    }
    static String decode(byte[] b, Charset cs) throws CharacterCodingException {
        return cs.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(b)).toString();
    }
    static byte[] encode(CharSequence s, Charset cs) throws CharacterCodingException {
        ByteBuffer bb = cs.newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).encode(java.nio.CharBuffer.wrap(s));
        byte[] b = new byte[bb.remaining()]; bb.get(b); return b;
    }
    public static String readString(Path p) throws IOException { return readString(p, StandardCharsets.UTF_8); }
    public static String readString(Path p, Charset cs) throws IOException { return decode(readAllBytes(p), cs); }
    public static List<String> readAllLines(Path p) throws IOException { return readAllLines(p, StandardCharsets.UTF_8); }
    public static List<String> readAllLines(Path p, Charset cs) throws IOException {
        BufferedReader r = newBufferedReader(p, cs);
        try { List<String> l = new ArrayList<String>(); String s; while ((s = r.readLine()) != null) l.add(s); return l; }
        finally { r.close(); }
    }
    public static Stream<String> lines(Path p) throws IOException { return lines(p, StandardCharsets.UTF_8); }
    public static Stream<String> lines(Path p, Charset cs) throws IOException {
        final BufferedReader r = newBufferedReader(p, cs);
        Iterator<String> it = new Iterator<String>() {
            String next; boolean done;
            public boolean hasNext() {
                if (next != null) return true;
                if (done) return false;
                try { next = r.readLine(); } catch (IOException e) { throw new lab.j8.UncheckedIOException(e); }
                if (next == null) done = true;
                return next != null;
            }
            public String next() { if (!hasNext()) throw new NoSuchElementException(); String s = next; next = null; return s; }
            public void remove() { throw new UnsupportedOperationException(); }
        };
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(it, 0), false).onClose(closer(r));
    }
    private static Runnable closer(final Closeable c) {
        return new Runnable() { public void run() { try { c.close(); } catch (IOException e) { throw new lab.j8.UncheckedIOException(e); } } };
    }
    public static Path write(Path p, byte[] bytes, OpenOption... o) throws IOException {
        if (bytes == null) throw new NullPointerException();
        OutputStream out = newOutputStream(p, o);
        try { out.write(bytes); } finally { out.close(); }
        return p;
    }
    public static Path write(Path p, Iterable<? extends CharSequence> lines, OpenOption... o) throws IOException { return write(p, lines, StandardCharsets.UTF_8, o); }
    public static Path write(Path p, Iterable<? extends CharSequence> lines, Charset cs, OpenOption... o) throws IOException {
        if (lines == null) throw new NullPointerException();
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        String sep = System.getProperty("line.separator", "\n");
        for (CharSequence l : lines) { b.write(encode(l, cs)); b.write(sep.getBytes(cs.name())); }
        return write(p, b.toByteArray(), o);
    }
    public static Path writeString(Path p, CharSequence s, OpenOption... o) throws IOException { return writeString(p, s, StandardCharsets.UTF_8, o); }
    public static Path writeString(Path p, CharSequence s, Charset cs, OpenOption... o) throws IOException { return write(p, encode(s, cs), o); }

    // ---- streams, readers and channels
    public static InputStream newInputStream(Path p, OpenOption... o) throws IOException {
        for (OpenOption x : o) if (x == StandardOpenOption.APPEND || x == StandardOpenOption.WRITE) throw new UnsupportedOperationException("'" + x + "' not allowed");
        File f = need(p);
        if (f.isDirectory()) throw new IOException("Is a directory");
        return new FileInputStream(f);
    }
    public static OutputStream newOutputStream(Path p, OpenOption... o) throws IOException {
        if (has(o, StandardOpenOption.READ)) throw new IllegalArgumentException("READ not allowed");
        boolean append = has(o, StandardOpenOption.APPEND);
        boolean createNew = has(o, StandardOpenOption.CREATE_NEW);
        boolean create = o.length == 0 || has(o, StandardOpenOption.CREATE) || createNew;
        boolean truncate = o.length == 0 || has(o, StandardOpenOption.TRUNCATE_EXISTING);
        if (append && truncate && o.length > 0) throw new IllegalArgumentException("APPEND + TRUNCATE_EXISTING not allowed");
        File f = f(p);
        if (createNew && f.exists()) throw new FileAlreadyExistsException(p.toString());
        if (!create && !f.exists()) throw new NoSuchFileException(p.toString());
        if (!f.exists()) parentMustExist(p);
        if (f.isDirectory()) throw new FileSystemException(p.toString(), null, "Is a directory");
        if (append) return new FileOutputStream(f, true);
        if (truncate || !f.exists()) return new FileOutputStream(f, false);
        final RandomAccessFile raf = new RandomAccessFile(f, "rw");
        return new OutputStream() {
            public void write(int b) throws IOException { raf.write(b); }
            public void write(byte[] b, int off, int len) throws IOException { raf.write(b, off, len); }
            public void close() throws IOException { raf.close(); }
        };
    }
    public static BufferedReader newBufferedReader(Path p) throws IOException { return newBufferedReader(p, StandardCharsets.UTF_8); }
    public static BufferedReader newBufferedReader(Path p, Charset cs) throws IOException {
        CharsetDecoder d = cs.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        return new BufferedReader(new InputStreamReader(newInputStream(p), d));
    }
    public static BufferedWriter newBufferedWriter(Path p, OpenOption... o) throws IOException { return newBufferedWriter(p, StandardCharsets.UTF_8, o); }
    public static BufferedWriter newBufferedWriter(Path p, Charset cs, OpenOption... o) throws IOException {
        CharsetEncoder e = cs.newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        return new BufferedWriter(new OutputStreamWriter(newOutputStream(p, o), e));
    }
    /** FileChannel.open(path, options...), which apps reach through Rewrite's helper. */
    public static FileChannel openChannel(Path p, Set<? extends OpenOption> o) throws IOException {
        boolean write = o.contains(StandardOpenOption.WRITE) || o.contains(StandardOpenOption.APPEND);
        boolean createNew = o.contains(StandardOpenOption.CREATE_NEW);
        boolean create = createNew || o.contains(StandardOpenOption.CREATE);
        File f = f(p);
        if (write) {
            if (createNew && f.exists()) throw new FileAlreadyExistsException(p.toString());
            if (!create && !f.exists()) throw new NoSuchFileException(p.toString());
            if (!f.exists()) parentMustExist(p);
        } else need(p);
        if (f.isDirectory()) throw new FileSystemException(p.toString(), null, "Is a directory");
        RandomAccessFile raf = new RandomAccessFile(f, write ? "rw" : "r");
        if (write && o.contains(StandardOpenOption.TRUNCATE_EXISTING)) raf.setLength(0);
        FileChannel ch = raf.getChannel();
        if (o.contains(StandardOpenOption.APPEND)) ch.position(ch.size());
        if (o.contains(StandardOpenOption.DELETE_ON_CLOSE)) f.deleteOnExit();
        return ch;
    }
    public static FileChannel openChannel(Path p, OpenOption... o) throws IOException {
        Set<OpenOption> s = new HashSet<OpenOption>(Arrays.asList(o));
        if (s.isEmpty()) s.add(StandardOpenOption.READ);
        return openChannel(p, s);
    }
    public static SeekableByteChannel newByteChannel(Path p, OpenOption... o) throws IOException { return wrap(openChannel(p, o)); }
    public static SeekableByteChannel newByteChannel(Path p, Set<? extends OpenOption> o, FileAttribute<?>... a) throws IOException {
        if (o.isEmpty()) return newByteChannel(p);
        return wrap(openChannel(p, o));
    }
    private static SeekableByteChannel wrap(final FileChannel c) {
        return new SeekableByteChannel() {
            public int read(ByteBuffer dst) throws IOException { return c.read(dst); }
            public int write(ByteBuffer src) throws IOException { return c.write(src); }
            public long position() throws IOException { return c.position(); }
            public SeekableByteChannel position(long n) throws IOException { c.position(n); return this; }
            public long size() throws IOException { return c.size(); }
            public SeekableByteChannel truncate(long n) throws IOException { c.truncate(n); return this; }
            public boolean isOpen() { return c.isOpen(); }
            public void close() throws IOException { c.close(); }
        };
    }

    // ---- folders
    public static DirectoryStream<Path> newDirectoryStream(Path dir) throws IOException {
        return newDirectoryStream(dir, new DirectoryStream.Filter<Path>() { public boolean accept(Path e) { return true; } });
    }
    public static DirectoryStream<Path> newDirectoryStream(Path dir, String glob) throws IOException {
        if (glob.equals("*")) return newDirectoryStream(dir);
        final PathMatcher m = FileSystems.getDefault().getPathMatcher("glob:" + glob);
        return newDirectoryStream(dir, new DirectoryStream.Filter<Path>() { public boolean accept(Path e) { return m.matches(e.getFileName()); } });
    }
    public static DirectoryStream<Path> newDirectoryStream(final Path dir, final DirectoryStream.Filter<? super Path> filter) throws IOException {
        final List<Path> out = children(dir);
        return new DirectoryStream<Path>() {
            boolean used, closed;
            public Iterator<Path> iterator() {
                if (closed) throw new IllegalStateException("Directory stream is closed");
                if (used) throw new IllegalStateException("Iterator already obtained");
                used = true;
                List<Path> keep = new ArrayList<Path>();
                for (Path p : out) {
                    try { if (filter.accept(p)) keep.add(p); }
                    catch (IOException e) { throw new DirectoryIteratorException(e); }
                }
                return keep.iterator();
            }
            public void close() { closed = true; }
        };
    }
    static List<Path> children(Path dir) throws IOException {
        File d = f(dir);
        if (!d.exists()) throw new NoSuchFileException(dir.toString());
        if (!d.isDirectory()) throw new NotDirectoryException(dir.toString());
        String[] names = d.list();
        if (names == null) throw new AccessDeniedException(dir.toString());
        List<Path> l = new ArrayList<Path>(names.length);
        for (String n : names) l.add(dir.resolve(n));
        return l;
    }
    public static Stream<Path> list(Path dir) throws IOException {
        return StreamSupport.stream(Spliterators.spliterator(children(dir), 0), false);
    }
    public static Stream<Path> walk(Path start, FileVisitOption... o) throws IOException { return walk(start, Integer.MAX_VALUE, o); }
    public static Stream<Path> walk(Path start, int maxDepth, FileVisitOption... o) throws IOException {
        if (maxDepth < 0) throw new IllegalArgumentException("'maxDepth' is negative");
        List<Path> out = new ArrayList<Path>();
        need(start);
        collect(start, 0, maxDepth, has(o, FileVisitOption.FOLLOW_LINKS), out, null);
        return StreamSupport.stream(Spliterators.spliterator(out, 0), false);
    }
    public static Stream<Path> find(Path start, int maxDepth, BiPredicate<Path, BasicFileAttributes> m, FileVisitOption... o) throws IOException {
        if (maxDepth < 0) throw new IllegalArgumentException("'maxDepth' is negative");
        List<Path> out = new ArrayList<Path>();
        need(start);
        collect(start, 0, maxDepth, has(o, FileVisitOption.FOLLOW_LINKS), out, m);
        return StreamSupport.stream(Spliterators.spliterator(out, 0), false);
    }
    private static void collect(Path p, int depth, int max, boolean follow, List<Path> out, BiPredicate<Path, BasicFileAttributes> m) throws IOException {
        LabAttrs a = new LabAttrs(f(p), follow);
        if (m == null || m.test(p, a)) out.add(p);
        if (depth < max && a.isDirectory()) {
            List<Path> kids = children(p);
            for (Path k : kids) collect(k, depth + 1, max, follow, out, m);
        }
    }
    public static Path walkFileTree(Path start, FileVisitor<? super Path> v) throws IOException {
        return walkFileTree(start, EnumSet.noneOf(FileVisitOption.class), Integer.MAX_VALUE, v);
    }
    public static Path walkFileTree(Path start, Set<FileVisitOption> o, int maxDepth, FileVisitor<? super Path> v) throws IOException {
        if (maxDepth < 0) throw new IllegalArgumentException("'maxDepth' is negative");
        visit(start, 0, maxDepth, o.contains(FileVisitOption.FOLLOW_LINKS), v);
        return start;
    }
    private static FileVisitResult visit(Path p, int depth, int max, boolean follow, FileVisitor<? super Path> v) throws IOException {
        LabAttrs a;
        try { a = new LabAttrs(f(p), follow); }
        catch (IOException e) { return v.visitFileFailed(p, e); }
        if (depth >= max || !a.isDirectory()) return v.visitFile(p, a);
        List<Path> kids;
        try { kids = children(p); }
        catch (IOException e) { return v.visitFileFailed(p, e); }
        FileVisitResult r = v.preVisitDirectory(p, a);
        if (r == FileVisitResult.SKIP_SUBTREE || r == FileVisitResult.SKIP_SIBLINGS) return r == FileVisitResult.SKIP_SIBLINGS ? r : FileVisitResult.CONTINUE;
        if (r == FileVisitResult.TERMINATE) return r;
        for (Path k : kids) {
            FileVisitResult kr = visit(k, depth + 1, max, follow, v);
            if (kr == FileVisitResult.TERMINATE) return kr;
            if (kr == FileVisitResult.SKIP_SIBLINGS) break;
        }
        r = v.postVisitDirectory(p, null);
        return r == FileVisitResult.SKIP_SIBLINGS ? FileVisitResult.CONTINUE : r;
    }

    // ---- attributes
    public static FileTime getLastModifiedTime(Path p, LinkOption... o) throws IOException { return FileTime.fromMillis(need(p).lastModified()); }
    public static Path setLastModifiedTime(Path p, FileTime t) throws IOException {
        if (!need(p).setLastModified(t.toMillis())) throw new IOException("Cannot set the time of " + p);
        return p;
    }
    @SuppressWarnings("unchecked")
    public static <A extends BasicFileAttributes> A readAttributes(Path p, Class<A> type, LinkOption... o) throws IOException {
        if (type != BasicFileAttributes.class && type != PosixFileAttributes.class && type != DosFileAttributes.class) throw new UnsupportedOperationException(type.getName());
        return (A) new LabAttrs(f(p), follow(o));
    }
    public static Map<String, Object> readAttributes(Path p, String attributes, LinkOption... o) throws IOException {
        String view = "basic", names = attributes;
        int i = attributes.indexOf(':');
        if (i >= 0) { view = attributes.substring(0, i); names = attributes.substring(i + 1); }
        if (!view.equals("basic") && !view.equals("posix") && !view.equals("unix") && !view.equals("owner") && !view.equals("dos")) throw new UnsupportedOperationException("View '" + view + "' not available");
        return new LabAttrs(f(p), follow(o)).map(view, names);
    }
    public static Object getAttribute(Path p, String attribute, LinkOption... o) throws IOException {
        if (attribute.indexOf('*') >= 0 || attribute.indexOf(',') >= 0) throw new IllegalArgumentException(attribute);
        Map<String, Object> m = readAttributes(p, attribute, o);
        return m.values().iterator().next();
    }
    public static Path setAttribute(Path p, String attribute, Object value, LinkOption... o) throws IOException {
        String name = attribute.substring(attribute.indexOf(':') + 1);
        LabView v = new LabView(p, follow(o), "basic");
        if (name.equals("lastModifiedTime")) v.setTimes((FileTime) value, null, null);
        else if (name.equals("lastAccessTime") || name.equals("creationTime")) need(p);
        else if (name.equals("permissions")) { @SuppressWarnings("unchecked") Set<PosixFilePermission> s = (Set<PosixFilePermission>) value; setPosixFilePermissions(p, s); }
        else if (name.equals("readonly")) v.setReadOnly((Boolean) value);
        else if (name.equals("owner") || name.equals("group")) v.setOwner((UserPrincipal) value);
        else if (!name.equals("hidden") && !name.equals("system") && !name.equals("archive")) throw new IllegalArgumentException("'" + attribute + "' not recognized");
        return p;
    }
    @SuppressWarnings("unchecked")
    public static <V extends FileAttributeView> V getFileAttributeView(Path p, Class<V> type, LinkOption... o) {
        String n = type == PosixFileAttributeView.class ? "posix" : type == DosFileAttributeView.class ? "dos" : type == FileOwnerAttributeView.class ? "owner" : type == BasicFileAttributeView.class ? "basic" : null;
        return n == null ? null : (V) new LabView(p, follow(o), n);
    }
    public static Set<PosixFilePermission> getPosixFilePermissions(Path p, LinkOption... o) throws IOException { return LabAttrs.perms(need(p)); }
    public static Path setPosixFilePermissions(Path p, Set<PosixFilePermission> perms) throws IOException {
        File f = need(p);
        boolean ok = f.setReadable(perms.contains(PosixFilePermission.OWNER_READ) || perms.contains(PosixFilePermission.OTHERS_READ), !perms.contains(PosixFilePermission.OTHERS_READ) && !perms.contains(PosixFilePermission.GROUP_READ));
        ok &= f.setWritable(perms.contains(PosixFilePermission.OWNER_WRITE) || perms.contains(PosixFilePermission.OTHERS_WRITE), !perms.contains(PosixFilePermission.OTHERS_WRITE) && !perms.contains(PosixFilePermission.GROUP_WRITE));
        ok &= f.setExecutable(perms.contains(PosixFilePermission.OWNER_EXECUTE) || perms.contains(PosixFilePermission.OTHERS_EXECUTE), !perms.contains(PosixFilePermission.OTHERS_EXECUTE) && !perms.contains(PosixFilePermission.GROUP_EXECUTE));
        if (!ok) throw new AccessDeniedException(p.toString());
        return p;
    }
    public static UserPrincipal getOwner(Path p, LinkOption... o) throws IOException { need(p); return LabAttrs.OWNER; }
    public static Path setOwner(Path p, UserPrincipal owner) throws IOException { new LabView(p, true, "owner").setOwner(owner); return p; }
    public static FileStore getFileStore(Path p) throws IOException { need(p); return new LabFileStore(f(p)); }
    public static String probeContentType(Path p) throws IOException {
        Path n = p.getFileName();
        return n == null ? null : java.net.URLConnection.guessContentTypeFromName(n.toString());
    }
    public static long mismatch(Path a, Path b) throws IOException {
        if (isSameFile(a, b)) return -1;
        InputStream x = new BufferedInputStream(newInputStream(a)), y = new BufferedInputStream(newInputStream(b));
        try {
            long i = 0;
            while (true) {
                int p = x.read(), q = y.read();
                if (p != q) return i;
                if (p < 0) return -1;
                i++;
            }
        } finally { x.close(); y.close(); }
    }
}
