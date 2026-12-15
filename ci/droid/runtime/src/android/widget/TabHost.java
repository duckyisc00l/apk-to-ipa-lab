package android.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import lab.droid.Droid;

/** Android's old tab container: a TabWidget of labels (id tabs) above a FrameLayout (id tabcontent) that shows one tab's view. */
public class TabHost extends FrameLayout {
    public interface OnTabChangeListener { void onTabChanged(String tabId); }
    public interface TabContentFactory { View createTabContent(String tag); }

    private TabWidget mTabWidget;
    private FrameLayout mContent;
    private final List<TabSpec> mSpecs = new ArrayList<TabSpec>();
    protected int mCurrentTab = -1;
    private View mCurrentView;
    private OnTabChangeListener mListener;

    public TabHost(Context c) { this(c, null); }
    public TabHost(Context c, AttributeSet a) { this(c, a, 0); }
    public TabHost(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public TabHost(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }

    public TabSpec newTabSpec(String tag) { if (tag == null) throw new IllegalArgumentException("tag must be non-null"); return new TabSpec(tag); }

    public void setup() {
        mTabWidget = (TabWidget) findViewById(0x01020013);
        if (mTabWidget == null) throw new RuntimeException("Your TabHost must have a TabWidget whose id attribute is 'android.R.id.tabs'");
        mTabWidget.lab$listener = new TabWidget.OnTabSelectionChanged() { public void onTabSelectionChanged(int i, boolean clicked) { setCurrentTab(i); } };
        mContent = (FrameLayout) findViewById(0x01020011);
        if (mContent == null) throw new RuntimeException("Your TabHost must have a FrameLayout whose id attribute is 'android.R.id.tabcontent'");
    }

    public void addTab(TabSpec spec) {
        if (spec.mIndicator == null) throw new IllegalArgumentException("you must specify a way to create the tab indicator.");
        if (spec.mContent == null) throw new IllegalArgumentException("you must specify a way to create the tab content");
        mTabWidget.addView(spec.mIndicator.view());
        mSpecs.add(spec);
        if (mCurrentTab == -1) setCurrentTab(0);
    }
    public void clearAllTabs() { mTabWidget.removeAllViews(); mContent.removeAllViews(); mSpecs.clear(); mCurrentTab = -1; mCurrentView = null; requestLayout(); invalidate(); }
    public TabWidget getTabWidget() { return mTabWidget; }
    public int getCurrentTab() { return mCurrentTab; }
    public String getCurrentTabTag() { return mCurrentTab >= 0 && mCurrentTab < mSpecs.size() ? mSpecs.get(mCurrentTab).mTag : null; }
    public View getCurrentTabView() { return mCurrentTab >= 0 && mCurrentTab < mSpecs.size() ? mTabWidget.getChildTabViewAt(mCurrentTab) : null; }
    public View getCurrentView() { return mCurrentView; }
    public void setCurrentTabByTag(String tag) { for (int i = 0; i < mSpecs.size(); i++) if (mSpecs.get(i).mTag.equals(tag)) { setCurrentTab(i); break; } }
    public FrameLayout getTabContentView() { return mContent; }
    public void setOnTabChangedListener(OnTabChangeListener l) { mListener = l; }

    public void setCurrentTab(int index) {
        if (index < 0 || index >= mSpecs.size() || index == mCurrentTab) return;
        if (mCurrentTab != -1) mSpecs.get(mCurrentTab).mContent.tabClosed();
        mCurrentTab = index;
        TabSpec spec = mSpecs.get(index);
        mTabWidget.focusCurrentTab(index);
        mCurrentView = spec.mContent.getContentView();
        if (mCurrentView.getParent() == null) mContent.addView(mCurrentView, new ViewGroup.LayoutParams(-1, -1));
        if (!mTabWidget.hasFocus()) mCurrentView.requestFocus();
        if (mListener != null) mListener.onTabChanged(getCurrentTabTag());
    }

    public class TabSpec {
        final String mTag;
        Indicator mIndicator;
        Content mContent;
        TabSpec(String tag) { mTag = tag; }
        public TabSpec setIndicator(CharSequence label) { mIndicator = new LabelIndicator(label, null); return this; }
        public TabSpec setIndicator(CharSequence label, Drawable icon) { mIndicator = new LabelIndicator(label, icon); return this; }
        public TabSpec setIndicator(final View v) { mIndicator = new Indicator() { public View view() { return v; } }; return this; }
        public TabSpec setContent(final int viewId) {
            final View v = TabHost.this.mContent.findViewById(viewId);
            if (v == null) throw new RuntimeException("Could not create tab content because could not find view with id " + viewId);
            v.setVisibility(GONE);
            mContent = new Content() { public View getContentView() { v.setVisibility(VISIBLE); return v; } public void tabClosed() { v.setVisibility(GONE); } };
            return this;
        }
        public TabSpec setContent(final TabContentFactory f) {
            mContent = new Content() {
                View v;
                public View getContentView() { if (v == null) v = f.createTabContent(mTag); v.setVisibility(VISIBLE); return v; }
                public void tabClosed() { if (v != null) v.setVisibility(GONE); }
            };
            return this;
        }
        public TabSpec setContent(Intent intent) {
            Droid.missing("TabHost.TabSpec.setContent(Intent) (activity inside a tab)");
            final TextView v = new TextView(getContext());
            mContent = new Content() { public View getContentView() { v.setVisibility(VISIBLE); return v; } public void tabClosed() { v.setVisibility(GONE); } };
            return this;
        }
        public String getTag() { return mTag; }
    }

    interface Indicator { View view(); }
    interface Content { View getContentView(); void tabClosed(); }

    private class LabelIndicator implements Indicator {
        final CharSequence label; final Drawable icon;
        LabelIndicator(CharSequence l, Drawable i) { label = l; icon = i; }
        public View view() {
            TextView t = new TextView(getContext());
            float d = Droid.res.density();
            t.setText(label == null ? "" : label.toString().toUpperCase());
            t.setGravity(Gravity.CENTER);
            t.setTextSize(14);
            t.setMinHeight((int) (48 * d));
            t.setPadding((int) (12 * d), 0, (int) (12 * d), 0);
            t.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            if (icon != null) t.setCompoundDrawablesWithIntrinsicBounds(null, icon, null, null);
            t.setTag(0x7d01fff1, Boolean.TRUE);
            t.setId(0x01020016);   // android.R.id.title, as in Android's tab_indicator layout
            return t;
        }
    }
}
