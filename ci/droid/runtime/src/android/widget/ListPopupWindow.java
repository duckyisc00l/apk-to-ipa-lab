package android.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.*;

/** Android's drop-down list: a card with a ListView of the adapter's rows, under an anchor view. */
public class ListPopupWindow {
    public static final int INPUT_METHOD_FROM_FOCUSABLE = 0, INPUT_METHOD_NEEDED = 1, INPUT_METHOD_NOT_NEEDED = 2;
    public static final int MATCH_PARENT = -1, WRAP_CONTENT = -2, POSITION_PROMPT_ABOVE = 0, POSITION_PROMPT_BELOW = 1;

    private final Context mContext;
    private ListAdapter mAdapter;
    private View mAnchor, mPrompt;
    private int mPromptPos = POSITION_PROMPT_ABOVE, mWidth = WRAP_CONTENT, mHeight = WRAP_CONTENT, mXoff, mYoff, mGravity, mInputMode, mSoftInput, mAnim = -1;
    private boolean mModal;
    private Drawable mBackground;
    private Rect mEpicenter;
    private AdapterView.OnItemClickListener mClick;
    private AdapterView.OnItemSelectedListener mSelected;
    private PopupWindow.OnDismissListener mDismiss;
    private PopupWindow mWindow;
    private ListView mList;
    private int mSelection = -1;

    public ListPopupWindow(Context c) { this(c, null); }
    public ListPopupWindow(Context c, AttributeSet a) { this(c, a, 0); }
    public ListPopupWindow(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ListPopupWindow(Context c, AttributeSet a, int s, int r) { mContext = c; }

    public void setAdapter(ListAdapter a) { mAdapter = a; if (mList != null) mList.setAdapter(a); }
    public void setPromptPosition(int p) { mPromptPos = p; }
    public int getPromptPosition() { return mPromptPos; }
    public void setModal(boolean m) { mModal = m; }
    public boolean isModal() { return mModal; }
    public void setSoftInputMode(int m) { mSoftInput = m; }
    public int getSoftInputMode() { return mSoftInput; }
    public void setListSelector(Drawable d) {}
    public Drawable getBackground() { return mBackground; }
    public void setBackgroundDrawable(Drawable d) { mBackground = d; }
    public void setAnimationStyle(int s) { mAnim = s; }
    public int getAnimationStyle() { return mAnim; }
    public View getAnchorView() { return mAnchor; }
    public void setAnchorView(View v) { mAnchor = v; }
    public int getHorizontalOffset() { return mXoff; }
    public void setHorizontalOffset(int x) { mXoff = x; }
    public int getVerticalOffset() { return mYoff; }
    public void setVerticalOffset(int y) { mYoff = y; }
    public void setEpicenterBounds(Rect r) { mEpicenter = r; }
    public Rect getEpicenterBounds() { return mEpicenter; }
    public void setDropDownGravity(int g) { mGravity = g; }
    public int getWidth() { return mWidth; }
    public void setWidth(int w) { mWidth = w; }
    public void setContentWidth(int w) { mWidth = w; }
    public int getHeight() { return mHeight; }
    public void setHeight(int h) { mHeight = h; }
    public void setWindowLayoutType(int t) {}
    public void setOnItemClickListener(AdapterView.OnItemClickListener l) { mClick = l; }
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener l) { mSelected = l; }
    public void setPromptView(View v) { mPrompt = v; }
    public void postShow() { Droid.runOnMain(new Runnable() { public void run() { show(); } }); }
    public void setOnDismissListener(PopupWindow.OnDismissListener l) { mDismiss = l; }
    public void setInputMethodMode(int m) { mInputMode = m; }
    public int getInputMethodMode() { return mInputMode; }
    public boolean isInputMethodNotNeeded() { return mInputMode == INPUT_METHOD_NOT_NEEDED; }
    public boolean isShowing() { return mWindow != null && mWindow.isShowing(); }
    public ListView getListView() { return mList; }

    public void show() {
        if (isShowing()) { if (mList != null) mList.setAdapter(mAdapter); return; }
        float d = Droid.res.density();
        mList = new ListView(mContext);
        mList.setDividerHeight(0);
        mList.setAdapter(mAdapter);
        mList.setOnItemClickListener(new AdapterView.OnItemClickListener() { public void onItemClick(AdapterView<?> p, View v, int pos, long id) {
            mSelection = pos;
            if (mClick != null) mClick.onItemClick(p, v, pos, id);
        }});
        if (mSelected != null) mList.setOnItemSelectedListener(mSelected);
        View content = mList;
        if (mPrompt != null) {
            LinearLayout col = new LinearLayout(mContext); col.setOrientation(LinearLayout.VERTICAL);
            if (mPrompt.getParent() instanceof ViewGroup) ((ViewGroup) mPrompt.getParent()).removeView(mPrompt);
            if (mPromptPos == POSITION_PROMPT_ABOVE) col.addView(mPrompt, new LinearLayout.LayoutParams(-1, -2));
            col.addView(mList, new LinearLayout.LayoutParams(-1, -2, 1));
            if (mPromptPos == POSITION_PROMPT_BELOW) col.addView(mPrompt, new LinearLayout.LayoutParams(-1, -2));
            content = col;
        }
        Drawable bg = mBackground;
        if (bg == null) { GradientDrawable g = new GradientDrawable(); g.setColor(0xFFFFFFFF); g.setCornerRadius(4 * d); bg = g; }
        content.setBackground(bg);
        int w = mWidth;
        if (w == WRAP_CONTENT && mAnchor != null) w = mAnchor.getWidth() > 0 ? mAnchor.getWidth() : WRAP_CONTENT;   // as Android: as wide as its anchor
        int h = mHeight;
        if (h == WRAP_CONTENT && mAnchor != null) { int max = new PopupWindow(mContext).getMaxAvailableHeight(mAnchor, mYoff); int rows = mAdapter == null ? 0 : mAdapter.getCount(); if (rows * 48 * d > max) h = max; }
        mWindow = new PopupWindow(content, w, h, mModal);
        mWindow.setElevation(8 * d);
        mWindow.setOutsideTouchable(true);
        mWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { public void onDismiss() { mWindow = null; if (mDismiss != null) mDismiss.onDismiss(); } });
        if (mAnchor != null) mWindow.showAsDropDown(mAnchor, mXoff, mYoff, mGravity == 0 ? android.view.Gravity.TOP | android.view.Gravity.START : mGravity);
        else mWindow.showAtLocation(Droid.screen, android.view.Gravity.CENTER, mXoff, mYoff);
        if (mSelection >= 0) mList.setSelection(mSelection);
    }
    public void dismiss() { if (mWindow != null) { PopupWindow w = mWindow; w.dismiss(); } }
    public void setSelection(int pos) { mSelection = pos; if (mList != null) mList.setSelection(pos); }
    public void clearListSelection() { mSelection = -1; }
    public boolean performItemClick(int pos) {
        if (!isShowing() || mList == null || mAdapter == null || pos < 0 || pos >= mAdapter.getCount()) return false;
        mSelection = pos;
        if (mClick != null) mClick.onItemClick(mList, null, pos, mAdapter.getItemId(pos));
        return true;
    }
    public Object getSelectedItem() { return mAdapter == null || mSelection < 0 || mSelection >= mAdapter.getCount() ? null : mAdapter.getItem(mSelection); }
    public int getSelectedItemPosition() { return mSelection; }
    public long getSelectedItemId() { return mAdapter == null || mSelection < 0 || mSelection >= mAdapter.getCount() ? Long.MIN_VALUE : mAdapter.getItemId(mSelection); }
    public View getSelectedView() { return null; }
    public boolean onKeyDown(int keyCode, KeyEvent e) { return false; }
    public boolean onKeyUp(int keyCode, KeyEvent e) { if (keyCode == KeyEvent.KEYCODE_BACK && isShowing()) { dismiss(); return true; } return false; }
    public boolean onKeyPreIme(int keyCode, KeyEvent e) { return false; }
    public View.OnTouchListener createDragToOpenListener(View src) { return null; }
}
