package lab.nio.file;

import java.io.File;
import java.io.IOException;
import java.util.*;
import lab.nio.file.attribute.*;

/** A file's attributes as java.io.File can tell them: one class answers the basic, POSIX and DOS views. */
final class LabAttrs implements PosixFileAttributes, DosFileAttributes {
    final File f; final long modified, size; final boolean dir, file, link;
    LabAttrs(File f, boolean followLinks) throws IOException {
        this.f = f;
        boolean isLink = Files.isLink(f);
        if (!f.exists() && !isLink) throw new NoSuchFileException(f.getPath());
        link = isLink && !followLinks;
        modified = f.lastModified(); size = link ? 0 : f.length(); dir = !link && f.isDirectory(); file = !link && f.isFile();
    }
    static GroupPrincipal principal(final String name) {
        return new GroupPrincipal() {
            public String getName() { return name; }
            @Override public boolean equals(Object o) { return o instanceof UserPrincipal && ((UserPrincipal) o).getName().equals(name); }
            @Override public int hashCode() { return name.hashCode(); }
            @Override public String toString() { return name; }
        };
    }
    static final UserPrincipal OWNER = principal(System.getProperty("user.name", "mobile"));
    public FileTime lastModifiedTime() { return FileTime.fromMillis(modified); }
    public FileTime lastAccessTime() { return FileTime.fromMillis(modified); }
    public FileTime creationTime() { return FileTime.fromMillis(modified); }
    public boolean isRegularFile() { return file; }
    public boolean isDirectory() { return dir; }
    public boolean isSymbolicLink() { return link; }
    public boolean isOther() { return !file && !dir && !link; }
    public long size() { return size; }
    public Object fileKey() { return null; }
    public UserPrincipal owner() { return OWNER; }
    public GroupPrincipal group() { return (GroupPrincipal) OWNER; }
    public Set<PosixFilePermission> permissions() { return perms(f); }
    static Set<PosixFilePermission> perms(File f) {
        Set<PosixFilePermission> s = EnumSet.noneOf(PosixFilePermission.class);
        if (f.canRead()) s.add(PosixFilePermission.OWNER_READ);
        if (f.canWrite()) s.add(PosixFilePermission.OWNER_WRITE);
        if (f.canExecute()) s.add(PosixFilePermission.OWNER_EXECUTE);
        return s;
    }
    public boolean isReadOnly() { return !f.canWrite(); }
    public boolean isHidden() { return f.getName().startsWith("."); }
    public boolean isArchive() { return false; }
    public boolean isSystem() { return false; }
    Map<String, Object> map(String view, String names) {
        Map<String, Object> all = new LinkedHashMap<String, Object>();
        all.put("lastModifiedTime", lastModifiedTime()); all.put("lastAccessTime", lastAccessTime()); all.put("creationTime", creationTime());
        all.put("size", size); all.put("isRegularFile", file); all.put("isDirectory", dir); all.put("isSymbolicLink", link); all.put("isOther", isOther()); all.put("fileKey", null);
        if (view.equals("posix") || view.equals("unix")) { all.put("permissions", permissions()); all.put("owner", owner()); all.put("group", group()); }
        if (view.equals("owner")) { all.clear(); all.put("owner", owner()); }
        if (view.equals("dos")) { all.put("readonly", isReadOnly()); all.put("hidden", isHidden()); all.put("archive", false); all.put("system", false); }
        if (names.equals("*")) return all;
        Map<String, Object> out = new LinkedHashMap<String, Object>();
        for (String n : names.split(",")) {
            if (!all.containsKey(n)) throw new IllegalArgumentException("'" + n + "' not recognized");
            out.put(n, all.get(n));
        }
        return out;
    }
}

final class LabView implements PosixFileAttributeView, DosFileAttributeView {
    final Path p; final boolean follow; final String name;
    LabView(Path p, boolean follow, String name) { this.p = p; this.follow = follow; this.name = name; }
    public String name() { return name; }
    public LabAttrs readAttributes() throws IOException { return new LabAttrs(p.toFile(), follow); }
    public void setTimes(FileTime modified, FileTime access, FileTime create) throws IOException {
        if (modified != null && !p.toFile().setLastModified(modified.toMillis())) {
            if (!p.toFile().exists()) throw new NoSuchFileException(p.toString());
            throw new IOException("Cannot set the time of " + p);
        }
    }
    public UserPrincipal getOwner() { return LabAttrs.OWNER; }
    public void setOwner(UserPrincipal owner) throws IOException { if (!owner.getName().equals(LabAttrs.OWNER.getName())) throw new AccessDeniedException(p.toString()); }
    public void setPermissions(Set<PosixFilePermission> perms) throws IOException { Files.setPosixFilePermissions(p, perms); }
    public void setGroup(GroupPrincipal group) throws IOException { setOwner(group); }
    public void setReadOnly(boolean v) throws IOException { p.toFile().setWritable(!v); }
    public void setHidden(boolean v) {}
    public void setSystem(boolean v) {}
    public void setArchive(boolean v) {}
}
