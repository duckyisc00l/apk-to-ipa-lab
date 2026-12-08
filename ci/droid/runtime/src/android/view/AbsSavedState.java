package android.view;

import android.os.*;

public abstract class AbsSavedState implements Parcelable {
    public static final AbsSavedState EMPTY_STATE = new AbsSavedState() {};
    private final Parcelable mSuper;
    private AbsSavedState() { mSuper = null; }
    protected AbsSavedState(Parcelable superState) { mSuper = superState == EMPTY_STATE ? null : superState; }
    protected AbsSavedState(Parcel source) { mSuper = null; }
    protected AbsSavedState(Parcel source, ClassLoader loader) { mSuper = null; }
    public final Parcelable getSuperState() { return mSuper; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(this); }
}
