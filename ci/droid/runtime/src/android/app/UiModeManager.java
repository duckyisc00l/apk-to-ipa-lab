package android.app;

import java.util.concurrent.Executor;

public class UiModeManager {
    public static final int MODE_NIGHT_AUTO = 0, MODE_NIGHT_NO = 1, MODE_NIGHT_YES = 2, MODE_NIGHT_CUSTOM = 3,
            MODE_NIGHT_CUSTOM_TYPE_UNKNOWN = -1, MODE_NIGHT_CUSTOM_TYPE_SCHEDULE = 0, MODE_NIGHT_CUSTOM_TYPE_BEDTIME = 1,
            ENABLE_CAR_MODE_GO_CAR_HOME = 1, ENABLE_CAR_MODE_ALLOW_SLEEP = 2, DISABLE_CAR_MODE_GO_HOME = 1;
    public static final String ACTION_ENTER_CAR_MODE = "android.app.action.ENTER_CAR_MODE", ACTION_EXIT_CAR_MODE = "android.app.action.EXIT_CAR_MODE",
            ACTION_ENTER_DESK_MODE = "android.app.action.ENTER_DESK_MODE", ACTION_EXIT_DESK_MODE = "android.app.action.EXIT_DESK_MODE";
    /** Called when the phone's contrast setting changes; iPhone's Increase Contrast is not passed on yet, so this never fires. */
    public interface ContrastChangeListener { void onContrastChanged(float contrast); }
    public int getCurrentModeType() { return android.content.res.Configuration.UI_MODE_TYPE_NORMAL; }
    /** Follows the configuration the app sees, so the two never disagree. */
    public int getNightMode() { return android.content.res.Resources.getSystem().getConfiguration().isNightModeActive() ? MODE_NIGHT_YES : MODE_NIGHT_NO; }
    public int getNightModeCustomType() { return MODE_NIGHT_CUSTOM_TYPE_UNKNOWN; }
    public void setNightMode(int m) {}
    public void setApplicationNightMode(int m) {}
    public void enableCarMode(int flags) {}
    public void disableCarMode(int flags) {}
    /** 0 is the standard contrast (-1 to 1 on Android). */
    public float getContrast() { return 0f; }
    public void addContrastChangeListener(Executor e, ContrastChangeListener l) {}
    public void removeContrastChangeListener(ContrastChangeListener l) {}
}
