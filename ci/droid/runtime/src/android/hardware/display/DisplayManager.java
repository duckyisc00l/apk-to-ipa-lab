package android.hardware.display;

import android.os.Handler;
import android.view.Display;
import java.util.*;

/** One display, the iPhone screen. Listeners are kept but never fire: the screen does not change. */
public final class DisplayManager {
    public static final String DISPLAY_CATEGORY_PRESENTATION = "android.hardware.display.category.PRESENTATION", DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED = "android.hardware.display.category.ALL_INCLUDING_DISABLED";
    public static final int VIRTUAL_DISPLAY_FLAG_PUBLIC = 1, VIRTUAL_DISPLAY_FLAG_PRESENTATION = 2, VIRTUAL_DISPLAY_FLAG_SECURE = 4, VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = 8, VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = 16;
    public static final int MATCH_CONTENT_FRAMERATE_NEVER = 0, MATCH_CONTENT_FRAMERATE_SEAMLESSS_ONLY = 1, MATCH_CONTENT_FRAMERATE_ALWAYS = 2, MATCH_CONTENT_FRAMERATE_UNKNOWN = -1;
    public interface DisplayListener { void onDisplayAdded(int displayId); void onDisplayRemoved(int displayId); void onDisplayChanged(int displayId); }
    private final Display mDisplay = new Display();
    private final List<DisplayListener> mListeners = new ArrayList<DisplayListener>();
    public Display getDisplay(int id) { return id == Display.DEFAULT_DISPLAY ? mDisplay : null; }
    public Display[] getDisplays() { return new Display[] { mDisplay }; }
    public Display[] getDisplays(String category) { return DISPLAY_CATEGORY_PRESENTATION.equals(category) ? new Display[0] : getDisplays(); }
    public void registerDisplayListener(DisplayListener l, Handler h) { if (l != null && !mListeners.contains(l)) mListeners.add(l); }
    public void unregisterDisplayListener(DisplayListener l) { mListeners.remove(l); }
    /** ExoPlayer reads this for its frame timing */
    public int getMatchContentFrameRateUserPreference() { return MATCH_CONTENT_FRAMERATE_SEAMLESSS_ONLY; }
    public VirtualDisplay createVirtualDisplay(String name, int w, int h, int dpi, android.view.Surface s, int flags) { lab.droid.Droid.missing("DisplayManager.createVirtualDisplay"); return null; }
    public VirtualDisplay createVirtualDisplay(String name, int w, int h, int dpi, android.view.Surface s, int flags, VirtualDisplay.Callback cb, Handler h2) { return createVirtualDisplay(name, w, h, dpi, s, flags); }
}
