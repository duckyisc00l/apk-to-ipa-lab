package android.service.notification;

import android.app.Notification;
import android.os.UserHandle;

/** A posted notification as NotificationManager.getActiveNotifications lists it. */
public class StatusBarNotification implements android.os.Parcelable {
    private final String mPkg, mTag, mKey; private final int mId; private final Notification mNotification; private final long mPostTime;
    public StatusBarNotification(String pkg, String opPkg, int id, String tag, int uid, int initialPid, int score, Notification n, UserHandle user, long postTime) {
        mPkg = pkg; mId = id; mTag = tag; mNotification = n; mPostTime = postTime; mKey = "0|" + pkg + "|" + id + "|" + tag + "|0";
    }
    public String getPackageName() { return mPkg; }
    public String getOpPkg() { return mPkg; }
    public int getId() { return mId; }
    public String getTag() { return mTag; }
    public String getKey() { return mKey; }
    public String getGroupKey() { String g = mNotification.getGroup(); return "0|" + mPkg + "|" + (g != null ? "g:" + g : mId + "|" + mTag); }
    public String getOverrideGroupKey() { return null; }
    public boolean isGroup() { return mNotification.getGroup() != null; }
    public boolean isAppGroup() { return isGroup(); }
    public Notification getNotification() { return mNotification; }
    public long getPostTime() { return mPostTime; }
    public int getUid() { return 0; }
    public UserHandle getUser() { return UserHandle.of(0); }
    public boolean isOngoing() { return (mNotification.flags & Notification.FLAG_ONGOING_EVENT) != 0; }
    public boolean isClearable() { return (mNotification.flags & (Notification.FLAG_ONGOING_EVENT | Notification.FLAG_NO_CLEAR)) == 0; }
    public StatusBarNotification clone() { return new StatusBarNotification(mPkg, mPkg, mId, mTag, 0, 0, 0, mNotification.clone(), null, mPostTime); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public String toString() { return "StatusBarNotification(" + mKey + ")"; }
}
