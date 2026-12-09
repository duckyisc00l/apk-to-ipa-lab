package android.util;

public class SparseBooleanArray implements Cloneable {
    private final SparseArray<Boolean> a = new SparseArray<Boolean>();
    public SparseBooleanArray() {}
    public SparseBooleanArray(int c) {}
    public SparseBooleanArray clone() { SparseBooleanArray c = new SparseBooleanArray(); for (int i = 0; i < size(); i++) c.put(keyAt(i), valueAt(i)); return c; }
    public boolean get(int k) { return get(k, false); }
    public boolean get(int k, boolean d) { Boolean v = a.get(k); return v == null ? d : v; }
    public void put(int k, boolean v) { a.put(k, v); }
    public void append(int k, boolean v) { a.put(k, v); }
    public void delete(int k) { a.delete(k); }
    public void removeAt(int i) { a.removeAt(i); }
    public int size() { return a.size(); }
    public int keyAt(int i) { return a.keyAt(i); }
    public boolean valueAt(int i) { return a.valueAt(i); }
    public void setValueAt(int i, boolean v) { a.setValueAt(i, v); }
    public int indexOfKey(int k) { return a.indexOfKey(k); }
    public int indexOfValue(boolean v) { for (int i = 0; i < size(); i++) if (valueAt(i) == v) return i; return -1; }
    public void clear() { a.clear(); }
    public String toString() { return a.toString(); }
}
