package android.os;

public final class MessageQueue {
    public interface IdleHandler { boolean queueIdle(); }
    public interface OnFileDescriptorEventListener {}
    public void addIdleHandler(final IdleHandler h) { lab.droid.Droid.be.post(new Runnable() { public void run() { if (h.queueIdle()) addIdleHandler(h); } }, 16); }
    public void removeIdleHandler(IdleHandler h) {}
    public boolean isIdle() { return true; }
}
