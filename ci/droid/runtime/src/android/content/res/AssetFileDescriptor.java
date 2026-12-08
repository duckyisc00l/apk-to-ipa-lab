package android.content.res;

import android.os.ParcelFileDescriptor;
import java.io.*;

public class AssetFileDescriptor implements Closeable {
    public static final long UNKNOWN_LENGTH = -1;
    private final File mFile;
    public AssetFileDescriptor(File f) { mFile = f; }
    public AssetFileDescriptor(ParcelFileDescriptor fd, long start, long length) { mFile = fd == null ? null : fd.lab$file(); }
    public FileDescriptor getFileDescriptor() { try { return lab.droid.FdFiles.note(new FileInputStream(mFile).getFD(), mFile); } catch (IOException e) { return null; } }
    public ParcelFileDescriptor getParcelFileDescriptor() { return new ParcelFileDescriptor(mFile); }
    public long getStartOffset() { return 0; }
    public long getLength() { return mFile.length(); }
    public long getDeclaredLength() { return mFile.length(); }
    public FileInputStream createInputStream() throws IOException { return new FileInputStream(mFile); }
    public FileOutputStream createOutputStream() throws IOException { return new FileOutputStream(mFile); }
    public void close() {}
    public File lab$file() { return mFile; }
}
