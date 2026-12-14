package android.app;

import android.content.*;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.*;
import android.widget.*;
import java.util.*;
import lab.droid.*;

/** Android's alert dialog laid out like Material: title, message or list, custom view, buttons on the right. */
public class AlertDialog extends Dialog implements DialogInterface {
    public static final int THEME_TRADITIONAL = 1, THEME_HOLO_DARK = 2, THEME_HOLO_LIGHT = 3, THEME_DEVICE_DEFAULT_DARK = 4, THEME_DEVICE_DEFAULT_LIGHT = 5;
    CharSequence mTitle, mMessage;
    Drawable mIcon;
    View mView, mCustomTitle;
    final CharSequence[] mButtonText = new CharSequence[3];
    final OnClickListener[] mButtonListener = new OnClickListener[3];
    final Button[] mButtons = new Button[3];
    CharSequence[] mItems;
    ListAdapter mAdapter;
    OnClickListener mItemsListener;
    boolean[] mCheckedItems;
    int mCheckedItem = -1;
    OnMultiChoiceClickListener mMultiListener;
    boolean mSingleChoice, mMultiChoice;
    private TextView mMessageView;
    private ListView mList;

    protected AlertDialog(Context context) { super(context); }
    protected AlertDialog(Context context, int themeResId) { super(context, themeResId); }
    protected AlertDialog(Context context, boolean cancelable, OnCancelListener l) { super(context, cancelable, l); }

    @Override protected void onCreate(android.os.Bundle saved) { lab$build(); }
    void lab$build() {
        final Context c = getContext();
        float d = Droid.res.density();
        int p24 = Math.round(24 * d), p8 = Math.round(8 * d);
        LinearLayout root = new LinearLayout(c); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(0, Math.round(20 * d), 0, p8);
        if (mCustomTitle != null) root.addView(mCustomTitle, new LinearLayout.LayoutParams(-1, -2));
        else if (mTitle != null && mTitle.length() > 0) {
            TextView t = new TextView(c); t.setText(mTitle); t.setTextSize(20); t.setTypeface(android.graphics.Typeface.DEFAULT_BOLD); t.setTextColor(0xDE000000);
            t.setPadding(p24, 0, p24, Math.round(12 * d)); t.setId(0x01020016);
            root.addView(t, new LinearLayout.LayoutParams(-1, -2));
        }
        if (mMessage != null) {
            ScrollView sv = new ScrollView(c);
            mMessageView = new TextView(c); mMessageView.setId(0x0102000b); mMessageView.setText(mMessage); mMessageView.setTextSize(16); mMessageView.setTextColor(0x99000000);
            mMessageView.setPadding(p24, 0, p24, Math.round(12 * d));
            sv.addView(mMessageView, new FrameLayout.LayoutParams(-1, -2));
            root.addView(sv, new LinearLayout.LayoutParams(-1, -2, 1));
        }
        if (mItems != null || mAdapter != null) {
            mList = new ListView(c); mList.setDividerHeight(0);
            ListAdapter ad = mAdapter;
            if (ad == null) {
                int layout = mMultiChoice ? Framework.layoutId("simple_list_item_multiple_choice") : mSingleChoice ? Framework.layoutId("simple_list_item_single_choice") : Framework.layoutId("simple_list_item_1");
                ad = new ArrayAdapter<CharSequence>(c, layout, 0x01020014, mItems);
            }
            mList.setChoiceMode(mMultiChoice ? ListView.CHOICE_MODE_MULTIPLE : mSingleChoice ? ListView.CHOICE_MODE_SINGLE : ListView.CHOICE_MODE_NONE);
            mList.setAdapter(ad);
            if (mSingleChoice && mCheckedItem >= 0) mList.setItemChecked(mCheckedItem, true);
            if (mMultiChoice && mCheckedItems != null) for (int i = 0; i < mCheckedItems.length; i++) mList.setItemChecked(i, mCheckedItems[i]);
            mList.setOnItemClickListener(new AdapterView.OnItemClickListener() { public void onItemClick(AdapterView<?> p, View v, int pos, long id) {
                if (mMultiChoice) { boolean now = mList.isItemChecked(pos); if (mCheckedItems != null && pos < mCheckedItems.length) mCheckedItems[pos] = now; if (mMultiListener != null) mMultiListener.onClick(AlertDialog.this, pos, now); return; }
                if (mItemsListener != null) mItemsListener.onClick(AlertDialog.this, pos);
                if (!mSingleChoice) dismiss();
            }});
            root.addView(mList, new LinearLayout.LayoutParams(-1, -2, 1));
        }
        if (mView != null) { if (mView.getParent() != null) ((ViewGroup) mView.getParent()).removeView(mView); root.addView(mView, new LinearLayout.LayoutParams(-1, -2, 1)); }
        LinearLayout buttons = new LinearLayout(c); buttons.setGravity(Gravity.END | Gravity.CENTER_VERTICAL); buttons.setPadding(p8, p8, p8, 0);
        int accent = Droid.accent();
        int[] order = { 2, 1, 0 };   // neutral, negative, positive (positive on the right)
        boolean any = false;
        for (int k : order) {
            if (mButtonText[k] == null) continue;
            any = true;
            final int which = k == 0 ? BUTTON_POSITIVE : k == 1 ? BUTTON_NEGATIVE : BUTTON_NEUTRAL;
            final int idx = k;
            Button b = new Button(c); b.setText(mButtonText[k]); b.setTextColor(accent); b.setBackground(null); b.setId(k == 0 ? 0x01020019 : k == 1 ? 0x0102001a : 0x0102001b);
            b.setOnClickListener(new View.OnClickListener() { public void onClick(View v) {
                if (mButtonListener[idx] != null) mButtonListener[idx].onClick(AlertDialog.this, which);
                dismiss();
            }});
            mButtons[k] = b;
            if (k == 2) { buttons.addView(b, new LinearLayout.LayoutParams(-2, -2)); View sp = new View(c); buttons.addView(sp, new LinearLayout.LayoutParams(0, 1, 1)); }
            else buttons.addView(b, new LinearLayout.LayoutParams(-2, -2));
        }
        if (any) root.addView(buttons, new LinearLayout.LayoutParams(-1, -2));
        setContentView(root, new ViewGroup.LayoutParams(-1, -2));
    }
    public Button getButton(int whichButton) { create(); int k = whichButton == BUTTON_POSITIVE ? 0 : whichButton == BUTTON_NEGATIVE ? 1 : 2; return mButtons[k]; }
    public ListView getListView() { create(); return mList; }
    @Override public void setTitle(CharSequence title) { mTitle = title; }
    public void setCustomTitle(View v) { mCustomTitle = v; }
    public void setMessage(CharSequence m) { mMessage = m; if (mMessageView != null) mMessageView.setText(m); }
    public void setView(View v) { mView = v; }
    public void setView(View v, int l, int t, int r, int b) { v.setPadding(l, t, r, b); mView = v; }
    public void setIcon(int id) {}
    public void setIcon(Drawable d) { mIcon = d; }
    public void setIconAttribute(int a) {}
    public void setInverseBackgroundForced(boolean f) {}
    public void setButton(int which, CharSequence text, OnClickListener l) { int k = which == BUTTON_POSITIVE ? 0 : which == BUTTON_NEGATIVE ? 1 : 2; mButtonText[k] = text; mButtonListener[k] = l; }
    public void setButton(int which, CharSequence text, Message msg) { setButton(which, text, (OnClickListener) null); }
    public void setButton(int which, CharSequence text, Drawable icon, OnClickListener l) { setButton(which, text, l); }
    @Deprecated public void setButton(CharSequence text, OnClickListener l) { setButton(BUTTON_POSITIVE, text, l); }
    @Deprecated public void setButton2(CharSequence text, OnClickListener l) { setButton(BUTTON_NEGATIVE, text, l); }
    @Deprecated public void setButton3(CharSequence text, OnClickListener l) { setButton(BUTTON_NEUTRAL, text, l); }

    public static class Builder {
        private final Context mContext;
        private final AlertDialog d;
        private boolean mCancelable = true;
        private OnCancelListener mOnCancel; private OnDismissListener mOnDismiss; private OnKeyListener mOnKey;
        public Builder(Context context) { this(context, 0); }
        public Builder(Context context, int themeResId) { mContext = context; d = new AlertDialog(context, themeResId); }
        public Context getContext() { return mContext; }
        public Builder setTitle(int id) { d.mTitle = mContext.getText(id); return this; }
        public Builder setTitle(CharSequence t) { d.mTitle = t; return this; }
        public Builder setCustomTitle(View v) { d.mCustomTitle = v; return this; }
        public Builder setMessage(int id) { d.mMessage = mContext.getText(id); return this; }
        public Builder setMessage(CharSequence m) { d.mMessage = m; return this; }
        public Builder setIcon(int id) { return this; }
        public Builder setIcon(Drawable icon) { d.mIcon = icon; return this; }
        public Builder setIconAttribute(int a) { return this; }
        public Builder setPositiveButton(int id, OnClickListener l) { return setPositiveButton(mContext.getText(id), l); }
        public Builder setPositiveButton(CharSequence t, OnClickListener l) { d.mButtonText[0] = t; d.mButtonListener[0] = l; return this; }
        public Builder setPositiveButtonIcon(Drawable i) { return this; }
        public Builder setNegativeButton(int id, OnClickListener l) { return setNegativeButton(mContext.getText(id), l); }
        public Builder setNegativeButton(CharSequence t, OnClickListener l) { d.mButtonText[1] = t; d.mButtonListener[1] = l; return this; }
        public Builder setNegativeButtonIcon(Drawable i) { return this; }
        public Builder setNeutralButton(int id, OnClickListener l) { return setNeutralButton(mContext.getText(id), l); }
        public Builder setNeutralButton(CharSequence t, OnClickListener l) { d.mButtonText[2] = t; d.mButtonListener[2] = l; return this; }
        public Builder setNeutralButtonIcon(Drawable i) { return this; }
        public Builder setCancelable(boolean c) { mCancelable = c; return this; }
        public Builder setOnCancelListener(OnCancelListener l) { mOnCancel = l; return this; }
        public Builder setOnDismissListener(OnDismissListener l) { mOnDismiss = l; return this; }
        public Builder setOnKeyListener(OnKeyListener l) { mOnKey = l; return this; }
        public Builder setItems(int id, OnClickListener l) { return setItems(mContext.getResources().getTextArray(id), l); }
        public Builder setItems(CharSequence[] items, OnClickListener l) { d.mItems = items; d.mItemsListener = l; return this; }
        public Builder setAdapter(ListAdapter a, OnClickListener l) { d.mAdapter = a; d.mItemsListener = l; return this; }
        public Builder setCursor(Cursor c, OnClickListener l, String label) { Droid.missing("AlertDialog.Builder.setCursor"); return this; }
        public Builder setMultiChoiceItems(int id, boolean[] checked, OnMultiChoiceClickListener l) { return setMultiChoiceItems(mContext.getResources().getTextArray(id), checked, l); }
        public Builder setMultiChoiceItems(CharSequence[] items, boolean[] checked, OnMultiChoiceClickListener l) { d.mItems = items; d.mCheckedItems = checked; d.mMultiListener = l; d.mMultiChoice = true; return this; }
        public Builder setMultiChoiceItems(Cursor c, String isChecked, String label, OnMultiChoiceClickListener l) { return this; }
        public Builder setSingleChoiceItems(int id, int checked, OnClickListener l) { return setSingleChoiceItems(mContext.getResources().getTextArray(id), checked, l); }
        public Builder setSingleChoiceItems(CharSequence[] items, int checked, OnClickListener l) { d.mItems = items; d.mCheckedItem = checked; d.mItemsListener = l; d.mSingleChoice = true; return this; }
        public Builder setSingleChoiceItems(ListAdapter a, int checked, OnClickListener l) { d.mAdapter = a; d.mCheckedItem = checked; d.mItemsListener = l; d.mSingleChoice = true; return this; }
        public Builder setSingleChoiceItems(Cursor c, int checked, String label, OnClickListener l) { return this; }
        public Builder setOnItemSelectedListener(AdapterView.OnItemSelectedListener l) { return this; }
        public Builder setView(int layoutResId) { d.mView = LayoutInflater.from(mContext).inflate(layoutResId, null); return this; }
        public Builder setView(View v) { d.mView = v; return this; }
        public Builder setInverseBackgroundForced(boolean f) { return this; }
        public Builder setRecycleOnMeasureEnabled(boolean e) { return this; }
        public AlertDialog create() {
            d.setCancelable(mCancelable); d.setCanceledOnTouchOutside(mCancelable);
            if (mOnCancel != null) d.setOnCancelListener(mOnCancel);
            if (mOnDismiss != null) d.setOnDismissListener(mOnDismiss);
            if (mOnKey != null) d.setOnKeyListener(mOnKey);
            return d;
        }
        public AlertDialog show() { AlertDialog a = create(); a.show(); return a; }
    }
}
