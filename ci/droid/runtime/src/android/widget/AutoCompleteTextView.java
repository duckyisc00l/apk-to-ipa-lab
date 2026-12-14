package android.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.Droid;

/**
 * A text field with a list of suggestions under it. Typing filters the adapter (Filter runs off the main thread, as on
 * Android); the list shows in a PopupWindow below the field (or the anchor view) and a tap fills the field.
 * Material's exposed dropdown menu (MaterialAutoCompleteTextView) builds on this.
 */
public class AutoCompleteTextView extends EditText implements Filter.FilterListener {
    public interface Validator { boolean isValid(CharSequence text); CharSequence fixText(CharSequence invalidText); }
    public interface OnDismissListener { void onDismiss(); }

    private ListAdapter mAdapter; private Filter mFilter;
    private int mThreshold = 2, mDropDownAnchorId = View.NO_ID, mDropDownWidth = ViewGroup.LayoutParams.WRAP_CONTENT, mDropDownHeight = ViewGroup.LayoutParams.WRAP_CONTENT;
    private int mHOffset, mVOffset, mListSelection = ListView.INVALID_POSITION;
    private boolean mBlockCompletion, mPerforming, mDropDownAlwaysVisible, mDismissOnCompletion = true;
    private AdapterView.OnItemClickListener mItemClick; private AdapterView.OnItemSelectedListener mItemSelected;
    private Validator mValidator; private OnDismissListener mOnDismiss; private CharSequence mHint;
    private Drawable mDropDownBg;
    private final PopupWindow mPopup;
    private ListView mList;
    private DataSetObserver mObserver;

    public AutoCompleteTextView(Context c) { this(c, null); }
    public AutoCompleteTextView(Context c, AttributeSet a) { this(c, a, 0); }
    public AutoCompleteTextView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public AutoCompleteTextView(Context c, AttributeSet a, int s, int r) { this(c, a, s, r, null); }
    public AutoCompleteTextView(Context c, AttributeSet a, int s, int r, android.content.res.Resources.Theme popupTheme) {
        super(c, a, s, r);
        mPopup = new PopupWindow(c);
        mPopup.setOnDismissListener(new PopupWindow.OnDismissListener() { public void onDismiss() { if (mOnDismiss != null) mOnDismiss.onDismiss(); } });
        if (a instanceof lab.droid.Attrs) {
            lab.droid.Attrs at = (lab.droid.Attrs) a;
            if (at.has("completionThreshold")) mThreshold = Math.max(1, at.integer("completionThreshold", 2));
            if (at.has("completionHint")) mHint = at.text("completionHint");
            if (at.has("dropDownWidth")) mDropDownWidth = Math.round(at.dimen("dropDownWidth", -2));
            if (at.has("dropDownHeight")) mDropDownHeight = Math.round(at.dimen("dropDownHeight", -2));
        }
        super.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int c1, int a1) {}
            public void onTextChanged(CharSequence s, int st, int b, int c1) {}
            public void afterTextChanged(Editable e) { if (!mBlockCompletion) doFilter(e); }
        });
    }

    public <T extends ListAdapter & Filterable> void setAdapter(T adapter) {
        if (mAdapter != null && mObserver != null) mAdapter.unregisterDataSetObserver(mObserver);
        mAdapter = adapter;
        mFilter = adapter == null ? null : ((Filterable) adapter).getFilter();
        if (adapter != null) {
            if (mObserver == null) mObserver = new DataSetObserver() {
                public void onChanged() { if (mAdapter != null) post(new Runnable() { public void run() { if (mAdapter != null) onFilterComplete(mAdapter.getCount()); } }); }
            };
            adapter.registerDataSetObserver(mObserver);
        }
        if (mList != null) mList.setAdapter(adapter);
    }
    public ListAdapter getAdapter() { return mAdapter; }
    protected Filter getFilter() { return mFilter; }
    public void setThreshold(int t) { mThreshold = Math.max(1, t); }
    public int getThreshold() { return mThreshold; }
    public void setOnItemClickListener(AdapterView.OnItemClickListener l) { mItemClick = l; }
    public AdapterView.OnItemClickListener getOnItemClickListener() { return mItemClick; }
    public AdapterView.OnItemClickListener getItemClickListener() { return mItemClick; }
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener l) { mItemSelected = l; }
    public AdapterView.OnItemSelectedListener getOnItemSelectedListener() { return mItemSelected; }
    public AdapterView.OnItemSelectedListener getItemSelectedListener() { return mItemSelected; }
    public void setOnDismissListener(OnDismissListener l) { mOnDismiss = l; }
    public void setValidator(Validator v) { mValidator = v; }
    public Validator getValidator() { return mValidator; }
    public void performValidation() { if (mValidator == null) return; CharSequence t = getText(); if (!android.text.TextUtils.isEmpty(t) && !mValidator.isValid(t)) setText(mValidator.fixText(t)); }
    public void setCompletionHint(CharSequence h) { mHint = h; }
    public CharSequence getCompletionHint() { return mHint; }
    public int getDropDownAnchor() { return mDropDownAnchorId; }
    public void setDropDownAnchor(int id) { mDropDownAnchorId = id; }
    public int getDropDownWidth() { return mDropDownWidth; }
    public void setDropDownWidth(int w) { mDropDownWidth = w; }
    public int getDropDownHeight() { return mDropDownHeight; }
    public void setDropDownHeight(int h) { mDropDownHeight = h; }
    public int getDropDownHorizontalOffset() { return mHOffset; }
    public void setDropDownHorizontalOffset(int o) { mHOffset = o; }
    public int getDropDownVerticalOffset() { return mVOffset; }
    public void setDropDownVerticalOffset(int o) { mVOffset = o; }
    public Drawable getDropDownBackground() { return mDropDownBg; }
    public void setDropDownBackgroundDrawable(Drawable d) { mDropDownBg = d; mPopup.setBackgroundDrawable(d); }
    public void setDropDownBackgroundResource(int id) { setDropDownBackgroundDrawable(getContext().getDrawable(id)); }
    public void setDropDownAnimationStyle(int s) { mPopup.setAnimationStyle(s); }
    public int getDropDownAnimationStyle() { return mPopup.getAnimationStyle(); }
    public boolean isDropDownAlwaysVisible() { return mDropDownAlwaysVisible; }
    public void setDropDownAlwaysVisible(boolean v) { mDropDownAlwaysVisible = v; }
    public boolean isDropDownDismissedOnCompletion() { return mDismissOnCompletion; }
    public void setDropDownDismissedOnCompletion(boolean d) { mDismissOnCompletion = d; }
    public int getListSelection() { return mListSelection; }
    public void setListSelection(int p) { mListSelection = p; if (mList != null) mList.setSelection(p); }
    public void clearListSelection() { mListSelection = ListView.INVALID_POSITION; }
    public boolean isPopupShowing() { return mPopup.isShowing(); }
    public boolean isPerformingCompletion() { return mPerforming; }
    public boolean isInputMethodNotNeeded() { return mPopup.getInputMethodMode() == PopupWindow.INPUT_METHOD_NOT_NEEDED; }
    public int getInputMethodMode() { return mPopup.getInputMethodMode(); }
    public void setInputMethodMode(int m) { mPopup.setInputMethodMode(m); }
    public void setText(CharSequence text, boolean filter) {
        if (filter) { setText(text); return; }
        mBlockCompletion = true; try { setText(text); } finally { mBlockCompletion = false; }
    }
    public boolean enoughToFilter() { return getText().length() >= mThreshold; }
    public void refreshAutoCompleteResults() { doFilter(getText()); }

    private void doFilter(CharSequence text) {
        if (mFilter == null) return;
        if (enoughToFilter()) performFiltering(text, 0);
        else { if (!mDropDownAlwaysVisible) dismissDropDown(); mFilter.filter(null); }
    }
    protected void performFiltering(CharSequence text, int keyCode) { mFilter.filter(text, this); }
    public void onFilterComplete(int count) {
        if (!isAttachedToWindow() && getParent() == null) return;
        boolean any = mAdapter != null && mAdapter.getCount() > 0;
        if (any && (enoughToFilter() || mDropDownAlwaysVisible)) showDropDown();
        else if (!mDropDownAlwaysVisible && isPopupShowing()) dismissDropDown();
    }

    protected CharSequence convertSelectionToString(Object item) { return mFilter != null ? mFilter.convertResultToString(item) : item == null ? "" : item.toString(); }
    protected void replaceText(CharSequence text) { clearComposingText(); setText(text); Editable e = getText(); Selection.setSelection(e, e.length()); }
    public void clearComposingText() {}
    public void performCompletion() {
        if (mList == null || mAdapter == null) return;
        int p = mListSelection != ListView.INVALID_POSITION ? mListSelection : 0;
        if (p < mAdapter.getCount()) complete(null, p);
    }
    private void complete(View v, int position) {
        Object item = mAdapter.getItem(position);
        mPerforming = true;
        try { mBlockCompletion = true; replaceText(convertSelectionToString(item)); } finally { mBlockCompletion = false; mPerforming = false; }
        if (mItemClick != null) mItemClick.onItemClick(mList, v, position, mAdapter.getItemId(position));
        if (mDismissOnCompletion && !mDropDownAlwaysVisible) dismissDropDown();
    }
    public void showDropDown() {
        if (mAdapter == null) return;
        if (mList == null) {
            mList = new ListView(getContext());
            mList.setAdapter(mAdapter);
            mList.setOnItemClickListener(new AdapterView.OnItemClickListener() { public void onItemClick(AdapterView<?> p, View v, int pos, long id) { complete(v, pos); } });
            if (mDropDownBg == null) mList.setBackgroundColor(Droid.res.colorOf(Droid.res.themeAttr("colorBackgroundFloating")) != 0 ? Droid.res.colorOf(Droid.res.themeAttr("colorBackgroundFloating")) | 0xFF000000 : 0xFFFFFFFF);
            mPopup.setContentView(mList);
            mPopup.setElevation(8 * Droid.res.density());
        }
        View anchor = mDropDownAnchorId != View.NO_ID && getRootView() != null ? getRootView().findViewById(mDropDownAnchorId) : null;
        if (anchor == null) anchor = this;
        int w = mDropDownWidth == ViewGroup.LayoutParams.MATCH_PARENT ? (Droid.screen == null ? Droid.be.screenWidth() : Droid.screen.getWidth())
              : mDropDownWidth == ViewGroup.LayoutParams.WRAP_CONTENT ? anchor.getWidth() : mDropDownWidth;
        int maxH = mPopup.getMaxAvailableHeight(anchor, mVOffset);
        int h = mDropDownHeight > 0 ? Math.min(mDropDownHeight, maxH) : Math.min(maxH, Math.round(Math.min(mAdapter.getCount(), 6) * 48 * Droid.res.density()));
        mPopup.setWidth(w); mPopup.setHeight(h);
        if (mPopup.isShowing()) mPopup.update(anchor, mHOffset, mVOffset, w, h);
        else mPopup.showAsDropDown(anchor, mHOffset, mVOffset);
    }
    public void dismissDropDown() { mPopup.dismiss(); }
    @Override protected void onDetachedFromWindow() { dismissDropDown(); super.onDetachedFromWindow(); }
}
