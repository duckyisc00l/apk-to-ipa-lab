package android.os;

import java.util.*;

/**
 * A parcel laid out like Android's: little-endian 4-byte slots, strings as UTF-16, positions and sizes in bytes, so code that
 * measures or rewinds a parcel (SafeParcelable in Google Play services, AIDL stubs) works. Things that can't be flattened in
 * one process (binders, file descriptors, bundles, lists, the runtime's own Parcelables) go in a side table, and the
 * parcel holds a 4-byte handle to them.
 */
public final class Parcel {
    private byte[] mBuf = new byte[64];
    private int mPos, mSize;
    private final HashMap<Integer, Object> mObjects = new HashMap<Integer, Object>();
    private static int sNextHandle = 1;
    private Parcel() {}
    public static Parcel obtain() { return new Parcel(); }
    public static Parcel obtain(IBinder b) { return new Parcel(); }
    public void recycle() { mPos = mSize = 0; mObjects.clear(); }
    public int dataSize() { return mSize; }
    public int dataPosition() { return mPos; }
    public int dataAvail() { return Math.max(0, mSize - mPos); }
    public int dataCapacity() { return mBuf.length; }
    public void setDataPosition(int p) { mPos = Math.max(0, p); }
    public void setDataSize(int s) { ensure(s); mSize = s; if (mPos > s) mPos = s; }
    public void setDataCapacity(int c) { ensure(c); }
    public boolean hasFileDescriptors() { return false; }
    public byte[] marshall() { return Arrays.copyOf(mBuf, mSize); }
    public void unmarshall(byte[] d, int o, int l) { ensure(l); System.arraycopy(d, o, mBuf, 0, l); mSize = l; mPos = 0; }
    public void appendFrom(Parcel p, int offset, int length) {
        ensure(mPos + length); System.arraycopy(p.mBuf, offset, mBuf, mPos, length); mPos += length; if (mPos > mSize) mSize = mPos;
        mObjects.putAll(p.mObjects);
    }

    // ---- raw slots ----
    private void ensure(int n) { if (n > mBuf.length) mBuf = Arrays.copyOf(mBuf, Math.max(n, mBuf.length * 2)); }
    private void grow(int n) { ensure(mPos + n); }
    private void moved() { if (mPos > mSize) mSize = mPos; }
    private void pad() { int r = mPos & 3; if (r != 0) { grow(4 - r); for (int i = r; i < 4; i++) mBuf[mPos++] = 0; moved(); } }
    public void writeInt(int v) { grow(4); mBuf[mPos] = (byte) v; mBuf[mPos + 1] = (byte) (v >> 8); mBuf[mPos + 2] = (byte) (v >> 16); mBuf[mPos + 3] = (byte) (v >> 24); mPos += 4; moved(); }
    public int readInt() {
        if (mPos + 4 > mSize) { mPos = Math.max(mPos, mSize); return 0; }
        int v = (mBuf[mPos] & 255) | (mBuf[mPos + 1] & 255) << 8 | (mBuf[mPos + 2] & 255) << 16 | (mBuf[mPos + 3] & 255) << 24; mPos += 4; return v;
    }
    public void writeLong(long v) { writeInt((int) v); writeInt((int) (v >>> 32)); }
    public long readLong() { long lo = readInt() & 0xffffffffL; long hi = readInt(); return hi << 32 | lo; }
    public void writeFloat(float v) { writeInt(Float.floatToRawIntBits(v)); }
    public float readFloat() { return Float.intBitsToFloat(readInt()); }
    public void writeDouble(double v) { writeLong(Double.doubleToRawLongBits(v)); }
    public double readDouble() { return Double.longBitsToDouble(readLong()); }
    public void writeByte(byte v) { writeInt(v); }
    public byte readByte() { return (byte) readInt(); }
    public void writeBoolean(boolean v) { writeInt(v ? 1 : 0); }
    public boolean readBoolean() { return readInt() != 0; }
    public void writeChar(char c) { writeInt(c); }
    public char readChar() { return (char) readInt(); }

    // ---- objects kept by reference (one process) ----
    /** keep o in the side table and write its handle */
    public void lab$put(Object o) {
        if (o == null) { writeInt(0); return; }
        int h; synchronized (Parcel.class) { h = sNextHandle++; if (sNextHandle == Integer.MAX_VALUE) sNextHandle = 1; }
        mObjects.put(h, o); writeInt(h);
    }
    /** read a handle written by lab$put and return its object */
    public Object lab$take() { int h = readInt(); return h == 0 ? null : mObjects.get(h); }
    /** a CREATOR for the runtime's own Parcelables, which travel by reference */
    public static final class lab$Ref<T> implements Parcelable.ClassLoaderCreator<T> {
        private final Class<T> mClass;
        public lab$Ref(Class<T> c) { mClass = c; }
        @SuppressWarnings("unchecked") public T createFromParcel(Parcel p) { Object o = p.lab$take(); return mClass.isInstance(o) ? (T) o : null; }
        public T createFromParcel(Parcel p, ClassLoader l) { return createFromParcel(p); }
        @SuppressWarnings("unchecked") public T[] newArray(int n) { return (T[]) java.lang.reflect.Array.newInstance(mClass, n); }
    }

    // ---- strings ----
    public void writeString(String s) {
        if (s == null) { writeInt(-1); return; }
        int n = s.length(); writeInt(n); grow(n * 2 + 2);
        for (int i = 0; i < n; i++) { char c = s.charAt(i); mBuf[mPos++] = (byte) c; mBuf[mPos++] = (byte) (c >> 8); }
        mBuf[mPos++] = 0; mBuf[mPos++] = 0; moved(); pad();
    }
    public String readString() {
        int n = readInt(); if (n < 0 || mPos + n * 2 > mSize) return null;
        char[] c = new char[n]; for (int i = 0; i < n; i++) c[i] = (char) ((mBuf[mPos + i * 2] & 255) | (mBuf[mPos + i * 2 + 1] & 255) << 8);
        mPos += n * 2 + 2; mPos = (mPos + 3) & ~3; if (mPos > mSize) mPos = mSize; return new String(c);
    }
    public void writeString8(String s) { writeString(s); }
    public String readString8() { return readString(); }
    public void writeString16(String s) { writeString(s); }
    public String readString16() { return readString(); }
    public void writeCharSequence(CharSequence v) { lab$put(v); }
    public CharSequence readCharSequence() { return (CharSequence) lab$take(); }

    // ---- byte and primitive arrays ----
    public void writeByteArray(byte[] b) { writeByteArray(b, 0, b == null ? 0 : b.length); }
    public void writeByteArray(byte[] b, int off, int len) {
        if (b == null) { writeInt(-1); return; }
        writeInt(len); grow(len); System.arraycopy(b, off, mBuf, mPos, len); mPos += len; moved(); pad();
    }
    public void writeBlob(byte[] b) { writeByteArray(b); }
    public byte[] readBlob() { return createByteArray(); }
    public byte[] createByteArray() {
        int n = readInt(); if (n < 0 || mPos + n > mSize) return null;
        byte[] b = Arrays.copyOfRange(mBuf, mPos, mPos + n); mPos = (mPos + n + 3) & ~3; if (mPos > mSize) mPos = mSize; return b;
    }
    public void readByteArray(byte[] out) { byte[] b = createByteArray(); if (b != null) System.arraycopy(b, 0, out, 0, Math.min(b.length, out.length)); }
    public void writeIntArray(int[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (int v : a) writeInt(v); }
    public int[] createIntArray() { int n = readInt(); if (n < 0) return null; int[] a = new int[n]; for (int i = 0; i < n; i++) a[i] = readInt(); return a; }
    public void readIntArray(int[] out) { int[] a = createIntArray(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void writeLongArray(long[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (long v : a) writeLong(v); }
    public long[] createLongArray() { int n = readInt(); if (n < 0) return null; long[] a = new long[n]; for (int i = 0; i < n; i++) a[i] = readLong(); return a; }
    public void readLongArray(long[] out) { long[] a = createLongArray(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void writeFloatArray(float[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (float v : a) writeFloat(v); }
    public float[] createFloatArray() { int n = readInt(); if (n < 0) return null; float[] a = new float[n]; for (int i = 0; i < n; i++) a[i] = readFloat(); return a; }
    public void readFloatArray(float[] out) { float[] a = createFloatArray(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void writeDoubleArray(double[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (double v : a) writeDouble(v); }
    public double[] createDoubleArray() { int n = readInt(); if (n < 0) return null; double[] a = new double[n]; for (int i = 0; i < n; i++) a[i] = readDouble(); return a; }
    public void readDoubleArray(double[] out) { double[] a = createDoubleArray(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void writeBooleanArray(boolean[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (boolean v : a) writeInt(v ? 1 : 0); }
    public boolean[] createBooleanArray() { int n = readInt(); if (n < 0) return null; boolean[] a = new boolean[n]; for (int i = 0; i < n; i++) a[i] = readInt() != 0; return a; }
    public void readBooleanArray(boolean[] out) { boolean[] a = createBooleanArray(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void writeCharArray(char[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (char v : a) writeInt(v); }
    public char[] createCharArray() { int n = readInt(); if (n < 0) return null; char[] a = new char[n]; for (int i = 0; i < n; i++) a[i] = (char) readInt(); return a; }
    public void writeStringArray(String[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (String v : a) writeString(v); }
    public String[] createStringArray() { int n = readInt(); if (n < 0) return null; String[] a = new String[n]; for (int i = 0; i < n; i++) a[i] = readString(); return a; }
    public void readStringArray(String[] out) { String[] a = createStringArray(); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public void writeStringList(List<String> l) { if (l == null) { writeInt(-1); return; } writeInt(l.size()); for (String v : l) writeString(v); }
    public ArrayList<String> createStringArrayList() { int n = readInt(); if (n < 0) return null; ArrayList<String> l = new ArrayList<String>(n); for (int i = 0; i < n; i++) l.add(readString()); return l; }
    public void readStringList(List<String> out) { ArrayList<String> l = createStringArrayList(); out.clear(); if (l != null) out.addAll(l); }

    // ---- binders ----
    public void writeStrongBinder(IBinder b) { lab$put(b); }
    public void writeStrongInterface(IInterface i) { lab$put(i == null ? null : i.asBinder()); }
    public IBinder readStrongBinder() { Object o = lab$take(); return o instanceof IBinder ? (IBinder) o : null; }
    public void writeBinderArray(IBinder[] a) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (IBinder b : a) writeStrongBinder(b); }
    public IBinder[] createBinderArray() { int n = readInt(); if (n < 0) return null; IBinder[] a = new IBinder[n]; for (int i = 0; i < n; i++) a[i] = readStrongBinder(); return a; }
    public void writeBinderList(List<IBinder> l) { if (l == null) { writeInt(-1); return; } writeInt(l.size()); for (IBinder b : l) writeStrongBinder(b); }
    public ArrayList<IBinder> createBinderArrayList() { int n = readInt(); if (n < 0) return null; ArrayList<IBinder> l = new ArrayList<IBinder>(); for (int i = 0; i < n; i++) l.add(readStrongBinder()); return l; }
    public void readBinderList(List<IBinder> out) { ArrayList<IBinder> l = createBinderArrayList(); out.clear(); if (l != null) out.addAll(l); }
    public void writeFileDescriptor(java.io.FileDescriptor fd) { lab$put(fd); }
    public ParcelFileDescriptor readFileDescriptor() { Object o = lab$take(); return o instanceof ParcelFileDescriptor ? (ParcelFileDescriptor) o : null; }
    public java.io.FileDescriptor readRawFileDescriptor() { Object o = lab$take(); return o instanceof java.io.FileDescriptor ? (java.io.FileDescriptor) o : null; }

    // ---- Parcelables: flattened field by field like Android (class name first for writeParcelable) ----
    public void writeParcelable(Parcelable p, int flags) {
        if (p == null) { writeString(null); return; }
        writeString(p.getClass().getName()); p.writeToParcel(this, flags);
    }
    public void writeParcelableCreator(Parcelable p) { writeString(p.getClass().getName()); }
    public <T extends Parcelable> T readParcelable(ClassLoader l) { return this.<T>readParcelableInner(l); }
    public <T> T readParcelable(ClassLoader l, Class<T> c) { return this.<T>readParcelableInner(l); }
    @SuppressWarnings("unchecked")
    private <T> T readParcelableInner(ClassLoader l) {
        String name = readString(); if (name == null) return null;
        Parcelable.Creator<?> c = creator(name, l);
        if (c == null) throw new BadParcelableException("Parcel: no CREATOR for " + name);
        return (T) (c instanceof Parcelable.ClassLoaderCreator ? ((Parcelable.ClassLoaderCreator<?>) c).createFromParcel(this, l) : c.createFromParcel(this));
    }
    public Parcelable.Creator<?> readParcelableCreator(ClassLoader l) { String n = readString(); return n == null ? null : creator(n, l); }
    private static final HashMap<String, Parcelable.Creator<?>> sCreators = new HashMap<String, Parcelable.Creator<?>>();
    static Parcelable.Creator<?> creator(String name, ClassLoader l) {
        synchronized (sCreators) {
            Parcelable.Creator<?> c = sCreators.get(name); if (c != null) return c;
            try {
                Class<?> k = l != null ? Class.forName(name, true, l) : Class.forName(name);
                java.lang.reflect.Field f = k.getField("CREATOR"); c = (Parcelable.Creator<?>) f.get(null);
            } catch (Throwable t) { return null; }
            sCreators.put(name, c); return c;
        }
    }
    public void writeTypedObject(Parcelable p, int f) { if (p == null) writeInt(0); else { writeInt(1); p.writeToParcel(this, f); } }
    public <T> T readTypedObject(Parcelable.Creator<T> c) { return readInt() != 0 ? c.createFromParcel(this) : null; }
    public <T extends Parcelable> void writeTypedList(List<T> l) { writeTypedList(l, 0); }
    public <T extends Parcelable> void writeTypedList(List<T> l, int f) { if (l == null) { writeInt(-1); return; } writeInt(l.size()); for (T p : l) writeTypedObject(p, f); }
    public <T> ArrayList<T> createTypedArrayList(Parcelable.Creator<T> c) { int n = readInt(); if (n < 0) return null; ArrayList<T> l = new ArrayList<T>(n); for (int i = 0; i < n; i++) l.add(readTypedObject(c)); return l; }
    public <T> void readTypedList(List<T> out, Parcelable.Creator<T> c) { ArrayList<T> l = createTypedArrayList(c); out.clear(); if (l != null) out.addAll(l); }
    public <T extends Parcelable> void writeTypedArray(T[] a, int f) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (T p : a) writeTypedObject(p, f); }
    public <T> T[] createTypedArray(Parcelable.Creator<T> c) { int n = readInt(); if (n < 0) return null; T[] a = c.newArray(n); for (int i = 0; i < n; i++) a[i] = readTypedObject(c); return a; }
    public <T> void readTypedArray(T[] out, Parcelable.Creator<T> c) { T[] a = createTypedArray(c); if (a != null) System.arraycopy(a, 0, out, 0, Math.min(a.length, out.length)); }
    public <T extends Parcelable> void writeParcelableArray(T[] a, int f) { if (a == null) { writeInt(-1); return; } writeInt(a.length); for (T p : a) writeParcelable(p, f); }
    public Parcelable[] readParcelableArray(ClassLoader l) { int n = readInt(); if (n < 0) return null; Parcelable[] a = new Parcelable[n]; for (int i = 0; i < n; i++) a[i] = readParcelable(l); return a; }
    @SuppressWarnings("unchecked") public <T> T[] readParcelableArray(ClassLoader l, Class<T> c) { int n = readInt(); if (n < 0) return null; T[] a = (T[]) java.lang.reflect.Array.newInstance(c, n); for (int i = 0; i < n; i++) a[i] = this.<T>readParcelableInner(l); return a; }
    public <T extends Parcelable> void writeParcelableList(List<T> l, int f) { if (l == null) { writeInt(-1); return; } writeInt(l.size()); for (T p : l) writeParcelable(p, f); }
    public <T extends Parcelable> List<T> readParcelableList(List<T> out, ClassLoader l) { int n = readInt(); out.clear(); for (int i = 0; i < n; i++) out.add(this.<T>readParcelableInner(l)); return out; }

    // ---- containers and values (kept by reference: same process) ----
    public void writeBundle(Bundle v) { lab$put(v == null ? null : new Bundle(v)); }
    public Bundle readBundle() { return (Bundle) lab$take(); }
    public Bundle readBundle(ClassLoader l) { return (Bundle) lab$take(); }
    public void writePersistableBundle(PersistableBundle v) { lab$put(v); }
    public PersistableBundle readPersistableBundle() { return (PersistableBundle) lab$take(); }
    public PersistableBundle readPersistableBundle(ClassLoader l) { return (PersistableBundle) lab$take(); }
    @SuppressWarnings("rawtypes") public void writeList(List v) { lab$put(v == null ? null : new ArrayList(v)); }
    @SuppressWarnings({"rawtypes", "unchecked"}) public void readList(List out, ClassLoader l) { List x = (List) lab$take(); if (x != null) out.addAll(x); }
    @SuppressWarnings({"rawtypes", "unchecked"}) public <T> void readList(List<? super T> out, ClassLoader l, Class<T> c) { List x = (List) lab$take(); if (x != null) out.addAll(x); }
    @SuppressWarnings("rawtypes") public ArrayList readArrayList(ClassLoader l) { return (ArrayList) lab$take(); }
    public void writeArray(Object[] a) { lab$put(a == null ? null : a.clone()); }
    public Object[] readArray(ClassLoader l) { return (Object[]) lab$take(); }
    @SuppressWarnings({"rawtypes", "unchecked"}) public void writeMap(Map v) { lab$put(v == null ? null : new HashMap(v)); }
    @SuppressWarnings({"rawtypes", "unchecked"}) public void readMap(Map out, ClassLoader l) { Map x = (Map) lab$take(); if (x != null) out.putAll(x); }
    @SuppressWarnings("rawtypes") public HashMap readHashMap(ClassLoader l) { return (HashMap) lab$take(); }
    public void writeSparseArray(android.util.SparseArray<Object> v) { lab$put(v); }
    @SuppressWarnings("unchecked") public <T> android.util.SparseArray<T> readSparseArray(ClassLoader l) { return (android.util.SparseArray<T>) lab$take(); }
    public void writeSerializable(java.io.Serializable v) { lab$put(v); }
    public java.io.Serializable readSerializable() { return (java.io.Serializable) lab$take(); }
    public void writeValue(Object v) { lab$put(v); }
    public Object readValue(ClassLoader l) { return lab$take(); }
    public void writeSize(android.util.Size s) { writeInt(s.getWidth()); writeInt(s.getHeight()); }
    public android.util.Size readSize() { int w = readInt(); return new android.util.Size(w, readInt()); }

    // ---- AIDL plumbing ----
    public void writeInterfaceToken(String t) { writeInt(0); writeString(t); }
    public void enforceInterface(String t) { readInt(); String s = readString(); if (t != null && s != null && !t.equals(s)) throw new SecurityException("Binder invocation to an incorrect interface: " + s + " != " + t); }
    public void enforceNoDataAvail() {}
    public void writeNoException() { writeInt(0); }
    public void writeException(Exception e) {
        int code = e instanceof SecurityException ? -1 : e instanceof BadParcelableException ? -2 : e instanceof IllegalArgumentException ? -3
                : e instanceof NullPointerException ? -4 : e instanceof IllegalStateException ? -5 : e instanceof UnsupportedOperationException ? -7 : -1;
        writeInt(code); writeString(e.getMessage());
    }
    public void readException() {
        int code = readInt(); if (code == 0) return;
        String m = readString();
        switch (code) {
            case -2: throw new BadParcelableException(m);
            case -3: throw new IllegalArgumentException(m);
            case -4: throw new NullPointerException(m);
            case -5: throw new IllegalStateException(m);
            case -7: throw new UnsupportedOperationException(m);
            default: throw new SecurityException(m);
        }
    }
    public void readException(int code, String msg) { if (code != 0) throw new RuntimeException(msg); }
    public int readExceptionCode() { int code = readInt(); if (code != 0) readString(); return code; }
}
