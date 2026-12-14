package lab.nio.file.attribute;

import java.util.*;

/** java.nio.file.attribute.PosixFilePermissions, which MobiVM's runtime lacks (Rewrite points apps here). */
public final class PosixFilePermissions {
    private PosixFilePermissions() {}
    public static String toString(Set<PosixFilePermission> perms) {
        char[] c = "---------".toCharArray(); String rwx = "rwxrwxrwx";
        for (PosixFilePermission p : perms) c[p.ordinal()] = rwx.charAt(p.ordinal());
        return new String(c);
    }
    public static Set<PosixFilePermission> fromString(String perms) {
        if (perms.length() != 9) throw new IllegalArgumentException("Invalid mode");
        Set<PosixFilePermission> s = EnumSet.noneOf(PosixFilePermission.class); String rwx = "rwxrwxrwx";
        for (int i = 0; i < 9; i++) {
            char c = perms.charAt(i);
            if (c == rwx.charAt(i)) s.add(PosixFilePermission.values()[i]); else if (c != '-') throw new IllegalArgumentException("Invalid mode");
        }
        return s;
    }
    public static FileAttribute<Set<PosixFilePermission>> asFileAttribute(Set<PosixFilePermission> perms) {
        final Set<PosixFilePermission> v = EnumSet.noneOf(PosixFilePermission.class);
        for (PosixFilePermission p : perms) { if (p == null) throw new NullPointerException(); v.add(p); }
        return new FileAttribute<Set<PosixFilePermission>>() {
            public String name() { return "posix:permissions"; }
            public Set<PosixFilePermission> value() { return Collections.unmodifiableSet(v); }
        };
    }
}
