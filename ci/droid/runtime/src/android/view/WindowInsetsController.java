package android.view;

public class WindowInsetsController {
    public static final int APPEARANCE_LIGHT_STATUS_BARS = 8, APPEARANCE_LIGHT_NAVIGATION_BARS = 16, BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE = 2, BEHAVIOR_DEFAULT = 1, BEHAVIOR_SHOW_BARS_BY_TOUCH = 0, BEHAVIOR_SHOW_BARS_BY_SWIPE = 1;
    public void hide(int types) {}
    public void show(int types) {}
    public void setSystemBarsAppearance(int appearance, int mask) {}
    public int getSystemBarsAppearance() { return 0; }
    public void setSystemBarsBehavior(int b) {}
    public int getSystemBarsBehavior() { return BEHAVIOR_DEFAULT; }
}
