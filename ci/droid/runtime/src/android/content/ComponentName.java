package android.content;

import android.os.Parcelable;

public final class ComponentName implements Parcelable, Cloneable, Comparable<ComponentName> {
    public static final android.os.Parcelable.Creator<ComponentName> CREATOR = new android.os.Parcel.lab$Ref<ComponentName>(ComponentName.class);
    private final String mPackage, mClass;
    public ComponentName(String pkg, String cls) { mPackage = pkg; mClass = cls; }
    public ComponentName(Context c, String cls) { this(c.getPackageName(), cls); }
    public ComponentName(Context c, Class<?> cls) { this(c.getPackageName(), cls.getName()); }
    public String getPackageName() { return mPackage; }
    public String getClassName() { return mClass != null && mClass.startsWith(".") ? mPackage + mClass : mClass; }
    public String getShortClassName() { return mClass != null && mPackage != null && mClass.startsWith(mPackage + ".") ? mClass.substring(mPackage.length()) : mClass; }
    public String flattenToString() { return mPackage + "/" + mClass; }
    public String flattenToShortString() { return mPackage + "/" + getShortClassName(); }
    public String toShortString() { return "{" + flattenToShortString() + "}"; }
    public static ComponentName unflattenFromString(String s) { int i = s.indexOf('/'); if (i < 0) return null; String p = s.substring(0, i), c = s.substring(i + 1); if (c.startsWith(".")) c = p + c; return new ComponentName(p, c); }
    public static ComponentName createRelative(String pkg, String cls) { return new ComponentName(pkg, cls.startsWith(".") ? pkg + cls : cls); }
    public ComponentName clone() { return new ComponentName(mPackage, mClass); }
    public boolean equals(Object o) { return o instanceof ComponentName && String.valueOf(mPackage).equals(String.valueOf(((ComponentName) o).mPackage)) && String.valueOf(getClassName()).equals(String.valueOf(((ComponentName) o).getClassName())); }
    public int hashCode() { return String.valueOf(mPackage).hashCode() + String.valueOf(getClassName()).hashCode(); }
    public int compareTo(ComponentName o) { return flattenToString().compareTo(o.flattenToString()); }
    public String toString() { return "ComponentInfo{" + flattenToString() + "}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
