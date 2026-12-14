package android.os;

import java.io.*;

public class ParcelFileDescriptor implements Parcelable, Closeable {
    public static final android.os.Parcelable.Creator<ParcelFileDescriptor> CREATOR = new android.os.Parcel.lab$Ref<ParcelFileDescriptor>(ParcelFileDescriptor.class);
    public static final int MODE_READ_ONLY = 0x10000000, MODE_WRITE_ONLY = 0x20000000, MODE_READ_WRITE = 0x30000000, MODE_CREATE = 0x08000000, MODE_TRUNCATE = 0x04000000, MODE_APPEND = 0x02000000;
    private final File mFile;
    public ParcelFileDescriptor(File f) { mFile = f; }
    public ParcelFileDescriptor(ParcelFileDescriptor w) { mFile = w.mFile; }
    public ParcelFileDescriptor dup() { return new ParcelFileDescriptor(this); }
    /** a descriptor the app opened itself: back to the file it was opened on, where the runtime noted it */
    public static ParcelFileDescriptor dup(FileDescriptor fd) throws IOException { File f = lab.droid.FdFiles.of(fd); if (f == null) throw new IOException("dup: unknown descriptor"); return new ParcelFileDescriptor(f); }
    public static ParcelFileDescriptor open(File f, int mode) throws FileNotFoundException {
        if ((mode & MODE_CREATE) == 0 && !f.exists()) throw new FileNotFoundException(f.getPath());
        if ((mode & (MODE_CREATE | MODE_TRUNCATE)) != 0 && (!f.exists() || (mode & MODE_TRUNCATE) != 0)) {   // as Android does: the file exists (empty) once opened for writing
            File d = f.getParentFile(); if (d != null) d.mkdirs();
            try { new FileOutputStream(f, (mode & MODE_TRUNCATE) == 0).close(); } catch (IOException e) { throw new FileNotFoundException(f.getPath() + ": " + e.getMessage()); }
        }
        return new ParcelFileDescriptor(f);
    }
    public static int parseMode(String mode) {
        if (mode == null || mode.equals("r")) return MODE_READ_ONLY;
        int m = mode.contains("r") && mode.contains("w") ? MODE_READ_WRITE : mode.contains("w") ? MODE_WRITE_ONLY : MODE_READ_ONLY;
        if (mode.contains("w")) m |= MODE_CREATE;
        if (mode.contains("t") || mode.equals("w")) m |= MODE_TRUNCATE;
        if (mode.contains("a")) m |= MODE_APPEND;
        return m;
    }
    public FileDescriptor getFileDescriptor() {
        // read-write where the file allows it (the app may write through the descriptor), else read-only (files inside the app bundle)
        try { return lab.droid.FdFiles.note(new RandomAccessFile(mFile, "rw").getFD(), mFile); } catch (IOException e) {}
        try { return lab.droid.FdFiles.note(new RandomAccessFile(mFile, "r").getFD(), mFile); } catch (IOException e) { return null; }
    }
    public long getStatSize() { return mFile.length(); }
    public int getFd() { return -1; }
    public int detachFd() { return -1; }
    public void close() {}
    public File lab$file() { return mFile; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
    public static class AutoCloseInputStream extends FileInputStream { public AutoCloseInputStream(ParcelFileDescriptor p) throws FileNotFoundException { super(p.mFile); } }
    public static class AutoCloseOutputStream extends FileOutputStream { public AutoCloseOutputStream(ParcelFileDescriptor p) throws FileNotFoundException { super(p.mFile); } }
}
