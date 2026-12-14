package lab.j8;

import java.util.Map;
import java.util.WeakHashMap;

/** java.lang.ClassValue, which MobiVM's runtime lacks (Rewrite points apps here): one lazily computed value per class.
 *  Like the JDK, a value is computed outside the lock and the first one stored wins; a computeValue that throws stores nothing. */
public abstract class ClassValue<T> {
    private static final Object NULL = new Object();
    private final Map<Class<?>, Object> values = new WeakHashMap<Class<?>, Object>();
    protected ClassValue() {}
    protected abstract T computeValue(Class<?> type);
    @SuppressWarnings("unchecked")
    public T get(Class<?> type) {
        if (type == null) throw new NullPointerException();
        synchronized (values) { Object v = values.get(type); if (v != null) return v == NULL ? null : (T) v; }
        T computed = computeValue(type);
        synchronized (values) {
            Object v = values.get(type);
            if (v != null) return v == NULL ? null : (T) v;
            values.put(type, computed == null ? NULL : computed);
        }
        return computed;
    }
    public void remove(Class<?> type) { synchronized (values) { values.remove(type); } }
}
