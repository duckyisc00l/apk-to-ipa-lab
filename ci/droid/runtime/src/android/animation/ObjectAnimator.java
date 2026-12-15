package android.animation;

import android.util.Property;
import java.lang.reflect.Method;
import lab.droid.Droid;

/** Animates a property by its setter (setAlpha, setTranslationX ...) or a Property object. */
public final class ObjectAnimator extends ValueAnimator {
    private Object mTarget;
    public ObjectAnimator() {}
    public static ObjectAnimator ofFloat(Object target, String prop, float... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(PropertyValuesHolder.ofFloat(prop, v)); return a; }
    public static <T> ObjectAnimator ofFloat(T target, Property<T, Float> prop, float... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(PropertyValuesHolder.ofFloat(prop, v)); return a; }
    /** as Android: x and y follow the path at even speed */
    public static ObjectAnimator ofFloat(Object target, String xProp, String yProp, android.graphics.Path path) { float[][] s = new LabPathMotion(path).samples(64); return ofPropertyValuesHolder(target, PropertyValuesHolder.ofFloat(xProp, s[0]), PropertyValuesHolder.ofFloat(yProp, s[1])); }
    public static <T> ObjectAnimator ofFloat(T target, Property<T, Float> xProp, Property<T, Float> yProp, android.graphics.Path path) { float[][] s = new LabPathMotion(path).samples(64); return ofPropertyValuesHolder(target, PropertyValuesHolder.ofFloat(xProp, s[0]), PropertyValuesHolder.ofFloat(yProp, s[1])); }
    public static ObjectAnimator ofInt(Object target, String xProp, String yProp, android.graphics.Path path) { float[][] s = new LabPathMotion(path).samples(64); return ofPropertyValuesHolder(target, PropertyValuesHolder.ofInt(xProp, lab$ints(s[0])), PropertyValuesHolder.ofInt(yProp, lab$ints(s[1]))); }
    public static <T> ObjectAnimator ofInt(T target, Property<T, Integer> xProp, Property<T, Integer> yProp, android.graphics.Path path) { float[][] s = new LabPathMotion(path).samples(64); return ofPropertyValuesHolder(target, PropertyValuesHolder.ofInt(xProp, lab$ints(s[0])), PropertyValuesHolder.ofInt(yProp, lab$ints(s[1]))); }
    private static int[] lab$ints(float[] f) { int[] r = new int[f.length]; for (int i = 0; i < f.length; i++) r[i] = Math.round(f[i]); return r; }
    public static ObjectAnimator ofObject(Object target, String prop, TypeConverter<android.graphics.PointF, ?> conv, android.graphics.Path path) { return ofPropertyValuesHolder(target, PropertyValuesHolder.ofObject(prop, conv, path)); }
    public static <T, V> ObjectAnimator ofObject(T target, Property<T, V> prop, TypeConverter<android.graphics.PointF, V> conv, android.graphics.Path path) { return ofPropertyValuesHolder(target, PropertyValuesHolder.ofObject(prop, conv, path)); }
    @SafeVarargs public static <T, V, P> ObjectAnimator ofObject(T target, Property<T, P> prop, TypeConverter<V, P> conv, TypeEvaluator<V> e, V... v) { return ofPropertyValuesHolder(target, PropertyValuesHolder.ofObject(prop, conv, e, v)); }
    public static ObjectAnimator ofInt(Object target, String prop, int... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(PropertyValuesHolder.ofInt(prop, v)); return a; }
    public static <T> ObjectAnimator ofInt(T target, Property<T, Integer> prop, int... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(PropertyValuesHolder.ofInt(prop, v)); return a; }
    public static ObjectAnimator ofArgb(Object target, String prop, int... v) { ObjectAnimator a = ofInt(target, prop, v); a.setEvaluator(ArgbEvaluator.getInstance()); return a; }
    public static <T> ObjectAnimator ofArgb(T target, Property<T, Integer> prop, int... v) { ObjectAnimator a = ofInt(target, prop, v); a.setEvaluator(ArgbEvaluator.getInstance()); return a; }
    @SafeVarargs public static <T, V> ObjectAnimator ofObject(T target, Property<T, V> prop, TypeEvaluator<V> e, V... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(PropertyValuesHolder.ofObject(prop, e, v)); return a; }
    public static ObjectAnimator ofObject(Object target, String prop, TypeEvaluator e, Object... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(PropertyValuesHolder.ofObject(prop, e, v)); return a; }
    public static ObjectAnimator ofPropertyValuesHolder(Object target, PropertyValuesHolder... v) { ObjectAnimator a = new ObjectAnimator(); a.mTarget = target; a.setValues(v); return a; }
    private String mPropertyName;   // as Android, kept for an animator with no values yet (Material's motion specs are just names and timings)
    public void setPropertyName(String n) { mPropertyName = n; if (mValues != null && mValues.length > 0) mValues[0].setPropertyName(n); }
    public void setProperty(Property p) { if (p != null) mPropertyName = p.getName(); if (mValues != null && mValues.length > 0) mValues[0].setProperty(p); }
    public String getPropertyName() { return mValues == null || mValues.length == 0 ? mPropertyName : mValues[0].getPropertyName(); }
    @Override public void setIntValues(int... v) { boolean fresh = mValues == null || mValues.length == 0; super.setIntValues(v); lab$named(fresh); }
    @Override public void setFloatValues(float... v) { boolean fresh = mValues == null || mValues.length == 0; super.setFloatValues(v); lab$named(fresh); }
    @Override public void setObjectValues(Object... v) { boolean fresh = mValues == null || mValues.length == 0; super.setObjectValues(v); lab$named(fresh); }
    private void lab$named(boolean fresh) { if (fresh && mPropertyName != null && mValues != null && mValues.length > 0) mValues[0].setPropertyName(mPropertyName); }
    public Object getTarget() { return mTarget; }
    @Override public void setTarget(Object t) { mTarget = t; }
    public void setAutoCancel(boolean c) {}
    @Override public ObjectAnimator setDuration(long d) { super.setDuration(d); return this; }
    @Override void lab$setupStart() {
        // a single value means "from the current value to this one"
        if (mValues == null) return;
        for (PropertyValuesHolder p : mValues) if (p.mValues != null && p.mValues.length == 1) {
            Object cur = get(p); if (cur != null) p.mValues = new Object[] { cur, p.mValues[0] };
        }
    }
    @SuppressWarnings("unchecked")
    private Object get(PropertyValuesHolder p) {
        try {
            if (p.mProperty != null) return p.mProperty.get(mTarget);
            String n = p.mName; if (n == null || n.isEmpty()) return null;
            Method m = mTarget.getClass().getMethod("get" + Character.toUpperCase(n.charAt(0)) + n.substring(1));
            return m.invoke(mTarget);
        } catch (Throwable t) { return null; }
    }
    @SuppressWarnings("unchecked")
    @Override void animateValue(float f) {
        if (mTarget == null || mValues == null) return;
        for (PropertyValuesHolder p : mValues) {
            Object v = p.valueAt(f);
            try {
                if (p.mProperty != null) { p.mProperty.set(mTarget, v); continue; }
                String n = p.mName;
                if (n == null || n.isEmpty()) continue;   // a holder with no name and no Property animates nothing (as Android)
                Method m = lab$setter(mTarget.getClass(), n);
                if (m == null) { Droid.missing("ObjectAnimator property " + n + " on " + mTarget.getClass().getName()); continue; }
                Class<?> t = m.getParameterTypes()[0];
                if (t == float.class) m.invoke(mTarget, ((Number) v).floatValue());
                else if (t == int.class) m.invoke(mTarget, ((Number) v).intValue());
                else m.invoke(mTarget, v);
            } catch (Throwable e) { Droid.missing("ObjectAnimator " + p.mName + ": " + e); }
        }
    }
    // the setter per class and name, found once: looking through every method each frame cost far more than the frame
    private static final java.util.Map<Class<?>, java.util.Map<String, Method>> SETTERS = new java.util.HashMap<Class<?>, java.util.Map<String, Method>>();
    private static final Method NONE; static { Method x = null; try { x = Object.class.getMethod("hashCode"); } catch (NoSuchMethodException e) { } NONE = x; }
    private static Method lab$setter(Class<?> c, String n) {
        synchronized (SETTERS) {
            java.util.Map<String, Method> byName = SETTERS.get(c);
            if (byName == null) { byName = new java.util.HashMap<String, Method>(); SETTERS.put(c, byName); }
            Method m = byName.get(n);
            if (m == null) {
                String setter = "set" + Character.toUpperCase(n.charAt(0)) + n.substring(1);
                for (Method x : c.getMethods()) if (x.getName().equals(setter) && x.getParameterTypes().length == 1) { m = x; break; }
                byName.put(n, m == null ? NONE : m);
            }
            return m == NONE ? null : m;
        }
    }
    @Override public ObjectAnimator clone() { return (ObjectAnimator) super.clone(); }
}
