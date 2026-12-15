package android.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.*;

/**
 * The top of a settings screen. Its list shows each row, with a category's rows flattened under the category's header;
 * a screen inside a screen is a row that opens a full-screen page of its own.
 */
public final class PreferenceScreen extends PreferenceGroup implements AdapterView.OnItemClickListener, DialogInterface.OnDismissListener {
    private ListAdapter mRootAdapter;
    private Dialog mDialog;
    private ListView mListView;
    private boolean mRefreshPosted;

    PreferenceScreen(Context context, AttributeSet attrs) { super(context, attrs, PrefAttrs.attr("preferenceScreenStyle")); }

    public ListAdapter getRootAdapter() { if (mRootAdapter == null) mRootAdapter = onCreateRootAdapter(); return mRootAdapter; }
    protected ListAdapter onCreateRootAdapter() { return new Flat(this); }

    public void bind(ListView listView) {
        listView.setOnItemClickListener(this);
        listView.setAdapter(getRootAdapter());
        mListView = listView;
        onAttachedToActivity();
    }
    /** redraw this screen's list once, after the changes in hand */
    void lab$refresh() {
        if (mRootAdapter == null || mRefreshPosted) return;
        mRefreshPosted = true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { public void run() {
            mRefreshPosted = false;
            if (mRootAdapter instanceof BaseAdapter) ((BaseAdapter) mRootAdapter).notifyDataSetChanged();
        }});
    }

    protected void onClick() {
        if (getIntent() != null || getFragment() != null || getPreferenceCount() == 0) return;
        showDialog(null);
    }
    private void showDialog(Bundle state) {
        Context c = getContext();
        if (mListView != null) mListView.setAdapter(null);
        ListView list = new ListView(c);
        list.setId(lab.droid.Framework.ID_LIST);
        bind(list);
        Dialog d = mDialog = new Dialog(c);
        LinearLayout page = new LinearLayout(c); page.setOrientation(LinearLayout.VERTICAL);
        float dp = c.getResources().getDisplayMetrics().density;
        CharSequence title = getTitle();
        if (!TextUtils.isEmpty(title)) {
            TextView t = new TextView(c); t.setText(title); t.setTextSize(20);
            t.setPadding(Math.round(16 * dp), Math.round(16 * dp), Math.round(16 * dp), Math.round(16 * dp));
            page.addView(t, new LinearLayout.LayoutParams(-1, -2));
            d.setTitle(title);
        }
        page.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        page.setBackgroundColor(lab$windowColor(c));
        d.setContentView(page, new ViewGroup.LayoutParams(-1, -1));
        if (d.getWindow() != null) d.getWindow().setLayout(-1, -1);
        d.setOnDismissListener(this);
        if (state != null) d.onRestoreInstanceState(state);
        d.show();
    }
    static int lab$windowColor(Context c) {
        try {
            android.content.res.TypedArray a = c.obtainStyledAttributes(new int[] { PrefAttrs.attr("colorBackground") });
            try { int col = a.getColor(0, 0); if (col != 0) return col; } finally { a.recycle(); }
        } catch (Throwable t) {}
        return 0xFFFFFFFF;
    }
    public void onDismiss(DialogInterface dialog) { mDialog = null; }
    public Dialog getDialog() { return mDialog; }

    public void onItemClick(AdapterView parent, View view, int position, long id) {
        // this runtime's lists count positions from the adapter's first row (headers aren't counted)
        Object item = getRootAdapter().getItem(position);
        if (!(item instanceof Preference)) return;
        ((Preference) item).performClick(this);
    }
    protected boolean isOnSameScreenAsChildren() { return false; }

    protected Parcelable onSaveInstanceState() {
        Parcelable sup = super.onSaveInstanceState();
        if (mDialog == null || !mDialog.isShowing()) return sup;
        SavedState s = new SavedState(sup); s.isDialogShowing = true; s.dialogBundle = mDialog.onSaveInstanceState();
        return s;
    }
    protected void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedState)) { super.onRestoreInstanceState(state); return; }
        SavedState s = (SavedState) state;
        super.onRestoreInstanceState(s.getSuperState());
        if (s.isDialogShowing) showDialog(s.dialogBundle);
    }
    private static class SavedState extends BaseSavedState {
        boolean isDialogShowing; Bundle dialogBundle;
        SavedState(Parcelable sup) { super(sup); }
    }

    /** the list's rows: the screen's preferences, each category's rows after its header */
    static final class Flat extends BaseAdapter {
        private final PreferenceGroup mRoot;
        private final List<Preference> mRows = new ArrayList<Preference>();
        private final Map<Preference, View> mViews = new WeakHashMap<Preference, View>();
        Flat(PreferenceGroup root) { mRoot = root; sync(); }
        private void sync() { mRows.clear(); flatten(mRoot, mRows); }
        private static void flatten(PreferenceGroup g, List<Preference> out) {
            g.sortPreferences();
            for (int i = 0, n = g.getPreferenceCount(); i < n; i++) {
                Preference p = g.getPreference(i);
                out.add(p);
                if (p instanceof PreferenceGroup && ((PreferenceGroup) p).isOnSameScreenAsChildren()) flatten((PreferenceGroup) p, out);
            }
        }
        @Override public void notifyDataSetChanged() { sync(); super.notifyDataSetChanged(); }
        public int getCount() { return mRows.size(); }
        public Object getItem(int position) { return position < 0 || position >= mRows.size() ? null : mRows.get(position); }
        public long getItemId(int position) { Preference p = (Preference) getItem(position); return p == null ? -1 : p.lab$id(); }
        @Override public boolean hasStableIds() { return true; }
        @Override public boolean areAllItemsEnabled() { return false; }
        @Override public boolean isEnabled(int position) { Preference p = (Preference) getItem(position); return p != null && p.isSelectable() && !p.lab$isCategory(); }
        public View getView(int position, View convertView, ViewGroup parent) {
            Preference p = mRows.get(position);
            View v = p.getView(convertView != null ? convertView : mViews.get(p), parent);
            mViews.put(p, v);
            return v;
        }
    }
}
