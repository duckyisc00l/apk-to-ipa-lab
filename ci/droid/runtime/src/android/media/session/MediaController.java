package android.media.session;

import android.content.Context;
import android.media.MediaMetadata;
import android.os.*;
import android.view.KeyEvent;
import java.util.*;

/** Talks to a session in this app through its token; transport controls run on the session's callback thread. */
public final class MediaController {
    final MediaSession s; final Context context; private final TransportControls tc;
    public MediaController(Context c, MediaSession.Token token) {
        if (token == null) throw new IllegalArgumentException("token must not be null");
        context = c; s = token.session; tc = new TransportControls();
    }
    public TransportControls getTransportControls() { return tc; }
    public PlaybackState getPlaybackState() { return s.state; }
    public MediaMetadata getMetadata() { return s.metadata; }
    public List<MediaSession.QueueItem> getQueue() { return s.queue; }
    public CharSequence getQueueTitle() { return s.queueTitle; }
    public Bundle getExtras() { return s.extras; }
    public int getRatingType() { return s.ratingType; }
    public long getFlags() { return s.flags; }
    public PlaybackInfo getPlaybackInfo() { return new PlaybackInfo(); }
    public android.app.PendingIntent getSessionActivity() { return s.sessionActivity; }
    public MediaSession.Token getSessionToken() { return s.token; }
    public String getPackageName() { return context == null ? lab.droid.Droid.res.pkg : context.getPackageName(); }
    public String getTag() { return s.tag; }
    public Bundle getSessionInfo() { return new Bundle(); }
    public void setVolumeTo(int v, int flags) {}
    public void adjustVolume(int d, int flags) {}
    public boolean dispatchMediaButtonEvent(final KeyEvent k) {
        if (k == null) throw new IllegalArgumentException("KeyEvent may not be null");
        final android.content.Intent i = new android.content.Intent("android.intent.action.MEDIA_BUTTON").putExtra(android.content.Intent.EXTRA_KEY_EVENT, k);
        s.lab$call("onMediaButtonEvent", new Runnable() { public void run() { s.callback.onMediaButtonEvent(i); } });
        return s.callback != null;
    }
    public void sendCommand(final String command, final Bundle args, final ResultReceiver cb) {
        s.lab$call("onCommand", new Runnable() { public void run() { s.callback.onCommand(command, args, cb); } });
    }
    public void registerCallback(Callback cb) { registerCallback(cb, null); }
    public void registerCallback(Callback cb, Handler h) {
        if (cb == null) throw new IllegalArgumentException("callback must not be null");
        unregisterCallback(cb);
        s.controllers.add(new Object[] { cb, h != null ? h : new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()) });
    }
    public void unregisterCallback(Callback cb) { for (Iterator<Object[]> it = s.controllers.iterator(); it.hasNext(); ) if (it.next()[0] == cb) it.remove(); }

    public final class TransportControls {
        private void call(String what, Runnable r) { s.lab$call(what, r); }
        public void prepare() { call("onPrepare", new Runnable() { public void run() { s.callback.onPrepare(); } }); }
        public void prepareFromMediaId(final String id, final Bundle e) { call("onPrepareFromMediaId", new Runnable() { public void run() { s.callback.onPrepareFromMediaId(id, e); } }); }
        public void prepareFromSearch(final String q, final Bundle e) { call("onPrepareFromSearch", new Runnable() { public void run() { s.callback.onPrepareFromSearch(q, e); } }); }
        public void prepareFromUri(final android.net.Uri u, final Bundle e) { call("onPrepareFromUri", new Runnable() { public void run() { s.callback.onPrepareFromUri(u, e); } }); }
        public void play() { call("onPlay", new Runnable() { public void run() { s.callback.onPlay(); } }); }
        public void playFromMediaId(final String id, final Bundle e) { call("onPlayFromMediaId", new Runnable() { public void run() { s.callback.onPlayFromMediaId(id, e); } }); }
        public void playFromSearch(final String q, final Bundle e) { call("onPlayFromSearch", new Runnable() { public void run() { s.callback.onPlayFromSearch(q, e); } }); }
        public void playFromUri(final android.net.Uri u, final Bundle e) { call("onPlayFromUri", new Runnable() { public void run() { s.callback.onPlayFromUri(u, e); } }); }
        public void skipToQueueItem(final long id) { call("onSkipToQueueItem", new Runnable() { public void run() { s.callback.onSkipToQueueItem(id); } }); }
        public void pause() { call("onPause", new Runnable() { public void run() { s.callback.onPause(); } }); }
        public void stop() { call("onStop", new Runnable() { public void run() { s.callback.onStop(); } }); }
        public void seekTo(final long p) { call("onSeekTo", new Runnable() { public void run() { s.callback.onSeekTo(p); } }); }
        public void fastForward() { call("onFastForward", new Runnable() { public void run() { s.callback.onFastForward(); } }); }
        public void skipToNext() { call("onSkipToNext", new Runnable() { public void run() { s.callback.onSkipToNext(); } }); }
        public void rewind() { call("onRewind", new Runnable() { public void run() { s.callback.onRewind(); } }); }
        public void skipToPrevious() { call("onSkipToPrevious", new Runnable() { public void run() { s.callback.onSkipToPrevious(); } }); }
        public void setRating(final android.media.Rating r) { call("onSetRating", new Runnable() { public void run() { s.callback.onSetRating(r); } }); }
        public void setPlaybackSpeed(final float sp) { call("onSetPlaybackSpeed", new Runnable() { public void run() { s.callback.onSetPlaybackSpeed(sp); } }); }
        public void sendCustomAction(PlaybackState.CustomAction a, Bundle e) { sendCustomAction(a.getAction(), e); }
        public void sendCustomAction(final String a, final Bundle e) { call("onCustomAction", new Runnable() { public void run() { s.callback.onCustomAction(a, e); } }); }
    }

    public static final class PlaybackInfo implements Parcelable {
        public static final int PLAYBACK_TYPE_LOCAL = 1, PLAYBACK_TYPE_REMOTE = 2;
        public int getPlaybackType() { return PLAYBACK_TYPE_LOCAL; }
        public android.media.AudioAttributes getAudioAttributes() { return new android.media.AudioAttributes.Builder().build(); }
        public int getVolumeControl() { return 0; }
        public int getMaxVolume() { return 15; }
        public int getCurrentVolume() { return 15; }
        public String getVolumeControlId() { return null; }
        public int describeContents() { return 0; }
        public void writeToParcel(Parcel d, int f) { d.writeValue(this); }
        public static final Creator<PlaybackInfo> CREATOR = new Creator<PlaybackInfo>() { public PlaybackInfo createFromParcel(Parcel p) { return (PlaybackInfo) p.readValue(null); } public PlaybackInfo[] newArray(int n) { return new PlaybackInfo[n]; } };
    }

    public abstract static class Callback {
        public Callback() {}
        public void onSessionDestroyed() {}
        public void onSessionEvent(String event, Bundle extras) {}
        public void onPlaybackStateChanged(PlaybackState s) {}
        public void onMetadataChanged(MediaMetadata m) {}
        public void onQueueChanged(List<MediaSession.QueueItem> q) {}
        public void onQueueTitleChanged(CharSequence t) {}
        public void onExtrasChanged(Bundle e) {}
        public void onAudioInfoChanged(PlaybackInfo i) {}
    }
}
