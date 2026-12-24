package android.view;

/** Android's WindowInsetsController is an interface (apps implement and call it through invokeinterface). */
public interface WindowInsetsController {
    int APPEARANCE_OPAQUE_STATUS_BARS = 1, APPEARANCE_OPAQUE_NAVIGATION_BARS = 2, APPEARANCE_LOW_PROFILE_BARS = 4, APPEARANCE_LIGHT_STATUS_BARS = 8, APPEARANCE_LIGHT_NAVIGATION_BARS = 16,
        APPEARANCE_SEMI_TRANSPARENT_STATUS_BARS = 32, APPEARANCE_SEMI_TRANSPARENT_NAVIGATION_BARS = 64, APPEARANCE_LIGHT_CAPTION_BARS = 256, APPEARANCE_TRANSPARENT_CAPTION_BAR_BACKGROUND = 128;
    int BEHAVIOR_SHOW_BARS_BY_TOUCH = 0, BEHAVIOR_SHOW_BARS_BY_SWIPE = 1, BEHAVIOR_DEFAULT = 1, BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE = 2;
    interface OnControllableInsetsChangedListener { void onControllableInsetsChanged(WindowInsetsController controller, int typeMask); }
    void hide(int types);
    void show(int types);
    void setSystemBarsAppearance(int appearance, int mask);
    int getSystemBarsAppearance();
    void setSystemBarsBehavior(int behavior);
    int getSystemBarsBehavior();
    default void addOnControllableInsetsChangedListener(OnControllableInsetsChangedListener l) {}
    default void removeOnControllableInsetsChangedListener(OnControllableInsetsChangedListener l) {}
    default void setSystemBarsAppearanceAndBehavior(int appearance, int mask, int behavior) { setSystemBarsAppearance(appearance, mask); setSystemBarsBehavior(behavior); }

    /** The runtime's own controller: keeps the values an app sets; bars are drawn by the host. */
    final class Lab implements WindowInsetsController {
        private int mAppearance, mBehavior = BEHAVIOR_DEFAULT;
        /** the bars the app has hidden (types: 1 status bar, 2 navigation bar), for lab.droid.FullScreen */
        int hidden;
        /** the keyboard (ime) is shown and hidden here; the bars belong to iOS, which is told of full-screen mode */
        public void hide(int types) { hidden |= types & 3; lab.droid.FullScreen.look(); if ((types & 8) != 0) { lab.droid.TextInput.hide(); lab.droid.Droid.be.hideKeyboard(); } }
        public void show(int types) { hidden &= ~(types & 3); lab.droid.FullScreen.look(); if ((types & 8) != 0) lab.droid.TextInput.show(null); }
        public void setSystemBarsAppearance(int appearance, int mask) { mAppearance = (mAppearance & ~mask) | (appearance & mask); }
        public int getSystemBarsAppearance() { return mAppearance; }
        public void setSystemBarsBehavior(int b) { mBehavior = b; }
        public int getSystemBarsBehavior() { return mBehavior; }
    }
}
