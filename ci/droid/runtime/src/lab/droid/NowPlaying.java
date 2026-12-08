package lab.droid;

/** The phone's own now-playing card (lock screen, Control Center, headphones) for the app's active media session.
 *  The iPhone backend provides lab.droid.ios.IosNowPlaying; elsewhere there is none and media sessions stay in the app. */
public interface NowPlaying {
    /** a button pressed on the card: play, pause, toggle, stop, next, previous, forward, backward, or seek (arg = ms) */
    interface Commands { void command(String name, long arg); }
    /** what plays now; positionMs is where it was at this moment, the card moves it on at speed while playing */
    void update(String title, String artist, String album, long durationMs, long positionMs, float speed, boolean playing, String artworkPath);
    /** which buttons the card shows (names as in Commands), and who gets the presses; to null clears the card */
    void commands(java.util.Set<String> names, Commands to);

    final class Get {
        private static NowPlaying sIt; private static boolean sLooked;
        public static NowPlaying it() {
            if (!sLooked) { sLooked = true; try { sIt = (NowPlaying) Class.forName("lab.droid.ios.IosNowPlaying").newInstance(); } catch (Throwable t) {} }
            return sIt;
        }
    }
}
