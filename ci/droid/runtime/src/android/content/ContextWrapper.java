package android.content;

public class ContextWrapper extends Context {
    Context mBase;
    public ContextWrapper(Context base) { mBase = base; }
    protected void attachBaseContext(Context base) { if (mBase != null && mBase != base) throw new IllegalStateException("Base context already set"); mBase = base; }
    public Context getBaseContext() { return mBase; }
    private boolean lab$inRes;
    /** as Android: a wrapper answers from its base, so a base that overrides getResources (AppCompat's night-mode
     *  ContextThemeWrapper, a locale wrapper) decides what the activity or app around it sees. Without this, AppCompat
     *  saw the system's day mode on its own activity after each recreate and recreated it again, forever. */
    @Override public android.content.res.Resources getResources() {
        if (lab$ownRes != null) return lab$ownRes;
        Context b = mBase;
        if (b != null && b != this && !lab$inRes) { lab$inRes = true; try { return b.getResources(); } finally { lab$inRes = false; } }
        return super.getResources();
    }
}
