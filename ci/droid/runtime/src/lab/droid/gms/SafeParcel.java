package lab.droid.gms;

import android.os.*;
import java.util.*;
import lab.droid.Droid;

/**
 * Google's SafeParcelable wire format, read and written by field number, so the app's own (possibly renamed) Play
 * services classes are understood without touching their code. An object is a header int (0xFFFF0000 | 0x4F45) and its
 * byte size, then fields: a header int (size << 16 | field number), or (0xFFFF0000 | field number) and an int size.
 */
public final class SafeParcel {
    static final int OBJECT = 0x4F45;

    /** a parsed object: each field's start position and size, read lazily from the parcel */
    public static final class R {
        final Parcel p; final Map<Integer, int[]> f = new LinkedHashMap<Integer, int[]>();
        R(Parcel p) {
            this.p = p;
            int h = p.readInt();
            int size = (h >>> 16) == 0xFFFF ? p.readInt() : h >>> 16;
            if ((h & 0xFFFF) != OBJECT) throw new BadParcelableException("not a SafeParcelable: " + Integer.toHexString(h));
            int end = p.dataPosition() + size;
            while (p.dataPosition() < end) {
                int fh = p.readInt();
                int fs = (fh >>> 16) == 0xFFFF ? p.readInt() : fh >>> 16;
                f.put(fh & 0xFFFF, new int[] { p.dataPosition(), fs });
                p.setDataPosition(p.dataPosition() + fs);
            }
            p.setDataPosition(end);
        }
        public boolean has(int id) { return f.containsKey(id); }
        private boolean at(int id) { int[] x = f.get(id); if (x == null) return false; p.setDataPosition(x[0]); return true; }
        public int i(int id, int def) { return at(id) ? p.readInt() : def; }
        public long l(int id, long def) { return at(id) ? (f.get(id)[1] >= 8 ? p.readLong() : p.readInt()) : def; }
        public boolean b(int id, boolean def) { return at(id) ? p.readInt() != 0 : def; }
        public float fl(int id, float def) { return at(id) ? p.readFloat() : def; }
        public double d(int id, double def) { return at(id) ? p.readDouble() : def; }
        public String s(int id) { return at(id) ? p.readString() : null; }
        public byte[] bytes(int id) { return at(id) ? p.createByteArray() : null; }
        public IBinder binder(int id) { return at(id) ? p.readStrongBinder() : null; }
        public Bundle bundle(int id) { return at(id) ? p.readBundle() : null; }
        public String[] strings(int id) { return at(id) ? p.createStringArray() : null; }
        public ArrayList<String> stringList(int id) { return at(id) ? p.createStringArrayList() : null; }
        /** a java List field (written with Parcel.writeList) */
        public ArrayList<?> list(int id, ClassLoader cl) { return at(id) ? p.readArrayList(cl) : null; }
        /** a nested SafeParcelable */
        public R obj(int id) { return at(id) ? new R(p) : null; }
        /** a list or array of nested SafeParcelables */
        public List<R> objs(int id) {
            if (!at(id)) return null;
            int n = p.readInt(); List<R> out = new ArrayList<R>();
            for (int k = 0; k < n; k++) { int sz = p.readInt(); if (sz == 0) { out.add(null); continue; } int pos = p.dataPosition(); out.add(new R(p)); p.setDataPosition(pos + sz); }
            return out;
        }
        /** a nested Parcelable of a known class (the runtime's own: PendingIntent, Location, Intent...) */
        public <T> T parcelable(int id, Parcelable.Creator<T> c) { return at(id) ? c.createFromParcel(p) : null; }
        public <T> List<T> parcelables(int id, Parcelable.Creator<T> c) {
            if (!at(id)) return null;
            int n = p.readInt(); List<T> out = new ArrayList<T>();
            for (int k = 0; k < n; k++) { int sz = p.readInt(); if (sz == 0) { out.add(null); continue; } int pos = p.dataPosition(); out.add(c.createFromParcel(p)); p.setDataPosition(pos + sz); }
            return out;
        }
    }

    /** read a SafeParcelable at the parcel's position */
    public static R read(Parcel p) { return new R(p); }
    /** read an AIDL "in" argument: int 0 (null) or 1, then the object */
    public static R readIn(Parcel p) { return p.readInt() != 0 ? new R(p) : null; }
    /** a SafeParcelable object of the app (any class) seen through its own writeToParcel */
    public static R of(Parcelable o) {
        if (o == null) return null;
        Parcel p = Parcel.obtain(); o.writeToParcel(p, 0); p.setDataPosition(0);
        return new R(p);
    }

    /** writes one object; end() patches its size */
    public static final class W {
        public final Parcel p; final int start;
        public W(Parcel p) { this.p = p; p.writeInt(0xFFFF0000 | OBJECT); p.writeInt(0); start = p.dataPosition(); }
        public W() { this(Parcel.obtain()); }
        private int open(int id) { p.writeInt(0xFFFF0000 | id); p.writeInt(0); return p.dataPosition(); }
        private void close(int s) { int e = p.dataPosition(); p.setDataPosition(s - 4); p.writeInt(e - s); p.setDataPosition(e); }
        public W i(int id, int v) { p.writeInt(4 << 16 | id); p.writeInt(v); return this; }
        public W l(int id, long v) { p.writeInt(8 << 16 | id); p.writeLong(v); return this; }
        public W b(int id, boolean v) { p.writeInt(4 << 16 | id); p.writeInt(v ? 1 : 0); return this; }
        public W fl(int id, float v) { p.writeInt(4 << 16 | id); p.writeFloat(v); return this; }
        public W d(int id, double v) { p.writeInt(8 << 16 | id); p.writeDouble(v); return this; }
        public W s(int id, String v) { if (v == null) return this; int s = open(id); p.writeString(v); close(s); return this; }
        public W bytes(int id, byte[] v) { if (v == null) return this; int s = open(id); p.writeByteArray(v); close(s); return this; }
        public W strings(int id, List<String> v) { if (v == null) return this; int s = open(id); p.writeStringList(v); close(s); return this; }
        public W binder(int id, IBinder v) { if (v == null) return this; int s = open(id); p.writeStrongBinder(v); close(s); return this; }
        public W bundle(int id, Bundle v) { if (v == null) return this; int s = open(id); p.writeBundle(v); close(s); return this; }
        public W parcelable(int id, Parcelable v) { if (v == null) return this; int s = open(id); v.writeToParcel(p, 0); close(s); return this; }
        /** a nested SafeParcelable, written by the caller between obj() and the returned object's end() */
        public W obj(int id) { int s = open(id); W w = new W(p); w.parent = s; return w; }
        int parent = -1;
        /** a typed list (or array) of nested objects: each written by one call of the writer */
        public interface Item<T> { void write(W into, T item); }
        public <T> W objs(int id, List<T> items, Item<T> each) {
            if (items == null) return this;
            int s = open(id); p.writeInt(items.size());
            for (T t : items) {
                if (t == null) { p.writeInt(0); continue; }
                int at = p.dataPosition(); p.writeInt(1); int st = p.dataPosition();
                W w = new W(p); each.write(w, t); w.endObject();
                int e = p.dataPosition(); p.setDataPosition(at); p.writeInt(e - st); p.setDataPosition(e);
            }
            close(s); return this;
        }
        public <T extends Parcelable> W parcelables(int id, List<T> items) {
            if (items == null) return this;
            int s = open(id); p.writeInt(items.size());
            for (T t : items) {
                if (t == null) { p.writeInt(0); continue; }
                int at = p.dataPosition(); p.writeInt(1); int st = p.dataPosition(); t.writeToParcel(p, 0);
                int e = p.dataPosition(); p.setDataPosition(at); p.writeInt(e - st); p.setDataPosition(e);
            }
            close(s); return this;
        }
        private void endObject() { int e = p.dataPosition(); p.setDataPosition(start - 4); p.writeInt(e - start); p.setDataPosition(e); }
        /** finish this object (and, for a nested one, its field); returns the parcel, positioned at 0 for a top-level object */
        public Parcel end() {
            endObject();
            if (parent >= 0) { int e = p.dataPosition(); p.setDataPosition(parent - 4); p.writeInt(e - parent); p.setDataPosition(e); }
            return p;
        }
        /** build an object of the app's class (found by name, as Play services' Parcelable class names are kept) */
        public Object make(String cls) {
            end(); p.setDataPosition(0);
            Parcelable.Creator<?> c = creator(cls);
            return c == null ? null : c.createFromParcel(p);
        }
    }

    private static final Map<String, Parcelable.Creator<?>> sCreators = new HashMap<String, Parcelable.Creator<?>>();
    public static Parcelable.Creator<?> creator(String cls) {
        synchronized (sCreators) {
            if (sCreators.containsKey(cls)) return sCreators.get(cls);
            Parcelable.Creator<?> c = null;
            try { c = (Parcelable.Creator<?>) Class.forName(cls).getField("CREATOR").get(null); }
            catch (Throwable t) { Droid.log("droid-gms: the app has no " + cls + " (" + t + ")"); }
            sCreators.put(cls, c); return c;
        }
    }
    /** a nested object of the app's class, written into an outer W: obj(id) by class */
    public static Status status(int code, String message) { return new Status(code, message); }

    /** com.google.android.gms.common.api.Status, written as Google writes it */
    public static final class Status {
        public final int code; public final String message;
        public Status(int code, String message) { this.code = code; this.message = message; }
        public void into(W w) { w.i(1000, 1).i(1, code).s(2, message); }
        /** as an AIDL "in" argument */
        public void writeIn(Parcel p) { p.writeInt(1); W w = new W(p); into(w); w.end(); }
        public Object make() { W w = new W(); into(w); return w.make("com.google.android.gms.common.api.Status"); }
    }
    public static final int SUCCESS = 0, SERVICE_MISSING = 1, RESOLUTION_REQUIRED = 6, NETWORK_ERROR = 7, INTERNAL_ERROR = 8,
            DEVELOPER_ERROR = 10, ERROR = 13, INTERRUPTED = 14, TIMEOUT = 15, CANCELED = 16, API_NOT_CONNECTED = 17;
}
