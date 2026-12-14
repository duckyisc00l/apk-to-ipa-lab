package android.content;

public final class AttributionSource {
    public static final android.os.Parcelable.Creator<AttributionSource> CREATOR = new android.os.Parcel.lab$Ref<AttributionSource>(AttributionSource.class);
    private final int mUid; private final String mPkg, mTag;
    public AttributionSource(int uid, String packageName, String attributionTag) { mUid = uid; mPkg = packageName; mTag = attributionTag; }
    public int getUid() { return mUid; }
    public int getPid() { return android.os.Process.myPid(); }
    public String getPackageName() { return mPkg; }
    public String getAttributionTag() { return mTag; }
    public AttributionSource getNext() { return null; }
    public boolean isTrusted(Context c) { return true; }
    public int getDeviceId() { return 0; }
    public static final class Builder {
        private int mUid; private String mPkg, mTag;
        public Builder(int uid) { mUid = uid; }
        public Builder(AttributionSource s) { mUid = s.mUid; mPkg = s.mPkg; mTag = s.mTag; }
        public Builder setPackageName(String p) { mPkg = p; return this; }
        public Builder setAttributionTag(String t) { mTag = t; return this; }
        public Builder setPid(int p) { return this; }
        public Builder setNext(AttributionSource n) { return this; }
        public AttributionSource build() { return new AttributionSource(mUid, mPkg, mTag); }
    }
}
