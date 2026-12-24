package lab.droid;

import android.app.Activity;
import android.view.View;
import android.view.Window;

/**
 * Android's full-screen mode. An app hides the system bars with its window's flag, with systemUiVisibility on any of its
 * views, through the insets controller, or by its theme; almost every game does. The host then hides its own status bar
 * and paints what lies beside the app's area black, as Android leaves the strip beside a camera cut-out (games stood
 * between white strips under a purple bar, Dec 24).
 */
public final class FullScreen {
    private FullScreen() {}
    /** the host's: run on the main thread when the mode changes */
    public static volatile Runnable changed;
    private static volatile boolean on, asked;
    public static boolean on() { return on; }

    /** something that can change the mode happened: look again once this turn of the main thread is over */
    public static void look() {
        if (asked || Droid.be == null) return;
        asked = true;
        Droid.be.post(new Runnable() { public void run() {
            asked = false;
            Activity a = Droid.top(); Window w = a == null ? null : a.getWindow();
            if (w == null) return;   // between two screens: as it was
            boolean now = w.lab$fullScreen();
            if (now == on) return;
            on = now; Droid.log("droid: full screen " + (now ? "on" : "off"));
            Runnable r = changed; if (r != null) r.run();
        } }, 0);
    }

    /** the window a view's systemUiVisibility counts for: that of the activity behind its context, else the one in front */
    public static Window of(View v) {
        android.content.Context c = v.getContext();
        for (int i = 0; i < 10 && c instanceof android.content.ContextWrapper && !(c instanceof Activity); i++) c = ((android.content.ContextWrapper) c).getBaseContext();
        Activity a = c instanceof Activity ? (Activity) c : Droid.top();
        return a == null ? null : a.getWindow();
    }
}
