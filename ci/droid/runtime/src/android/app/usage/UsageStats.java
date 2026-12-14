package android.app.usage;

public final class UsageStats implements android.os.Parcelable {
    String mPackage = ""; long mBegin, mEnd, mLast, mTotal;
    public String getPackageName() { return mPackage; }
    public long getFirstTimeStamp() { return mBegin; }
    public long getLastTimeStamp() { return mEnd; }
    public long getLastTimeUsed() { return mLast; }
    public long getLastTimeVisible() { return mLast; }
    public long getLastTimeForegroundServiceUsed() { return 0; }
    public long getTotalTimeInForeground() { return mTotal; }
    public long getTotalTimeVisible() { return mTotal; }
    public long getTotalTimeForegroundServiceUsed() { return 0; }
    public void add(UsageStats o) { mTotal += o.mTotal; mLast = Math.max(mLast, o.mLast); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
