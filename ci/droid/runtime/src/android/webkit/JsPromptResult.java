package android.webkit;
/** The answer to a page's prompt(). */
public class JsPromptResult extends JsResult {
    String lab$text;
    public JsPromptResult(ResultReceiver r) { super(r); }
    public void confirm(String result) { lab$text = result; lab$ok = true; done(); }
    public String getStringResult() { return lab$text; }
}
