package android.app;

import android.media.AudioAttributes;
import android.net.Uri;

/** A notification channel: what an app sets is kept and read back. iOS has one notification setting per app, so every channel reports the importance the app gave it. */
public final class NotificationChannel implements android.os.Parcelable {
    public static final String DEFAULT_CHANNEL_ID = "miscellaneous", EDIT_CONVERSATION = "conversation";
    private final String mId; private CharSequence mName; private int mImportance; private String mDescription, mGroup, mParent, mConversation;
    private boolean mLights, mVibration, mShowBadge = true, mBypassDnd, mBlockable, mAllowBubbles;
    private int mLightColor, mLockscreen = -1000;
    private long[] mVibrationPattern; private Uri mSound = android.provider.Settings.System.DEFAULT_NOTIFICATION_URI; private AudioAttributes mAudio;
    public NotificationChannel(String id, CharSequence name, int importance) { mId = id; mName = name; mImportance = importance; }
    public String getId() { return mId; }
    public CharSequence getName() { return mName; }
    public void setName(CharSequence n) { mName = n; }
    public int getImportance() { return mImportance; }
    public void setImportance(int i) { mImportance = i; }
    public String getDescription() { return mDescription; }
    public void setDescription(String d) { mDescription = d; }
    public String getGroup() { return mGroup; }
    public void setGroup(String g) { mGroup = g; }
    public void enableLights(boolean e) { mLights = e; }
    public boolean shouldShowLights() { return mLights; }
    public void enableVibration(boolean e) { mVibration = e; }
    public boolean shouldVibrate() { return mVibration; }
    public void setLightColor(int c) { mLightColor = c; }
    public int getLightColor() { return mLightColor; }
    public void setVibrationPattern(long[] p) { mVibrationPattern = p; mVibration = p != null && p.length > 0; }
    public long[] getVibrationPattern() { return mVibrationPattern; }
    public void setShowBadge(boolean s) { mShowBadge = s; }
    public boolean canShowBadge() { return mShowBadge; }
    public void setSound(Uri u, AudioAttributes a) { mSound = u; mAudio = a; }
    public Uri getSound() { return mSound; }
    public AudioAttributes getAudioAttributes() { return mAudio; }
    public void setLockscreenVisibility(int v) { mLockscreen = v; }
    public int getLockscreenVisibility() { return mLockscreen; }
    public void setBypassDnd(boolean b) { mBypassDnd = b; }
    public boolean canBypassDnd() { return mBypassDnd; }
    public void setBlockable(boolean b) { mBlockable = b; }
    public boolean isBlockable() { return mBlockable; }
    public void setAllowBubbles(boolean a) { mAllowBubbles = a; }
    public boolean canBubble() { return mAllowBubbles; }
    public void setConversationId(String parentChannelId, String conversationId) { mParent = parentChannelId; mConversation = conversationId; }
    public String getParentChannelId() { return mParent; }
    public String getConversationId() { return mConversation; }
    public boolean isImportantConversation() { return false; }
    public boolean isDemoted() { return false; }
    public boolean hasUserSetImportance() { return false; }
    public boolean hasUserSetSound() { return false; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public static final Creator<NotificationChannel> CREATOR = new Creator<NotificationChannel>() {
        public NotificationChannel createFromParcel(android.os.Parcel p) { return new NotificationChannel(DEFAULT_CHANNEL_ID, "", NotificationManager.IMPORTANCE_DEFAULT); }
        public NotificationChannel[] newArray(int n) { return new NotificationChannel[n]; }
    };
    public String toString() { return "NotificationChannel(" + mId + ", " + mName + ", importance " + mImportance + ")"; }
}
