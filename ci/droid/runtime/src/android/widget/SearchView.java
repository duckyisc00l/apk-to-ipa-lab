package android.widget;

import android.app.SearchableInfo;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.CollapsibleActionView;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import lab.droid.Droid;
import lab.droid.Framework;
import lab.droid.TextInput;

/**
 * Android's framework search box: a magnifier that opens into a text field with a clear button.
 * Children carry Android's ids (search_button, search_src_text, search_close_btn, search_go_btn) so apps that look them up find them.
 */
public class SearchView extends LinearLayout implements CollapsibleActionView {
    public interface OnQueryTextListener { boolean onQueryTextSubmit(String query); boolean onQueryTextChange(String newText); }
    public interface OnCloseListener { boolean onClose(); }
    public interface OnSuggestionListener { boolean onSuggestionSelect(int position); boolean onSuggestionClick(int position); }

    private final TextView mSearchButton, mClose, mGo;
    private final EditText mQuery;
    private boolean mIconifiedByDefault = true, mIconified, mSubmitEnabled, mExpandedInActionView, mClearingFocus;
    private OnQueryTextListener mQueryListener;
    private OnCloseListener mCloseListener;
    private OnSuggestionListener mSuggestionListener;
    private View.OnClickListener mSearchClick;
    private View.OnFocusChangeListener mQueryFocus;
    private CursorAdapter mSuggestions;
    private SearchableInfo mSearchable;
    private int mMaxWidth;
    private CharSequence mHint;
    private CharSequence mOldQuery = "";

    public SearchView(Context c) { this(c, null); }
    public SearchView(Context c, AttributeSet a) { this(c, a, 0); }
    public SearchView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public SearchView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER_VERTICAL);
        float d = Droid.res.density();
        mSearchButton = icon(c, "⌕", "search_button", 22);
        mQuery = new EditText(c);
        mQuery.setId(Framework.id("id", "search_src_text"));
        mQuery.setSingleLine(true);
        mQuery.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        mQuery.setBackground(new android.graphics.drawable.ColorDrawable(0));   // no underline: the box is the bar
        mQuery.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        mQuery.setTextSize(16);
        mQuery.setHint("Search…");
        mQuery.setPadding((int) (4 * d), 0, (int) (4 * d), 0);
        mClose = icon(c, "✕", "search_close_btn", 18);
        mGo = icon(c, "›", "search_go_btn", 26);
        addView(mSearchButton, new LinearLayout.LayoutParams((int) (48 * d), -1));
        addView(mQuery, new LinearLayout.LayoutParams(0, -1, 1));
        addView(mClose, new LinearLayout.LayoutParams((int) (48 * d), -1));
        addView(mGo, new LinearLayout.LayoutParams((int) (48 * d), -1));
        mSearchButton.setOnClickListener(new OnClickListener() { public void onClick(View v) { onSearchClicked(); } });
        mClose.setOnClickListener(new OnClickListener() { public void onClick(View v) { onCloseClicked(); } });
        mGo.setOnClickListener(new OnClickListener() { public void onClick(View v) { submit(); } });
        mQuery.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int co, int af) {}
            public void onTextChanged(CharSequence s, int st, int be, int co) { textChanged(s); }
            public void afterTextChanged(Editable e) {}
        });
        mQuery.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView v, int id, KeyEvent e) { submit(); return true; }
        });
        mQuery.setOnFocusChangeListener(new OnFocusChangeListener() { public void onFocusChange(View v, boolean has) { if (mQueryFocus != null) mQueryFocus.onFocusChange(SearchView.this, has); } });
        if (a != null) {
            String ns = "http://schemas.android.com/apk/res/android";
            String h = a.getAttributeValue(ns, "queryHint");
            if (h != null) { CharSequence t = h.startsWith("@") ? text(c, a.getAttributeResourceValue(ns, "queryHint", 0)) : h; if (t != null) setQueryHint(t); }
            mIconifiedByDefault = a.getAttributeBooleanValue(ns, "iconifiedByDefault", true);
            int mw = a.getAttributeIntValue(ns, "maxWidth", -1); if (mw > 0) mMaxWidth = mw;
        }
        setIconified(mIconifiedByDefault);
    }
    private static CharSequence text(Context c, int id) { try { return id == 0 ? null : c.getText(id); } catch (RuntimeException e) { return null; } }
    private TextView icon(Context c, String glyph, String id, int size) {
        TextView t = new TextView(c);
        t.setText(glyph); t.setTextSize(size); t.setGravity(Gravity.CENTER);
        t.setTextColor(0x8A000000); t.setId(Framework.id("id", id)); t.setClickable(true); t.setFocusable(true);
        return t;
    }

    /** the runtime's action bar: text and icons in the bar's foreground colour */
    public void lab$colors(int fg) {
        mQuery.setTextColor(fg); mQuery.setHintTextColor((fg & 0xFFFFFF) | 0x99000000);
        mSearchButton.setTextColor(fg); mClose.setTextColor(fg); mGo.setTextColor(fg);
    }

    // ---- query ----
    public CharSequence getQuery() { return mQuery.getText(); }
    public void setQuery(CharSequence q, boolean submit) {
        mQuery.setText(q == null ? "" : q);
        if (q != null) mQuery.setSelection(q.length());
        if (submit && q != null && q.length() > 0) submit();
    }
    public void setQueryHint(CharSequence h) { mHint = h; mQuery.setHint(h == null ? "Search…" : h); }
    public CharSequence getQueryHint() { return mHint; }
    public void setOnQueryTextListener(OnQueryTextListener l) { mQueryListener = l; }
    public void setOnCloseListener(OnCloseListener l) { mCloseListener = l; }
    public void setOnQueryTextFocusChangeListener(OnFocusChangeListener l) { mQueryFocus = l; }
    public void setOnSuggestionListener(OnSuggestionListener l) { mSuggestionListener = l; }
    public void setOnSearchClickListener(OnClickListener l) { mSearchClick = l; }
    public void setSuggestionsAdapter(CursorAdapter a) { mSuggestions = a; }
    public CursorAdapter getSuggestionsAdapter() { return mSuggestions; }
    public void setSearchableInfo(SearchableInfo s) { mSearchable = s; }
    public void setAppSearchData(android.os.Bundle b) {}
    public void setImeOptions(int o) { mQuery.setImeOptions(o); }
    public int getImeOptions() { return mQuery.getImeOptions(); }
    public void setInputType(int t) { mQuery.setInputType(t); }
    public int getInputType() { return mQuery.getInputType(); }
    public void setMaxWidth(int w) { mMaxWidth = w; requestLayout(); }
    public int getMaxWidth() { return mMaxWidth; }
    public void setSubmitButtonEnabled(boolean e) { mSubmitEnabled = e; update(); }
    public boolean isSubmitButtonEnabled() { return mSubmitEnabled; }
    public void setQueryRefinementEnabled(boolean e) {}
    public boolean isQueryRefinementEnabled() { return false; }

    // ---- iconified ----
    public void setIconifiedByDefault(boolean i) { if (mIconifiedByDefault == i) return; mIconifiedByDefault = i; setIconified(i); }
    public boolean isIconfiedByDefault() { return mIconifiedByDefault; }
    public boolean isIconifiedByDefault() { return mIconifiedByDefault; }
    public void setIconified(boolean i) { if (i) onCloseClicked(); else onSearchClicked(); }
    public boolean isIconified() { return mIconified; }

    private void onSearchClicked() {
        mIconified = false;
        update();
        mQuery.requestFocus();
        if (mSearchClick != null) mSearchClick.onClick(this);
    }
    private void onCloseClicked() {
        if (mQuery.getText().length() == 0) {
            if (mIconifiedByDefault && (mCloseListener == null || !mCloseListener.onClose())) {
                mIconified = true;
                clearFocus();
                update();
            } else update();
        } else {
            mQuery.setText("");
            mQuery.requestFocus();
        }
    }
    private void update() {
        boolean collapsed = mIconified && !mExpandedInActionView;
        mSearchButton.setVisibility(collapsed ? VISIBLE : GONE);
        mQuery.setVisibility(collapsed ? GONE : VISIBLE);
        boolean hasText = mQuery.getText().length() > 0;
        mClose.setVisibility(!collapsed && (hasText || (mIconifiedByDefault && !mExpandedInActionView)) ? VISIBLE : GONE);
        mGo.setVisibility(!collapsed && mSubmitEnabled && hasText ? VISIBLE : GONE);
        requestLayout();
    }
    private void textChanged(CharSequence s) {
        update();
        if (mQueryListener != null && !s.toString().equals(mOldQuery.toString())) mQueryListener.onQueryTextChange(s.toString());
        mOldQuery = s.toString();
    }
    private void submit() {
        CharSequence q = mQuery.getText();
        if (q == null || q.toString().trim().length() == 0) return;
        if (mQueryListener == null || !mQueryListener.onQueryTextSubmit(q.toString())) {
            if (mSearchable != null) Droid.missing("SearchView search intent (searchable activity)");
            TextInput.hide();
        }
    }
    @Override public void clearFocus() { mClearingFocus = true; super.clearFocus(); mQuery.clearFocus(); TextInput.hide(); mClearingFocus = false; }

    // ---- in the action bar ----
    public void onActionViewExpanded() {
        if (mExpandedInActionView) return;
        mExpandedInActionView = true;
        mIconified = false;
        update();
        mQuery.requestFocus();
        TextInput.show(mQuery);
    }
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        mExpandedInActionView = false;
        mIconified = true;
        update();
    }

    @Override protected void onMeasure(int w, int h) {
        if (mMaxWidth > 0 && MeasureSpec.getMode(w) != MeasureSpec.EXACTLY) {
            int size = MeasureSpec.getMode(w) == MeasureSpec.UNSPECIFIED ? mMaxWidth : Math.min(mMaxWidth, MeasureSpec.getSize(w));
            w = MeasureSpec.makeMeasureSpec(size, MeasureSpec.AT_MOST);
        }
        super.onMeasure(w, h);
    }
}
