package android.content;

import java.util.*;

public final class ContentValues {
    public static final android.os.Parcelable.Creator<ContentValues> CREATOR = new android.os.Parcel.lab$Ref<ContentValues>(ContentValues.class);
    private final LinkedHashMap<String, Object> mValues = new LinkedHashMap<String, Object>();
    public ContentValues() {}
    public ContentValues(int size) {}
    public ContentValues(ContentValues from) { mValues.putAll(from.mValues); }
    public void put(String k, String v) { mValues.put(k, v); }
    public void put(String k, Byte v) { mValues.put(k, v); }
    public void put(String k, Short v) { mValues.put(k, v); }
    public void put(String k, Integer v) { mValues.put(k, v); }
    public void put(String k, Long v) { mValues.put(k, v); }
    public void put(String k, Float v) { mValues.put(k, v); }
    public void put(String k, Double v) { mValues.put(k, v); }
    public void put(String k, Boolean v) { mValues.put(k, v); }
    public void put(String k, byte[] v) { mValues.put(k, v); }
    public void putNull(String k) { mValues.put(k, null); }
    public void putAll(ContentValues o) { mValues.putAll(o.mValues); }
    public int size() { return mValues.size(); }
    public boolean isEmpty() { return mValues.isEmpty(); }
    public void remove(String k) { mValues.remove(k); }
    public void clear() { mValues.clear(); }
    public boolean containsKey(String k) { return mValues.containsKey(k); }
    public Object get(String k) { return mValues.get(k); }
    public String getAsString(String k) { Object v = mValues.get(k); return v == null ? null : v.toString(); }
    public Long getAsLong(String k) { Object v = mValues.get(k); return v == null ? null : v instanceof Number ? ((Number) v).longValue() : Long.valueOf(v.toString()); }
    public Integer getAsInteger(String k) { Object v = mValues.get(k); return v == null ? null : v instanceof Number ? ((Number) v).intValue() : Integer.valueOf(v.toString()); }
    public Short getAsShort(String k) { Integer i = getAsInteger(k); return i == null ? null : i.shortValue(); }
    public Byte getAsByte(String k) { Integer i = getAsInteger(k); return i == null ? null : i.byteValue(); }
    public Double getAsDouble(String k) { Object v = mValues.get(k); return v == null ? null : v instanceof Number ? ((Number) v).doubleValue() : Double.valueOf(v.toString()); }
    public Float getAsFloat(String k) { Double d = getAsDouble(k); return d == null ? null : d.floatValue(); }
    public Boolean getAsBoolean(String k) { Object v = mValues.get(k); return v == null ? null : v instanceof Boolean ? (Boolean) v : v instanceof Number ? ((Number) v).intValue() != 0 : Boolean.valueOf(v.toString()); }
    public byte[] getAsByteArray(String k) { Object v = mValues.get(k); return v instanceof byte[] ? (byte[]) v : null; }
    public Set<Map.Entry<String, Object>> valueSet() { return mValues.entrySet(); }
    public Set<String> keySet() { return mValues.keySet(); }
    public String toString() { return mValues.toString(); }
}
