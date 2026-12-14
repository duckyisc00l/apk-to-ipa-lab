package android.view;

/** Identifies a window; the runtime has one per activity. */
public class WindowId implements android.os.Parcelable {
    public static abstract class FocusObserver { public abstract void onFocusGained(WindowId token); public abstract void onFocusLost(WindowId token); }
    public boolean isFocused() { return true; }
    public void registerFocusObserver(FocusObserver o) {}
    public void unregisterFocusObserver(FocusObserver o) {}
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
