package android.system;

import java.io.File;
import java.io.FileDescriptor;
import java.net.InetAddress;
import java.util.*;
import static android.system.OsConstants.*;

/**
 * Android's thin layer over Linux system calls. On iPhone the app works on files through Java, so this answers from
 * java.io.File; calls that need a raw descriptor or socket report ENOSYS, which apps handle as "not supported".
 */
public final class Os {
    private Os() {}
    private static final Map<String, String> sEnv = new HashMap<String, String>();
    private static final Set<String> sUnset = new HashSet<String>();

    public static int getpid() { return android.os.Process.myPid(); }
    public static int getppid() { return 1; }
    public static int gettid() { return android.os.Process.myTid(); }
    public static int getuid() { return android.os.Process.myUid(); }
    public static int geteuid() { return getuid(); }
    public static int getgid() { return getuid(); }
    public static int getegid() { return getuid(); }
    public static int getpgid(int pid) { return getpid(); }
    public static synchronized String getenv(String name) { if (sUnset.contains(name)) return null; String v = sEnv.get(name); return v != null ? v : System.getenv(name); }
    public static synchronized void setenv(String name, String value, boolean overwrite) throws ErrnoException {
        if (name == null || name.isEmpty() || name.indexOf('=') >= 0) throw new ErrnoException("setenv", EINVAL);
        if (!overwrite && getenv(name) != null) return;
        sEnv.put(name, value); sUnset.remove(name);
    }
    public static synchronized void unsetenv(String name) throws ErrnoException { sEnv.remove(name); sUnset.add(name); }
    public static synchronized String[] environ() {
        Map<String, String> all = new TreeMap<String, String>(System.getenv()); all.putAll(sEnv); for (String u : sUnset) all.remove(u);
        List<String> out = new ArrayList<String>(); for (Map.Entry<String, String> e : all.entrySet()) out.add(e.getKey() + "=" + e.getValue());
        return out.toArray(new String[0]);
    }
    public static long sysconf(int name) {
        if (name == _SC_PAGESIZE) return 16384;
        if (name == _SC_NPROCESSORS_CONF || name == _SC_NPROCESSORS_ONLN) return Runtime.getRuntime().availableProcessors();
        if (name == _SC_CLK_TCK) return 100;
        if (name == _SC_OPEN_MAX) return 1024;
        if (name == _SC_PHYS_PAGES || name == _SC_AVPHYS_PAGES) return Runtime.getRuntime().maxMemory() / 16384;
        return -1;
    }
    public static StructUtsname uname() { return new StructUtsname("Linux", "localhost", "6.1.0", "#1 SMP PREEMPT", "aarch64"); }
    public static String strerror(int errno) { return errnoName(errno); }
    public static String gai_strerror(int error) { return "getaddrinfo error " + error; }
    public static int prctl(int option, long a2, long a3, long a4, long a5) { return 0; }
    public static boolean isatty(FileDescriptor fd) { return false; }
    public static void kill(int pid, int signal) throws ErrnoException { if (pid != getpid()) throw new ErrnoException("kill", EPERM); lab.droid.Droid.missing("Os.kill (own process)"); }

    // ---- files ----
    private static File file(String fn, String path) throws ErrnoException { if (path == null) throw new ErrnoException(fn, EINVAL); return new File(path); }
    public static StructStat stat(String path) throws ErrnoException {
        File f = file("stat", path);
        if (!f.exists()) throw new ErrnoException("stat", ENOENT);
        int mode = (f.isDirectory() ? S_IFDIR : S_IFREG) | (f.canRead() ? S_IRUSR | S_IRGRP : 0) | (f.canWrite() ? S_IWUSR : 0) | (f.canExecute() ? S_IXUSR : 0);
        long mt = f.lastModified() / 1000, size = f.isDirectory() ? 4096 : f.length();
        return new StructStat(1, f.getAbsolutePath().hashCode() & 0xffffffffL, mode, 1, getuid(), getgid(), 0, size, mt, mt, mt, 4096, (size + 511) / 512);
    }
    public static StructStat lstat(String path) throws ErrnoException { return stat(path); }
    public static StructStat fstat(FileDescriptor fd) throws ErrnoException { throw new ErrnoException("fstat", ENOSYS); }
    public static StructStatVfs statvfs(String path) throws ErrnoException {
        File f = file("statvfs", path); if (!f.exists()) throw new ErrnoException("statvfs", ENOENT);
        long b = 4096; return new StructStatVfs(b, b, f.getTotalSpace() / b, f.getFreeSpace() / b, f.getUsableSpace() / b, 1000000, 500000, 500000, 0, 0, 255);
    }
    public static StructStatVfs fstatvfs(FileDescriptor fd) throws ErrnoException { throw new ErrnoException("fstatvfs", ENOSYS); }
    public static boolean access(String path, int mode) throws ErrnoException {
        File f = file("access", path);
        if (!f.exists()) throw new ErrnoException("access", ENOENT);
        if (((mode & R_OK) != 0 && !f.canRead()) || ((mode & W_OK) != 0 && !f.canWrite()) || ((mode & X_OK) != 0 && !f.canExecute())) throw new ErrnoException("access", EACCES);
        return true;
    }
    public static void chmod(String path, int mode) throws ErrnoException {
        File f = file("chmod", path); if (!f.exists()) throw new ErrnoException("chmod", ENOENT);
        f.setReadable((mode & (S_IRUSR | S_IRGRP | S_IROTH)) != 0, (mode & (S_IRGRP | S_IROTH)) == 0);
        f.setWritable((mode & S_IWUSR) != 0, true);
        f.setExecutable((mode & (S_IXUSR | S_IXGRP | S_IXOTH)) != 0, (mode & (S_IXGRP | S_IXOTH)) == 0);
    }
    public static void fchmod(FileDescriptor fd, int mode) throws ErrnoException {}
    public static void chown(String path, int uid, int gid) throws ErrnoException { if (!file("chown", path).exists()) throw new ErrnoException("chown", ENOENT); }
    public static void mkdir(String path, int mode) throws ErrnoException {
        File f = file("mkdir", path);
        if (f.exists()) throw new ErrnoException("mkdir", EEXIST);
        if (f.getParentFile() != null && !f.getParentFile().isDirectory()) throw new ErrnoException("mkdir", ENOENT);
        if (!f.mkdir()) throw new ErrnoException("mkdir", EACCES);
    }
    public static void remove(String path) throws ErrnoException {
        File f = file("remove", path);
        if (!f.exists()) throw new ErrnoException("remove", ENOENT);
        String[] kids = f.list(); if (kids != null && kids.length > 0) throw new ErrnoException("remove", ENOTEMPTY);
        if (!f.delete()) throw new ErrnoException("remove", EACCES);
    }
    public static void rmdir(String path) throws ErrnoException { if (!file("rmdir", path).isDirectory()) throw new ErrnoException("rmdir", ENOTDIR); remove(path); }
    public static void unlink(String path) throws ErrnoException { File f = file("unlink", path); if (f.isDirectory()) throw new ErrnoException("unlink", EISDIR); remove(path); }
    public static void rename(String oldPath, String newPath) throws ErrnoException {
        File a = file("rename", oldPath), b = file("rename", newPath);
        if (!a.exists()) throw new ErrnoException("rename", ENOENT);
        if (b.isFile() && !a.isDirectory()) b.delete();
        if (!a.renameTo(b)) throw new ErrnoException("rename", EACCES);
    }
    public static String readlink(String path) throws ErrnoException {
        File f = file("readlink", path); if (!f.exists()) throw new ErrnoException("readlink", ENOENT);
        try { String c = f.getCanonicalPath(); if (c.equals(f.getAbsolutePath())) throw new ErrnoException("readlink", EINVAL); return c; } catch (java.io.IOException e) { throw new ErrnoException("readlink", EIO, e); }
    }
    public static String realpath(String path) throws ErrnoException { try { return file("realpath", path).getCanonicalPath(); } catch (java.io.IOException e) { throw new ErrnoException("realpath", EIO, e); } }
    public static void symlink(String oldPath, String newPath) throws ErrnoException { throw new ErrnoException("symlink", ENOSYS); }
    public static void link(String oldPath, String newPath) throws ErrnoException { throw new ErrnoException("link", ENOSYS); }
    public static void utimes(String path, long atime, long mtime) throws ErrnoException {}
    public static void truncate(String path, long length) throws ErrnoException {
        try { java.io.RandomAccessFile r = new java.io.RandomAccessFile(file("truncate", path), "rw"); r.setLength(length); r.close(); } catch (java.io.IOException e) { throw new ErrnoException("truncate", ENOENT, e); }
    }
    public static void fsync(FileDescriptor fd) throws ErrnoException { try { fd.sync(); } catch (Exception e) { throw new ErrnoException("fsync", EINVAL, e); } }
    public static void fdatasync(FileDescriptor fd) throws ErrnoException { fsync(fd); }
    public static void close(FileDescriptor fd) throws ErrnoException {}
    public static void posix_fallocate(FileDescriptor fd, long offset, long length) throws ErrnoException {}
    public static long lseek(FileDescriptor fd, long offset, int whence) throws ErrnoException { throw new ErrnoException("lseek", ENOSYS); }
    public static FileDescriptor open(String path, int flags, int mode) throws ErrnoException { throw new ErrnoException("open", ENOSYS); }
    public static FileDescriptor dup(FileDescriptor fd) throws ErrnoException { throw new ErrnoException("dup", ENOSYS); }
    public static FileDescriptor[] pipe() throws ErrnoException { throw new ErrnoException("pipe", ENOSYS); }
    public static FileDescriptor[] pipe2(int flags) throws ErrnoException { throw new ErrnoException("pipe2", ENOSYS); }
    public static int fcntlInt(FileDescriptor fd, int cmd, int arg) throws ErrnoException { return 0; }
    public static int fcntlVoid(FileDescriptor fd, int cmd) throws ErrnoException { return 0; }
    public static int poll(StructPollfd[] fds, int timeoutMs) throws ErrnoException { throw new ErrnoException("poll", ENOSYS); }
    public static FileDescriptor socket(int domain, int type, int protocol) throws ErrnoException { throw new ErrnoException("socket", ENOSYS); }
    public static FileDescriptor eventfd(int initval, int flags) throws ErrnoException { throw new ErrnoException("eventfd", ENOSYS); }
    public static FileDescriptor memfd_create(String name, int flags) throws ErrnoException { throw new ErrnoException("memfd_create", ENOSYS); }

    // ---- network names ----
    public static InetAddress inet_pton(int family, String address) {
        if (address == null || address.isEmpty()) return null;
        boolean v6 = address.indexOf(':') >= 0;
        if (!v6 && !address.matches("[0-9.]+")) return null;
        if ((family == AF_INET && v6) || (family == AF_INET6 && !v6)) return null;
        try { return InetAddress.getByName(address); } catch (Exception e) { return null; }
    }
    public static int if_nametoindex(String name) { return 0; }
    public static String if_indextoname(int index) { return null; }
}
