package lab.j8.function;

/** java.util.function.DoublePredicate, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoublePredicate {
    boolean test(double value);
    default DoublePredicate and(final DoublePredicate o) { if (o == null) throw new NullPointerException(); return new DoublePredicate() { public boolean test(double v) { return DoublePredicate.this.test(v) && o.test(v); } }; }
    default DoublePredicate negate() { return new DoublePredicate() { public boolean test(double v) { return !DoublePredicate.this.test(v); } }; }
    default DoublePredicate or(final DoublePredicate o) { if (o == null) throw new NullPointerException(); return new DoublePredicate() { public boolean test(double v) { return DoublePredicate.this.test(v) || o.test(v); } }; }
}
