package lab.j8.function;

/** java.util.function.DoubleSupplier, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface DoubleSupplier {
    double getAsDouble();
}
