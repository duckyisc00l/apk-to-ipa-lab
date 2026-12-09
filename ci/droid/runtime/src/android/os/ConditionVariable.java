package android.os;

/** A gate threads wait at until another thread opens it, as on Android. */
public class ConditionVariable {
    private volatile boolean mCondition;
    public ConditionVariable() {}
    public ConditionVariable(boolean state) { mCondition = state; }
    public synchronized void open() { boolean old = mCondition; mCondition = true; if (!old) notifyAll(); }
    public synchronized void close() { mCondition = false; }
    public synchronized void block() {
        boolean interrupted = false;
        while (!mCondition) { try { wait(); } catch (InterruptedException e) { interrupted = true; } }
        if (interrupted) Thread.currentThread().interrupt();
    }
    public synchronized boolean block(long timeoutMs) {
        if (timeoutMs == 0) { block(); return true; }
        long end = System.currentTimeMillis() + timeoutMs;
        while (!mCondition) {
            long left = end - System.currentTimeMillis();
            if (left <= 0) break;
            try { wait(left); } catch (InterruptedException e) { Thread.currentThread().interrupt(); break; }
        }
        return mCondition;
    }
}
