package lab.j8.stream;

import java.util.*;
import lab.j8.function.*;

/** java.util.stream.Collector, which MobiVM's runtime lacks; ci/libgdx/compat/Rewrite.java points apps here. */
public interface Collector<T, A, R> {
    Supplier<A> supplier();
    BiConsumer<A, T> accumulator();
    BinaryOperator<A> combiner();
    Function<A, R> finisher();
    Set<Characteristics> characteristics();

    enum Characteristics { CONCURRENT, UNORDERED, IDENTITY_FINISH }

    static <T, R> Collector<T, R, R> of(Supplier<R> supplier, BiConsumer<R, T> acc, BinaryOperator<R> combiner, Characteristics... ch) {
        EnumSet<Characteristics> s = EnumSet.of(Characteristics.IDENTITY_FINISH); s.addAll(Arrays.asList(ch));
        return new Collectors.Impl<T, R, R>(supplier, acc, combiner, Collectors.<R, R>castingIdentity(), Collections.unmodifiableSet(s));
    }
    static <T, A, R> Collector<T, A, R> of(Supplier<A> supplier, BiConsumer<A, T> acc, BinaryOperator<A> combiner, Function<A, R> finisher, Characteristics... ch) {
        EnumSet<Characteristics> s = EnumSet.noneOf(Characteristics.class); s.addAll(Arrays.asList(ch));
        return new Collectors.Impl<T, A, R>(supplier, acc, combiner, finisher, Collections.unmodifiableSet(s));
    }
}
