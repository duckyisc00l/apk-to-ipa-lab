package android.util;

public class SparseIntArray implements Cloneable {
    private final SparseArray<Integer> a = new SparseArray<Integer>();
    public SparseIntArray() {}
    public SparseIntArray(int c) {}
    public SparseIntArray clone() { SparseIntArray c = new SparseIntArray(); for (int i = 0; i < size(); i++) c.put(keyAt(i), valueAt(i)); return c; }
    public int get(int k) { return get(k, 0); }
    public int get(int k, int d) { Integer v = a.get(k); return v == null ? d : v; }
    public void put(int k, int v) { a.put(k, v); }
    public void append(int k, int v) { a.put(k, v); }
    public void delete(int k) { a.delete(k); }
    public void removeAt(int i) { a.removeAt(i); }
    public int size() { return a.size(); }
    public int keyAt(int i) { return a.keyAt(i); }
    public int valueAt(int i) { return a.valueAt(i); }
    public void setValueAt(int i, int v) { a.setValueAt(i, v); }
    public int indexOfKey(int k) { return a.indexOfKey(k); }
    public int indexOfValue(int v) { for (int i = 0; i < size(); i++) if (valueAt(i) == v) return i; return -1; }
    public void clear() { a.clear(); }
    public int[] copyKeys() { int[] r = new int[size()]; for (int i = 0; i < r.length; i++) r[i] = keyAt(i); return r; }
    public String toString() { return a.toString(); }
}
