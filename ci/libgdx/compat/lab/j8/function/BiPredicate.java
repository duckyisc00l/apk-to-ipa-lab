package lab.j8.function;

/** java.util.function.BiPredicate, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface BiPredicate<T, U> {
    boolean test(T t, U u);
    default BiPredicate<T, U> and(final BiPredicate<? super T, ? super U> o) { if (o == null) throw new NullPointerException(); return new BiPredicate<T, U>() { public boolean test(T t, U u) { return BiPredicate.this.test(t, u) && o.test(t, u); } }; }
    default BiPredicate<T, U> negate() { return new BiPredicate<T, U>() { public boolean test(T t, U u) { return !BiPredicate.this.test(t, u); } }; }
    default BiPredicate<T, U> or(final BiPredicate<? super T, ? super U> o) { if (o == null) throw new NullPointerException(); return new BiPredicate<T, U>() { public boolean test(T t, U u) { return BiPredicate.this.test(t, u) || o.test(t, u); } }; }
}
