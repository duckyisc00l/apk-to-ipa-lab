package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

/** A back stack of activity intents, started together or wrapped in one PendingIntent (the last one is what shows). */
public class TaskStackBuilder {
    private final ArrayList<Intent> mIntents = new ArrayList<Intent>();
    private final Context mContext;
    private TaskStackBuilder(Context c) { mContext = c; }
    public static TaskStackBuilder create(Context c) { return new TaskStackBuilder(c); }
    public TaskStackBuilder addNextIntent(Intent i) { mIntents.add(i); return this; }
    public TaskStackBuilder addNextIntentWithParentStack(Intent i) { return addNextIntent(i); }
    public TaskStackBuilder addParentStack(Activity a) { return this; }
    public TaskStackBuilder addParentStack(Class<?> c) { return this; }
    public TaskStackBuilder addParentStack(ComponentName c) { return this; }
    public int getIntentCount() { return mIntents.size(); }
    public Intent editIntentAt(int i) { return mIntents.get(i); }
    public Intent[] getIntents() { return mIntents.toArray(new Intent[0]); }
    public void startActivities() { startActivities(null); }
    public void startActivities(Bundle options) { if (mIntents.isEmpty()) throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities"); mContext.startActivities(getIntents()); }
    public PendingIntent getPendingIntent(int requestCode, int flags) {
        if (mIntents.isEmpty()) throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
        return PendingIntent.getActivities(mContext, requestCode, getIntents(), flags);
    }
    public PendingIntent getPendingIntent(int requestCode, int flags, Bundle options) { return getPendingIntent(requestCode, flags); }
}
