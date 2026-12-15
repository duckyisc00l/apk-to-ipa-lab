package android.animation;

import android.util.Property;

public class PropertyValuesHolder implements Cloneable {
    String mName; Property mProperty; Object[] mValues; TypeEvaluator mEval; boolean mInt; TypeConverter mConv;
    PropertyValuesHolder(String name) { mName = name; }
    public static PropertyValuesHolder ofFloat(String name, float... v) { PropertyValuesHolder p = new PropertyValuesHolder(name); p.setFloatValues(v); return p; }
    public static PropertyValuesHolder ofFloat(Property<?, Float> prop, float... v) { PropertyValuesHolder p = ofFloat(prop == null ? "" : prop.getName(), v); p.mProperty = prop; return p; }
    public static PropertyValuesHolder ofInt(String name, int... v) { PropertyValuesHolder p = new PropertyValuesHolder(name); p.setIntValues(v); return p; }
    public static PropertyValuesHolder ofInt(Property<?, Integer> prop, int... v) { PropertyValuesHolder p = ofInt(prop == null ? "" : prop.getName(), v); p.mProperty = prop; return p; }
    @SafeVarargs public static <V> PropertyValuesHolder ofObject(android.util.Property property, TypeEvaluator<V> e, V... v) { PropertyValuesHolder p = ofObject(property == null ? "" : property.getName(), e, (Object[]) v); p.mProperty = property; return p; }
    public static PropertyValuesHolder ofObject(String name, TypeEvaluator e, Object... v) { PropertyValuesHolder p = new PropertyValuesHolder(name); p.mValues = v; p.mEval = e; return p; }
    public static PropertyValuesHolder ofKeyframe(String name, Keyframe... k) { PropertyValuesHolder p = new PropertyValuesHolder(name); Object[] v = new Object[k.length]; for (int i = 0; i < k.length; i++) v[i] = k[i].getValue(); p.mValues = v; return p; }
    /** a point moving along the path, turned into the property's type by the converter (none: the PointF itself) */
    public static PropertyValuesHolder ofObject(String name, TypeConverter<android.graphics.PointF, ?> conv, android.graphics.Path path) { PropertyValuesHolder p = new PropertyValuesHolder(name); p.mValues = new Object[] { 0f, 1f }; p.mEval = new LabPathMotion(path); p.mConv = conv; return p; }
    public static <V> PropertyValuesHolder ofObject(Property<?, V> prop, TypeConverter<android.graphics.PointF, V> conv, android.graphics.Path path) { PropertyValuesHolder p = ofObject(prop == null ? "" : prop.getName(), conv, path); p.mProperty = prop; return p; }
    @SafeVarargs public static <T, V> PropertyValuesHolder ofObject(Property<?, V> prop, TypeConverter<T, V> conv, TypeEvaluator<T> e, T... v) { PropertyValuesHolder p = ofObject(prop, e, v); p.mConv = conv; return p; }
    public void setConverter(TypeConverter c) { mConv = c; }
    public void setFloatValues(float... v) { mValues = new Object[v.length]; for (int i = 0; i < v.length; i++) mValues[i] = v[i]; mEval = new FloatEvaluator(); mInt = false; }
    public void setIntValues(int... v) { mValues = new Object[v.length]; for (int i = 0; i < v.length; i++) mValues[i] = v[i]; mEval = new IntEvaluator(); mInt = true; }
    public void setObjectValues(Object... v) { mValues = v; }
    public void setEvaluator(TypeEvaluator e) { mEval = e; }
    public void setPropertyName(String n) { mName = n; }
    public String getPropertyName() { return mName; }
    public void setProperty(Property p) { mProperty = p; }
    @SuppressWarnings("unchecked")
    Object valueAt(float f) { Object v = lab$raw(f); return mConv == null || v == null ? v : mConv.convert(v); }
    private Object lab$raw(float f) {
        if (mValues == null || mValues.length == 0) return null;
        if (mValues.length == 1) return mValues[0];
        float seg = f * (mValues.length - 1); int i = Math.min(mValues.length - 2, Math.max(0, (int) Math.floor(seg)));
        return mEval == null ? (f < 1 ? mValues[i] : mValues[i + 1]) : mEval.evaluate(seg - i, mValues[i], mValues[i + 1]);
    }
    public PropertyValuesHolder clone() { try { return (PropertyValuesHolder) super.clone(); } catch (CloneNotSupportedException e) { throw new AssertionError(); } }
}
