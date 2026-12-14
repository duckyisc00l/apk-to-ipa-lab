package lab.j8;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import lab.j8.function.*;

/** java.util.concurrent.CompletableFuture, which MobiVM's runtime lacks (Rewrite points apps here; Retrofit, coroutines'
 *  future bridge and many libraries use it). Same results and exceptions as the JDK's: a stage that fails because a
 *  function threw holds a CompletionException, get() unwraps it into an ExecutionException, join() throws it.
 *  Async stages run on a pool of daemon threads (the JDK uses ForkJoinPool.commonPool, which Java 7 lacks).
 *  Only Java 7 APIs are used in here. */
public class CompletableFuture<T> implements Future<T>, CompletionStage<T> {
    static final class Alt { final Throwable ex; Alt(Throwable ex) { this.ex = ex; } }
    static final Alt NIL = new Alt(null);

    private static final Executor ASYNC;
    private static final ScheduledExecutorService DELAYER;
    static {
        ThreadFactory tf = new ThreadFactory() {
            final AtomicInteger n = new AtomicInteger();
            public Thread newThread(Runnable r) { Thread t = new Thread(r, "CompletableFuture-" + n.incrementAndGet()); t.setDaemon(true); return t; }
        };
        int cpus = Math.max(2, Runtime.getRuntime().availableProcessors());
        ThreadPoolExecutor p = new ThreadPoolExecutor(cpus, Math.max(64, cpus * 8), 30, TimeUnit.SECONDS, new SynchronousQueue<Runnable>(), tf, new ThreadPoolExecutor.CallerRunsPolicy());
        p.allowCoreThreadTimeOut(true);
        ASYNC = p;
        ScheduledThreadPoolExecutor d = new ScheduledThreadPoolExecutor(1, new ThreadFactory() {
            public Thread newThread(Runnable r) { Thread t = new Thread(r, "CompletableFutureDelayScheduler"); t.setDaemon(true); return t; }
        });
        d.setRemoveOnCancelPolicy(true);
        DELAYER = d;
    }

    volatile Object result;   // null while incomplete; NIL for a null value; Alt for an exception
    private final Object lock = new Object();
    private List<Runnable> waiters;

    public CompletableFuture() {}
    CompletableFuture(Object r) { result = r; }

    // ---- completion core
    static Object encode(Object v) { return v == null ? NIL : v; }
    static Alt wrap(Throwable x) { return new Alt(x instanceof CompletionException ? x : new CompletionException(x)); }
    /** the result a dependent gets from a source that failed: the same CompletionException, or the failure wrapped in one */
    static Object relayEx(Throwable x, Object r) {
        if (!(x instanceof CompletionException)) return new Alt(new CompletionException(x));
        return r instanceof Alt && ((Alt) r).ex == x ? r : new Alt(x);
    }
    static Throwable exOf(Object r) { return r instanceof Alt ? ((Alt) r).ex : null; }
    @SuppressWarnings("unchecked") static <V> V valOf(Object r) { return r == NIL || r instanceof Alt ? null : (V) r; }

    final boolean completeWith(Object r) {
        List<Runnable> run;
        synchronized (lock) {
            if (result != null) return false;
            result = r; run = waiters; waiters = null; lock.notifyAll();
        }
        if (run != null) for (Runnable c : run) c.run();
        return true;
    }
    final void onDone(Runnable c) {
        synchronized (lock) {
            if (result == null) { if (waiters == null) waiters = new ArrayList<Runnable>(2); waiters.add(c); return; }
        }
        c.run();
    }
    static void exec(Executor e, CompletableFuture<?> d, Runnable task) {
        if (e == null) { task.run(); return; }
        try { e.execute(task); } catch (Throwable t) { d.completeWith(wrap(t)); }
    }
    static void nn(Object o) { if (o == null) throw new NullPointerException(); }
    static Executor screen(Executor e) { nn(e); return e; }
    static CompletableFuture<?> cf(CompletionStage<?> s) { nn(s); return s.toCompletableFuture(); }

    // ---- static factories
    public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier) { return supplyAsync(supplier, ASYNC); }
    public static <U> CompletableFuture<U> supplyAsync(final Supplier<U> supplier, Executor executor) {
        nn(supplier); final CompletableFuture<U> d = new CompletableFuture<U>();
        exec(screen(executor), d, new Runnable() { public void run() { try { d.completeWith(encode(supplier.get())); } catch (Throwable t) { d.completeWith(wrap(t)); } } });
        return d;
    }
    public static CompletableFuture<Void> runAsync(Runnable runnable) { return runAsync(runnable, ASYNC); }
    public static CompletableFuture<Void> runAsync(final Runnable runnable, Executor executor) {
        nn(runnable); final CompletableFuture<Void> d = new CompletableFuture<Void>();
        exec(screen(executor), d, new Runnable() { public void run() { try { runnable.run(); d.completeWith(NIL); } catch (Throwable t) { d.completeWith(wrap(t)); } } });
        return d;
    }
    public static <U> CompletableFuture<U> completedFuture(U value) { return new CompletableFuture<U>(encode(value)); }
    public static <U> CompletableFuture<U> failedFuture(Throwable ex) { nn(ex); return new CompletableFuture<U>(new Alt(ex)); }
    public static <U> CompletionStage<U> completedStage(U value) { return new CompletableFuture<U>(encode(value)); }
    public static <U> CompletionStage<U> failedStage(Throwable ex) { nn(ex); return new CompletableFuture<U>(new Alt(ex)); }
    public static Executor delayedExecutor(long delay, TimeUnit unit) { return delayedExecutor(delay, unit, ASYNC); }
    public static Executor delayedExecutor(final long delay, final TimeUnit unit, final Executor executor) {
        nn(unit); nn(executor);
        return new Executor() { public void execute(final Runnable r) { nn(r); DELAYER.schedule(new Runnable() { public void run() { executor.execute(r); } }, delay, unit); } };
    }
    public static CompletableFuture<Void> allOf(CompletableFuture<?>... cfs) {
        final CompletableFuture<Void> d = new CompletableFuture<Void>();
        final CompletableFuture<?>[] a = cfs.clone(); for (CompletableFuture<?> c : a) nn(c);
        if (a.length == 0) { d.completeWith(NIL); return d; }
        final AtomicInteger left = new AtomicInteger(a.length);
        for (CompletableFuture<?> c : a) c.onDone(new Runnable() { public void run() {
            if (left.decrementAndGet() != 0) return;
            for (CompletableFuture<?> s : a) { Object r = s.result; Throwable x = exOf(r); if (x != null) { d.completeWith(relayEx(x, r)); return; } }
            d.completeWith(NIL);
        } });
        return d;
    }
    public static CompletableFuture<Object> anyOf(CompletableFuture<?>... cfs) {
        final CompletableFuture<Object> d = new CompletableFuture<Object>();
        for (CompletableFuture<?> c : cfs) nn(c);
        for (final CompletableFuture<?> c : cfs) c.onDone(new Runnable() { public void run() { Object r = c.result; Throwable x = exOf(r); d.completeWith(x != null ? relayEx(x, r) : r); } });
        return d;
    }

    // ---- reading
    public boolean isDone() { return result != null; }
    public boolean isCancelled() { Object r = result; return r instanceof Alt && ((Alt) r).ex instanceof CancellationException; }
    public boolean isCompletedExceptionally() { Object r = result; return r instanceof Alt && r != NIL; }
    private Object waitFor() throws InterruptedException {
        synchronized (lock) { while (result == null) lock.wait(); }
        return result;
    }
    private Object waitFor(long nanos) throws InterruptedException, TimeoutException {
        long end = System.nanoTime() + nanos;
        synchronized (lock) {
            while (result == null) {
                long left = end - System.nanoTime();
                if (left <= 0) throw new TimeoutException();
                TimeUnit.NANOSECONDS.timedWait(lock, left);
            }
        }
        return result;
    }
    @SuppressWarnings("unchecked")
    private static <V> V reportGet(Object r) throws ExecutionException {
        if (r instanceof Alt) {
            Throwable x = ((Alt) r).ex; if (x == null) return null;
            if (x instanceof CancellationException) throw (CancellationException) x;
            Throwable c;
            if (x instanceof CompletionException && (c = x.getCause()) != null) x = c;
            throw new ExecutionException(x);
        }
        return (V) r;
    }
    @SuppressWarnings("unchecked")
    private static <V> V reportJoin(Object r) {
        if (r instanceof Alt) {
            Throwable x = ((Alt) r).ex; if (x == null) return null;
            if (x instanceof CancellationException) throw (CancellationException) x;
            if (x instanceof CompletionException) throw (CompletionException) x;
            throw new CompletionException(x);
        }
        return (V) r;
    }
    public T get() throws InterruptedException, ExecutionException { Object r = result; return reportGet(r != null ? r : waitFor()); }
    public T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        Object r = result; return reportGet(r != null ? r : waitFor(unit.toNanos(timeout)));
    }
    public T join() {
        Object r = result;
        if (r == null) {
            boolean interrupted = false;
            synchronized (lock) { while (result == null) { try { lock.wait(); } catch (InterruptedException e) { interrupted = true; } } }
            if (interrupted) Thread.currentThread().interrupt();
            r = result;
        }
        return reportJoin(r);
    }
    public T getNow(T valueIfAbsent) { Object r = result; return r == null ? valueIfAbsent : this.<T>reportJoin(r); }
    @SuppressWarnings("unchecked")
    public T resultNow() {
        Object r = result;
        if (r == null) throw new IllegalStateException("Task has not completed");
        if (r instanceof Alt) { if (r == NIL) return null; if (((Alt) r).ex instanceof CancellationException) throw new IllegalStateException("Task was cancelled"); throw new IllegalStateException("Task completed with exception"); }
        return (T) r;
    }
    public Throwable exceptionNow() {
        Object r = result;
        if (r == null) throw new IllegalStateException("Task has not completed");
        if (!(r instanceof Alt) || r == NIL) throw new IllegalStateException("Task completed with a result");
        Throwable x = ((Alt) r).ex;
        if (x instanceof CancellationException) throw new IllegalStateException("Task was cancelled");
        if (x instanceof CompletionException && x.getCause() != null) x = x.getCause();
        return x;
    }
    public int getNumberOfDependents() { synchronized (lock) { return waiters == null ? 0 : waiters.size(); } }

    // ---- completing
    public boolean complete(T value) { return completeWith(encode(value)); }
    public boolean completeExceptionally(Throwable ex) { nn(ex); return completeWith(new Alt(ex)); }
    public boolean cancel(boolean mayInterruptIfRunning) { boolean c = completeWith(new Alt(new CancellationException())); return c || isCancelled(); }
    public void obtrudeValue(T value) { synchronized (lock) { result = encode(value); lock.notifyAll(); } }
    public void obtrudeException(Throwable ex) { nn(ex); synchronized (lock) { result = new Alt(ex); lock.notifyAll(); } }
    public CompletableFuture<T> completeAsync(Supplier<? extends T> supplier) { return completeAsync(supplier, defaultExecutor()); }
    public CompletableFuture<T> completeAsync(final Supplier<? extends T> supplier, Executor executor) {
        nn(supplier); final CompletableFuture<T> self = this;
        exec(screen(executor), this, new Runnable() { public void run() { try { self.completeWith(encode(supplier.get())); } catch (Throwable t) { self.completeWith(wrap(t)); } } });
        return this;
    }
    public CompletableFuture<T> orTimeout(long timeout, TimeUnit unit) {
        nn(unit);
        if (result == null) {
            final CompletableFuture<T> self = this;
            final ScheduledFuture<?> f = DELAYER.schedule(new Runnable() { public void run() { if (self.result == null) self.completeWith(new Alt(new TimeoutException())); } }, timeout, unit);
            onDone(new Runnable() { public void run() { f.cancel(false); } });
        }
        return this;
    }
    public CompletableFuture<T> completeOnTimeout(final T value, long timeout, TimeUnit unit) {
        nn(unit);
        if (result == null) {
            final CompletableFuture<T> self = this;
            final ScheduledFuture<?> f = DELAYER.schedule(new Runnable() { public void run() { self.completeWith(encode(value)); } }, timeout, unit);
            onDone(new Runnable() { public void run() { f.cancel(false); } });
        }
        return this;
    }

    // ---- stages
    public <U> CompletableFuture<U> newIncompleteFuture() { return new CompletableFuture<U>(); }
    public Executor defaultExecutor() { return ASYNC; }
    public CompletableFuture<T> toCompletableFuture() { return this; }
    public CompletableFuture<T> copy() { return uniWhen(null, null); }
    public CompletionStage<T> minimalCompletionStage() { return copy(); }

    private <U> CompletableFuture<U> uniApply(final Executor e, final Function<? super T, ? extends U> f) {
        nn(f); final CompletableFuture<U> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() {
            final Object r = result; Throwable x = exOf(r);
            if (x != null) { d.completeWith(relayEx(x, r)); return; }
            exec(e, d, new Runnable() { public void run() { try { d.completeWith(encode(f.apply(CompletableFuture.<T>valOf(r)))); } catch (Throwable t) { d.completeWith(wrap(t)); } } });
        } });
        return d;
    }
    private CompletableFuture<Void> uniAccept(Executor e, final Consumer<? super T> f) {
        nn(f);
        return uniApply(e, new Function<T, Void>() { public Void apply(T t) { f.accept(t); return null; } });
    }
    private CompletableFuture<Void> uniRun(Executor e, final Runnable f) {
        nn(f);
        return uniApply(e, new Function<T, Void>() { public Void apply(T t) { f.run(); return null; } });
    }
    private CompletableFuture<T> uniWhen(final Executor e, final BiConsumer<? super T, ? super Throwable> f) {
        final CompletableFuture<T> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() {
            final Object r = result;
            exec(e, d, new Runnable() { public void run() {
                Throwable x = exOf(r);
                if (f != null) {
                    try { f.accept(CompletableFuture.<T>valOf(r), x); }
                    catch (Throwable t) { if (x == null) x = t; else if (x != t) x.addSuppressed(t); }
                }
                if (x == null) d.completeWith(r); else d.completeWith(relayEx(x, r));
            } });
        } });
        return d;
    }
    private <U> CompletableFuture<U> uniHandle(final Executor e, final BiFunction<? super T, Throwable, ? extends U> f) {
        nn(f); final CompletableFuture<U> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() {
            final Object r = result;
            exec(e, d, new Runnable() { public void run() {
                try { d.completeWith(encode(f.apply(CompletableFuture.<T>valOf(r), exOf(r)))); } catch (Throwable t) { d.completeWith(wrap(t)); }
            } });
        } });
        return d;
    }
    private CompletableFuture<T> uniExceptionally(final Executor e, final Function<Throwable, ? extends T> f) {
        nn(f); final CompletableFuture<T> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() {
            final Object r = result; final Throwable x = exOf(r);
            if (x == null) { d.completeWith(r); return; }
            exec(e, d, new Runnable() { public void run() { try { d.completeWith(encode(f.apply(x))); } catch (Throwable t) { d.completeWith(wrap(t)); } } });
        } });
        return d;
    }
    /** d takes s's result once s is done (a failure relayed as CompletionException) */
    static void relay(final CompletableFuture<?> s, final CompletableFuture<?> d) {
        s.onDone(new Runnable() { public void run() { Object r = s.result; Throwable x = exOf(r); d.completeWith(x != null ? relayEx(x, r) : r); } });
    }
    private <U> CompletableFuture<U> uniCompose(final Executor e, final Function<? super T, ? extends CompletionStage<U>> f) {
        nn(f); final CompletableFuture<U> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() {
            final Object r = result; Throwable x = exOf(r);
            if (x != null) { d.completeWith(relayEx(x, r)); return; }
            exec(e, d, new Runnable() { public void run() {
                try { relay(f.apply(CompletableFuture.<T>valOf(r)).toCompletableFuture(), d); } catch (Throwable t) { d.completeWith(wrap(t)); }
            } });
        } });
        return d;
    }
    private CompletableFuture<T> uniComposeEx(final Executor e, final Function<Throwable, ? extends CompletionStage<T>> f) {
        nn(f); final CompletableFuture<T> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() {
            final Object r = result; final Throwable x = exOf(r);
            if (x == null) { d.completeWith(r); return; }
            exec(e, d, new Runnable() { public void run() {
                try { relay(f.apply(x).toCompletableFuture(), d); } catch (Throwable t) { d.completeWith(wrap(t)); }
            } });
        } });
        return d;
    }
    private <U, V> CompletableFuture<V> biApply(final Executor e, CompletionStage<? extends U> o, final BiFunction<? super T, ? super U, ? extends V> f) {
        nn(f); final CompletableFuture<?> other = cf(o); final CompletableFuture<V> d = newIncompleteFuture();
        onDone(new Runnable() { public void run() { other.onDone(new Runnable() { public void run() {
            final Object r = result, s = other.result; Throwable x = exOf(r);
            if (x != null) { d.completeWith(relayEx(x, r)); return; }
            if ((x = exOf(s)) != null) { d.completeWith(relayEx(x, s)); return; }
            exec(e, d, new Runnable() { public void run() {
                try { d.completeWith(encode(f.apply(CompletableFuture.<T>valOf(r), CompletableFuture.<U>valOf(s)))); } catch (Throwable t) { d.completeWith(wrap(t)); }
            } });
        } }); } });
        return d;
    }
    private <U> CompletableFuture<U> orApply(final Executor e, CompletionStage<? extends T> o, final Function<? super T, U> f) {
        nn(f); final CompletableFuture<?> other = cf(o); final CompletableFuture<U> d = newIncompleteFuture();
        final AtomicBoolean taken = new AtomicBoolean();
        final CompletableFuture<?>[] both = { this, other };
        for (final CompletableFuture<?> s : both) s.onDone(new Runnable() { public void run() {
            if (!taken.compareAndSet(false, true)) return;
            final Object r = s.result; Throwable x = exOf(r);
            if (x != null) { d.completeWith(relayEx(x, r)); return; }
            exec(e, d, new Runnable() { public void run() { try { d.completeWith(encode(f.apply(CompletableFuture.<T>valOf(r)))); } catch (Throwable t) { d.completeWith(wrap(t)); } } });
        } });
        return d;
    }
    static <A> Function<A, Void> run(final Runnable f) { nn(f); return new Function<A, Void>() { public Void apply(A a) { f.run(); return null; } }; }
    static <A> Function<A, Void> accept(final Consumer<? super A> f) { nn(f); return new Function<A, Void>() { public Void apply(A a) { f.accept(a); return null; } }; }

    public <U> CompletableFuture<U> thenApply(Function<? super T, ? extends U> fn) { return uniApply(null, fn); }
    public <U> CompletableFuture<U> thenApplyAsync(Function<? super T, ? extends U> fn) { return uniApply(defaultExecutor(), fn); }
    public <U> CompletableFuture<U> thenApplyAsync(Function<? super T, ? extends U> fn, Executor executor) { return uniApply(screen(executor), fn); }
    public CompletableFuture<Void> thenAccept(Consumer<? super T> action) { return uniAccept(null, action); }
    public CompletableFuture<Void> thenAcceptAsync(Consumer<? super T> action) { return uniAccept(defaultExecutor(), action); }
    public CompletableFuture<Void> thenAcceptAsync(Consumer<? super T> action, Executor executor) { return uniAccept(screen(executor), action); }
    public CompletableFuture<Void> thenRun(Runnable action) { return uniRun(null, action); }
    public CompletableFuture<Void> thenRunAsync(Runnable action) { return uniRun(defaultExecutor(), action); }
    public CompletableFuture<Void> thenRunAsync(Runnable action, Executor executor) { return uniRun(screen(executor), action); }
    public <U, V> CompletableFuture<V> thenCombine(CompletionStage<? extends U> other, BiFunction<? super T, ? super U, ? extends V> fn) { return biApply(null, other, fn); }
    public <U, V> CompletableFuture<V> thenCombineAsync(CompletionStage<? extends U> other, BiFunction<? super T, ? super U, ? extends V> fn) { return biApply(defaultExecutor(), other, fn); }
    public <U, V> CompletableFuture<V> thenCombineAsync(CompletionStage<? extends U> other, BiFunction<? super T, ? super U, ? extends V> fn, Executor executor) { return biApply(screen(executor), other, fn); }
    private static <A, B> BiFunction<A, B, Void> both(final BiConsumer<? super A, ? super B> f) { nn(f); return new BiFunction<A, B, Void>() { public Void apply(A a, B b) { f.accept(a, b); return null; } }; }
    private static <A, B> BiFunction<A, B, Void> both(final Runnable f) { nn(f); return new BiFunction<A, B, Void>() { public Void apply(A a, B b) { f.run(); return null; } }; }
    public <U> CompletableFuture<Void> thenAcceptBoth(CompletionStage<? extends U> other, BiConsumer<? super T, ? super U> action) { return biApply(null, other, CompletableFuture.<T, U>both(action)); }
    public <U> CompletableFuture<Void> thenAcceptBothAsync(CompletionStage<? extends U> other, BiConsumer<? super T, ? super U> action) { return biApply(defaultExecutor(), other, CompletableFuture.<T, U>both(action)); }
    public <U> CompletableFuture<Void> thenAcceptBothAsync(CompletionStage<? extends U> other, BiConsumer<? super T, ? super U> action, Executor executor) { return biApply(screen(executor), other, CompletableFuture.<T, U>both(action)); }
    public CompletableFuture<Void> runAfterBoth(CompletionStage<?> other, Runnable action) { return biApply(null, other, CompletableFuture.<T, Object>both(action)); }
    public CompletableFuture<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action) { return biApply(defaultExecutor(), other, CompletableFuture.<T, Object>both(action)); }
    public CompletableFuture<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action, Executor executor) { return biApply(screen(executor), other, CompletableFuture.<T, Object>both(action)); }
    public <U> CompletableFuture<U> applyToEither(CompletionStage<? extends T> other, Function<? super T, U> fn) { return orApply(null, other, fn); }
    public <U> CompletableFuture<U> applyToEitherAsync(CompletionStage<? extends T> other, Function<? super T, U> fn) { return orApply(defaultExecutor(), other, fn); }
    public <U> CompletableFuture<U> applyToEitherAsync(CompletionStage<? extends T> other, Function<? super T, U> fn, Executor executor) { return orApply(screen(executor), other, fn); }
    public CompletableFuture<Void> acceptEither(CompletionStage<? extends T> other, Consumer<? super T> action) { return orApply(null, other, CompletableFuture.<T>accept(action)); }
    public CompletableFuture<Void> acceptEitherAsync(CompletionStage<? extends T> other, Consumer<? super T> action) { return orApply(defaultExecutor(), other, CompletableFuture.<T>accept(action)); }
    public CompletableFuture<Void> acceptEitherAsync(CompletionStage<? extends T> other, Consumer<? super T> action, Executor executor) { return orApply(screen(executor), other, CompletableFuture.<T>accept(action)); }
    @SuppressWarnings("unchecked") private static <A> CompletionStage<A> any(CompletionStage<?> s) { return (CompletionStage<A>) s; }
    public CompletableFuture<Void> runAfterEither(CompletionStage<?> other, Runnable action) { return orApply(null, CompletableFuture.<T>any(other), CompletableFuture.<T>run(action)); }
    public CompletableFuture<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action) { return orApply(defaultExecutor(), CompletableFuture.<T>any(other), CompletableFuture.<T>run(action)); }
    public CompletableFuture<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action, Executor executor) { return orApply(screen(executor), CompletableFuture.<T>any(other), CompletableFuture.<T>run(action)); }
    public <U> CompletableFuture<U> thenCompose(Function<? super T, ? extends CompletionStage<U>> fn) { return uniCompose(null, fn); }
    public <U> CompletableFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> fn) { return uniCompose(defaultExecutor(), fn); }
    public <U> CompletableFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> fn, Executor executor) { return uniCompose(screen(executor), fn); }
    public <U> CompletableFuture<U> handle(BiFunction<? super T, Throwable, ? extends U> fn) { return uniHandle(null, fn); }
    public <U> CompletableFuture<U> handleAsync(BiFunction<? super T, Throwable, ? extends U> fn) { return uniHandle(defaultExecutor(), fn); }
    public <U> CompletableFuture<U> handleAsync(BiFunction<? super T, Throwable, ? extends U> fn, Executor executor) { return uniHandle(screen(executor), fn); }
    public CompletableFuture<T> whenComplete(BiConsumer<? super T, ? super Throwable> action) { nn(action); return uniWhen(null, action); }
    public CompletableFuture<T> whenCompleteAsync(BiConsumer<? super T, ? super Throwable> action) { nn(action); return uniWhen(defaultExecutor(), action); }
    public CompletableFuture<T> whenCompleteAsync(BiConsumer<? super T, ? super Throwable> action, Executor executor) { nn(action); return uniWhen(screen(executor), action); }
    public CompletableFuture<T> exceptionally(Function<Throwable, ? extends T> fn) { return uniExceptionally(null, fn); }
    public CompletableFuture<T> exceptionallyAsync(Function<Throwable, ? extends T> fn) { return uniExceptionally(defaultExecutor(), fn); }
    public CompletableFuture<T> exceptionallyAsync(Function<Throwable, ? extends T> fn, Executor executor) { return uniExceptionally(screen(executor), fn); }
    public CompletableFuture<T> exceptionallyCompose(Function<Throwable, ? extends CompletionStage<T>> fn) { return uniComposeEx(null, fn); }
    public CompletableFuture<T> exceptionallyComposeAsync(Function<Throwable, ? extends CompletionStage<T>> fn) { return uniComposeEx(defaultExecutor(), fn); }
    public CompletableFuture<T> exceptionallyComposeAsync(Function<Throwable, ? extends CompletionStage<T>> fn, Executor executor) { return uniComposeEx(screen(executor), fn); }

    public String toString() {
        Object r = result; int n = getNumberOfDependents();
        String s = r == null ? (n == 0 ? "[Incomplete]" : "[Incomplete with " + n + " dependents]")
            : r instanceof Alt && ((Alt) r).ex != null ? "[Completed exceptionally: " + ((Alt) r).ex + "]" : "[Completed normally]";
        return super.toString() + s;
    }
}
