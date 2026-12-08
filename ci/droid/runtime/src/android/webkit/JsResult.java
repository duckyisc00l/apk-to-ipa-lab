package android.webkit;
/** The answer to a page's alert() or confirm(), given by the app's WebChromeClient. */
public class JsResult {
    public interface ResultReceiver { void onJsResultComplete(JsResult result); }
    private final ResultReceiver mReceiver; boolean lab$ok; private boolean mDone;
    public JsResult(ResultReceiver r) { mReceiver = r; }
    public final void cancel() { lab$ok = false; done(); }
    public final void confirm() { lab$ok = true; done(); }
    final void done() { if (mDone) return; mDone = true; if (mReceiver != null) mReceiver.onJsResultComplete(this); }
    public final boolean getResult() { return lab$ok; }
}
