package android.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;

public class ContextThemeWrapper extends ContextWrapper {
    private int mThemeResource;
    public ContextThemeWrapper() { super(null); }
    public ContextThemeWrapper(Context base, int themeResId) { super(base); mThemeResource = themeResId; if (themeResId != 0) setTheme(themeResId); }
    public ContextThemeWrapper(Context base, Resources.Theme theme) { super(base); }
    private boolean mOverrideApplied;
    /** as Android: once, before the first getResources (AppCompat sets night mode here; ignoring it made the screen
     *  rebuild itself forever, as AppCompat saw the wrong mode after each recreate) */
    public void applyOverrideConfiguration(Configuration c) {
        if (mOverrideApplied) throw new IllegalStateException("Override configuration has already been set");
        mOverrideApplied = true;
        lab$overrideConfiguration(c);
    }
    @Override public void setTheme(int resid) { mThemeResource = resid; super.setTheme(resid); }
    public int lab$themeRes() { return mThemeResource; }
    protected void onApplyThemeResource(Resources.Theme theme, int resid, boolean first) {}
}
