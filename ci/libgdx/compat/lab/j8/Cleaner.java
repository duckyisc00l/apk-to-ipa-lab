package lab.j8;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ThreadFactory;

/** java.lang.ref.Cleaner (Java 9), which MobiVM's runtime lacks (Rewrite points apps here): runs an action once its
 *  object is no longer reachable, or when clean() is called, whichever comes first, and only once. */
public final class Cleaner {
    public interface Cleanable { void clean(); }

    private final ReferenceQueue<Object> queue = new ReferenceQueue<Object>();
    private final Set<Ref> live = Collections.synchronizedSet(Collections.newSetFromMap(new IdentityHashMap<Ref, Boolean>()));

    private final class Ref extends PhantomReference<Object> implements Cleanable {
        private Runnable action;
        Ref(Object o, Runnable action) { super(o, queue); this.action = action; live.add(this); }
        public void clean() {
            Runnable a;
            synchronized (this) { a = action; action = null; }
            if (a == null) return;
            live.remove(this); clear();
            a.run();
        }
    }

    private Cleaner(ThreadFactory tf) {
        Runnable loop = new Runnable() {
            public void run() {
                while (true) {
                    try { ((Ref) queue.remove()).clean(); }
                    catch (InterruptedException e) { /* keep cleaning */ }
                    catch (Throwable t) { /* an action's failure is ignored, as in the JDK */ }
                }
            }
        };
        Thread t = tf != null ? tf.newThread(loop) : new Thread(loop, "Cleaner");
        t.setDaemon(true);
        t.start();
    }
    public static Cleaner create() { return new Cleaner(null); }
    public static Cleaner create(ThreadFactory tf) { if (tf == null) throw new NullPointerException(); return new Cleaner(tf); }
    public Cleanable register(Object obj, Runnable action) {
        if (obj == null || action == null) throw new NullPointerException();
        return new Ref(obj, action);
    }
}
