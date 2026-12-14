package android.hardware.display;

import android.os.Handler;
import android.view.Display;

/**
 * The one screen, as getSystemService("display") gives it. Players (ExoPlayer's frame-release timing) and games read the
 * refresh rate from it and listen for changes, which never come: the iPhone has one display.
 */
public final class DisplayManager {
    public static final String DISPLAY_CATEGORY_PRESENTATION = "android.hardware.display.category.PRESENTATION";
    public static final int VIRTUAL_DISPLAY_FLAG_PUBLIC = 1, VIRTUAL_DISPLAY_FLAG_PRESENTATION = 2, VIRTUAL_DISPLAY_FLAG_SECURE = 4,
            VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = 8, VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = 16;
    public static final int MATCH_CONTENT_FRAMERATE_NEVER = 0, MATCH_CONTENT_FRAMERATE_SEAMLESSS_ONLY = 1, MATCH_CONTENT_FRAMERATE_ALWAYS = 2,
            MATCH_CONTENT_FRAMERATE_UNKNOWN = -1;
    public interface DisplayListener {
        void onDisplayAdded(int displayId);
        void onDisplayRemoved(int displayId);
        void onDisplayChanged(int displayId);
    }
    private final Display mDisplay = new Display();
    public Display getDisplay(int displayId) { return displayId == Display.DEFAULT_DISPLAY ? mDisplay : null; }
    public Display[] getDisplays() { return new Display[] { mDisplay }; }
    public Display[] getDisplays(String category) { return DISPLAY_CATEGORY_PRESENTATION.equals(category) ? new Display[0] : getDisplays(); }
    public void registerDisplayListener(DisplayListener listener, Handler handler) {}
    public void unregisterDisplayListener(DisplayListener listener) {}
    public int getMatchContentFrameRateUserPreference() { return MATCH_CONTENT_FRAMERATE_SEAMLESSS_ONLY; }
    public VirtualDisplay createVirtualDisplay(String name, int width, int height, int densityDpi, android.view.Surface surface, int flags) { return null; }
    public VirtualDisplay createVirtualDisplay(String name, int width, int height, int densityDpi, android.view.Surface surface, int flags, VirtualDisplay.Callback callback, Handler handler) { return null; }
}
