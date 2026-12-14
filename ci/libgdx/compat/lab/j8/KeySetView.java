package lab.j8;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/** ConcurrentHashMap.KeySetView, which MobiVM's runtime lacks although its ConcurrentHashMap names it (keySet(),
 *  newKeySet()). Rewrite points the type here and J8's helpers make one over the map. Only Java 7 APIs are used. */
public class KeySetView<K, V> extends AbstractSet<K> implements java.io.Serializable {
    private static final long serialVersionUID = 7249069246763182397L;
    final ConcurrentHashMap<K, V> map;
    private final V value;
    public KeySetView(ConcurrentHashMap<K, V> map, V value) { this.map = map; this.value = value; }
    public ConcurrentHashMap<K, V> getMap() { return map; }
    public V getMappedValue() { return value; }
    public int size() { return map.size(); }
    public boolean isEmpty() { return map.isEmpty(); }
    public boolean contains(Object o) { return map.containsKey(o); }
    public boolean remove(Object o) { return map.remove(o) != null; }
    public void clear() { map.clear(); }
    public Iterator<K> iterator() { return ((Map<K, V>) map).keySet().iterator(); }
    public boolean add(K e) { if (value == null) throw new UnsupportedOperationException(); return map.putIfAbsent(e, value) == null; }
    public boolean addAll(Collection<? extends K> c) {
        if (value == null) throw new UnsupportedOperationException();
        boolean added = false; for (K e : c) if (map.putIfAbsent(e, value) == null) added = true;
        return added;
    }
    public void forEach(lab.j8.function.Consumer<? super K> action) { if (action == null) throw new NullPointerException(); for (K k : this) action.accept(k); }
    public boolean removeIf(lab.j8.function.Predicate<? super K> filter) {
        if (filter == null) throw new NullPointerException();
        boolean removed = false; for (Iterator<K> it = iterator(); it.hasNext();) if (filter.test(it.next())) { it.remove(); removed = true; }
        return removed;
    }
}
