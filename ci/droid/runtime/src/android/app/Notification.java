package android.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lab.droid.Droid;

/**
 * A notification shown as an iPhone local notification (title and text; a style's big text stands in for the text).
 * Everything an app sets is kept and readable back (extras, actions, styles, channel, group), as apps and AndroidX's
 * NotificationCompat read their own notifications; what iOS has no place for (custom views, lights, a progress bar) is
 * kept but not shown.
 */
public class Notification implements Parcelable {
    public static final android.os.Parcelable.Creator<Notification> CREATOR = new android.os.Parcel.lab$Ref<Notification>(Notification.class);
    public static final int PRIORITY_DEFAULT = 0, PRIORITY_LOW = -1, PRIORITY_MIN = -2, PRIORITY_HIGH = 1, PRIORITY_MAX = 2;
    public static final int DEFAULT_ALL = -1, DEFAULT_SOUND = 1, DEFAULT_VIBRATE = 2, DEFAULT_LIGHTS = 4;
    public static final int FLAG_SHOW_LIGHTS = 1, FLAG_ONGOING_EVENT = 2, FLAG_INSISTENT = 4, FLAG_ONLY_ALERT_ONCE = 8, FLAG_AUTO_CANCEL = 16, FLAG_NO_CLEAR = 32,
        FLAG_FOREGROUND_SERVICE = 64, FLAG_HIGH_PRIORITY = 128, FLAG_LOCAL_ONLY = 256, FLAG_GROUP_SUMMARY = 512, FLAG_BUBBLE = 4096;
    public static final int VISIBILITY_PUBLIC = 1, VISIBILITY_PRIVATE = 0, VISIBILITY_SECRET = -1;
    public static final int GROUP_ALERT_ALL = 0, GROUP_ALERT_SUMMARY = 1, GROUP_ALERT_CHILDREN = 2;
    public static final int BADGE_ICON_NONE = 0, BADGE_ICON_SMALL = 1, BADGE_ICON_LARGE = 2;
    public static final int FOREGROUND_SERVICE_DEFAULT = 0, FOREGROUND_SERVICE_IMMEDIATE = 1, FOREGROUND_SERVICE_DEFERRED = 2;
    public static final int STREAM_DEFAULT = -1;
    /** Android's default sound attributes for a notification channel (NotificationChannelCompat reads it) */
    public static final android.media.AudioAttributes AUDIO_ATTRIBUTES_DEFAULT = new android.media.AudioAttributes.Builder().setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION).setUsage(android.media.AudioAttributes.USAGE_NOTIFICATION).build();
    public static final int COLOR_DEFAULT = 0;
    public static final String CATEGORY_ALARM = "alarm", CATEGORY_MESSAGE = "msg", CATEGORY_REMINDER = "reminder", CATEGORY_SERVICE = "service", CATEGORY_PROGRESS = "progress",
        CATEGORY_CALL = "call", CATEGORY_EVENT = "event", CATEGORY_EMAIL = "email", CATEGORY_ERROR = "err", CATEGORY_NAVIGATION = "navigation", CATEGORY_PROMO = "promo",
        CATEGORY_RECOMMENDATION = "recommendation", CATEGORY_SOCIAL = "social", CATEGORY_STATUS = "status", CATEGORY_SYSTEM = "sys", CATEGORY_TRANSPORT = "transport",
        CATEGORY_WORKOUT = "workout", CATEGORY_LOCATION_SHARING = "location_sharing", CATEGORY_STOPWATCH = "stopwatch", CATEGORY_MISSED_CALL = "missed_call";
    public static final String EXTRA_TITLE = "android.title", EXTRA_TITLE_BIG = "android.title.big", EXTRA_TEXT = "android.text", EXTRA_SUB_TEXT = "android.subText",
        EXTRA_INFO_TEXT = "android.infoText", EXTRA_SUMMARY_TEXT = "android.summaryText", EXTRA_BIG_TEXT = "android.bigText", EXTRA_TEXT_LINES = "android.textLines",
        EXTRA_PROGRESS = "android.progress", EXTRA_PROGRESS_MAX = "android.progressMax", EXTRA_PROGRESS_INDETERMINATE = "android.progressIndeterminate",
        EXTRA_SHOW_WHEN = "android.showWhen", EXTRA_SHOW_CHRONOMETER = "android.showChronometer", EXTRA_CHRONOMETER_COUNT_DOWN = "android.chronometerCountDown",
        EXTRA_PICTURE = "android.picture", EXTRA_PICTURE_ICON = "android.pictureIcon", EXTRA_LARGE_ICON_BIG = "android.largeIcon.big", EXTRA_TEMPLATE = "android.template",
        EXTRA_MEDIA_SESSION = "android.mediaSession", EXTRA_COMPACT_ACTIONS = "android.compactActions", EXTRA_PEOPLE_LIST = "android.people.list",
        EXTRA_MESSAGES = "android.messages", EXTRA_HISTORIC_MESSAGES = "android.messages.historic", EXTRA_SELF_DISPLAY_NAME = "android.selfDisplayName",
        EXTRA_MESSAGING_PERSON = "android.messagingUser", EXTRA_CONVERSATION_TITLE = "android.conversationTitle", EXTRA_IS_GROUP_CONVERSATION = "android.isGroupConversation",
        EXTRA_REMOTE_INPUT_HISTORY = "android.remoteInputHistory", EXTRA_CHANNEL_ID = "android.intent.extra.CHANNEL_ID", EXTRA_NOTIFICATION_ID = "android.intent.extra.NOTIFICATION_ID",
        EXTRA_NOTIFICATION_TAG = "android.intent.extra.NOTIFICATION_TAG", EXTRA_COLORIZED = "android.colorized", EXTRA_SMALL_ICON = "android.icon", EXTRA_LARGE_ICON = "android.largeIcon",
        EXTRA_CALL_PERSON = "android.callPerson", EXTRA_CALL_TYPE = "android.callType", EXTRA_ANSWER_INTENT = "android.answerIntent", EXTRA_DECLINE_INTENT = "android.declineIntent",
        EXTRA_HANG_UP_INTENT = "android.hangUpIntent", EXTRA_VERIFICATION_TEXT = "android.verificationText", EXTRA_BACKGROUND_IMAGE_URI = "android.backgroundImageUri",
        EXTRA_AUDIO_CONTENTS_URI = "android.audioContents", EXTRA_PEOPLE = "android.people", EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED = "android.showBigPictureWhenCollapsed",
        EXTRA_PICTURE_CONTENT_DESCRIPTION = "android.pictureContentDescription", EXTRA_CHANNEL_GROUP_ID = "android.intent.extra.CHANNEL_GROUP_ID";
    public static final String INTENT_CATEGORY_NOTIFICATION_PREFERENCES = "android.intent.category.NOTIFICATION_PREFERENCES";

    public int flags, defaults, icon, iconLevel, priority, visibility, number, color, ledARGB, ledOnMS, ledOffMS, audioStreamType = STREAM_DEFAULT;
    public long when = System.currentTimeMillis();
    public long[] vibrate;
    public android.net.Uri sound;
    public android.media.AudioAttributes audioAttributes;
    public CharSequence tickerText;
    public PendingIntent contentIntent, deleteIntent, fullScreenIntent;
    public Bundle extras = new Bundle();
    public String category;
    public Action[] actions;
    public Notification publicVersion;
    public Bitmap largeIcon;
    public android.widget.RemoteViews contentView, bigContentView, headsUpContentView, tickerView;
    String lab$channel, lab$group, lab$sortKey, lab$shortcut;
    Icon lab$smallIcon, lab$largeIcon;
    CharSequence lab$settingsText;
    long lab$timeout;
    int lab$badge = BADGE_ICON_NONE, lab$groupAlert = GROUP_ALERT_ALL, lab$fgsBehavior;
    boolean lab$generatedActions = true;
    BubbleMetadata lab$bubble;
    Style lab$style;
    CharSequence lab$title, lab$text;
    public Notification() {}
    public Notification(int icon, CharSequence ticker, long when) { this.icon = icon; tickerText = ticker; this.when = when; }
    protected Notification(Parcel p) {}

    /** what iOS shows: the title, and the text (or, with no text, a style's longer text, then the ticker) */
    String lab$shownText() {
        CharSequence t = lab$text;
        if (t == null) t = extras.getCharSequence(EXTRA_BIG_TEXT);
        if (t == null) { CharSequence[] lines = extras.getCharSequenceArray(EXTRA_TEXT_LINES); if (lines != null && lines.length > 0) { StringBuilder b = new StringBuilder(); for (CharSequence l : lines) { if (b.length() > 0) b.append('\n'); b.append(l); } t = b; } }
        if (t == null) t = tickerText;
        return t == null ? "" : t.toString();
    }
    // an ongoing or foreground-service notification is Android's "still working" sign (a download, playback, a sync); iOS has
    // none, and posting each update would ask for notification permission at launch and show a banner per update. A
    // group summary only stands for the notifications in its group, which iOS groups itself.
    boolean lab$shows() { return (flags & (FLAG_ONGOING_EVENT | FLAG_FOREGROUND_SERVICE | FLAG_GROUP_SUMMARY)) == 0; }
    void lab$post(int id) {
        if (!lab$shows()) return;
        CharSequence title = lab$title != null ? lab$title : extras.getCharSequence(EXTRA_TITLE_BIG);
        Droid.be.notify(id, title == null ? "" : title.toString(), lab$shownText(), 0);
    }
    public String getChannelId() { return lab$channel; }
    public String getGroup() { return lab$group; }
    public String getSortKey() { return lab$sortKey; }
    public String getShortcutId() { return lab$shortcut; }
    public long getTimeoutAfter() { return lab$timeout; }
    public int getBadgeIconType() { return lab$badge; }
    public int getGroupAlertBehavior() { return lab$groupAlert; }
    public CharSequence getSettingsText() { return lab$settingsText; }
    public Icon getSmallIcon() { return lab$smallIcon != null ? lab$smallIcon : icon != 0 ? Icon.createWithResource((String) null, icon) : null; }
    public Icon getLargeIcon() { return lab$largeIcon != null ? lab$largeIcon : largeIcon != null ? Icon.createWithBitmap(largeIcon) : null; }
    public BubbleMetadata getBubbleMetadata() { return lab$bubble; }
    public boolean getAllowSystemGeneratedContextualActions() { return lab$generatedActions; }
    public boolean hasImage() { return largeIcon != null || lab$largeIcon != null || extras.get(EXTRA_PICTURE) != null; }
    public Notification clone() {
        Notification n = new Notification();
        n.flags = flags; n.defaults = defaults; n.icon = icon; n.iconLevel = iconLevel; n.priority = priority; n.visibility = visibility; n.number = number; n.color = color;
        n.ledARGB = ledARGB; n.ledOnMS = ledOnMS; n.ledOffMS = ledOffMS; n.audioStreamType = audioStreamType; n.when = when; n.vibrate = vibrate; n.sound = sound;
        n.audioAttributes = audioAttributes; n.tickerText = tickerText; n.contentIntent = contentIntent; n.deleteIntent = deleteIntent; n.fullScreenIntent = fullScreenIntent;
        n.extras = new Bundle(extras); n.category = category; n.actions = actions == null ? null : actions.clone(); n.publicVersion = publicVersion; n.largeIcon = largeIcon;
        n.contentView = contentView; n.bigContentView = bigContentView; n.headsUpContentView = headsUpContentView; n.lab$channel = lab$channel; n.lab$group = lab$group;
        n.lab$sortKey = lab$sortKey; n.lab$shortcut = lab$shortcut; n.lab$smallIcon = lab$smallIcon; n.lab$largeIcon = lab$largeIcon; n.lab$settingsText = lab$settingsText;
        n.lab$timeout = lab$timeout; n.lab$badge = lab$badge; n.lab$groupAlert = lab$groupAlert; n.lab$fgsBehavior = lab$fgsBehavior; n.lab$generatedActions = lab$generatedActions;
        n.lab$bubble = lab$bubble; n.lab$style = lab$style; n.lab$title = lab$title; n.lab$text = lab$text;
        return n;
    }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
    public String toString() { return "Notification(channel=" + lab$channel + " flags=0x" + Integer.toHexString(flags) + " title=" + lab$title + ")"; }

    public static class Builder {
        final Notification n;
        private final Context mContext;
        private final ArrayList<Action> mActions = new ArrayList<Action>();
        private final ArrayList<Person> mPeople = new ArrayList<Person>();
        public Builder(Context c) { this(c, (String) null); }
        public Builder(Context c, String channelId) { mContext = c; n = new Notification(); n.lab$channel = channelId; }
        public Builder(Context c, Notification from) { mContext = c; n = from.clone(); if (from.actions != null) mActions.addAll(Arrays.asList(from.actions)); }
        public static Builder recoverBuilder(Context c, Notification from) { return new Builder(c, from); }
        public Builder setContentTitle(CharSequence t) { n.lab$title = t; n.extras.putCharSequence(EXTRA_TITLE, t); return this; }
        public Builder setContentText(CharSequence t) { n.lab$text = t; n.extras.putCharSequence(EXTRA_TEXT, t); return this; }
        public Builder setSubText(CharSequence t) { n.extras.putCharSequence(EXTRA_SUB_TEXT, t); return this; }
        public Builder setContentInfo(CharSequence t) { n.extras.putCharSequence(EXTRA_INFO_TEXT, t); return this; }
        public Builder setSettingsText(CharSequence t) { n.lab$settingsText = t; return this; }
        public Builder setTicker(CharSequence t) { n.tickerText = t; return this; }
        @Deprecated public Builder setTicker(CharSequence t, android.widget.RemoteViews v) { n.tickerView = v; return setTicker(t); }
        public Builder setSmallIcon(int i) { n.icon = i; return this; }
        public Builder setSmallIcon(int i, int level) { n.icon = i; n.iconLevel = level; return this; }
        public Builder setSmallIcon(Icon i) { n.lab$smallIcon = i; if (i != null && i.getType() == 2) n.icon = i.getResId(); return this; }
        public Builder setLargeIcon(Bitmap b) { n.largeIcon = b; n.lab$largeIcon = null; return this; }
        public Builder setLargeIcon(Icon i) { n.lab$largeIcon = i; return this; }
        public Builder setContentIntent(PendingIntent p) { n.contentIntent = p; return this; }
        public Builder setDeleteIntent(PendingIntent p) { n.deleteIntent = p; return this; }
        public Builder setFullScreenIntent(PendingIntent p, boolean highPriority) { n.fullScreenIntent = p; return flag(FLAG_HIGH_PRIORITY, highPriority); }
        private Builder flag(int f, boolean on) { if (on) n.flags |= f; else n.flags &= ~f; return this; }
        public Builder setFlag(int f, boolean on) { return flag(f, on); }
        public Builder setAutoCancel(boolean a) { return flag(FLAG_AUTO_CANCEL, a); }
        public Builder setOngoing(boolean o) { return flag(FLAG_ONGOING_EVENT, o); }
        public Builder setOnlyAlertOnce(boolean o) { return flag(FLAG_ONLY_ALERT_ONCE, o); }
        public Builder setLocalOnly(boolean l) { return flag(FLAG_LOCAL_ONLY, l); }
        public Builder setGroupSummary(boolean g) { return flag(FLAG_GROUP_SUMMARY, g); }
        public Builder setPriority(int p) { n.priority = p; return this; }
        public Builder setDefaults(int d) { n.defaults = d; return this; }
        public Builder setWhen(long w) { n.when = w; return this; }
        public Builder setShowWhen(boolean s) { n.extras.putBoolean(EXTRA_SHOW_WHEN, s); return this; }
        public Builder setUsesChronometer(boolean u) { n.extras.putBoolean(EXTRA_SHOW_CHRONOMETER, u); return this; }
        public Builder setChronometerCountDown(boolean d) { n.extras.putBoolean(EXTRA_CHRONOMETER_COUNT_DOWN, d); return this; }
        public Builder setNumber(int x) { n.number = x; return this; }
        public Builder setColor(int c) { n.color = c; return this; }
        public Builder setColorized(boolean c) { n.extras.putBoolean(EXTRA_COLORIZED, c); return this; }
        public Builder setCategory(String c) { n.category = c; return this; }
        public Builder setVisibility(int v) { n.visibility = v; return this; }
        public Builder setPublicVersion(Notification p) { n.publicVersion = p; return this; }
        public Builder setProgress(int max, int progress, boolean ind) { n.extras.putInt(EXTRA_PROGRESS, progress); n.extras.putInt(EXTRA_PROGRESS_MAX, max); n.extras.putBoolean(EXTRA_PROGRESS_INDETERMINATE, ind); return this; }
        public Builder setStyle(Style s) { n.lab$style = s; if (s != null && s.mBuilder != this) s.setBuilder(this); return this; }
        public Style getStyle() { return n.lab$style; }
        public Builder setSound(android.net.Uri u) { n.sound = u; return this; }
        @Deprecated public Builder setSound(android.net.Uri u, int stream) { n.sound = u; n.audioStreamType = stream; return this; }
        public Builder setSound(android.net.Uri u, android.media.AudioAttributes a) { n.sound = u; n.audioAttributes = a; return this; }
        public Builder setVibrate(long[] v) { n.vibrate = v; return this; }
        public Builder setLights(int c, int on, int off) { n.ledARGB = c; n.ledOnMS = on; n.ledOffMS = off; return flag(FLAG_SHOW_LIGHTS, on != 0 && off != 0); }
        public Builder setChannelId(String id) { n.lab$channel = id; return this; }
        public Builder setGroup(String g) { n.lab$group = g; return this; }
        public Builder setGroupAlertBehavior(int b) { n.lab$groupAlert = b; return this; }
        public Builder setSortKey(String k) { n.lab$sortKey = k; return this; }
        public Builder setShortcutId(String id) { n.lab$shortcut = id; return this; }
        public Builder setShortcutInfo(android.content.pm.ShortcutInfo s) { n.lab$shortcut = s == null ? null : s.getId(); return this; }
        public Builder setBadgeIconType(int t) { n.lab$badge = t; return this; }
        public Builder setTimeoutAfter(long ms) { n.lab$timeout = ms; return this; }
        public Builder setBubbleMetadata(BubbleMetadata b) { n.lab$bubble = b; return this; }
        public Builder setAllowSystemGeneratedContextualActions(boolean a) { n.lab$generatedActions = a; return this; }
        public Builder setForegroundServiceBehavior(int b) { n.lab$fgsBehavior = b; return this; }
        public Builder setRemoteInputHistory(CharSequence[] h) { n.extras.putCharSequenceArray(EXTRA_REMOTE_INPUT_HISTORY, h); return this; }
        public Builder setExtras(Bundle b) { n.extras = new Bundle(); if (b != null) n.extras.putAll(b); return this; }
        public Builder addExtras(Bundle b) { if (b != null) n.extras.putAll(b); return this; }
        public Bundle getExtras() { return n.extras; }
        public Builder setCustomContentView(android.widget.RemoteViews v) { n.contentView = v; return this; }
        public Builder setCustomBigContentView(android.widget.RemoteViews v) { n.bigContentView = v; return this; }
        public Builder setCustomHeadsUpContentView(android.widget.RemoteViews v) { n.headsUpContentView = v; return this; }
        @Deprecated public Builder setContent(android.widget.RemoteViews v) { return setCustomContentView(v); }
        @Deprecated public Builder addAction(int icon, CharSequence title, PendingIntent p) { mActions.add(new Action(icon, title, p)); return this; }
        public Builder addAction(Action a) { if (a != null) mActions.add(a); return this; }
        public Builder setActions(Action... as) { mActions.clear(); if (as != null) for (Action a : as) if (a != null) mActions.add(a); return this; }
        @Deprecated public Builder addPerson(String uri) { mPeople.add(new Person.Builder().setUri(uri).build()); return this; }
        public Builder addPerson(Person p) { if (p != null) mPeople.add(p); return this; }
        public Builder extend(Extender e) { return e == null ? this : e.extend(this); }
        public Context getContext() { return mContext; }
        public Notification build() {
            n.actions = mActions.isEmpty() ? null : mActions.toArray(new Action[0]);
            if (!mPeople.isEmpty()) n.extras.putParcelableArrayList(EXTRA_PEOPLE_LIST, new ArrayList<Person>(mPeople));
            if (n.lab$style != null) n.lab$style.addExtras(n.extras);
            return n;
        }
        @Deprecated public Notification getNotification() { return build(); }
        public android.widget.RemoteViews createContentView() { return n.contentView; }
        public android.widget.RemoteViews createBigContentView() { return n.bigContentView; }
        public android.widget.RemoteViews createHeadsUpContentView() { return n.headsUpContentView; }
    }

    public interface Extender { Builder extend(Builder b); }

    public static abstract class Style {
        protected Builder mBuilder;
        CharSequence mBigTitle, mSummary;
        public void setBuilder(Builder b) { if (mBuilder != b) { mBuilder = b; if (b != null) b.setStyle(this); } }
        protected void internalSetBigContentTitle(CharSequence t) { mBigTitle = t; }
        protected void internalSetSummaryText(CharSequence t) { mSummary = t; }
        protected void checkBuilder() { if (mBuilder == null) throw new IllegalArgumentException("Style requires a valid Builder object"); }
        void addExtras(Bundle b) {
            b.putString(EXTRA_TEMPLATE, getClass().getName());
            if (mBigTitle != null) b.putCharSequence(EXTRA_TITLE_BIG, mBigTitle);
            if (mSummary != null) b.putCharSequence(EXTRA_SUMMARY_TEXT, mSummary);
        }
        public Notification build() { checkBuilder(); return mBuilder.build(); }
        public boolean areNotificationsVisiblyDifferent(Style other) { return other == null || getClass() != other.getClass(); }
    }
    public static class BigTextStyle extends Style {
        private CharSequence mText;
        public BigTextStyle() {}
        public BigTextStyle(Builder b) { setBuilder(b); }
        public BigTextStyle bigText(CharSequence t) { mText = t; return this; }
        public BigTextStyle setBigContentTitle(CharSequence t) { internalSetBigContentTitle(t); return this; }
        public BigTextStyle setSummaryText(CharSequence t) { internalSetSummaryText(t); return this; }
        void addExtras(Bundle b) { super.addExtras(b); if (mText != null) b.putCharSequence(EXTRA_BIG_TEXT, mText); }
    }
    public static class BigPictureStyle extends Style {
        private Bitmap mPicture; private Icon mPictureIcon, mBigLarge; private boolean mShowCollapsed, mBigLargeSet; private CharSequence mDescription;
        public BigPictureStyle() {}
        public BigPictureStyle(Builder b) { setBuilder(b); }
        public BigPictureStyle bigPicture(Bitmap b) { mPicture = b; return this; }
        public BigPictureStyle bigPicture(Icon i) { mPictureIcon = i; return this; }
        public BigPictureStyle bigLargeIcon(Bitmap b) { mBigLargeSet = true; mBigLarge = b == null ? null : Icon.createWithBitmap(b); return this; }
        public BigPictureStyle bigLargeIcon(Icon i) { mBigLargeSet = true; mBigLarge = i; return this; }
        public BigPictureStyle showBigPictureWhenCollapsed(boolean s) { mShowCollapsed = s; return this; }
        public BigPictureStyle setContentDescription(CharSequence d) { mDescription = d; return this; }
        public BigPictureStyle setBigContentTitle(CharSequence t) { internalSetBigContentTitle(t); return this; }
        public BigPictureStyle setSummaryText(CharSequence t) { internalSetSummaryText(t); return this; }
        void addExtras(Bundle b) {
            super.addExtras(b);
            if (mPicture != null) b.putParcelable(EXTRA_PICTURE, mPicture);
            if (mPictureIcon != null) b.putParcelable(EXTRA_PICTURE_ICON, mPictureIcon);
            if (mBigLargeSet) b.putParcelable(EXTRA_LARGE_ICON_BIG, mBigLarge);
            b.putBoolean(EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED, mShowCollapsed);
            if (mDescription != null) b.putCharSequence(EXTRA_PICTURE_CONTENT_DESCRIPTION, mDescription);
        }
    }
    public static class InboxStyle extends Style {
        private final ArrayList<CharSequence> mLines = new ArrayList<CharSequence>();
        public InboxStyle() {}
        public InboxStyle(Builder b) { setBuilder(b); }
        public InboxStyle addLine(CharSequence l) { mLines.add(l); return this; }
        public InboxStyle setBigContentTitle(CharSequence t) { internalSetBigContentTitle(t); return this; }
        public InboxStyle setSummaryText(CharSequence t) { internalSetSummaryText(t); return this; }
        void addExtras(Bundle b) { super.addExtras(b); b.putCharSequenceArray(EXTRA_TEXT_LINES, mLines.toArray(new CharSequence[0])); }
    }
    public static class MediaStyle extends Style {
        private android.media.session.MediaSession.Token mToken; private int[] mCompact;
        public MediaStyle() {}
        public MediaStyle(Builder b) { setBuilder(b); }
        public MediaStyle setMediaSession(android.media.session.MediaSession.Token t) { mToken = t; return this; }
        public MediaStyle setShowActionsInCompactView(int... a) { mCompact = a; return this; }
        public MediaStyle setRemotePlaybackInfo(CharSequence d, int icon, PendingIntent p) { return this; }
        void addExtras(Bundle b) { super.addExtras(b); if (mToken != null) b.putParcelable(EXTRA_MEDIA_SESSION, mToken); if (mCompact != null) b.putIntArray(EXTRA_COMPACT_ACTIONS, mCompact); }
    }
    public static class DecoratedCustomViewStyle extends Style { public DecoratedCustomViewStyle() {} }
    public static class DecoratedMediaCustomViewStyle extends MediaStyle { public DecoratedMediaCustomViewStyle() {} }

    public static class MessagingStyle extends Style {
        public static final int MAXIMUM_RETAINED_MESSAGES = 25;
        private final Person mUser; private CharSequence mConversationTitle; private Boolean mGroup; private Icon mShortcutIcon;
        private final List<Message> mMessages = new ArrayList<Message>(), mHistoric = new ArrayList<Message>();
        @Deprecated public MessagingStyle(CharSequence userName) { this(new Person.Builder().setName(userName).build()); }
        public MessagingStyle(Person user) { mUser = user; }
        public Person getUser() { return mUser; }
        public CharSequence getUserDisplayName() { return mUser == null ? null : mUser.getName(); }
        public MessagingStyle setConversationTitle(CharSequence t) { mConversationTitle = t; return this; }
        public CharSequence getConversationTitle() { return mConversationTitle; }
        public MessagingStyle setGroupConversation(boolean g) { mGroup = g; return this; }
        public boolean isGroupConversation() { return mGroup != null ? mGroup : mConversationTitle != null; }
        public MessagingStyle setShortcutIcon(Icon i) { mShortcutIcon = i; return this; }
        public Icon getShortcutIcon() { return mShortcutIcon; }
        @Deprecated public MessagingStyle addMessage(CharSequence text, long ts, CharSequence sender) { return addMessage(new Message(text, ts, sender)); }
        public MessagingStyle addMessage(CharSequence text, long ts, Person sender) { return addMessage(new Message(text, ts, sender)); }
        public MessagingStyle addMessage(Message m) { mMessages.add(m); if (mMessages.size() > MAXIMUM_RETAINED_MESSAGES) mMessages.remove(0); return this; }
        public MessagingStyle addHistoricMessage(Message m) { mHistoric.add(m); if (mHistoric.size() > MAXIMUM_RETAINED_MESSAGES) mHistoric.remove(0); return this; }
        public List<Message> getMessages() { return mMessages; }
        public List<Message> getHistoricMessages() { return mHistoric; }
        void addExtras(Bundle b) {
            super.addExtras(b);
            if (mUser != null) { b.putParcelable(EXTRA_MESSAGING_PERSON, mUser); if (mUser.getName() != null) b.putCharSequence(EXTRA_SELF_DISPLAY_NAME, mUser.getName()); }
            if (mConversationTitle != null) b.putCharSequence(EXTRA_CONVERSATION_TITLE, mConversationTitle);
            b.putBoolean(EXTRA_IS_GROUP_CONVERSATION, isGroupConversation());
            b.putParcelableArray(EXTRA_MESSAGES, Message.toBundles(mMessages));
            b.putParcelableArray(EXTRA_HISTORIC_MESSAGES, Message.toBundles(mHistoric));
            // iOS shows one text: the newest message, as "sender: text" in a group
            if (!mMessages.isEmpty() && mBuilder != null && mBuilder.n.lab$text == null) {
                Message m = mMessages.get(mMessages.size() - 1); Person s = m.getSenderPerson();
                CharSequence who = s == null ? null : s.getName();
                b.putCharSequence(EXTRA_BIG_TEXT, isGroupConversation() && who != null ? who + ": " + m.getText() : m.getText());
            }
            if (mBuilder != null && mBuilder.n.lab$title == null && mConversationTitle != null) b.putCharSequence(EXTRA_TITLE_BIG, mConversationTitle);
        }
        public static final class Message {
            static final String KEY_TEXT = "text", KEY_TIMESTAMP = "time", KEY_SENDER = "sender", KEY_SENDER_PERSON = "sender_person", KEY_DATA_MIME_TYPE = "type", KEY_DATA_URI = "uri", KEY_EXTRAS_BUNDLE = "extras";
            private final CharSequence mText; private final long mTime; private final Person mSender; private String mMime; private android.net.Uri mUri; private final Bundle mExtras = new Bundle();
            @Deprecated public Message(CharSequence text, long ts, CharSequence sender) { this(text, ts, sender == null ? null : new Person.Builder().setName(sender).build()); }
            public Message(CharSequence text, long ts, Person sender) { mText = text; mTime = ts; mSender = sender; }
            public Message setData(String mime, android.net.Uri uri) { mMime = mime; mUri = uri; return this; }
            public CharSequence getText() { return mText; }
            public long getTimestamp() { return mTime; }
            @Deprecated public CharSequence getSender() { return mSender == null ? null : mSender.getName(); }
            public Person getSenderPerson() { return mSender; }
            public String getDataMimeType() { return mMime; }
            public android.net.Uri getDataUri() { return mUri; }
            public Bundle getExtras() { return mExtras; }
            Bundle toBundle() {
                Bundle b = new Bundle(); if (mText != null) b.putCharSequence(KEY_TEXT, mText); b.putLong(KEY_TIMESTAMP, mTime);
                if (mSender != null) { b.putCharSequence(KEY_SENDER, mSender.getName()); b.putParcelable(KEY_SENDER_PERSON, mSender); }
                if (mMime != null) b.putString(KEY_DATA_MIME_TYPE, mMime);
                if (mUri != null) b.putParcelable(KEY_DATA_URI, mUri);
                if (!mExtras.isEmpty()) b.putBundle(KEY_EXTRAS_BUNDLE, mExtras);
                return b;
            }
            static Bundle[] toBundles(List<Message> ms) { Bundle[] r = new Bundle[ms.size()]; for (int i = 0; i < r.length; i++) r[i] = ms.get(i).toBundle(); return r; }
            public static List<Message> getMessagesFromBundleArray(Parcelable[] bs) {
                List<Message> r = new ArrayList<Message>(); if (bs == null) return r;
                for (Parcelable p : bs) if (p instanceof Bundle) {
                    Bundle b = (Bundle) p; Object s = b.get(KEY_SENDER_PERSON); CharSequence name = b.getCharSequence(KEY_SENDER);
                    r.add(new Message(b.getCharSequence(KEY_TEXT), b.getLong(KEY_TIMESTAMP), s instanceof Person ? (Person) s : name == null ? null : new Person.Builder().setName(name).build()));
                }
                return r;
            }
        }
    }

    public static class CallStyle extends Style {
        public static final int CALL_TYPE_UNKNOWN = 0, CALL_TYPE_INCOMING = 1, CALL_TYPE_ONGOING = 2, CALL_TYPE_SCREENING = 3;
        private final int mType; private final Person mPerson; private final PendingIntent mAnswer, mDecline, mHangUp; private CharSequence mVerification;
        private CallStyle(int type, Person p, PendingIntent answer, PendingIntent decline, PendingIntent hangUp) { mType = type; mPerson = p; mAnswer = answer; mDecline = decline; mHangUp = hangUp; }
        public static CallStyle forIncomingCall(Person p, PendingIntent decline, PendingIntent answer) { return new CallStyle(CALL_TYPE_INCOMING, p, answer, decline, null); }
        public static CallStyle forOngoingCall(Person p, PendingIntent hangUp) { return new CallStyle(CALL_TYPE_ONGOING, p, null, null, hangUp); }
        public static CallStyle forScreeningCall(Person p, PendingIntent hangUp, PendingIntent answer) { return new CallStyle(CALL_TYPE_SCREENING, p, answer, null, hangUp); }
        public CallStyle setAnswerButtonColorHint(int c) { return this; }
        public CallStyle setDeclineButtonColorHint(int c) { return this; }
        public CallStyle setIsVideo(boolean v) { return this; }
        public CallStyle setVerificationIcon(Icon i) { return this; }
        public CallStyle setVerificationText(CharSequence t) { mVerification = t; return this; }
        void addExtras(Bundle b) {
            super.addExtras(b); b.putInt(EXTRA_CALL_TYPE, mType); if (mPerson != null) b.putParcelable(EXTRA_CALL_PERSON, mPerson);
            if (mAnswer != null) b.putParcelable(EXTRA_ANSWER_INTENT, mAnswer);
            if (mDecline != null) b.putParcelable(EXTRA_DECLINE_INTENT, mDecline);
            if (mHangUp != null) b.putParcelable(EXTRA_HANG_UP_INTENT, mHangUp);
            if (mVerification != null) b.putCharSequence(EXTRA_VERIFICATION_TEXT, mVerification);
        }
    }

    public static class Action implements Parcelable {
        public static final int SEMANTIC_ACTION_NONE = 0, SEMANTIC_ACTION_REPLY = 1, SEMANTIC_ACTION_MARK_AS_READ = 2, SEMANTIC_ACTION_MARK_AS_UNREAD = 3, SEMANTIC_ACTION_DELETE = 4,
            SEMANTIC_ACTION_ARCHIVE = 5, SEMANTIC_ACTION_MUTE = 6, SEMANTIC_ACTION_UNMUTE = 7, SEMANTIC_ACTION_THUMBS_UP = 8, SEMANTIC_ACTION_THUMBS_DOWN = 9, SEMANTIC_ACTION_CALL = 10,
            SEMANTIC_ACTION_MARK_CONVERSATION_AS_PRIORITY = 11, SEMANTIC_ACTION_CONVERSATION_IS_PHISHING = 12;
        @Deprecated public int icon;
        public CharSequence title;
        public PendingIntent actionIntent;
        private Icon mIcon; private Bundle mExtras; private RemoteInput[] mRemoteInputs; private boolean mAllowGenerated = true, mContextual, mAuth; private int mSemantic;
        @Deprecated public Action(int icon, CharSequence title, PendingIntent intent) { this.icon = icon; this.title = title; actionIntent = intent; mExtras = new Bundle(); }
        Action(Icon i, CharSequence title, PendingIntent intent, Bundle extras, RemoteInput[] inputs, boolean allowGenerated, int semantic, boolean contextual, boolean auth) {
            mIcon = i; if (i != null && i.getType() == 2) icon = i.getResId(); this.title = title; actionIntent = intent; mExtras = extras == null ? new Bundle() : extras;
            mRemoteInputs = inputs; mAllowGenerated = allowGenerated; mSemantic = semantic; mContextual = contextual; mAuth = auth;
        }
        public Icon getIcon() { if (mIcon == null && icon != 0) mIcon = Icon.createWithResource((String) null, icon); return mIcon; }
        public Bundle getExtras() { return mExtras; }
        public RemoteInput[] getRemoteInputs() { return mRemoteInputs; }
        public RemoteInput[] getDataOnlyRemoteInputs() { return null; }
        public boolean getAllowGeneratedReplies() { return mAllowGenerated; }
        public int getSemanticAction() { return mSemantic; }
        public boolean isContextual() { return mContextual; }
        public boolean isAuthenticationRequired() { return mAuth; }
        public Action clone() { return new Action(getIcon(), title, actionIntent, new Bundle(mExtras), mRemoteInputs, mAllowGenerated, mSemantic, mContextual, mAuth); }
        public int describeContents() { return 0; }
        public void writeToParcel(Parcel p, int f) {}
        public static final Parcelable.Creator<Action> CREATOR = new Parcelable.Creator<Action>() {
            public Action createFromParcel(Parcel p) { return new Action(0, null, null); }
            public Action[] newArray(int n) { return new Action[n]; }
        };
        public interface Extender { Builder extend(Builder b); }
        public static final class Builder {
            private final Icon mIcon; private final CharSequence mTitle; private final PendingIntent mIntent; private final Bundle mExtras;
            private final ArrayList<RemoteInput> mInputs = new ArrayList<RemoteInput>(); private boolean mAllowGenerated = true, mContextual, mAuth; private int mSemantic;
            @Deprecated public Builder(int icon, CharSequence title, PendingIntent intent) { this(icon == 0 ? null : Icon.createWithResource((String) null, icon), title, intent); }
            public Builder(Icon icon, CharSequence title, PendingIntent intent) { mIcon = icon; mTitle = title; mIntent = intent; mExtras = new Bundle(); }
            public Builder(Action a) {
                mIcon = a.getIcon(); mTitle = a.title; mIntent = a.actionIntent; mExtras = new Bundle(a.mExtras);
                if (a.mRemoteInputs != null) mInputs.addAll(Arrays.asList(a.mRemoteInputs));
                mAllowGenerated = a.mAllowGenerated; mSemantic = a.mSemantic; mContextual = a.mContextual; mAuth = a.mAuth;
            }
            public Builder addExtras(Bundle b) { if (b != null) mExtras.putAll(b); return this; }
            public Bundle getExtras() { return mExtras; }
            public Builder addRemoteInput(RemoteInput r) { if (r != null) mInputs.add(r); return this; }
            public Builder setAllowGeneratedReplies(boolean a) { mAllowGenerated = a; return this; }
            public Builder setSemanticAction(int s) { mSemantic = s; return this; }
            public Builder setContextual(boolean c) { mContextual = c; return this; }
            public Builder setAuthenticationRequired(boolean a) { mAuth = a; return this; }
            public Builder extend(Extender e) { return e == null ? this : e.extend(this); }
            public Action build() {
                if (mContextual && mIntent == null) throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                return new Action(mIcon, mTitle, mIntent, mExtras, mInputs.isEmpty() ? null : mInputs.toArray(new RemoteInput[0]), mAllowGenerated, mSemantic, mContextual, mAuth);
            }
        }
        public static final class WearableExtender implements Extender {
            public WearableExtender() {}
            public WearableExtender(Action a) {}
            public Builder extend(Builder b) { return b; }
            public WearableExtender setAvailableOffline(boolean a) { return this; }
            public WearableExtender setHintLaunchesActivity(boolean h) { return this; }
            public WearableExtender setHintDisplayActionInline(boolean h) { return this; }
        }
    }

    public static final class BubbleMetadata implements Parcelable {
        public static final int FLAG_AUTO_EXPAND_BUBBLE = 1, FLAG_SUPPRESS_NOTIFICATION = 2;
        private final PendingIntent mIntent, mDelete; private final Icon mIcon; private final int mHeight, mHeightRes, mFlags; private final String mShortcut;
        BubbleMetadata(PendingIntent i, PendingIntent del, Icon icon, int h, int hRes, int flags, String shortcut) { mIntent = i; mDelete = del; mIcon = icon; mHeight = h; mHeightRes = hRes; mFlags = flags; mShortcut = shortcut; }
        public PendingIntent getIntent() { return mIntent; }
        public PendingIntent getDeleteIntent() { return mDelete; }
        public Icon getIcon() { return mIcon; }
        public int getDesiredHeight() { return mHeight; }
        public int getDesiredHeightResId() { return mHeightRes; }
        public String getShortcutId() { return mShortcut; }
        public boolean getAutoExpandBubble() { return (mFlags & FLAG_AUTO_EXPAND_BUBBLE) != 0; }
        public boolean isNotificationSuppressed() { return (mFlags & FLAG_SUPPRESS_NOTIFICATION) != 0; }
        public boolean isBubbleSuppressable() { return false; }
        public boolean isBubbleSuppressed() { return false; }
        public int describeContents() { return 0; }
        public void writeToParcel(Parcel p, int f) {}
        public static final class Builder {
            private PendingIntent mIntent, mDelete; private Icon mIcon; private int mHeight, mHeightRes, mFlags; private String mShortcut;
            @Deprecated public Builder() {}
            public Builder(String shortcutId) { mShortcut = shortcutId; }
            public Builder(PendingIntent intent, Icon icon) { mIntent = intent; mIcon = icon; }
            public Builder setIntent(PendingIntent i) { mIntent = i; return this; }
            public Builder setIcon(Icon i) { mIcon = i; return this; }
            public Builder setDesiredHeight(int h) { mHeight = h; mHeightRes = 0; return this; }
            public Builder setDesiredHeightResId(int r) { mHeightRes = r; mHeight = 0; return this; }
            public Builder setAutoExpandBubble(boolean a) { mFlags = a ? mFlags | FLAG_AUTO_EXPAND_BUBBLE : mFlags & ~FLAG_AUTO_EXPAND_BUBBLE; return this; }
            public Builder setSuppressNotification(boolean s) { mFlags = s ? mFlags | FLAG_SUPPRESS_NOTIFICATION : mFlags & ~FLAG_SUPPRESS_NOTIFICATION; return this; }
            public Builder setSuppressableBubble(boolean s) { return this; }
            public Builder setDeleteIntent(PendingIntent d) { mDelete = d; return this; }
            public BubbleMetadata build() { return new BubbleMetadata(mIntent, mDelete, mIcon, mHeight, mHeightRes, mFlags, mShortcut); }
        }
    }

    public static final class WearableExtender implements Extender {
        public WearableExtender() {}
        public WearableExtender(Notification n) {}
        public Builder extend(Builder b) { return b; }
        public WearableExtender addAction(Action a) { return this; }
        public WearableExtender setBridgeTag(String t) { return this; }
        public WearableExtender setDismissalId(String id) { return this; }
        public WearableExtender setContentIntentAvailableOffline(boolean a) { return this; }
    }
    public static final class CarExtender implements Extender {
        public CarExtender() {}
        public CarExtender(Notification n) {}
        public Builder extend(Builder b) { return b; }
        public CarExtender setColor(int c) { return this; }
        public CarExtender setLargeIcon(Bitmap b) { return this; }
    }
}
