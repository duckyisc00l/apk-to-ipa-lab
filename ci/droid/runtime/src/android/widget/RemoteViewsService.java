package android.widget;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/** The service a widget's list asks for its items (lab.droid.Widgets calls onGetViewFactory directly). */
public abstract class RemoteViewsService extends Service {
    public interface RemoteViewsFactory {
        void onCreate();
        void onDataSetChanged();
        void onDestroy();
        int getCount();
        RemoteViews getViewAt(int position);
        RemoteViews getLoadingView();
        int getViewTypeCount();
        long getItemId(int position);
        boolean hasStableIds();
    }
    public abstract RemoteViewsFactory onGetViewFactory(Intent intent);
    @Override public IBinder onBind(Intent intent) { return null; }
}
