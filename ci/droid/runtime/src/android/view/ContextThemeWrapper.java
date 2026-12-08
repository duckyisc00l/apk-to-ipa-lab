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
    public void applyOverrideConfiguration(Configuration c) {}
    @Override public void setTheme(int resid) { mThemeResource = resid; super.setTheme(resid); }
    public int lab$themeRes() { return mThemeResource; }
    protected void onApplyThemeResource(Resources.Theme theme, int resid, boolean first) {}
}
