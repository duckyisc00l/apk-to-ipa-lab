package android.view.contentcapture;
/** Content capture is off on iPhone: View.getContentCaptureSession() answers null, as Android does when it is disabled. */
public abstract class ContentCaptureSession implements AutoCloseable {
    public final void close() {}
    public android.view.autofill.AutofillId newAutofillId(android.view.autofill.AutofillId host, long virtualId) { return null; }
    public final android.view.ViewStructure newVirtualViewStructure(android.view.autofill.AutofillId parent, long virtualId) { return null; }
    public final void notifyViewAppeared(android.view.ViewStructure s) {}
    public final void notifyViewDisappeared(android.view.autofill.AutofillId id) {}
    public final void notifyViewsDisappeared(android.view.autofill.AutofillId host, long[] ids) {}
    public final void notifyViewTextChanged(android.view.autofill.AutofillId id, CharSequence t) {}
    public final void notifyViewsAppeared(java.util.List<android.view.ViewStructure> l) {}
}
