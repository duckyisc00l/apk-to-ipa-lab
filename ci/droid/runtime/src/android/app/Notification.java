package android.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Parcelable;
import lab.droid.Droid;

/** A notification shown as an iPhone local notification (title and text). */
public class Notification implements Parcelable {
    public static final int PRIORITY_DEFAULT = 0, PRIORITY_LOW = -1, PRIORITY_MIN = -2, PRIORITY_HIGH = 1, PRIORITY_MAX = 2;
    public static final int DEFAULT_ALL = -1, DEFAULT_SOUND = 1, DEFAULT_VIBRATE = 2, DEFAULT_LIGHTS = 4;
    public static final int FLAG_ONGOING_EVENT = 2, FLAG_AUTO_CANCEL = 16, FLAG_NO_CLEAR = 32, FLAG_FOREGROUND_SERVICE = 64, FLAG_INSISTENT = 4, FLAG_ONLY_ALERT_ONCE = 8;
    public static final int VISIBILITY_PUBLIC = 1, VISIBILITY_PRIVATE = 0, VISIBILITY_SECRET = -1;
    public static final String CATEGORY_ALARM = "alarm", CATEGORY_MESSAGE = "msg", CATEGORY_REMINDER = "reminder", CATEGORY_SERVICE = "service", CATEGORY_PROGRESS = "progress", CATEGORY_CALL = "call", CATEGORY_EVENT = "event";
    public static final String EXTRA_TITLE = "android.title", EXTRA_TEXT = "android.text";
    public int flags, defaults, icon, priority, visibility, number, color;
    public long when = System.currentTimeMillis();
    public CharSequence tickerText;
    public PendingIntent contentIntent, deleteIntent;
    public Bundle extras = new Bundle();
    public String category;
    CharSequence lab$title, lab$text;
    public Notification() {}
    public Notification(int icon, CharSequence ticker, long when) { this.icon = icon; tickerText = ticker; this.when = when; }
    // an ongoing or foreground-service notification is Android's "still working" sign (a download, playback, a sync); iOS has
    // none, and posting each update would ask for notification permission at launch and show a banner per update
    void lab$post(int id) { if ((flags & (FLAG_ONGOING_EVENT | FLAG_FOREGROUND_SERVICE)) != 0) return; Droid.be.notify(id, lab$title == null ? "" : lab$title.toString(), lab$text == null ? (tickerText == null ? "" : tickerText.toString()) : lab$text.toString(), 0); }
    public String getChannelId() { return null; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}

    public static class Builder {
        private final Notification n = new Notification();
        public Builder(Context c) {}
        public Builder(Context c, String channelId) {}
        public Builder setContentTitle(CharSequence t) { n.lab$title = t; n.extras.putCharSequence(EXTRA_TITLE, t); return this; }
        @Deprecated public Builder setTicker(CharSequence t, android.widget.RemoteViews v) { return setTicker(t); }
        public Builder setContentText(CharSequence t) { n.lab$text = t; n.extras.putCharSequence(EXTRA_TEXT, t); return this; }
        public Builder setSubText(CharSequence t) { return this; }
        public Builder setContentInfo(CharSequence t) { return this; }
        public Builder setTicker(CharSequence t) { n.tickerText = t; return this; }
        public Builder setSmallIcon(int i) { n.icon = i; return this; }
        public Builder setSmallIcon(int i, int level) { n.icon = i; return this; }
        public Builder setSmallIcon(Icon i) { return this; }
        public Builder setLargeIcon(Bitmap b) { return this; }
        public Builder setLargeIcon(Icon i) { return this; }
        public Builder setContentIntent(PendingIntent p) { n.contentIntent = p; return this; }
        public Builder setDeleteIntent(PendingIntent p) { n.deleteIntent = p; return this; }
        public Builder setAutoCancel(boolean a) { if (a) n.flags |= FLAG_AUTO_CANCEL; return this; }
        public Builder setOngoing(boolean o) { if (o) n.flags |= FLAG_ONGOING_EVENT; return this; }
        public Builder setOnlyAlertOnce(boolean o) { return this; }
        public Builder setPriority(int p) { n.priority = p; return this; }
        public Builder setDefaults(int d) { n.defaults = d; return this; }
        public Builder setWhen(long w) { n.when = w; return this; }
        public Builder setShowWhen(boolean s) { return this; }
        public Builder setNumber(int x) { n.number = x; return this; }
        public Builder setColor(int c) { n.color = c; return this; }
        public Builder setCategory(String c) { n.category = c; return this; }
        public Builder setVisibility(int v) { n.visibility = v; return this; }
        public Builder setProgress(int max, int progress, boolean ind) { return this; }
        public Builder setStyle(Style s) { return this; }
        public Builder setSound(android.net.Uri u) { return this; }
        public Builder setVibrate(long[] v) { return this; }
        public Builder setLights(int c, int on, int off) { return this; }
        public Builder setChannelId(String id) { return this; }
        public Builder setGroup(String g) { return this; }
        public Builder setGroupSummary(boolean g) { return this; }
        public Builder setExtras(Bundle b) { n.extras = new Bundle(); if (b != null) n.extras.putAll(b); return this; }
        public Builder addExtras(Bundle b) { if (b != null) n.extras.putAll(b); return this; }
        public Builder setFullScreenIntent(PendingIntent p, boolean h) { return this; }
        public Builder setForegroundServiceBehavior(int b) { return this; }
        public Builder setTimeoutAfter(long ms) { return this; }
        public Builder setUsesChronometer(boolean u) { return this; }
        public Builder setLocalOnly(boolean l) { return this; }
        public Builder setCustomContentView(android.widget.RemoteViews v) { return this; }
        public Builder setContent(android.widget.RemoteViews v) { return this; }
        public Builder addAction(int icon, CharSequence title, PendingIntent p) { return this; }
        public Builder addAction(Action a) { return this; }
        public Bundle getExtras() { return n.extras; }
        public Notification build() { return n; }
        @Deprecated public Notification getNotification() { return n; }
    }
    public static abstract class Style { public Notification build() { return null; } }
    public static class BigTextStyle extends Style { public BigTextStyle() {} public BigTextStyle(Builder b) {} public BigTextStyle bigText(CharSequence t) { return this; } public BigTextStyle setBigContentTitle(CharSequence t) { return this; } public BigTextStyle setSummaryText(CharSequence t) { return this; } }
    public static class BigPictureStyle extends Style { public BigPictureStyle() {} public BigPictureStyle bigPicture(Bitmap b) { return this; } }
    public static class InboxStyle extends Style { public InboxStyle() {} public InboxStyle addLine(CharSequence l) { return this; } }
    public static class MediaStyle extends Style { public MediaStyle() {} public MediaStyle(Builder b) {} public MediaStyle setMediaSession(android.media.session.MediaSession.Token t) { return this; } public MediaStyle setShowActionsInCompactView(int... a) { return this; } public MediaStyle setRemotePlaybackInfo(CharSequence d, int icon, android.app.PendingIntent p) { return this; } }
    public static class DecoratedMediaCustomViewStyle extends MediaStyle { public DecoratedMediaCustomViewStyle() {} }
    public static class Action { public Action(int icon, CharSequence title, PendingIntent intent) {} public static final class Builder { public Builder(int icon, CharSequence title, PendingIntent intent) {} public Action build() { return new Action(0, null, null); } } }
}
