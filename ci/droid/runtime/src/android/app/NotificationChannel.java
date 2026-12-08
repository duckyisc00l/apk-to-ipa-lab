package android.app;

public final class NotificationChannel implements android.os.Parcelable {
    public static final String DEFAULT_CHANNEL_ID = "miscellaneous";
    private final String mId; private CharSequence mName; private int mImportance; private String mDescription;
    public NotificationChannel(String id, CharSequence name, int importance) { mId = id; mName = name; mImportance = importance; }
    public String getId() { return mId; }
    public CharSequence getName() { return mName; }
    public void setName(CharSequence n) { mName = n; }
    public int getImportance() { return mImportance; }
    public void setImportance(int i) { mImportance = i; }
    public String getDescription() { return mDescription; }
    public void setDescription(String d) { mDescription = d; }
    public void setGroup(String g) {}
    public void enableLights(boolean e) {}
    public void enableVibration(boolean e) {}
    public void setLightColor(int c) {}
    public void setVibrationPattern(long[] p) {}
    public void setShowBadge(boolean s) {}
    public void setSound(android.net.Uri u, android.media.AudioAttributes a) {}
    public void setLockscreenVisibility(int v) {}
    public void setBypassDnd(boolean b) {}
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
