package android.media;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.provider.Settings;

/** iPhone apps cannot read or set the phone's ringtones, so the defaults are the Android setting addresses and play as the system sound. */
public class RingtoneManager {
    public static final int TYPE_RINGTONE = 1, TYPE_NOTIFICATION = 2, TYPE_ALARM = 4, TYPE_ALL = 7, ID_COLUMN_INDEX = 0, TITLE_COLUMN_INDEX = 1, URI_COLUMN_INDEX = 2;
    public static final String ACTION_RINGTONE_PICKER = "android.intent.action.RINGTONE_PICKER",
        EXTRA_RINGTONE_TYPE = "android.intent.extra.ringtone.TYPE", EXTRA_RINGTONE_TITLE = "android.intent.extra.ringtone.TITLE",
        EXTRA_RINGTONE_EXISTING_URI = "android.intent.extra.ringtone.EXISTING_URI", EXTRA_RINGTONE_DEFAULT_URI = "android.intent.extra.ringtone.DEFAULT_URI",
        EXTRA_RINGTONE_SHOW_DEFAULT = "android.intent.extra.ringtone.SHOW_DEFAULT", EXTRA_RINGTONE_SHOW_SILENT = "android.intent.extra.ringtone.SHOW_SILENT",
        EXTRA_RINGTONE_PICKED_URI = "android.intent.extra.ringtone.PICKED_URI", EXTRA_RINGTONE_INCLUDE_DRM = "android.intent.extra.ringtone.INCLUDE_DRM";
    private int mType = TYPE_RINGTONE;
    public RingtoneManager(Context c) {}
    public RingtoneManager(android.app.Activity a) {}
    public void setType(int type) { mType = type; }
    public int inferStreamType() { return mType == TYPE_ALARM ? AudioManager.STREAM_ALARM : mType == TYPE_NOTIFICATION ? AudioManager.STREAM_NOTIFICATION : AudioManager.STREAM_RING; }
    public void setStopPreviousRingtone(boolean b) {}
    public boolean getStopPreviousRingtone() { return true; }
    public void stopPreviousRingtone() {}
    public boolean getIncludeDrm() { return false; }
    public void setIncludeDrm(boolean b) {}
    public Cursor getCursor() { return new MatrixCursor(new String[] { "_id", "title", "uri" }); }
    public Ringtone getRingtone(int position) { return null; }
    public Uri getRingtoneUri(int position) { return null; }
    public int getRingtonePosition(Uri u) { return -1; }
    public static Uri getValidRingtoneUri(Context c) { return getDefaultUri(TYPE_RINGTONE); }
    public static Ringtone getRingtone(Context c, Uri u) { return new Ringtone(u); }
    public static Uri getActualDefaultRingtoneUri(Context c, int type) { return getDefaultUri(type); }
    public static void setActualDefaultRingtoneUri(Context c, int type, Uri u) { lab.droid.Droid.missing("RingtoneManager.setActualDefaultRingtoneUri"); }
    public static boolean isDefault(Uri u) { return getDefaultType(u) != -1; }
    public static int getDefaultType(Uri u) {
        if (u == null) return -1;
        if (u.equals(Settings.System.DEFAULT_RINGTONE_URI)) return TYPE_RINGTONE;
        if (u.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) return TYPE_NOTIFICATION;
        if (u.equals(Settings.System.DEFAULT_ALARM_ALERT_URI)) return TYPE_ALARM;
        return -1;
    }
    public static Uri getDefaultUri(int type) {
        switch (type & TYPE_ALL) {
            case TYPE_NOTIFICATION: return Settings.System.DEFAULT_NOTIFICATION_URI;
            case TYPE_ALARM: return Settings.System.DEFAULT_ALARM_ALERT_URI;
            case TYPE_RINGTONE: return Settings.System.DEFAULT_RINGTONE_URI;
            default: return null;
        }
    }
}
