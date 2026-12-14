package android.app;

public class UiModeManager {
    public static final int MODE_NIGHT_AUTO = 0, MODE_NIGHT_NO = 1, MODE_NIGHT_YES = 2;
    public int getCurrentModeType() { return 1; }
    public int getNightMode() { return MODE_NIGHT_NO; }
    public void setNightMode(int m) {}
    public void setApplicationNightMode(int m) {}
}
