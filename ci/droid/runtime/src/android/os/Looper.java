package android.os;

import lab.droid.Droid;

/**
 * The main looper is the iPhone main thread's run loop. Background threads that call Looper.prepare() + loop()
 * get a real message loop of their own (HandlerThread does this).
 */
public final class Looper {
    private static Looper sMain;
    private boolean mLooping;
    private static final ThreadLocal<Looper> sThread = new ThreadLocal<Looper>();
    Thread mThread;   // the main looper's is set when the runtime starts on the main thread
    final java.util.concurrent.DelayQueue<Handler.Task> mQueue;   // null for the main looper
    private volatile boolean mQuit;
    private final MessageQueue mMessageQueue = new MessageQueue();

    private Looper(Thread t, boolean main) { mThread = t; mQueue = main ? null : new java.util.concurrent.DelayQueue<Handler.Task>(); }
    public static synchronized Looper getMainLooper() {
        if (sMain == null) sMain = new Looper(Droid.be != null && Droid.be.isMainThread() ? Thread.currentThread() : null, true);
        else if (sMain.mThread == null && Droid.be != null && Droid.be.isMainThread()) sMain.mThread = Thread.currentThread();
        return sMain;
    }
    /** called on the main thread at start: getThread() must be right even if a background thread asked first */
    public static synchronized void lab$main(Thread t) { getMainLooper(); sMain.mThread = t; }
    public static Looper myLooper() {
        Looper l = sThread.get();
        if (l != null) return l;
        if (Droid.be == null || Droid.be.isMainThread()) return getMainLooper();
        return null;
    }
    public static MessageQueue myQueue() { Looper l = myLooper(); return l == null ? null : l.mMessageQueue; }
    /** loopers prepared on other threads that have not started looping yet: their handlers may still be unset, and a
     *  message sent to them then is lost (Unity's game thread drops focus and resume). The window waits for this to
     *  reach 0 before it gets focus (android.app.Activity). */
    public static final java.util.concurrent.atomic.AtomicInteger lab$preparing = new java.util.concurrent.atomic.AtomicInteger();
    public static void prepare() { if (sThread.get() != null) throw new RuntimeException("Only one Looper may be created per thread"); sThread.set(new Looper(Thread.currentThread(), false)); lab$preparing.incrementAndGet(); }
    @Deprecated public static void prepareMainLooper() { getMainLooper(); }
    public static void loop() {
        Looper me = myLooper();
        if (me == null) throw new RuntimeException("No Looper; Looper.prepare() wasn't called on this thread.");
        if (me.mQueue == null) return;   // the main run loop is the iPhone's own
        if (!me.mLooping) { me.mLooping = true; lab$preparing.decrementAndGet(); }
        while (!me.mQuit) {
            try { Handler.Task t = me.mQueue.take(); if (t.quit) break; t.run(); }
            catch (InterruptedException e) { break; }
            catch (Throwable e) { Droid.report("Looper", e); }
        }
    }
    public void quit() { mQuit = true; if (mQueue != null) mQueue.add(Handler.Task.quitTask()); }
    public void quitSafely() { quit(); }
    public Thread getThread() { return mThread; }
    public MessageQueue getQueue() { return mMessageQueue; }
    public boolean isCurrentThread() { return this == myLooper(); }
    public void setMessageLogging(android.util.Printer p) {}
    public String toString() { return "Looper (" + (mQueue == null ? "main" : mThread.getName()) + ")"; }
}
