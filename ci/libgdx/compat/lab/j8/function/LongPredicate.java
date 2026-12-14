package lab.j8.function;

/** java.util.function.LongPredicate, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface LongPredicate {
    boolean test(long value);
    default LongPredicate and(final LongPredicate o) { if (o == null) throw new NullPointerException(); return new LongPredicate() { public boolean test(long v) { return LongPredicate.this.test(v) && o.test(v); } }; }
    default LongPredicate negate() { return new LongPredicate() { public boolean test(long v) { return !LongPredicate.this.test(v); } }; }
    default LongPredicate or(final LongPredicate o) { if (o == null) throw new NullPointerException(); return new LongPredicate() { public boolean test(long v) { return LongPredicate.this.test(v) || o.test(v); } }; }
}
