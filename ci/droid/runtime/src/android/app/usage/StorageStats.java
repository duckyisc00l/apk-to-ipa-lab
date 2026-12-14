package android.app.usage;

public final class StorageStats implements android.os.Parcelable {
    long code, data, cache, external;
    static StorageStats ofApp() {
        StorageStats s = new StorageStats();
        android.content.Context c = lab.droid.Droid.app;
        if (c != null) { s.cache = size(c.getCacheDir()); s.data = size(c.getFilesDir().getParentFile()); }
        return s;
    }
    static long size(java.io.File f) {
        if (f == null || !f.exists()) return 0; if (f.isFile()) return f.length();
        long n = 0; java.io.File[] k = f.listFiles(); if (k != null) for (java.io.File x : k) n += size(x); return n;
    }
    public long getAppBytes() { return code; }
    public long getAppBytesByDataType(int t) { return code; }
    public long getDataBytes() { return data; }
    public long getCacheBytes() { return cache; }
    public long getExternalCacheBytes() { return external; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
