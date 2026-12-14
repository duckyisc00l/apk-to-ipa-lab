package android.os;

import java.io.Serializable;
import java.util.*;

public class BaseBundle {
    final LinkedHashMap<String, Object> mMap = new LinkedHashMap<String, Object>();
    BaseBundle() {}
    /** any value, as it is (the runtime's own framework classes that are parcelled as a Bundle on Android) */
    public void lab$putAny(String k, Object v) { mMap.put(k, v); }
    public int size() { return mMap.size(); }
    public boolean isEmpty() { return mMap.isEmpty(); }
    public void clear() { mMap.clear(); }
    public boolean containsKey(String k) { return mMap.containsKey(k); }
    @Deprecated public Object get(String k) { return mMap.get(k); }
    public void remove(String k) { mMap.remove(k); }
    public Set<String> keySet() { return mMap.keySet(); }
    public void putAll(PersistableBundle b) { mMap.putAll(b.mMap); }
    public void lab$put(String k, Object v) { mMap.put(k, v); }
    public void putBoolean(String k, boolean v) { mMap.put(k, v); }
    public void putInt(String k, int v) { mMap.put(k, v); }
    public void putLong(String k, long v) { mMap.put(k, v); }
    public void putDouble(String k, double v) { mMap.put(k, v); }
    public void putString(String k, String v) { mMap.put(k, v); }
    public void putBooleanArray(String k, boolean[] v) { mMap.put(k, v); }
    public void putIntArray(String k, int[] v) { mMap.put(k, v); }
    public void putLongArray(String k, long[] v) { mMap.put(k, v); }
    public void putDoubleArray(String k, double[] v) { mMap.put(k, v); }
    public void putStringArray(String k, String[] v) { mMap.put(k, v); }
    private <T> T as(String k, Class<T> c, T d) { Object o = mMap.get(k); return c.isInstance(o) ? c.cast(o) : d; }
    public boolean getBoolean(String k) { return getBoolean(k, false); }
    public boolean getBoolean(String k, boolean d) { return as(k, Boolean.class, d); }
    public int getInt(String k) { return getInt(k, 0); }
    public int getInt(String k, int d) { Object o = mMap.get(k); return o instanceof Integer ? (Integer) o : d; }
    public long getLong(String k) { return getLong(k, 0L); }
    public long getLong(String k, long d) { Object o = mMap.get(k); return o instanceof Long ? (Long) o : d; }
    public double getDouble(String k) { return getDouble(k, 0.0); }
    public double getDouble(String k, double d) { Object o = mMap.get(k); return o instanceof Double ? (Double) o : d; }
    public String getString(String k) { Object o = mMap.get(k); return o instanceof String ? (String) o : null; }
    public String getString(String k, String d) { String s = getString(k); return s == null ? d : s; }
    public boolean[] getBooleanArray(String k) { return as(k, boolean[].class, null); }
    public int[] getIntArray(String k) { return as(k, int[].class, null); }
    public long[] getLongArray(String k) { return as(k, long[].class, null); }
    public double[] getDoubleArray(String k) { return as(k, double[].class, null); }
    public String[] getStringArray(String k) { return as(k, String[].class, null); }
}
