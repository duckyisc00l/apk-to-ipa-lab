package android.app;

import android.content.Context;
import android.graphics.drawable.*;
import android.view.*;
import android.widget.*;
import lab.droid.*;

/** The framework action bar drawn by the activity's window. */
public class ActionBar {
    public static final int DISPLAY_USE_LOGO = 1, DISPLAY_SHOW_HOME = 2, DISPLAY_HOME_AS_UP = 4, DISPLAY_SHOW_TITLE = 8, DISPLAY_SHOW_CUSTOM = 16;
    public static final int NAVIGATION_MODE_STANDARD = 0, NAVIGATION_MODE_LIST = 1, NAVIGATION_MODE_TABS = 2;
    public interface OnMenuVisibilityListener { void onMenuVisibilityChanged(boolean isVisible); }
    public interface OnNavigationListener { boolean onNavigationItemSelected(int itemPosition, long itemId); }
    public interface TabListener {}
    public static abstract class Tab {}
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, int g) { super(w, h); gravity = g; }
        public LayoutParams(int g) { super(-2, -1); gravity = g; }
        public LayoutParams(ViewGroup.LayoutParams s) { super(s); }
    }
    private final Activity mActivity;
    private final Window mWindow;
    private int mOptions = DISPLAY_SHOW_TITLE | DISPLAY_SHOW_HOME;
    private View mCustom;
    private CharSequence mSubtitle;

    ActionBar(Activity a, Window w) { mActivity = a; mWindow = w; }
    public void setTitle(CharSequence t) { mActivity.setTitle(t); }
    public void setTitle(int id) { mActivity.setTitle(id); }
    public CharSequence getTitle() { return mActivity.getTitle(); }
    public void setSubtitle(CharSequence s) { mSubtitle = s; }
    public void setSubtitle(int id) { mSubtitle = mActivity.getText(id); }
    public CharSequence getSubtitle() { return mSubtitle; }
    public void setDisplayOptions(int o) { mOptions = o; apply(); }
    public void setDisplayOptions(int o, int mask) { mOptions = (mOptions & ~mask) | (o & mask); apply(); }
    public int getDisplayOptions() { return mOptions; }
    public void setDisplayHomeAsUpEnabled(boolean e) { setDisplayOptions(e ? DISPLAY_HOME_AS_UP : 0, DISPLAY_HOME_AS_UP); }
    public void setDisplayShowTitleEnabled(boolean e) { setDisplayOptions(e ? DISPLAY_SHOW_TITLE : 0, DISPLAY_SHOW_TITLE); }
    public void setDisplayShowHomeEnabled(boolean e) { setDisplayOptions(e ? DISPLAY_SHOW_HOME : 0, DISPLAY_SHOW_HOME); }
    public void setDisplayShowCustomEnabled(boolean e) { setDisplayOptions(e ? DISPLAY_SHOW_CUSTOM : 0, DISPLAY_SHOW_CUSTOM); }
    public void setDisplayUseLogoEnabled(boolean e) {}
    public void setHomeButtonEnabled(boolean e) {}
    public void setHomeAsUpIndicator(Drawable d) {}
    public void setHomeAsUpIndicator(int r) {}
    public void setHomeActionContentDescription(int r) {}
    public void setIcon(int r) {}
    public void setIcon(Drawable d) {}
    public void setLogo(int r) {}
    public void setLogo(Drawable d) {}
    public void setElevation(float e) {}
    public float getElevation() { return 0; }
    public void setBackgroundDrawable(Drawable d) { Bg b = Drawables.toBg(d); if (b != null) mWindow.lab$setBarColor(b.color); }
    public void setStackedBackgroundDrawable(Drawable d) {}
    public void setSplitBackgroundDrawable(Drawable d) {}
    public void setCustomView(View v) { mCustom = v; apply(); }
    public void setCustomView(View v, LayoutParams p) { setCustomView(v); }
    public void setCustomView(int resId) { setCustomView(LayoutInflater.from(getThemedContext()).inflate(resId, null)); }
    public View getCustomView() { return mCustom; }
    public void setNavigationMode(int m) {}
    public int getNavigationMode() { return NAVIGATION_MODE_STANDARD; }
    public void setListNavigationCallbacks(SpinnerAdapter a, OnNavigationListener l) { Droid.missing("ActionBar list navigation"); }
    public void addOnMenuVisibilityListener(OnMenuVisibilityListener l) {}
    public void removeOnMenuVisibilityListener(OnMenuVisibilityListener l) {}
    public int getHeight() { View b = mWindow.lab$bar(); return b == null ? 0 : b.getHeight(); }
    public void show() { mWindow.lab$setActionBarVisible(true); }
    public void hide() { mWindow.lab$setActionBarVisible(false); }
    public boolean isShowing() { return mWindow.lab$actionBarVisible(); }
    public void setHideOnContentScrollEnabled(boolean e) {}
    public void setShowHideAnimationEnabled(boolean e) {}
    public Context getThemedContext() { return mActivity; }
    private void apply() {
        mWindow.lab$setUpVisible((mOptions & DISPLAY_HOME_AS_UP) != 0);
        TextView t = mWindow.lab$titleView();
        if (t != null) t.setVisibility((mOptions & DISPLAY_SHOW_TITLE) != 0 ? View.VISIBLE : View.INVISIBLE);
        if ((mOptions & DISPLAY_SHOW_CUSTOM) != 0 && mCustom != null) mWindow.lab$setCustomBarView(mCustom);
    }
}
