package android.content;

/** A ContextWrapper whose base can be swapped later (WebView pools, Flutter's engine cache). */
public class MutableContextWrapper extends ContextWrapper {
    public MutableContextWrapper(Context base) { super(base); }
    public void setBaseContext(Context base) { mBase = base; }
}
