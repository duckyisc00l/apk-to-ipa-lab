package android.os;

public final class CancellationSignal {
    public interface OnCancelListener { void onCancel(); }
    private boolean mCancelled; private OnCancelListener mL;
    public boolean isCanceled() { return mCancelled; }
    public void throwIfCanceled() { if (mCancelled) throw new OperationCanceledException(); }
    public void cancel() { mCancelled = true; if (mL != null) mL.onCancel(); }
    public void setOnCancelListener(OnCancelListener l) { mL = l; if (mCancelled && l != null) l.onCancel(); }
}
