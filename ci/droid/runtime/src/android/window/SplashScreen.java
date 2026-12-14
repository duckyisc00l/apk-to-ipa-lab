package android.window;

/** Android 12's splash screen: on iPhone the launch screen is iOS's own, so there is nothing to animate away. */
public interface SplashScreen {
    int SPLASH_SCREEN_STYLE_UNDEFINED = -1, SPLASH_SCREEN_STYLE_SOLID_COLOR = 0, SPLASH_SCREEN_STYLE_ICON = 1;
    interface OnExitAnimationListener { void onSplashScreenExit(SplashScreenView view); }
    void setOnExitAnimationListener(OnExitAnimationListener listener);
    void clearOnExitAnimationListener();
    void setSplashScreenTheme(int themeId);
}
