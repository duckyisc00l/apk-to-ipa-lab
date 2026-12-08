package android.os;

import java.io.*;

public class ParcelFileDescriptor implements Parcelable, Closeable {
    public static final android.os.Parcelable.Creator<ParcelFileDescriptor> CREATOR = new android.os.Parcel.lab$Ref<ParcelFileDescriptor>(ParcelFileDescriptor.class);
    public static final int MODE_READ_ONLY = 0x10000000, MODE_WRITE_ONLY = 0x20000000, MODE_READ_WRITE = 0x30000000, MODE_CREATE = 0x08000000, MODE_TRUNCATE = 0x04000000, MODE_APPEND = 0x02000000;
    private final File mFile;
    public ParcelFileDescriptor(File f) { mFile = f; }
    public ParcelFileDescriptor(ParcelFileDescriptor w) { mFile = w.mFile; }
    public static ParcelFileDescriptor open(File f, int mode) throws FileNotFoundException { if ((mode & MODE_CREATE) == 0 && !f.exists()) throw new FileNotFoundException(f.getPath()); return new ParcelFileDescriptor(f); }
    public static int parseMode(String mode) { return mode.contains("w") ? MODE_READ_WRITE | MODE_CREATE : MODE_READ_ONLY; }
    public FileDescriptor getFileDescriptor() { try { return lab.droid.FdFiles.note(new RandomAccessFile(mFile, "rw").getFD(), mFile); } catch (IOException e) { return null; } }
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
