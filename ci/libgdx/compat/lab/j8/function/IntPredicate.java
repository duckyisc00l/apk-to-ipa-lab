package lab.j8.function;

/** java.util.function.IntPredicate, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface IntPredicate {
    boolean test(int value);
    default IntPredicate and(final IntPredicate o) { if (o == null) throw new NullPointerException(); return new IntPredicate() { public boolean test(int v) { return IntPredicate.this.test(v) && o.test(v); } }; }
    default IntPredicate negate() { return new IntPredicate() { public boolean test(int v) { return !IntPredicate.this.test(v); } }; }
    default IntPredicate or(final IntPredicate o) { if (o == null) throw new NullPointerException(); return new IntPredicate() { public boolean test(int v) { return IntPredicate.this.test(v) || o.test(v); } }; }
}
