package android.media.session;

import android.os.Bundle;
import java.util.*;

public final class PlaybackState implements android.os.Parcelable {
    public static final long ACTION_STOP = 1, ACTION_PAUSE = 2, ACTION_PLAY = 4, ACTION_REWIND = 8, ACTION_SKIP_TO_PREVIOUS = 16, ACTION_SKIP_TO_NEXT = 32,
        ACTION_FAST_FORWARD = 64, ACTION_SET_RATING = 128, ACTION_SEEK_TO = 256, ACTION_PLAY_PAUSE = 512, ACTION_PLAY_FROM_MEDIA_ID = 1024,
        ACTION_PLAY_FROM_SEARCH = 2048, ACTION_SKIP_TO_QUEUE_ITEM = 4096, ACTION_PLAY_FROM_URI = 8192, ACTION_PREPARE = 16384,
        ACTION_PREPARE_FROM_MEDIA_ID = 32768, ACTION_PREPARE_FROM_SEARCH = 65536, ACTION_PREPARE_FROM_URI = 131072, ACTION_SET_PLAYBACK_SPEED = 4194304;
    public static final int STATE_NONE = 0, STATE_STOPPED = 1, STATE_PAUSED = 2, STATE_PLAYING = 3, STATE_FAST_FORWARDING = 4, STATE_REWINDING = 5,
        STATE_BUFFERING = 6, STATE_ERROR = 7, STATE_CONNECTING = 8, STATE_SKIPPING_TO_PREVIOUS = 9, STATE_SKIPPING_TO_NEXT = 10, STATE_SKIPPING_TO_QUEUE_ITEM = 11;
    public static final long PLAYBACK_POSITION_UNKNOWN = -1;
    final int state; final long position, buffered, actions, updateTime, activeItem; final float speed; final CharSequence error; final List<CustomAction> custom; final Bundle extras;
    PlaybackState(int s, long p, long u, float sp, long b, long a, List<CustomAction> c, long ai, CharSequence e, Bundle x) {
        state = s; position = p; updateTime = u; speed = sp; buffered = b; actions = a; custom = c; activeItem = ai; error = e; extras = x; }
    public int getState() { return state; }
    public long getPosition() { return position; }
    public long getBufferedPosition() { return buffered; }
    public float getPlaybackSpeed() { return speed; }
    public long getActions() { return actions; }
    public List<CustomAction> getCustomActions() { return custom; }
    public CharSequence getErrorMessage() { return error; }
    public long getLastPositionUpdateTime() { return updateTime; }
    public long getActiveQueueItemId() { return activeItem; }
    public Bundle getExtras() { return extras; }
    public boolean isActive() { return state == STATE_PLAYING || state == STATE_BUFFERING || state == STATE_CONNECTING || state == STATE_FAST_FORWARDING || state == STATE_REWINDING || state >= STATE_SKIPPING_TO_PREVIOUS; }
    /** where playback is now: the reported position moved on at speed since it was reported */
    long lab$positionNow() {
        if (position < 0 || state != STATE_PLAYING) return position;
        return position + (long) ((android.os.SystemClock.elapsedRealtime() - updateTime) * speed);
    }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) { d.writeValue(this); }
    @Override public String toString() { return "PlaybackState {state=" + state + ", position=" + position + ", speed=" + speed + ", actions=" + actions + "}"; }
    public static final Creator<PlaybackState> CREATOR = new Creator<PlaybackState>() { public PlaybackState createFromParcel(android.os.Parcel p) { return (PlaybackState) p.readValue(null); } public PlaybackState[] newArray(int n) { return new PlaybackState[n]; } };

    public static final class Builder {
        private int state; private long position, updateTime, buffered, actions, activeItem = -1; private float speed; private CharSequence error; private Bundle extras;
        private final List<CustomAction> custom = new ArrayList<CustomAction>();
        public Builder() {}
        public Builder(PlaybackState s) { state = s.state; position = s.position; updateTime = s.updateTime; speed = s.speed; buffered = s.buffered; actions = s.actions; activeItem = s.activeItem; error = s.error; extras = s.extras; if (s.custom != null) custom.addAll(s.custom); }
        public Builder setState(int st, long pos, float sp, long upd) { state = st; position = pos; speed = sp; updateTime = upd; return this; }
        public Builder setState(int st, long pos, float sp) { return setState(st, pos, sp, android.os.SystemClock.elapsedRealtime()); }
        public Builder setActions(long a) { actions = a; return this; }
        public Builder addCustomAction(CustomAction a) { custom.add(a); return this; }
        public Builder addCustomAction(String action, String name, int icon) { return addCustomAction(new CustomAction(action, name, icon, null)); }
        public Builder setBufferedPosition(long b) { buffered = b; return this; }
        public Builder setActiveQueueItemId(long id) { activeItem = id; return this; }
        public Builder setErrorMessage(CharSequence e) { error = e; return this; }
        public Builder setExtras(Bundle e) { extras = e; return this; }
        public PlaybackState build() { return new PlaybackState(state, position, updateTime, speed, buffered, actions, new ArrayList<CustomAction>(custom), activeItem, error, extras); }
    }

    public static final class CustomAction implements android.os.Parcelable {
        final String action; final CharSequence name; final int icon; final Bundle extras;
        CustomAction(String a, CharSequence n, int i, Bundle e) { action = a; name = n; icon = i; extras = e; }
        public String getAction() { return action; }
        public CharSequence getName() { return name; }
        public int getIcon() { return icon; }
        public Bundle getExtras() { return extras; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel d, int f) { d.writeValue(this); }
        public static final Creator<CustomAction> CREATOR = new Creator<CustomAction>() { public CustomAction createFromParcel(android.os.Parcel p) { return (CustomAction) p.readValue(null); } public CustomAction[] newArray(int n) { return new CustomAction[n]; } };
        public static final class Builder {
            private final String a; private final CharSequence n; private final int i; private Bundle e;
            public Builder(String action, CharSequence name, int icon) { a = action; n = name; i = icon; }
            public Builder setExtras(Bundle x) { e = x; return this; }
            public CustomAction build() { return new CustomAction(a, n, i, e); }
        }
    }
}
