package android.app;

import android.os.Parcel;
import android.os.Parcelable;

public final class GameState implements Parcelable {
    public static final int MODE_UNKNOWN = 0, MODE_NONE = 1, MODE_GAMEPLAY_INTERRUPTIBLE = 2, MODE_GAMEPLAY_UNINTERRUPTIBLE = 3, MODE_CONTENT = 4;
    private final boolean loading; private final int mode, label, quality;
    public GameState(boolean isLoading, int mode) { this(isLoading, mode, -1, -1); }
    public GameState(boolean isLoading, int mode, int label, int quality) { loading = isLoading; this.mode = mode; this.label = label; this.quality = quality; }
    public boolean isLoading() { return loading; }
    public int getMode() { return mode; }
    public int getLabel() { return label; }
    public int getQuality() { return quality; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int flags) { p.writeInt(loading ? 1 : 0); p.writeInt(mode); p.writeInt(label); p.writeInt(quality); }
    public static final Parcelable.Creator<GameState> CREATOR = new Parcelable.Creator<GameState>() {
        public GameState createFromParcel(Parcel p) { return new GameState(p.readInt() != 0, p.readInt(), p.readInt(), p.readInt()); }
        public GameState[] newArray(int n) { return new GameState[n]; }
    };
}
