package android.app;

import java.util.*;

public final class NotificationChannelGroup implements android.os.Parcelable {
    private final String mId; private CharSequence mName; private String mDescription; private boolean mBlocked;
    final List<NotificationChannel> lab$channels = new ArrayList<NotificationChannel>();
    public NotificationChannelGroup(String id, CharSequence name) { mId = id; mName = name; }
    public String getId() { return mId; }
    public CharSequence getName() { return mName; }
    public String getDescription() { return mDescription; }
    public void setDescription(String d) { mDescription = d; }
    public boolean isBlocked() { return mBlocked; }
    public List<NotificationChannel> getChannels() { return new ArrayList<NotificationChannel>(lab$channels); }
    public NotificationChannelGroup clone() { NotificationChannelGroup g = new NotificationChannelGroup(mId, mName); g.mDescription = mDescription; g.lab$channels.addAll(lab$channels); return g; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public static final Creator<NotificationChannelGroup> CREATOR = new Creator<NotificationChannelGroup>() {
        public NotificationChannelGroup createFromParcel(android.os.Parcel p) { return new NotificationChannelGroup("", ""); }
        public NotificationChannelGroup[] newArray(int n) { return new NotificationChannelGroup[n]; }
    };
}
