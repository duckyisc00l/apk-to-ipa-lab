package android.util;

import java.io.*;

/** Android's AtomicFile: writes go to "<name>.new" and replace the file only when finished, so a crash mid-write
 *  leaves the old contents (the same scheme as Android 11+, which also reads a leftover "<name>.bak"). */
public class AtomicFile {
    private final File mBase, mNew, mLegacyBackup;
    public AtomicFile(File baseName) { this(baseName, null); }
    public AtomicFile(File baseName, String commitTag) { mBase = baseName; mNew = new File(baseName.getPath() + ".new"); mLegacyBackup = new File(baseName.getPath() + ".bak"); }
    public File getBaseFile() { return mBase; }
    public void delete() { mBase.delete(); mNew.delete(); mLegacyBackup.delete(); }
    public FileOutputStream startWrite() throws IOException { return startWrite(0); }
    public FileOutputStream startWrite(long startTime) throws IOException {
        if (mLegacyBackup.exists()) { if (!mLegacyBackup.renameTo(mBase)) mLegacyBackup.delete(); }
        File dir = mNew.getParentFile(); if (dir != null && !dir.isDirectory() && !dir.mkdirs()) throw new IOException("Failed to create directory for " + mNew);
        return new FileOutputStream(mNew);
    }
    public void finishWrite(FileOutputStream str) {
        if (str == null) return;
        try { str.getFD().sync(); } catch (IOException e) { }
        try { str.close(); } catch (IOException e) { Log.e("AtomicFile", "Failed to close file output stream", e); }
        if (!mNew.renameTo(mBase)) { mBase.delete(); if (!mNew.renameTo(mBase)) Log.e("AtomicFile", "Failed to rename " + mNew + " to " + mBase); }
    }
    public void failWrite(FileOutputStream str) {
        if (str == null) return;
        try { str.close(); } catch (IOException e) { }
        mNew.delete();
    }
    public FileInputStream openRead() throws FileNotFoundException {
        if (mLegacyBackup.exists()) { if (!mLegacyBackup.renameTo(mBase)) mLegacyBackup.delete(); }
        if (mNew.exists() && mBase.exists()) mNew.delete();
        return new FileInputStream(mBase);
    }
    public boolean exists() { return mBase.exists() || mLegacyBackup.exists(); }
    public long getLastModifiedTime() { return (mLegacyBackup.exists() ? mLegacyBackup : mBase).lastModified(); }
    public byte[] readFully() throws IOException {
        FileInputStream in = openRead();
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int n;
            while ((n = in.read(b)) > 0) out.write(b, 0, n);
            return out.toByteArray();
        } finally { in.close(); }
    }
    @Override public String toString() { return "AtomicFile[" + mBase + "]"; }
}
