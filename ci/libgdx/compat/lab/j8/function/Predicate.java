package lab.j8.function;

/** java.util.function.Predicate, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface Predicate<T> {
    boolean test(T t);
    default Predicate<T> and(final Predicate<? super T> o) { if (o == null) throw new NullPointerException(); return new Predicate<T>() { public boolean test(T t) { return Predicate.this.test(t) && o.test(t); } }; }
    default Predicate<T> negate() { return new Predicate<T>() { public boolean test(T t) { return !Predicate.this.test(t); } }; }
    default Predicate<T> or(final Predicate<? super T> o) { if (o == null) throw new NullPointerException(); return new Predicate<T>() { public boolean test(T t) { return Predicate.this.test(t) || o.test(t); } }; }
    static <T> Predicate<T> isEqual(final Object target) { return new Predicate<T>() { public boolean test(T t) { return target == null ? t == null : target.equals(t); } }; }
    @SuppressWarnings("unchecked") static <T> Predicate<T> not(Predicate<? super T> target) { if (target == null) throw new NullPointerException(); return (Predicate<T>) target.negate(); }
}
