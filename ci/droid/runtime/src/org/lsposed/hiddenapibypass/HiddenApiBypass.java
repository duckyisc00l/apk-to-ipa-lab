package org.lsposed.hiddenapibypass;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/**
 * Stand-in for LSPosed's HiddenApiBypass. The real one reads Android's runtime (ART) memory through Unsafe to lift
 * the hidden-API rules; there is no ART here and no hidden-API rules either, so plain reflection does the same job.
 * The runtime provides this class, so the app's own copy is dropped at build time.
 */
public final class HiddenApiBypass {
    private HiddenApiBypass() {}

    /** the real one's handle on ART memory; apps whose shrinker inlined addHiddenApiExemptions read it (NeoStore). Never used here. */
    public static sun.misc.Unsafe unsafe;

    /** the shape a shrinker leaves after inlining invoke(VMRuntime.class, ...) into the app: getRuntime, then
     *  setHiddenApiExemptions on what it returned. There are no hidden-API rules here, so both answer without doing anything. */
    public static Object invoke(Object thiz, String name, Object[] args) { return "getRuntime".equals(name) ? new Object() : null; }

    /** every method and constructor of the class (the real one returns List&lt;Executable&gt;) */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static List getDeclaredMethods(Class<?> clazz) {
        List l = new ArrayList();
        for (Method m : clazz.getDeclaredMethods()) l.add(m);
        for (Constructor<?> c : clazz.getDeclaredConstructors()) l.add(c);
        return l;
    }

    public static Method getDeclaredMethod(Class<?> clazz, String name, Class<?>... types) throws NoSuchMethodException {
        Method m = clazz.getDeclaredMethod(name, types); m.setAccessible(true); return m;
    }

    public static Constructor<?> getDeclaredConstructor(Class<?> clazz, Class<?>... types) throws NoSuchMethodException {
        Constructor<?> c = clazz.getDeclaredConstructor(types); c.setAccessible(true); return c;
    }

    public static Object newInstance(Class<?> clazz, Object... args) throws ReflectiveOperationException {
        for (Constructor<?> c : clazz.getDeclaredConstructors()) {
            if (fits(c.getParameterTypes(), args)) { c.setAccessible(true); return c.newInstance(args); }
        }
        throw new NoSuchMethodException("no constructor of " + clazz.getName() + " takes these arguments");
    }

    public static Object invoke(Class<?> clazz, Object thiz, String name, Object... args) throws ReflectiveOperationException {
        for (Class<?> k = clazz; k != null; k = k.getSuperclass()) {
            for (Method m : k.getDeclaredMethods()) {
                if (m.getName().equals(name) && fits(m.getParameterTypes(), args) && (thiz != null) != Modifier.isStatic(m.getModifiers())) {
                    m.setAccessible(true); return m.invoke(thiz, args);
                }
            }
        }
        throw new NoSuchMethodException(clazz.getName() + "." + name);
    }

    public static List<Field> getInstanceFields(Class<?> clazz) { return fields(clazz, false); }
    public static List<Field> getStaticFields(Class<?> clazz) { return fields(clazz, true); }

    public static boolean setHiddenApiExemptions(String... prefixes) { return true; }
    public static boolean addHiddenApiExemptions(String... prefixes) { return true; }
    public static boolean clearHiddenApiExemptions() { return true; }

    private static List<Field> fields(Class<?> clazz, boolean statics) {
        List<Field> l = new ArrayList<Field>();
        for (Field f : clazz.getDeclaredFields()) if (Modifier.isStatic(f.getModifiers()) == statics) { f.setAccessible(true); l.add(f); }
        return l;
    }

    private static boolean fits(Class<?>[] types, Object[] args) {
        int n = args == null ? 0 : args.length;
        if (types.length != n) return false;
        for (int i = 0; i < n; i++) {
            Class<?> t = box(types[i]);
            if (args[i] == null ? types[i].isPrimitive() : !t.isInstance(args[i])) return false;
        }
        return true;
    }

    private static Class<?> box(Class<?> t) {
        if (!t.isPrimitive()) return t;
        if (t == int.class) return Integer.class; if (t == long.class) return Long.class; if (t == boolean.class) return Boolean.class;
        if (t == float.class) return Float.class; if (t == double.class) return Double.class; if (t == byte.class) return Byte.class;
        if (t == short.class) return Short.class; if (t == char.class) return Character.class; return Void.class;
    }
}
