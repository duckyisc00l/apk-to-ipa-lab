package android.window;

import java.util.ArrayList;

/** Android 13+ back handling: the newest callback of the highest priority gets Back (the left-edge swipe on iPhone). */
public interface OnBackInvokedDispatcher {
    int PRIORITY_DEFAULT = 0, PRIORITY_OVERLAY = 1000000, PRIORITY_SYSTEM_NAVIGATION_OBSERVER = -2;
    void registerOnBackInvokedCallback(int priority, OnBackInvokedCallback cb);
    void unregisterOnBackInvokedCallback(OnBackInvokedCallback cb);

    /** the runtime's dispatcher, one per activity window */
    final class Lab implements OnBackInvokedDispatcher {
        private final ArrayList<Object[]> mCallbacks = new ArrayList<Object[]>();
        public void registerOnBackInvokedCallback(int priority, OnBackInvokedCallback cb) {
            if (priority < 0 && priority != PRIORITY_SYSTEM_NAVIGATION_OBSERVER) throw new IllegalArgumentException("Application registered OnBackInvokedCallback cannot have negative priority. Priority: " + priority);
            unregisterOnBackInvokedCallback(cb); mCallbacks.add(new Object[] { priority, cb });
        }
        public void unregisterOnBackInvokedCallback(OnBackInvokedCallback cb) { for (int i = mCallbacks.size() - 1; i >= 0; i--) if (mCallbacks.get(i)[1] == cb) mCallbacks.remove(i); }
        /** runs the callback that should get Back; false if there is none (the activity's onBackPressed then runs) */
        public boolean lab$dispatch() {
            Object[] best = null;
            for (Object[] e : mCallbacks) { int p = (Integer) e[0]; if (p >= 0 && (best == null || p >= (Integer) best[0])) best = e; }
            if (best == null) return false;
            ((OnBackInvokedCallback) best[1]).onBackInvoked();
            return true;
        }
    }
}
