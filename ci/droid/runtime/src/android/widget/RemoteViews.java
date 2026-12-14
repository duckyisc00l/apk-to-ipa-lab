package android.widget;

/** Home-screen widgets and custom notifications don't exist on iPhone in this form; RemoteViews is accepted and ignored. */
public class RemoteViews implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<RemoteViews> CREATOR = new android.os.Parcel.lab$Ref<RemoteViews>(RemoteViews.class);
    public RemoteViews(String pkg, int layoutId) {}
    public void setTextViewText(int id, CharSequence t) {}
    public void setImageViewResource(int id, int r) {}
    public void setImageViewBitmap(int id, android.graphics.Bitmap b) {}
    public void setOnClickPendingIntent(int id, android.app.PendingIntent p) {}
    public void setViewVisibility(int id, int v) {}
    public void setTextColor(int id, int c) {}
    public void setProgressBar(int id, int max, int p, boolean ind) {}
    public void setInt(int id, String m, int v) {}
    public void setBoolean(int id, String m, boolean v) {}
    public void setString(int id, String m, String v) {}
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
