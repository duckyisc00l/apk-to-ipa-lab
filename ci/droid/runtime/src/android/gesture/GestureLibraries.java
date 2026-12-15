package android.gesture;

import java.io.*;

/** Gesture libraries from a file or from the app's raw resources (read-only), as Android's. */
public final class GestureLibraries {
    GestureLibraries() {}
    public static GestureLibrary fromFile(String path) { return fromFile(new File(path)); }
    public static GestureLibrary fromFile(File path) { return new FileLib(path); }
    public static GestureLibrary fromFileDescriptor(android.os.ParcelFileDescriptor pfd) { return new FileLib(pfd.lab$file()); }
    public static GestureLibrary fromPrivateFile(android.content.Context c, String name) { return fromFile(c.getFileStreamPath(name)); }
    public static GestureLibrary fromRawResource(android.content.Context c, int id) { return new ResLib(c, id); }

    private static final class FileLib extends GestureLibrary {
        private final File mPath;
        FileLib(File p) { mPath = p; }
        @Override public boolean isReadOnly() { return mPath != null && !mPath.canWrite() && mPath.exists(); }
        public boolean save() {
            if (!mStore.hasChanged()) return true;
            if (mPath == null) return false;
            File dir = mPath.getParentFile(); if (dir != null && !dir.exists() && !dir.mkdirs()) return false;
            try { mStore.save(new FileOutputStream(mPath), true); return true; } catch (IOException e) { return false; }
        }
        public boolean load() {
            if (mPath == null || !mPath.isFile() || !mPath.canRead()) return false;
            try { mStore.load(new FileInputStream(mPath), true); return true; } catch (IOException e) { return false; }
        }
    }
    private static final class ResLib extends GestureLibrary {
        private final android.content.Context mContext; private final int mId;
        ResLib(android.content.Context c, int id) { mContext = c; mId = id; }
        @Override public boolean isReadOnly() { return true; }
        public boolean save() { return false; }
        public boolean load() {
            try { mStore.load(mContext.getResources().openRawResource(mId), true); return true; } catch (Exception e) { return false; }
        }
    }
}
