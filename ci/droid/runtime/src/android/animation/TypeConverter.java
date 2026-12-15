package android.animation;

/** Android's value converter, used by animators that animate one type into a property of another. */
public abstract class TypeConverter<T, V> {
    private final Class<T> mFrom; private final Class<V> mTo;
    public TypeConverter(Class<T> fromClass, Class<V> toClass) { mFrom = fromClass; mTo = toClass; }
    Class<V> getTargetType() { return mTo; }
    Class<T> getSourceType() { return mFrom; }
    public abstract V convert(T value);
}
