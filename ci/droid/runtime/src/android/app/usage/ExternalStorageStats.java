package android.app.usage;

public final class ExternalStorageStats implements android.os.Parcelable {
    public long getTotalBytes() { return 0; }
    public long getAudioBytes() { return 0; }
    public long getVideoBytes() { return 0; }
    public long getImageBytes() { return 0; }
    public long getAppBytes() { return 0; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
