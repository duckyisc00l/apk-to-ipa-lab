package android.os;

import android.util.*;
import java.io.Serializable;
import java.util.*;

public final class Bundle extends BaseBundle implements Cloneable, Parcelable {
    public static final Bundle EMPTY = new Bundle();
    public static final Creator<Bundle> CREATOR = new android.os.Parcel.lab$Ref<Bundle>(Bundle.class);
    public Bundle() {}
    public Bundle(int capacity) {}
    public Bundle(ClassLoader loader) {}
    public Bundle(Bundle b) { if (b != null) mMap.putAll(b.mMap); }
    public Bundle(PersistableBundle b) { if (b != null) mMap.putAll(b.mMap); }
    public Object clone() { return new Bundle(this); }
    public Bundle deepCopy() { return new Bundle(this); }
    public void setClassLoader(ClassLoader l) {}
    public ClassLoader getClassLoader() { return Bundle.class.getClassLoader(); }
    public boolean hasFileDescriptors() { return false; }
    public void putAll(Bundle b) { mMap.putAll(b.mMap); }
    public void putByte(String k, byte v) { mMap.put(k, v); }
    public void putChar(String k, char v) { mMap.put(k, v); }
    public void putShort(String k, short v) { mMap.put(k, v); }
    public void putFloat(String k, float v) { mMap.put(k, v); }
    public void putCharSequence(String k, CharSequence v) { mMap.put(k, v); }
    public void putParcelable(String k, Parcelable v) { mMap.put(k, v); }
    public void putSize(String k, Size v) { mMap.put(k, v); }
    public void putSizeF(String k, SizeF v) { mMap.put(k, v); }
    public void putParcelableArray(String k, Parcelable[] v) { mMap.put(k, v); }
    public void putParcelableArrayList(String k, ArrayList<? extends Parcelable> v) { mMap.put(k, v); }
    public void putSparseParcelableArray(String k, SparseArray<? extends Parcelable> v) { mMap.put(k, v); }
    public void putIntegerArrayList(String k, ArrayList<Integer> v) { mMap.put(k, v); }
    public void putStringArrayList(String k, ArrayList<String> v) { mMap.put(k, v); }
    public void putCharSequenceArrayList(String k, ArrayList<CharSequence> v) { mMap.put(k, v); }
    public void putSerializable(String k, Serializable v) { mMap.put(k, v); }
    public void putByteArray(String k, byte[] v) { mMap.put(k, v); }
    public void putShortArray(String k, short[] v) { mMap.put(k, v); }
    public void putCharArray(String k, char[] v) { mMap.put(k, v); }
    public void putFloatArray(String k, float[] v) { mMap.put(k, v); }
    public void putCharSequenceArray(String k, CharSequence[] v) { mMap.put(k, v); }
    public void putBundle(String k, Bundle v) { mMap.put(k, v); }
    public void putBinder(String k, IBinder v) { mMap.put(k, v); }
    private <T> T as(String k, Class<T> c) { Object o = mMap.get(k); return c.isInstance(o) ? c.cast(o) : null; }
    public byte getByte(String k) { return getByte(k, (byte) 0); }
    public Byte getByte(String k, byte d) { Object o = mMap.get(k); return o instanceof Byte ? (Byte) o : d; }
    public char getChar(String k) { return getChar(k, (char) 0); }
    public char getChar(String k, char d) { Object o = mMap.get(k); return o instanceof Character ? (Character) o : d; }
    public short getShort(String k) { return getShort(k, (short) 0); }
    public short getShort(String k, short d) { Object o = mMap.get(k); return o instanceof Short ? (Short) o : d; }
    public float getFloat(String k) { return getFloat(k, 0f); }
    public float getFloat(String k, float d) { Object o = mMap.get(k); return o instanceof Float ? (Float) o : d; }
    public CharSequence getCharSequence(String k) { return as(k, CharSequence.class); }
    public CharSequence getCharSequence(String k, CharSequence d) { CharSequence c = getCharSequence(k); return c == null ? d : c; }
    public Size getSize(String k) { return as(k, Size.class); }
    public SizeF getSizeF(String k) { return as(k, SizeF.class); }
    public Bundle getBundle(String k) { return as(k, Bundle.class); }
    @SuppressWarnings("unchecked") public <T extends Parcelable> T getParcelable(String k) { Object o = mMap.get(k); return o instanceof Parcelable ? (T) o : null; }
    public <T> T getParcelable(String k, Class<T> c) { return as(k, c); }
    public Parcelable[] getParcelableArray(String k) { return as(k, Parcelable[].class); }
    public <T> T[] getParcelableArray(String k, Class<T> c) { Object o = mMap.get(k); return o instanceof Object[] ? (T[]) o : null; }
    @SuppressWarnings("unchecked") public <T extends Parcelable> ArrayList<T> getParcelableArrayList(String k) { return (ArrayList<T>) as(k, ArrayList.class); }
    @SuppressWarnings("unchecked") public <T> ArrayList<T> getParcelableArrayList(String k, Class<? extends T> c) { return (ArrayList<T>) as(k, ArrayList.class); }
    @SuppressWarnings("unchecked") public <T extends Parcelable> SparseArray<T> getSparseParcelableArray(String k) { return (SparseArray<T>) as(k, SparseArray.class); }
    @SuppressWarnings("unchecked") public <T> SparseArray<T> getSparseParcelableArray(String k, Class<? extends T> c) { return (SparseArray<T>) as(k, SparseArray.class); }
    public Serializable getSerializable(String k) { return as(k, Serializable.class); }
    public <T extends Serializable> T getSerializable(String k, Class<T> c) { return as(k, c); }
    @SuppressWarnings("unchecked") public ArrayList<Integer> getIntegerArrayList(String k) { return as(k, ArrayList.class); }
    @SuppressWarnings("unchecked") public ArrayList<String> getStringArrayList(String k) { return as(k, ArrayList.class); }
    @SuppressWarnings("unchecked") public ArrayList<CharSequence> getCharSequenceArrayList(String k) { return as(k, ArrayList.class); }
    public byte[] getByteArray(String k) { return as(k, byte[].class); }
    public short[] getShortArray(String k) { return as(k, short[].class); }
    public char[] getCharArray(String k) { return as(k, char[].class); }
    public float[] getFloatArray(String k) { return as(k, float[].class); }
    public CharSequence[] getCharSequenceArray(String k) { return as(k, CharSequence[].class); }
    public IBinder getBinder(String k) { return as(k, IBinder.class); }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) { p.lab$put(new Bundle(this)); }
    public void readFromParcel(Parcel p) { Object o = p.lab$take(); if (o instanceof Bundle) putAll((Bundle) o); }
    public String toString() { return "Bundle[" + mMap + "]"; }
}
