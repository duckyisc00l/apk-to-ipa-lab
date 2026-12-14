package lab.j8;

import java.util.NoSuchElementException;
import lab.j8.function.*;

/** java.util.OptionalLong, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public final class OptionalLong {
    private static final OptionalLong EMPTY = new OptionalLong(false, 0);
    private final boolean present; private final long value;
    private OptionalLong(boolean present, long v) { this.present = present; value = v; }
    public static OptionalLong empty() { return EMPTY; }
    public static OptionalLong of(long v) { return new OptionalLong(true, v); }
    public long getAsLong() { if (!present) throw new NoSuchElementException("No value present"); return value; }
    public long orElseThrow() { return getAsLong(); }
    public boolean isPresent() { return present; }
    public boolean isEmpty() { return !present; }
    public void ifPresent(LongConsumer c) { if (present) c.accept(value); }
    public void ifPresentOrElse(LongConsumer c, Runnable r) { if (present) c.accept(value); else r.run(); }
    public lab.j8.stream.LongStream stream() { return present ? lab.j8.stream.LongStream.of(value) : lab.j8.stream.LongStream.empty(); }
    public long orElse(long other) { return present ? value : other; }
    public long orElseGet(LongSupplier s) { return present ? value : s.getAsLong(); }
    public <X extends Throwable> long orElseThrow(Supplier<? extends X> s) throws X { if (present) return value; throw s.get(); }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof OptionalLong)) return false; OptionalLong x = (OptionalLong) o; return present ? x.present && Long.valueOf(value).equals(Long.valueOf(x.value)) : !x.present; }
    @Override public int hashCode() { return present ? Long.valueOf(value).hashCode() : 0; }
    @Override public String toString() { return present ? "OptionalLong[" + value + "]" : "OptionalLong.empty"; }
}
