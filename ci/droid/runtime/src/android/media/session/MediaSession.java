package android.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.os.*;
import android.view.KeyEvent;
import java.util.*;

/**
 * A media session inside the app: controllers made from its token talk to it directly, and while it is active and
 * playing, the phone's own now-playing card (lock screen, Control Center, headphones) shows it and sends its buttons
 * back as transport controls (lab.droid.NowPlaying).
 */
public final class MediaSession {
    public static final int FLAG_HANDLES_MEDIA_BUTTONS = 1, FLAG_HANDLES_TRANSPORT_CONTROLS = 2;
    private static final List<MediaSession> sActive = new ArrayList<MediaSession>();
    final String tag; final Token token; final Context context;
    Callback callback; Handler cbHandler;
    PlaybackState state; MediaMetadata metadata; List<QueueItem> queue; CharSequence queueTitle; Bundle extras;
    PendingIntent sessionActivity, mediaButtons; int flags, ratingType; boolean active, released;
    final List<Object[]> controllers = new ArrayList<Object[]>();   // {MediaController.Callback, Handler}
    private MediaController controller;

    public MediaSession(Context c, String tag) { this(c, tag, null); }
    public MediaSession(Context c, String tag, Bundle info) { context = c; this.tag = tag; token = new Token(this); }

    public void setCallback(Callback cb) { setCallback(cb, null); }
    public void setCallback(Callback cb, Handler h) {
        callback = cb; cbHandler = h != null ? h : new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        if (cb != null) cb.session = this;
    }
    public void setFlags(int f) { flags = f; }
    public void setMediaButtonReceiver(PendingIntent p) { mediaButtons = p; }
    public void setMediaButtonBroadcastReceiver(android.content.ComponentName c) {}
    public void setSessionActivity(PendingIntent p) { sessionActivity = p; }
    public void setActive(boolean a) {
        if (active == a) return; active = a;
        if (a) { sActive.remove(this); sActive.add(0, this); } else sActive.remove(this);
        lab$card();
    }
    public boolean isActive() { return active; }
    public void setPlaybackState(final PlaybackState s) {
        state = s; lab$card();
        tell(new Tell() { public void to(MediaController.Callback c) { c.onPlaybackStateChanged(s); } });
    }
    public void setMetadata(final MediaMetadata m) {
        metadata = m; lab$card();
        tell(new Tell() { public void to(MediaController.Callback c) { c.onMetadataChanged(m); } });
    }
    public void setQueue(final List<QueueItem> q) { queue = q; tell(new Tell() { public void to(MediaController.Callback c) { c.onQueueChanged(q); } }); }
    public void setQueueTitle(final CharSequence t) { queueTitle = t; tell(new Tell() { public void to(MediaController.Callback c) { c.onQueueTitleChanged(t); } }); }
    public void setExtras(final Bundle e) { extras = e; tell(new Tell() { public void to(MediaController.Callback c) { c.onExtrasChanged(e); } }); }
    public void setRatingType(int t) { ratingType = t; }
    public void setPlaybackToLocal(android.media.AudioAttributes a) {}
    public void setPlaybackToRemote(Object volumeProvider) {}
    public void sendSessionEvent(final String event, final Bundle e) { tell(new Tell() { public void to(MediaController.Callback c) { c.onSessionEvent(event, e); } }); }
    public Token getSessionToken() { return token; }
    public MediaController getController() { if (controller == null) controller = new MediaController(context, token); return controller; }
    public final android.media.session.MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() { return new MediaSessionManager.RemoteUserInfo(context.getPackageName(), android.os.Process.myPid(), android.os.Process.myUid()); }
    public void release() {
        if (released) return; released = true; setActive(false);
        tell(new Tell() { public void to(MediaController.Callback c) { c.onSessionDestroyed(); } });
        controllers.clear();
    }

    interface Tell { void to(MediaController.Callback c); }
    void tell(final Tell t) {
        for (final Object[] e : new ArrayList<Object[]>(controllers))
            ((Handler) e[1]).post(new Runnable() { public void run() { t.to((MediaController.Callback) e[0]); } });
    }
    /** run on the session's own callback thread, as a binder call to the session would */
    void lab$call(final String what, final Runnable r) {
        if (callback == null || released) return;
        cbHandler.post(new Runnable() { public void run() { lab.droid.Droid.guard("MediaSession.Callback." + what, r); } });
    }

    // ---- the phone's now-playing card: the newest active session with something to show ----
    private static final lab.droid.NowPlaying.Commands sPresses = new lab.droid.NowPlaying.Commands() {
        public void command(String name, long arg) {
            MediaSession s = sActive.isEmpty() ? null : sActive.get(0); if (s == null) return;
            MediaController.TransportControls t = s.getController().getTransportControls();
            boolean playing = s.state != null && s.state.state == PlaybackState.STATE_PLAYING;
            if (name.equals("play")) t.play(); else if (name.equals("pause")) t.pause();
            else if (name.equals("toggle")) { if (playing) t.pause(); else t.play(); }
            else if (name.equals("stop")) t.stop(); else if (name.equals("next")) t.skipToNext(); else if (name.equals("previous")) t.skipToPrevious();
            else if (name.equals("forward")) t.fastForward(); else if (name.equals("backward")) t.rewind(); else if (name.equals("seek")) t.seekTo(arg);
        }
    };
    private static String sShown;
    static void lab$card() {
        lab.droid.NowPlaying np = lab.droid.NowPlaying.Get.it(); if (np == null) return;
        MediaSession s = null;
        for (MediaSession a : sActive) if (a.state != null && a.state.state != PlaybackState.STATE_NONE && a.state.state != PlaybackState.STATE_STOPPED) { s = a; break; }
        if (s == null) { if (sShown != null) { np.commands(null, null); sShown = null; } return; }
        MediaMetadata m = s.metadata; PlaybackState p = s.state;
        String title = null, artist = null, album = null, art = null; long dur = -1;
        if (m != null) {
            MediaDescription d = m.getDescription(); title = str(d.getTitle()); artist = str(d.getSubtitle()); album = m.getString(MediaMetadata.METADATA_KEY_ALBUM);
            dur = m.getLong(MediaMetadata.METADATA_KEY_DURATION);
            android.graphics.Bitmap b = m.getBitmap(MediaMetadata.METADATA_KEY_ART); if (b == null) b = m.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART); if (b == null) b = m.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON);
            if (b != null) art = b.lab$path();
        }
        long a = p.actions; Set<String> names = new LinkedHashSet<String>();
        if ((a & (PlaybackState.ACTION_PLAY | PlaybackState.ACTION_PLAY_PAUSE)) != 0) names.add("play");
        if ((a & (PlaybackState.ACTION_PAUSE | PlaybackState.ACTION_PLAY_PAUSE)) != 0) names.add("pause");
        if ((a & PlaybackState.ACTION_PLAY_PAUSE) != 0 || names.size() == 2) names.add("toggle");
        if ((a & PlaybackState.ACTION_STOP) != 0) names.add("stop");
        if ((a & PlaybackState.ACTION_SKIP_TO_NEXT) != 0) names.add("next");
        if ((a & PlaybackState.ACTION_SKIP_TO_PREVIOUS) != 0) names.add("previous");
        if ((a & PlaybackState.ACTION_SEEK_TO) != 0) names.add("seek");
        if ((a & PlaybackState.ACTION_FAST_FORWARD) != 0) names.add("forward");
        if ((a & PlaybackState.ACTION_REWIND) != 0) names.add("backward");
        boolean playing = p.state == PlaybackState.STATE_PLAYING;
        String key = names.toString();
        if (!key.equals(sShown)) { np.commands(names, sPresses); sShown = key; }
        np.update(title, artist, album, dur, p.lab$positionNow(), playing ? (p.speed == 0 ? 1 : p.speed) : 0, playing, art);
    }
    private static String str(CharSequence c) { return c == null ? null : c.toString(); }

    public static final class Token implements Parcelable {
        final MediaSession session;
        Token(MediaSession s) { session = s; }
        public int describeContents() { return 0; }
        public void writeToParcel(Parcel d, int f) { d.writeValue(this); }
        @Override public boolean equals(Object o) { return o instanceof Token && ((Token) o).session == session; }
        @Override public int hashCode() { return System.identityHashCode(session); }
        public static final Creator<Token> CREATOR = new Creator<Token>() { public Token createFromParcel(Parcel p) { return (Token) p.readValue(null); } public Token[] newArray(int n) { return new Token[n]; } };
    }

    public static final class QueueItem implements Parcelable {
        public static final int UNKNOWN_ID = -1;
        final MediaDescription d; final long id;
        public QueueItem(MediaDescription d, long id) { this.d = d; this.id = id; }
        public MediaDescription getDescription() { return d; }
        public long getQueueId() { return id; }
        public int describeContents() { return 0; }
        public void writeToParcel(Parcel p, int f) { p.writeValue(this); }
        public static final Creator<QueueItem> CREATOR = new Creator<QueueItem>() { public QueueItem createFromParcel(Parcel p) { return (QueueItem) p.readValue(null); } public QueueItem[] newArray(int n) { return new QueueItem[n]; } };
    }

    public abstract static class Callback {
        MediaSession session;
        public Callback() {}
        public void onCommand(String command, Bundle args, ResultReceiver cb) {}
        /** a media button: play/pause, next, previous, stop keys become the matching calls, as on Android */
        public boolean onMediaButtonEvent(Intent i) {
            KeyEvent k = i == null ? null : (KeyEvent) i.getParcelableExtra(Intent.EXTRA_KEY_EVENT);
            if (k == null || k.getAction() != KeyEvent.ACTION_DOWN) return false;
            boolean playing = session != null && session.state != null && session.state.state == PlaybackState.STATE_PLAYING;
            switch (k.getKeyCode()) {
                case KeyEvent.KEYCODE_MEDIA_PLAY: onPlay(); return true;
                case KeyEvent.KEYCODE_MEDIA_PAUSE: onPause(); return true;
                case KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE: case KeyEvent.KEYCODE_HEADSETHOOK: if (playing) onPause(); else onPlay(); return true;
                case KeyEvent.KEYCODE_MEDIA_NEXT: onSkipToNext(); return true;
                case KeyEvent.KEYCODE_MEDIA_PREVIOUS: onSkipToPrevious(); return true;
                case KeyEvent.KEYCODE_MEDIA_STOP: onStop(); return true;
                case KeyEvent.KEYCODE_MEDIA_FAST_FORWARD: onFastForward(); return true;
                case KeyEvent.KEYCODE_MEDIA_REWIND: onRewind(); return true;
            }
            return false;
        }
        public void onPrepare() {}
        public void onPrepareFromMediaId(String id, Bundle e) {}
        public void onPrepareFromSearch(String q, Bundle e) {}
        public void onPrepareFromUri(android.net.Uri u, Bundle e) {}
        public void onPlay() {}
        public void onPlayFromSearch(String q, Bundle e) {}
        public void onPlayFromMediaId(String id, Bundle e) {}
        public void onPlayFromUri(android.net.Uri u, Bundle e) {}
        public void onSkipToQueueItem(long id) {}
        public void onPause() {}
        public void onSkipToNext() {}
        public void onSkipToPrevious() {}
        public void onFastForward() {}
        public void onRewind() {}
        public void onStop() {}
        public void onSeekTo(long pos) {}
        public void onSetRating(android.media.Rating r) {}
        public void onSetPlaybackSpeed(float s) {}
        public void onCustomAction(String action, Bundle e) {}
    }
}
