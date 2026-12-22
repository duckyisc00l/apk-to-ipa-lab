package android.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.*;
import lab.droid.*;

/** The framework Toolbar: navigation button, title and menu items in a row. */
public class Toolbar extends ViewGroup {
    public interface OnMenuItemClickListener { boolean onMenuItemClick(MenuItem item); }
    public static class LayoutParams extends ActionBar_LayoutParams {
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, int g) { super(w, h); gravity = g; }
        public LayoutParams(int g) { super(-2, -1); gravity = g; }   // as Android: wrap width, full height (Moshidon's toolbar logo, Dec 22)
        public LayoutParams(Context c, AttributeSet a) { super(c, a); }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); }
        public LayoutParams(ViewGroup.MarginLayoutParams p) { super(p); }
        public LayoutParams(LayoutParams p) { super(p); gravity = p.gravity; }
        public LayoutParams(android.app.ActionBar.LayoutParams p) { super(p); gravity = p.gravity; }
    }
    public static class ActionBar_LayoutParams extends ViewGroup.MarginLayoutParams { public int gravity; public ActionBar_LayoutParams(int w, int h) { super(w, h); } public ActionBar_LayoutParams(Context c, AttributeSet a) { super(c, a); } public ActionBar_LayoutParams(ViewGroup.LayoutParams p) { super(p); } }
    private final LinearLayout mRow;
    private final TextView mTitle, mNav;
    private final LinearLayout mMenuArea;
    private LabMenu mMenu;
    private OnMenuItemClickListener mListener;
    public Toolbar(Context c) { this(c, null); }
    public Toolbar(Context c, AttributeSet a) { this(c, a, 0); }
    public Toolbar(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public Toolbar(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        float d = Droid.res.density();
        mRow = new LinearLayout(c); mRow.setGravity(Gravity.CENTER_VERTICAL);
        mNav = new TextView(c); mNav.setTextSize(30); mNav.setGravity(Gravity.CENTER); mNav.setPadding(Math.round(12 * d), 0, Math.round(12 * d), 0); mNav.setVisibility(GONE);
        mTitle = new TextView(c); mTitle.setTextSize(20); mTitle.setTypeface(android.graphics.Typeface.DEFAULT_BOLD); mTitle.setMaxLines(1); mTitle.setPadding(Math.round(16 * d), 0, 0, 0);
        mMenuArea = new LinearLayout(c);
        mRow.addView(mNav, new LinearLayout.LayoutParams(-2, -1)); mRow.addView(mTitle, new LinearLayout.LayoutParams(0, -2, 1)); mRow.addView(mMenuArea, new LinearLayout.LayoutParams(-2, -1));
        super.addView(mRow, -1, new ViewGroup.LayoutParams(-1, -1));
        setMinimumHeight(Math.round(56 * d));
        if (a instanceof Attrs) { String t = ((Attrs) a).text("title"); if (t != null) setTitle(t); if (((Attrs) a).has("titleTextColor")) mTitle.setTextColor(((Attrs) a).color("titleTextColor", 0)); }
    }
    public void setTitle(CharSequence t) { mTitle.setText(t); }
    public void setTitle(int r) { setTitle(getContext().getText(r)); }
    public CharSequence getTitle() { return mTitle.getText(); }
    public void setSubtitle(CharSequence s) {}
    public void setSubtitle(int r) {}
    public void setTitleTextColor(int c) { mTitle.setTextColor(c); mNav.setTextColor(c); }
    public void setSubtitleTextColor(int c) {}
    public void setNavigationIcon(Drawable d) { mNav.setText(d == null ? "" : "‹"); mNav.setVisibility(d == null ? GONE : VISIBLE); }
    public void setNavigationIcon(int r) { setNavigationIcon(r == 0 ? null : getContext().getResources().getDrawable(r)); }
    public void setNavigationOnClickListener(View.OnClickListener l) { mNav.setOnClickListener(l); if (l != null) mNav.setVisibility(VISIBLE); if (mNav.getText().length() == 0) mNav.setText("‹"); }
    public void setNavigationContentDescription(CharSequence d) {}
    public void setNavigationContentDescription(int r) {}
    public void setLogo(Drawable d) {}
    public void setLogo(int r) {}
    public Menu getMenu() { if (mMenu == null) mMenu = new LabMenu(getContext()); return mMenu; }
    public void inflateMenu(int r) { new MenuInflater(getContext()).inflate(r, getMenu()); lab$showMenu(); }
    public void setOnMenuItemClickListener(OnMenuItemClickListener l) { mListener = l; }
    public void setPopupTheme(int r) {}
    public void setContentInsetsAbsolute(int l, int r) {}
    public void setContentInsetsRelative(int s, int e) {}
    public void setContentInsetStartWithNavigation(int i) {}
    public void setTitleMargin(int s, int t, int e, int b) {}
    public void setOverflowIcon(Drawable d) {}
    void lab$showMenu() {
        mMenuArea.removeAllViews(); float d = Droid.res.density();
        for (final MenuItem i : mMenu.lab$items()) {
            if (!i.isVisible()) continue;
            TextView b = new TextView(getContext()); b.setText(String.valueOf(i.getTitle()).toUpperCase()); b.setGravity(Gravity.CENTER); b.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            b.setTextColor(mTitle.getCurrentTextColor()); b.setPadding(Math.round(12 * d), 0, Math.round(12 * d), 0);
            b.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { if (mListener != null) mListener.onMenuItemClick(i); } });
            mMenuArea.addView(b, new LinearLayout.LayoutParams(-2, -1));
        }
    }
    @Override protected void onMeasure(int w, int h) { mRow.measure(w, MeasureSpec.makeMeasureSpec(Math.max(getMinimumHeight(), MeasureSpec.getMode(h) == MeasureSpec.EXACTLY ? MeasureSpec.getSize(h) : getMinimumHeight()), MeasureSpec.EXACTLY)); setMeasuredDimension(resolveSize(mRow.getMeasuredWidth(), w), resolveSize(mRow.getMeasuredHeight(), h)); }
    @Override protected void onLayout(boolean c, int l, int t, int r, int b) { mRow.layout(0, 0, r - l, b - t); }
    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(-2, -2); }
}
