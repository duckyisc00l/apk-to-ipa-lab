package android.content;

import android.os.Bundle;
import android.os.IBinder;

public abstract class BroadcastReceiver {
    private PendingResult mPending;
    public abstract void onReceive(Context context, Intent intent);
    /** (lab) the result state of the broadcast being delivered */
    public final void lab$setPending(PendingResult p) { mPending = p; }
    /** (lab) null once the receiver took the result with goAsync */
    public final PendingResult lab$pending() { return mPending; }
    private PendingResult p() { if (mPending == null) mPending = new PendingResult(0, null, null, false); return mPending; }
    public final PendingResult goAsync() { PendingResult r = p(); mPending = null; return r; }
    public final void setResultCode(int c) { p().setResultCode(c); }
    public final int getResultCode() { return p().getResultCode(); }
    public final void setResultData(String d) { p().setResultData(d); }
    public final String getResultData() { return p().getResultData(); }
    public final void setResultExtras(Bundle e) { p().setResultExtras(e); }
    public final Bundle getResultExtras(boolean make) { return p().getResultExtras(make); }
    public final void setResult(int code, String data, Bundle extras) { p().setResult(code, data, extras); }
    public final void abortBroadcast() { p().abortBroadcast(); }
    public final boolean getAbortBroadcast() { return p().getAbortBroadcast(); }
    public final void clearAbortBroadcast() { p().clearAbortBroadcast(); }
    public final boolean isOrderedBroadcast() { return p().ordered; }
    public final boolean isInitialStickyBroadcast() { return false; }
    public final void setOrderedHint(boolean ordered) {}
    public final void setDebugUnregister(boolean debug) {}
    public final boolean getDebugUnregister() { return false; }
    public IBinder peekService(Context c, Intent service) { return null; }
    public android.os.UserHandle getSendingUser() { return android.os.Process.myUserHandle(); }

    public static class PendingResult {
        int code; String data; Bundle extras; boolean aborted; final boolean ordered; Runnable onFinish;
        public PendingResult(int code, String data, Bundle extras, boolean ordered) { this.code = code; this.data = data; this.extras = extras; this.ordered = ordered; }
        PendingResult() { this(0, null, null, false); }
        /** (lab) run when the receiver is done (now, or at finish() after goAsync) */
        public final void lab$onFinish(Runnable r) { onFinish = r; }
        public final void setResultCode(int c) { code = c; }
        public final int getResultCode() { return code; }
        public final void setResultData(String d) { data = d; }
        public final String getResultData() { return data; }
        public final void setResultExtras(Bundle e) { extras = e; }
        public final Bundle getResultExtras(boolean make) { if (extras == null && make) extras = new Bundle(); return extras; }
        public final void setResult(int c, String d, Bundle e) { code = c; data = d; extras = e; }
        public final boolean getAbortBroadcast() { return aborted; }
        public final void abortBroadcast() { aborted = true; }
        public final void clearAbortBroadcast() { aborted = false; }
        public final void finish() { Runnable r = onFinish; onFinish = null; if (r != null) r.run(); }
    }
}
