package android.util;

import java.util.*;

public final class ArraySet<E> extends LinkedHashSet<E> {
    public ArraySet() {}
    public ArraySet(int capacity) { super(Math.max(capacity, 1)); }
    public ArraySet(ArraySet<E> s) { super(s); }
    public ArraySet(Collection<? extends E> c) { super(c); }
    public E valueAt(int i) { int n = 0; for (E e : this) if (n++ == i) return e; throw new ArrayIndexOutOfBoundsException(i); }
    public E removeAt(int i) { E e = valueAt(i); remove(e); return e; }
    public int indexOf(Object key) { int n = 0; for (E e : this) { if (e == null ? key == null : e.equals(key)) return n; n++; } return -1; }
    public void ensureCapacity(int c) {}
    public void addAll(ArraySet<? extends E> a) { super.addAll(a); }
}
