package lab.j8;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

/** java.lang.reflect.Parameter, which MobiVM's runtime lacks (Rewrite points apps here). Names are arg0, arg1 ...,
 *  as on a JDK class compiled without -parameters (Android's dex keeps no names either). getDeclaringExecutable gives
 *  the Method or Constructor as an AccessibleObject, which is what Rewrite turns Executable into. */
public final class Parameter implements AnnotatedElement {
    private final AccessibleObject owner;
    private final int index;
    Parameter(AccessibleObject owner, int index) { this.owner = owner; this.index = index; }

    public static Parameter[] of(AccessibleObject e) {
        int n = types(e).length;
        Parameter[] r = new Parameter[n];
        for (int i = 0; i < n; i++) r[i] = new Parameter(e, i);
        return r;
    }
    static Class<?>[] types(AccessibleObject e) {
        if (e instanceof Method) return ((Method) e).getParameterTypes();
        if (e instanceof Constructor) return ((Constructor<?>) e).getParameterTypes();
        throw new IllegalArgumentException(String.valueOf(e));
    }
    static Type[] generic(AccessibleObject e) {
        Type[] t = e instanceof Method ? ((Method) e).getGenericParameterTypes() : ((Constructor<?>) e).getGenericParameterTypes();
        return t.length == types(e).length ? t : types(e);   // inner-class constructors: the JDK falls back the same way
    }
    static Annotation[][] annotations(AccessibleObject e) {
        return e instanceof Method ? ((Method) e).getParameterAnnotations() : ((Constructor<?>) e).getParameterAnnotations();
    }
    static boolean varArgs(AccessibleObject e) { return e instanceof Method ? ((Method) e).isVarArgs() : ((Constructor<?>) e).isVarArgs(); }

    public String getName() { return "arg" + index; }
    public boolean isNamePresent() { return false; }
    public int getModifiers() { return 0; }
    public AccessibleObject getDeclaringExecutable() { return owner; }
    public Class<?> getType() { return types(owner)[index]; }
    public Type getParameterizedType() { return generic(owner)[index]; }
    public boolean isImplicit() { return false; }
    public boolean isSynthetic() { return false; }
    public boolean isVarArgs() { return varArgs(owner) && index == types(owner).length - 1; }
    private Annotation[] own() {
        Annotation[][] a = annotations(owner);
        int shift = a.length - types(owner).length;   // some runtimes leave out implicit parameters
        int i = index + Math.min(0, shift);
        return i >= 0 && i < a.length ? a[i] : new Annotation[0];
    }
    @SuppressWarnings("unchecked")
    public <T extends Annotation> T getAnnotation(Class<T> c) {
        if (c == null) throw new NullPointerException();
        for (Annotation a : own()) if (c.isInstance(a)) return (T) a;
        return null;
    }
    @SuppressWarnings("unchecked")
    public <T extends Annotation> T[] getAnnotationsByType(Class<T> c) {
        List<T> l = new ArrayList<T>();
        for (Annotation a : own()) if (c.isInstance(a)) l.add((T) a);
        return l.toArray((T[]) Array.newInstance(c, l.size()));
    }
    public <T extends Annotation> T getDeclaredAnnotation(Class<T> c) { return getAnnotation(c); }
    public <T extends Annotation> T[] getDeclaredAnnotationsByType(Class<T> c) { return getAnnotationsByType(c); }
    public Annotation[] getAnnotations() { return own().clone(); }
    public Annotation[] getDeclaredAnnotations() { return own().clone(); }
    public boolean isAnnotationPresent(Class<? extends Annotation> c) { return getAnnotation(c) != null; }
    private static String typeName(Class<?> c) { String dims = ""; while (c.isArray()) { dims += "[]"; c = c.getComponentType(); } return c.getName() + dims; }
    @Override public boolean equals(Object o) { return o instanceof Parameter && ((Parameter) o).owner.equals(owner) && ((Parameter) o).index == index; }
    @Override public int hashCode() { return owner.hashCode() ^ index; }
    @Override public String toString() {
        Type t = getParameterizedType();
        String n = t instanceof Class ? typeName((Class<?>) t) : t.toString();
        if (isVarArgs()) n = n.replaceFirst("\\[\\]$", "...");
        return n + " " + getName();
    }
}
