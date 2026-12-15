package lab.droid;

/**
 * What the Android-lite runtime needs from the platform. lab.droid.ios.IOSBackend draws with UIKit on iPhone;
 * lab.droid.headless.HeadlessBackend fakes it on a desktop JVM so converted apps can be tested on Linux.
 * All sizes crossing this interface are Android pixels; the backend divides by density() for points.
 */
public interface Backend {
    /** kinds: view, label, button, edit, image, scroll, hscroll, check, switch, radio, progress, hprogress, seek, canvas */
    NView create(String kind, android.view.View owner);
    void setRoot(NView root);
    float density();
    /** usable screen size in pixels (inside the notch and home bar) */
    int screenWidth();
    int screenHeight();
    /** the screen's refresh in Hz (120 on ProMotion iPhones), for Display.getRefreshRate */
    float refreshRate();
    void post(Runnable r, long delayMs);
    /** run r once on the main thread at the display's next refresh (Android's vsync); called at most once per frame */
    void nextFrame(Runnable r);
    boolean isMainThread();
    /** folder for the app's own files (SharedPreferences, getFilesDir) */
    java.io.File dataDir();
    /** folder with the converted app's files: res.json, res/, assets/ */
    java.io.File bundleDir();
    /** called with Runnable to run when the user goes back (edge swipe on iPhone) */
    void setOnBack(Runnable r);
    void log(String line);
    /** measure text of a label/button/edit in pixels: returns {width, height} */
    float[] measureText(String text, float sizePx, int font, int maxWidthPx, int maxLines);
    void hideKeyboard();
    /** show the keyboard for a view that takes typing through its own InputConnection (Compose, terminals):
     *  each key goes to t (insert, deleteBackward); t gives the keyboard kind (numbers, email, password...) */
    void startTextInput(TextInput t);
    /** that keyboard is no longer wanted */
    void stopTextInput(TextInput t);
    /** open a web link or other URL outside the app */
    void openUrl(String url);
    /** the system share sheet with text */
    void share(String text);
    /** short vibration */
    void vibrate(long ms);
    String clipboard();
    void setClipboard(String text);
    /** lock the screen to "portrait", "landscape" or "any" */
    void setOrientation(String o);
    boolean isLandscape();
    /** show a local notification now (delayMs 0) or later; id replaces an earlier one */
    void notify(int id, String title, String text, long delayMs);
    void cancelNotification(int id);
    void keepAwake(boolean on);
    /** load an image file and return {width, height} in pixels, or null */
    int[] imageSize(String path);
    /** the SQLite engine (android.database.sqlite runs on it) */
    Sql sql();
    /** sound: PCM streams and media playback */
    Audio audio();
    /** video and cameras */
    Av av();
}
