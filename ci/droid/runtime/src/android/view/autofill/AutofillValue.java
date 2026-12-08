package android.view.autofill;
public final class AutofillValue implements android.os.Parcelable {
    private final Object v; private AutofillValue(Object o) { v = o; }
    public static AutofillValue forText(CharSequence t) { return t == null ? null : new AutofillValue(t); }
    public static AutofillValue forToggle(boolean b) { return new AutofillValue(b); }
    public static AutofillValue forList(int i) { return new AutofillValue(i); }
    public static AutofillValue forDate(long d) { return new AutofillValue(d); }
    public boolean isText() { return v instanceof CharSequence; }
    public boolean isToggle() { return v instanceof Boolean; }
    public boolean isList() { return v instanceof Integer; }
    public boolean isDate() { return v instanceof Long; }
    public CharSequence getTextValue() { return (CharSequence) v; }
    public boolean getToggleValue() { return (Boolean) v; }
    public int getListValue() { return (Integer) v; }
    public long getDateValue() { return (Long) v; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
