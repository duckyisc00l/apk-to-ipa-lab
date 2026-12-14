package android.view.autofill;

/** A view's id for autofill (iPhone fills passwords itself; apps only pass these around). */
public final class AutofillId implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<AutofillId> CREATOR = new android.os.Parcel.lab$Ref<AutofillId>(AutofillId.class);
    private static int sNext = 1;
    private final int mId;
    public AutofillId() { mId = sNext++; }
    public static AutofillId lab$create() { return new AutofillId(); }
    public static AutofillId create(android.view.View host, int virtualId) { return new AutofillId(); }
    @Override public boolean equals(Object o) { return o instanceof AutofillId && ((AutofillId) o).mId == mId; }
    @Override public int hashCode() { return mId; }
    @Override public String toString() { return String.valueOf(mId); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
