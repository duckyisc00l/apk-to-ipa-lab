package lab.j8.function;

/** java.util.function.BooleanSupplier, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
@FunctionalInterface
public interface BooleanSupplier {
    boolean getAsBoolean();
}
