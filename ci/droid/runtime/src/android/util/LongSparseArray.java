package android.util;

import java.util.*;

public class LongSparseArray<E> implements Cloneable {
    private TreeMap<Long, E> m = new TreeMap<Long, E>();
    public LongSparseArray() {}
    public LongSparseArray(int c) {}
    public LongSparseArray<E> clone() { LongSparseArray<E> c = new LongSparseArray<E>(); c.m = new TreeMap<Long, E>(m); return c; }
    public E get(long k) { return m.get(k); }
    public E get(long k, E d) { E v = m.get(k); return v == null ? d : v; }
    public void put(long k, E v) { m.put(k, v); }
    public void append(long k, E v) { m.put(k, v); }
    public void delete(long k) { m.remove(k); }
    public void remove(long k) { m.remove(k); }
    public void removeAt(int i) { m.remove(keyAt(i)); }
    public int size() { return m.size(); }
    public long keyAt(int i) { return m.keySet().toArray(new Long[0])[i]; }
    public E valueAt(int i) { return m.get(keyAt(i)); }
    public void setValueAt(int i, E v) { m.put(keyAt(i), v); }
    public int indexOfKey(long k) { int i = 0; for (Long x : m.keySet()) { if (x == k) return i; i++; } return -1; }
    public int indexOfValue(E v) { int i = 0; for (E x : m.values()) { if (x == v) return i; i++; } return -1; }
    public void clear() { m.clear(); }
}
