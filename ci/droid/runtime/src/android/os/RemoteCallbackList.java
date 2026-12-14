package android.os;

import java.util.*;

/** Callbacks registered from other processes; here every caller is in the app, so none ever dies. */
public class RemoteCallbackList<E extends IInterface> {
    private final Map<IBinder, Object[]> mCallbacks = new LinkedHashMap<IBinder, Object[]>();
    private Object[][] mActive; private int mBroadcasting = -1; private boolean mKilled;
    public RemoteCallbackList() {}
    private static IBinder key(IInterface c) { IBinder b = c.asBinder(); return b != null ? b : new Binder(); }
    public boolean register(E cb) { return register(cb, null); }
    public boolean register(E cb, Object cookie) {
        synchronized (mCallbacks) { if (mKilled || cb == null) return false; mCallbacks.put(key(cb), new Object[] { cb, cookie }); return true; }
    }
    public boolean unregister(E cb) {
        synchronized (mCallbacks) {
            for (Iterator<Map.Entry<IBinder, Object[]>> it = mCallbacks.entrySet().iterator(); it.hasNext(); ) if (it.next().getValue()[0] == cb) { it.remove(); return true; }
            return false;
        }
    }
    public void kill() { synchronized (mCallbacks) { mCallbacks.clear(); mKilled = true; } }
    public void onCallbackDied(E cb) {}
    public void onCallbackDied(E cb, Object cookie) { onCallbackDied(cb); }
    public int beginBroadcast() {
        synchronized (mCallbacks) {
            if (mBroadcasting > 0) throw new IllegalStateException("beginBroadcast() called while already in a broadcast");
            mActive = mCallbacks.values().toArray(new Object[0][]); mBroadcasting = mActive.length; return mBroadcasting;
        }
    }
    @SuppressWarnings("unchecked") public E getBroadcastItem(int i) { return (E) mActive[i][0]; }
    public Object getBroadcastCookie(int i) { return mActive[i][1]; }
    public void finishBroadcast() { synchronized (mCallbacks) { mActive = null; mBroadcasting = -1; } }
    public int getRegisteredCallbackCount() { synchronized (mCallbacks) { return mKilled ? 0 : mCallbacks.size(); } }
    @SuppressWarnings("unchecked") public E getRegisteredCallbackItem(int i) { synchronized (mCallbacks) { return (E) new ArrayList<Object[]>(mCallbacks.values()).get(i)[0]; } }
    public Object getRegisteredCallbackCookie(int i) { synchronized (mCallbacks) { return new ArrayList<Object[]>(mCallbacks.values()).get(i)[1]; } }
}
