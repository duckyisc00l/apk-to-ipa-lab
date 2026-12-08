package android.util;

import java.util.*;

public class LruCache<K, V> {
    private final LinkedHashMap<K, V> map;
    private int size, maxSize, putCount, createCount, evictionCount, hitCount, missCount;
    public LruCache(int maxSize) { if (maxSize <= 0) throw new IllegalArgumentException("maxSize <= 0"); this.maxSize = maxSize; map = new LinkedHashMap<K, V>(0, 0.75f, true); }
    public void resize(int maxSize) { synchronized (this) { this.maxSize = maxSize; } trimToSize(maxSize); }
    public final V get(K key) {
        V v;
        synchronized (this) { v = map.get(key); if (v != null) { hitCount++; return v; } missCount++; }
        V created = create(key); if (created == null) return null;
        synchronized (this) { createCount++; v = map.put(key, created); if (v != null) map.put(key, v); else size += safeSizeOf(key, created); }
        if (v != null) { entryRemoved(false, key, created, v); return v; }
        trimToSize(maxSize); return created;
    }
    public final V put(K key, V value) {
        V prev;
        synchronized (this) { putCount++; size += safeSizeOf(key, value); prev = map.put(key, value); if (prev != null) size -= safeSizeOf(key, prev); }
        if (prev != null) entryRemoved(false, key, prev, value);
        trimToSize(maxSize); return prev;
    }
    public void trimToSize(int max) {
        while (true) {
            K k; V v;
            synchronized (this) { if (size <= max || map.isEmpty()) break; Map.Entry<K, V> e = map.entrySet().iterator().next(); k = e.getKey(); v = e.getValue(); map.remove(k); size -= safeSizeOf(k, v); evictionCount++; }
            entryRemoved(true, k, v, null);
        }
    }
    public final V remove(K key) { V p; synchronized (this) { p = map.remove(key); if (p != null) size -= safeSizeOf(key, p); } if (p != null) entryRemoved(false, key, p, null); return p; }
    protected void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {}
    protected V create(K key) { return null; }
    private int safeSizeOf(K k, V v) { int r = sizeOf(k, v); if (r < 0) throw new IllegalStateException("Negative size: " + k + "=" + v); return r; }
    protected int sizeOf(K key, V value) { return 1; }
    public final void evictAll() { trimToSize(-1); }
    public synchronized final int size() { return size; }
    public synchronized final int maxSize() { return maxSize; }
    public synchronized final int hitCount() { return hitCount; }
    public synchronized final int missCount() { return missCount; }
    public synchronized final int createCount() { return createCount; }
    public synchronized final int putCount() { return putCount; }
    public synchronized final int evictionCount() { return evictionCount; }
    public synchronized final Map<K, V> snapshot() { return new LinkedHashMap<K, V>(map); }
}
