package android.util;

import java.util.*;

public final class ArrayMap<K, V> extends LinkedHashMap<K, V> {
    public ArrayMap() {}
    public ArrayMap(int capacity) { super(Math.max(capacity, 1)); }
    public ArrayMap(ArrayMap<K, V> m) { super(m); }
    public K keyAt(int i) { int n = 0; for (K k : keySet()) if (n++ == i) return k; throw new ArrayIndexOutOfBoundsException(i); }
    public V valueAt(int i) { return get(keyAt(i)); }
    public V setValueAt(int i, V v) { return put(keyAt(i), v); }
    public V removeAt(int i) { return remove(keyAt(i)); }
    public int indexOfKey(Object key) { int n = 0; for (K k : keySet()) { if (k == null ? key == null : k.equals(key)) return n; n++; } return -1; }
    public int indexOfValue(Object v) { int n = 0; for (V x : values()) { if (x == null ? v == null : x.equals(v)) return n; n++; } return -1; }
    public void ensureCapacity(int c) {}
    public void putAll(ArrayMap<? extends K, ? extends V> m) { super.putAll(m); }
    public boolean containsAll(Collection<?> c) { return keySet().containsAll(c); }
    public boolean removeAll(Collection<?> c) { return keySet().removeAll(c); }
    public boolean retainAll(Collection<?> c) { return keySet().retainAll(c); }
}
