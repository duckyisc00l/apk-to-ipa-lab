package lab.nio.file;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;
import lab.nio.file.attribute.*;
import lab.nio.file.spi.FileSystemProvider;

/** The device's own file system, the only one there is (FileSystems.getDefault()). */
final class LabFileSystem extends FileSystem {
    static final LabFileSystem INSTANCE = new LabFileSystem();
    static final FileSystemProvider PROVIDER = new FileSystemProvider() { public String getScheme() { return "file"; } };
    private LabFileSystem() {}
    public FileSystemProvider provider() { return PROVIDER; }
    public void close() { throw new UnsupportedOperationException(); }
    public boolean isOpen() { return true; }
    public boolean isReadOnly() { return false; }
    public String getSeparator() { return "/"; }
    public Iterable<Path> getRootDirectories() { return Collections.<Path>singletonList(new LabPath("/")); }
    public Iterable<FileStore> getFileStores() { return Collections.<FileStore>singletonList(new LabFileStore(new File("/"))); }
    public Set<String> supportedFileAttributeViews() { return new HashSet<String>(Arrays.asList("basic", "posix", "unix", "owner")); }
    public Path getPath(String first, String... more) {
        if (first == null) throw new NullPointerException();
        if (more.length == 0) return new LabPath(first);
        StringBuilder b = new StringBuilder(first);
        for (String s : more) { if (s.isEmpty()) continue; if (b.length() > 0) b.append('/'); b.append(s); }
        return new LabPath(b.toString());
    }
    public PathMatcher getPathMatcher(String syntaxAndPattern) {
        int i = syntaxAndPattern.indexOf(':');
        if (i <= 0) throw new IllegalArgumentException();
        String syntax = syntaxAndPattern.substring(0, i), input = syntaxAndPattern.substring(i + 1);
        String regex;
        if (syntax.equalsIgnoreCase("glob")) regex = globToRegex(input);
        else if (syntax.equalsIgnoreCase("regex")) regex = input;
        else throw new UnsupportedOperationException("Syntax '" + syntax + "' not recognized");
        final Pattern p = Pattern.compile(regex);
        return new PathMatcher() { public boolean matches(Path path) { return p.matcher(path.toString()).matches(); } };
    }
    static String globToRegex(String g) {
        StringBuilder r = new StringBuilder("^"); boolean inGroup = false, inClass = false;
        for (int i = 0; i < g.length(); i++) {
            char c = g.charAt(i);
            switch (c) {
                case '\\': if (++i >= g.length()) throw new PatternSyntaxException2("No character to escape", g, i - 1); r.append(Pattern.quote(String.valueOf(g.charAt(i)))); break;
                case '/': r.append(inClass ? "" : "/"); break;
                case '[': inClass = true; r.append("[[^/]&&["); if (i + 1 < g.length() && g.charAt(i + 1) == '!') { r.append('^'); i++; } else if (i + 1 < g.length() && g.charAt(i + 1) == '^') { r.append("\\^"); i++; } break;
                case ']': inClass = false; r.append("]]"); break;
                case '{': if (inGroup) throw new PatternSyntaxException2("Cannot nest groups", g, i); r.append("(?:(?:"); inGroup = true; break;
                case '}': if (inGroup) { r.append("))"); inGroup = false; } else r.append('}'); break;
                case ',': r.append(inGroup ? ")|(?:" : ","); break;
                case '*': if (inClass) { r.append('*'); break; } if (i + 1 < g.length() && g.charAt(i + 1) == '*') { r.append(".*"); i++; } else r.append("[^/]*"); break;
                case '?': r.append(inClass ? "?" : "[^/]"); break;
                default:
                    if ("^$.|+()".indexOf(c) >= 0 && !inClass) r.append('\\');
                    else if (inClass && (c == '&' || c == '\\')) r.append('\\');
                    r.append(c);
            }
        }
        if (inGroup) throw new PatternSyntaxException2("Missing '}'", g, g.length() - 1);
        return r.append('$').toString();
    }
    static final class PatternSyntaxException2 extends java.util.regex.PatternSyntaxException {
        private static final long serialVersionUID = 1L;
        PatternSyntaxException2(String d, String p, int i) { super(d, p, i); }
    }
    public UserPrincipalLookupService getUserPrincipalLookupService() {
        return new UserPrincipalLookupService() {
            public UserPrincipal lookupPrincipalByName(String name) { return LabAttrs.principal(name); }
            public GroupPrincipal lookupPrincipalByGroupName(String group) { return LabAttrs.principal(group); }
        };
    }
    public WatchService newWatchService() throws IOException { throw new UnsupportedOperationException("file watching"); }
    @Override public String toString() { return "/"; }
}

final class LabFileStore extends FileStore {
    final File root;
    LabFileStore(File root) { this.root = root; }
    public String name() { return "/"; }
    public String type() { return "apfs"; }
    public boolean isReadOnly() { return false; }
    public long getTotalSpace() { return root.getTotalSpace(); }
    public long getUsableSpace() { return root.getUsableSpace(); }
    public long getUnallocatedSpace() { return root.getFreeSpace(); }
    public boolean supportsFileAttributeView(String name) { return name.equals("basic") || name.equals("posix") || name.equals("owner"); }
    public Object getAttribute(String a) {
        if (a.equals("totalSpace")) return getTotalSpace();
        if (a.equals("usableSpace")) return getUsableSpace();
        if (a.equals("unallocatedSpace")) return getUnallocatedSpace();
        throw new UnsupportedOperationException("'" + a + "' not recognized");
    }
    @Override public String toString() { return "/ (" + type() + ")"; }
}
