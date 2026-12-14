package lab.droid;

import java.io.File;
import java.io.FileDescriptor;
import java.util.Map;
import java.util.WeakHashMap;

/** Which file a FileDescriptor was opened from, so APIs given only a descriptor (MediaPlayer.setDataSource(fd)) can find the file again. */
public final class FdFiles {
    private FdFiles() {}
    private static final Map<FileDescriptor, File> MAP = new WeakHashMap<FileDescriptor, File>();
    public static synchronized FileDescriptor note(FileDescriptor fd, File f) { if (fd != null && f != null) MAP.put(fd, f); return fd; }
    public static synchronized File of(FileDescriptor fd) { return fd == null ? null : MAP.get(fd); }
}
