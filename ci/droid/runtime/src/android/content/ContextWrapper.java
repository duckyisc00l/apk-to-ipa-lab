package android.content;

public class ContextWrapper extends Context {
    Context mBase;
    public ContextWrapper(Context base) { mBase = base; }
    protected void attachBaseContext(Context base) { if (mBase != null && mBase != base) throw new IllegalStateException("Base context already set"); mBase = base; }
    public Context getBaseContext() { return mBase; }
}
