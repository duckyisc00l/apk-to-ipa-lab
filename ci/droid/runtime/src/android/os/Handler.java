package android.os;

import java.util.*;
import java.util.concurrent.*;
import lab.droid.Droid;

/** Posts work to a looper: the iPhone main thread (through the backend) or a background Looper's queue. */
public class Handler {
    public interface Callback { boolean handleMessage(Message msg); }
    private final Looper mLooper;
    private final Callback mCallback;
    /** waiting tasks; a cancelled one leaves at once, so apps that post and remove in a loop don't pile them up */
    private final Set<Task> mPending = Collections.synchronizedSet(new LinkedHashSet<Task>());

    public Handler() { this(Looper.myLooper(), null); }
    public Handler(Callback cb) { this(Looper.myLooper(), cb); }
    public Handler(Looper looper) { this(looper, null); }
    public Handler(Looper looper, Callback cb) { mLooper = looper == null ? Looper.getMainLooper() : looper; mCallback = cb; }
    public Handler(boolean async) { this(); }
    public static Handler createAsync(Looper l) { return new Handler(l); }
    public static Handler createAsync(Looper l, Callback cb) { return new Handler(l, cb); }
    public final Looper getLooper() { return mLooper; }

    static final class Task implements Delayed, Runnable {
        final Handler h; final Runnable r; final Message m; final Object token; final long at; boolean cancelled, quit;
        private static final java.util.concurrent.atomic.AtomicLong SEQ = new java.util.concurrent.atomic.AtomicLong();
        /** posting order: tasks due at the same moment run in the order they were posted, as Android's queue does
         *  (the delay queue's heap alone may swap them; ExoPlayer then saw a picture before its format and stopped) */
        final long seq = SEQ.incrementAndGet();
        Task(Handler h, Runnable r, Message m, Object token, long at) { this.h = h; this.r = r; this.m = m; this.token = token; this.at = at; }
        static Task quitTask() { Task t = new Task(null, null, null, null, 0); t.quit = true; return t; }
        public long getDelay(TimeUnit u) { return u.convert(at - SystemClock.uptimeMillis(), TimeUnit.MILLISECONDS); }
        public int compareTo(Delayed o) { Task t = (Task) o; int c = Long.compare(at, t.at); return c != 0 ? c : Long.compare(seq, t.seq); }
        public void run() {
            if (cancelled) return;
            h.mPending.remove(this);
            if (cancelled) return;
            try { if (r != null) r.run(); else h.dispatchMessage(m); }
            catch (Throwable t) { Droid.report("Handler", t); }
        }
    }
    private boolean enqueue(Runnable r, Message m, Object token, long uptimeAt) {
        if (m != null) { m.target = this; m.when = uptimeAt; }
        final Task t = new Task(this, r, m, token, uptimeAt);
        mPending.add(t);
        long delay = Math.max(0, uptimeAt - SystemClock.uptimeMillis());
        if (mLooper.mQueue != null) mLooper.mQueue.add(t);
        else Droid.be.post(t, delay);
        return true;
    }

    public final boolean post(Runnable r) { return enqueue(r, null, null, SystemClock.uptimeMillis()); }
    public final boolean postDelayed(Runnable r, long delay) { return enqueue(r, null, null, SystemClock.uptimeMillis() + Math.max(0, delay)); }
    public final boolean postDelayed(Runnable r, Object token, long delay) { return enqueue(r, null, token, SystemClock.uptimeMillis() + Math.max(0, delay)); }
    public final boolean postAtTime(Runnable r, long uptime) { return enqueue(r, null, null, uptime); }
    public final boolean postAtTime(Runnable r, Object token, long uptime) { return enqueue(r, null, token, uptime); }
    public final boolean postAtFrontOfQueue(Runnable r) { return post(r); }
    public final boolean runWithScissors(Runnable r, long timeout) { if (Looper.myLooper() == mLooper) { r.run(); return true; } final CountDownLatch l = new CountDownLatch(1); final Runnable rr = r; post(new Runnable() { public void run() { try { rr.run(); } finally { l.countDown(); } } }); try { return l.await(timeout <= 0 ? Long.MAX_VALUE : timeout, TimeUnit.MILLISECONDS); } catch (InterruptedException e) { return false; } }
    public final void removeCallbacks(Runnable r) { synchronized (mPending) { for (Iterator<Task> it = mPending.iterator(); it.hasNext();) { Task t = it.next(); if (t.r == r) { t.cancelled = true; it.remove(); } } } }
    public final void removeCallbacks(Runnable r, Object token) { synchronized (mPending) { for (Iterator<Task> it = mPending.iterator(); it.hasNext();) { Task t = it.next(); if (t.r == r && (token == null || token == t.token)) { t.cancelled = true; it.remove(); } } } }
    public final void removeCallbacksAndMessages(Object token) { synchronized (mPending) { for (Iterator<Task> it = mPending.iterator(); it.hasNext();) { Task t = it.next(); if (token == null || t.token == token || (t.m != null && t.m.obj == token)) { t.cancelled = true; it.remove(); } } } }
    public final void removeMessages(int what) { synchronized (mPending) { for (Iterator<Task> it = mPending.iterator(); it.hasNext();) { Task t = it.next(); if (t.m != null && t.m.what == what) { t.cancelled = true; it.remove(); } } } }
    public final void removeMessages(int what, Object obj) { synchronized (mPending) { for (Iterator<Task> it = mPending.iterator(); it.hasNext();) { Task t = it.next(); if (t.m != null && t.m.what == what && (obj == null || t.m.obj == obj)) { t.cancelled = true; it.remove(); } } } }
    public final boolean hasMessages(int what) { synchronized (mPending) { for (Task t : mPending) if (!t.cancelled && t.m != null && t.m.what == what) return true; } return false; }
    public final boolean hasMessages(int what, Object obj) { synchronized (mPending) { for (Task t : mPending) if (!t.cancelled && t.m != null && t.m.what == what && (obj == null || t.m.obj == obj)) return true; } return false; }
    public final boolean hasCallbacks(Runnable r) { synchronized (mPending) { for (Task t : mPending) if (!t.cancelled && t.r == r) return true; } return false; }

    public final boolean sendMessage(Message m) { return sendMessageDelayed(m, 0); }
    public final boolean sendEmptyMessage(int what) { return sendMessage(obtainMessage(what)); }
    public final boolean sendEmptyMessageDelayed(int what, long delay) { return sendMessageDelayed(obtainMessage(what), delay); }
    public final boolean sendEmptyMessageAtTime(int what, long uptime) { return sendMessageAtTime(obtainMessage(what), uptime); }
    public final boolean sendMessageDelayed(Message m, long delay) { return sendMessageAtTime(m, SystemClock.uptimeMillis() + Math.max(0, delay)); }
    public boolean sendMessageAtTime(Message m, long uptime) { return enqueue(null, m, null, uptime); }
    public final boolean sendMessageAtFrontOfQueue(Message m) { return sendMessage(m); }
    public final Message obtainMessage() { Message m = Message.obtain(); m.target = this; return m; }
    public final Message obtainMessage(int what) { Message m = obtainMessage(); m.what = what; return m; }
    public final Message obtainMessage(int what, Object obj) { Message m = obtainMessage(what); m.obj = obj; return m; }
    public final Message obtainMessage(int what, int a1, int a2) { Message m = obtainMessage(what); m.arg1 = a1; m.arg2 = a2; return m; }
    public final Message obtainMessage(int what, int a1, int a2, Object obj) { Message m = obtainMessage(what, a1, a2); m.obj = obj; return m; }
    public void handleMessage(Message msg) {}
    public void dispatchMessage(Message msg) {
        if (msg.callback != null) { msg.callback.run(); return; }
        if (mCallback != null && mCallback.handleMessage(msg)) return;
        handleMessage(msg);
    }
    public String getMessageName(Message m) { return String.valueOf(m.what); }
    public String toString() { return "Handler (" + getClass().getName() + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}"; }
}
