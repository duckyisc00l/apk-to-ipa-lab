package lab.homecheck;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

/** A widget with a count: tapping "Add one" adds one; tapping elsewhere opens the app. */
public class CountWidget extends AppWidgetProvider {
    static final String ADD = "lab.homecheck.ADD";
    @Override public void onReceive(Context c, Intent i) {
        if (ADD.equals(i.getAction())) { Store.add(c); return; }
        super.onReceive(c, i);
    }
    @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
        for (int id : ids) {
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.count_widget);
            v.setTextViewText(R.id.count, String.valueOf(Store.count(c)));
            String s = Store.shared(c);
            v.setTextViewText(R.id.title, s.isEmpty() ? "Tap counter" : "Shared: " + s);
            Intent add = new Intent(c, CountWidget.class).setAction(ADD);
            v.setOnClickPendingIntent(R.id.add, PendingIntent.getBroadcast(c, 1, add, PendingIntent.FLAG_IMMUTABLE));
            Intent open = new Intent(c, MainActivity.class);
            v.setOnClickPendingIntent(R.id.root, PendingIntent.getActivity(c, 2, open, PendingIntent.FLAG_IMMUTABLE));
            m.updateAppWidget(id, v);
        }
    }
}
