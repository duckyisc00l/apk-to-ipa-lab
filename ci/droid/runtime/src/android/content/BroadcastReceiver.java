package android.content;

public abstract class BroadcastReceiver {
    public abstract void onReceive(Context context, Intent intent);
    public final PendingResult goAsync() { return new PendingResult(); }
    public final void setResultCode(int c) {}
    public final int getResultCode() { return 0; }
    public final void setResultData(String d) {}
    public final void abortBroadcast() {}
    public final boolean isOrderedBroadcast() { return false; }
    public final boolean isInitialStickyBroadcast() { return false; }
    public static class PendingResult { public final void finish() {} }
}
