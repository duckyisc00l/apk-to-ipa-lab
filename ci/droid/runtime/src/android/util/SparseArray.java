package android.util;

import java.util.*;

public class SparseArray<E> implements Cloneable {
    private TreeMap<Integer, E> m = new TreeMap<Integer, E>();
    public SparseArray() {}
    public SparseArray(int capacity) {}
    @SuppressWarnings("unchecked") public SparseArray<E> clone() { SparseArray<E> c = new SparseArray<E>(); c.m = new TreeMap<Integer, E>(m); return c; }
    public E get(int key) { return m.get(key); }
    public E get(int key, E def) { E v = m.get(key); return v == null && !m.containsKey(key) ? def : v; }
    public void put(int key, E value) { m.put(key, value); }
    public void append(int key, E value) { m.put(key, value); }
    public void delete(int key) { m.remove(key); }
    public void remove(int key) { m.remove(key); }
    public void removeAt(int index) { m.remove(keyAt(index)); }
    public void removeAtRange(int index, int size) { for (int i = 0; i < size && index < m.size(); i++) removeAt(index); }
    public boolean contains(int key) { return m.containsKey(key); }
    public int size() { return m.size(); }
    private Integer[] keys() { return m.keySet().toArray(new Integer[0]); }
    public int keyAt(int index) { return keys()[index]; }
    public E valueAt(int index) { return m.get(keyAt(index)); }
    public void setValueAt(int index, E value) { m.put(keyAt(index), value); }
    public int indexOfKey(int key) { int i = 0; for (Integer k : m.keySet()) { if (k == key) return i; if (k > key) return ~i; i++; } return ~i; }
    public int indexOfValue(E value) { int i = 0; for (E v : m.values()) { if (v == value) return i; i++; } return -1; }
    public void clear() { m.clear(); }
    public boolean contentEquals(SparseArray<?> o) { return o != null && m.equals(o.m); }
    public String toString() { return m.toString(); }
}
