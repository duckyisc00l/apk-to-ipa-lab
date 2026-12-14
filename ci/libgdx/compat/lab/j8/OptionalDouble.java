package lab.j8;

import java.util.NoSuchElementException;
import lab.j8.function.*;

/** java.util.OptionalDouble, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class OptionalDouble {
    private static final OptionalDouble EMPTY = new OptionalDouble(false, 0);
    private final boolean present; private final double value;
    private OptionalDouble(boolean present, double v) { this.present = present; value = v; }
    public static OptionalDouble empty() { return EMPTY; }
    public static OptionalDouble of(double v) { return new OptionalDouble(true, v); }
    public double getAsDouble() { if (!present) throw new NoSuchElementException("No value present"); return value; }
    public double orElseThrow() { return getAsDouble(); }
    public boolean isPresent() { return present; }
    public boolean isEmpty() { return !present; }
    public void ifPresent(DoubleConsumer c) { if (present) c.accept(value); }
    public void ifPresentOrElse(DoubleConsumer c, Runnable r) { if (present) c.accept(value); else r.run(); }
    public lab.j8.stream.DoubleStream stream() { return present ? lab.j8.stream.DoubleStream.of(value) : lab.j8.stream.DoubleStream.empty(); }
    public double orElse(double other) { return present ? value : other; }
    public double orElseGet(DoubleSupplier s) { return present ? value : s.getAsDouble(); }
    public <X extends Throwable> double orElseThrow(Supplier<? extends X> s) throws X { if (present) return value; throw s.get(); }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof OptionalDouble)) return false; OptionalDouble x = (OptionalDouble) o; return present ? x.present && Double.valueOf(value).equals(Double.valueOf(x.value)) : !x.present; }
    @Override public int hashCode() { return present ? Double.valueOf(value).hashCode() : 0; }
    @Override public String toString() { return present ? "OptionalDouble[" + value + "]" : "OptionalDouble.empty"; }
}
