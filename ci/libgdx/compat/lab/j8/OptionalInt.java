package lab.j8;

import java.util.NoSuchElementException;
import lab.j8.function.*;

/** java.util.OptionalInt, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class OptionalInt {
    private static final OptionalInt EMPTY = new OptionalInt(false, 0);
    private final boolean present; private final int value;
    private OptionalInt(boolean present, int v) { this.present = present; value = v; }
    public static OptionalInt empty() { return EMPTY; }
    public static OptionalInt of(int v) { return new OptionalInt(true, v); }
    public int getAsInt() { if (!present) throw new NoSuchElementException("No value present"); return value; }
    public int orElseThrow() { return getAsInt(); }
    public boolean isPresent() { return present; }
    public boolean isEmpty() { return !present; }
    public void ifPresent(IntConsumer c) { if (present) c.accept(value); }
    public void ifPresentOrElse(IntConsumer c, Runnable r) { if (present) c.accept(value); else r.run(); }
    public lab.j8.stream.IntStream stream() { return present ? lab.j8.stream.IntStream.of(value) : lab.j8.stream.IntStream.empty(); }
    public int orElse(int other) { return present ? value : other; }
    public int orElseGet(IntSupplier s) { return present ? value : s.getAsInt(); }
    public <X extends Throwable> int orElseThrow(Supplier<? extends X> s) throws X { if (present) return value; throw s.get(); }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof OptionalInt)) return false; OptionalInt x = (OptionalInt) o; return present ? x.present && Integer.valueOf(value).equals(Integer.valueOf(x.value)) : !x.present; }
    @Override public int hashCode() { return present ? Integer.valueOf(value).hashCode() : 0; }
    @Override public String toString() { return present ? "OptionalInt[" + value + "]" : "OptionalInt.empty"; }
}
