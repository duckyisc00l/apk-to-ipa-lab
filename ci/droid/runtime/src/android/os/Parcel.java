package android.os;

import java.util.*;

/** An in-memory parcel: values are kept as objects in write order and read back in the same order. */
public final class Parcel {
    private final ArrayList<Object> mValues = new ArrayList<Object>();
    private int mPos;
    private Parcel() {}
    public static Parcel obtain() { return new Parcel(); }
    public void recycle() { mValues.clear(); mPos = 0; }
    public int dataSize() { return mValues.size(); }
    public int dataPosition() { return mPos; }
    public void setDataPosition(int p) { mPos = p; }
    public int dataAvail() { return mValues.size() - mPos; }
    public byte[] marshall() { return new byte[0]; }
    public void unmarshall(byte[] d, int o, int l) {}
    public void lab$put(Object o) { mValues.add(o); }
    private Object next() { return mPos < mValues.size() ? mValues.get(mPos++) : null; }
    public void writeInt(int v) { mValues.add(v); }
    public void writeLong(long v) { mValues.add(v); }
    public void writeFloat(float v) { mValues.add(v); }
    public void writeDouble(double v) { mValues.add(v); }
    public void writeByte(byte v) { mValues.add(v); }
    public void writeBoolean(boolean v) { mValues.add(v); }
    public void writeString(String v) { mValues.add(v); }
    public void writeCharSequence(CharSequence v) { mValues.add(v); }
    public void writeStrongBinder(IBinder v) { mValues.add(v); }
    public void writeByteArray(byte[] v) { mValues.add(v); }
    public void writeIntArray(int[] v) { mValues.add(v); }
    public void writeLongArray(long[] v) { mValues.add(v); }
    public void writeFloatArray(float[] v) { mValues.add(v); }
    public void writeDoubleArray(double[] v) { mValues.add(v); }
    public void writeBooleanArray(boolean[] v) { mValues.add(v); }
    public void writeStringArray(String[] v) { mValues.add(v); }
    public void writeStringList(List<String> v) { mValues.add(v == null ? null : new ArrayList<String>(v)); }
    public void writeList(List v) { mValues.add(v == null ? null : new ArrayList(v)); }
    public void writeMap(Map v) { mValues.add(v == null ? null : new HashMap(v)); }
    public void writeBundle(Bundle v) { mValues.add(v); }
    public void writeParcelable(Parcelable v, int f) { mValues.add(v); }
    public void writeTypedObject(Parcelable v, int f) { mValues.add(v); }
    public <T extends Parcelable> void writeTypedList(List<T> v) { mValues.add(v == null ? null : new ArrayList<T>(v)); }
    public <T extends Parcelable> void writeTypedArray(T[] v, int f) { mValues.add(v); }
    public void writeParcelableArray(Parcelable[] v, int f) { mValues.add(v); }
    public void writeSerializable(java.io.Serializable v) { mValues.add(v); }
    public void writeValue(Object v) { mValues.add(v); }
    public void writeNoException() {}
    public void writeException(Exception e) {}
    public void writeInterfaceToken(String t) {}
    public int readInt() { Object o = next(); return o instanceof Number ? ((Number) o).intValue() : o instanceof Boolean ? ((Boolean) o ? 1 : 0) : 0; }
    public long readLong() { Object o = next(); return o instanceof Number ? ((Number) o).longValue() : 0; }
    public float readFloat() { Object o = next(); return o instanceof Number ? ((Number) o).floatValue() : 0; }
    public double readDouble() { Object o = next(); return o instanceof Number ? ((Number) o).doubleValue() : 0; }
    public byte readByte() { Object o = next(); return o instanceof Number ? ((Number) o).byteValue() : o instanceof Boolean ? (byte) ((Boolean) o ? 1 : 0) : 0; }
    public boolean readBoolean() { Object o = next(); return o instanceof Boolean ? (Boolean) o : o instanceof Number && ((Number) o).intValue() != 0; }
    public String readString() { Object o = next(); return o == null ? null : o.toString(); }
    public CharSequence readCharSequence() { return (CharSequence) next(); }
    public IBinder readStrongBinder() { return (IBinder) next(); }
    public byte[] createByteArray() { return (byte[]) next(); }
    public void readByteArray(byte[] out) { byte[] b = (byte[]) next(); if (b != null) System.arraycopy(b, 0, out, 0, Math.min(b.length, out.length)); }
    public int[] createIntArray() { return (int[]) next(); }
    public long[] createLongArray() { return (long[]) next(); }
    public float[] createFloatArray() { return (float[]) next(); }
    public double[] createDoubleArray() { return (double[]) next(); }
    public boolean[] createBooleanArray() { return (boolean[]) next(); }
    public String[] createStringArray() { return (String[]) next(); }
    public void readIntArray(int[] out) { int[] a = (int[]) next(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void readStringArray(String[] out) { String[] a = (String[]) next(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void readBooleanArray(boolean[] out) { boolean[] a = (boolean[]) next(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    @SuppressWarnings("unchecked") public ArrayList<String> createStringArrayList() { return (ArrayList<String>) next(); }
    @SuppressWarnings("unchecked") public void readStringList(List<String> out) { List<String> l = (List<String>) next(); if (l != null) out.addAll(l); }
    @SuppressWarnings("unchecked") public void readList(List out, ClassLoader l) { List x = (List) next(); if (x != null) out.addAll(x); }
    @SuppressWarnings("unchecked") public void readMap(Map out, ClassLoader l) { Map x = (Map) next(); if (x != null) out.putAll(x); }
    @SuppressWarnings("unchecked") public ArrayList readArrayList(ClassLoader l) { return (ArrayList) next(); }
    @SuppressWarnings("unchecked") public HashMap readHashMap(ClassLoader l) { return (HashMap) next(); }
    public Bundle readBundle() { return (Bundle) next(); }
    public Bundle readBundle(ClassLoader l) { return (Bundle) next(); }
    @SuppressWarnings("unchecked") public <T extends Parcelable> T readParcelable(ClassLoader l) { return (T) next(); }
    @SuppressWarnings("unchecked") public <T> T readParcelable(ClassLoader l, Class<T> c) { return (T) next(); }
    @SuppressWarnings("unchecked") public <T> T readTypedObject(Parcelable.Creator<T> c) { return (T) next(); }
    @SuppressWarnings("unchecked") public <T> ArrayList<T> createTypedArrayList(Parcelable.Creator<T> c) { return (ArrayList<T>) next(); }
    @SuppressWarnings("unchecked") public <T> void readTypedList(List<T> out, Parcelable.Creator<T> c) { List<T> l = (List<T>) next(); if (l != null) out.addAll(l); }
    @SuppressWarnings("unchecked") public <T> T[] createTypedArray(Parcelable.Creator<T> c) { return (T[]) next(); }
    public Parcelable[] readParcelableArray(ClassLoader l) { return (Parcelable[]) next(); }
    public java.io.Serializable readSerializable() { return (java.io.Serializable) next(); }
    public Object readValue(ClassLoader l) { return next(); }
    public void readException() {}
    public void enforceInterface(String t) {}
}
