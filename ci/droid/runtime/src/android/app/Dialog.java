package android.app;

import android.content.*;
import android.graphics.drawable.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import lab.droid.*;

/** A dialog: its window is shown over the screen on a dimmed layer, centred as a card. */
public class Dialog implements DialogInterface, Window.Callback, KeyEvent.Callback, View.OnCreateContextMenuListener {
    private final Context mContext;
    private final Window mWindow;
    private FrameLayout mDim;
    private boolean mShowing, mCancelable = true, mCanceledOnTouchOutside = true, mCreated;
    private OnCancelListener mOnCancel;
    private OnDismissListener mOnDismiss;
    private OnShowListener mOnShow;
    private OnKeyListener mOnKey;
    private CharSequence mTitle;
    private Activity mOwner;
    private Object mTag;

    public Dialog(Context context) { this(context, 0); }
    public Dialog(Context context, int themeResId) {
        mContext = context;
        mWindow = new Window(context);
        mWindow.setCallback(this);
        mWindow.lab$setActionBarVisible(false);
        float d = Droid.res.density();
        GradientDrawable card = new GradientDrawable(); card.setColor(0xFFFFFFFF); card.setCornerRadius(12 * d);
        mWindow.setBackgroundDrawable(card);
        mWindow.setLayout(-1, -2);
        Context c = context;
        while (c instanceof ContextWrapper && !(c instanceof Activity)) c = ((ContextWrapper) c).getBaseContext();
        if (c instanceof Activity) mOwner = (Activity) c;
    }
    protected Dialog(Context context, boolean cancelable, OnCancelListener cancelListener) { this(context); mCancelable = cancelable; mOnCancel = cancelListener; }

    public final Context getContext() { return mContext; }
    public Window getWindow() { return mWindow; }
    public final Activity getOwnerActivity() { return mOwner; }
    public final void setOwnerActivity(Activity a) { mOwner = a; }
    public LayoutInflater getLayoutInflater() { return mWindow.getLayoutInflater(); }
    public boolean isShowing() { return mShowing; }
    public void create() { if (!mCreated) { mCreated = true; onCreate(null); } }
    protected void onCreate(Bundle savedInstanceState) {}
    protected void onStart() {}
    protected void onStop() {}
    public Bundle onSaveInstanceState() { return new Bundle(); }
    public void onRestoreInstanceState(Bundle b) {}

    public void show() {
        if (mShowing) return;
        Droid.runOnMain(new Runnable() { public void run() {
            create();
            onStart();
            mShowing = true;
            lab$showing.remove(Dialog.this); lab$showing.add(Dialog.this);
            float d = Droid.res.density();
            mDim = new FrameLayout(mContext);
            mDim.setBackgroundColor(Color.argb(Math.round(255 * (mWindow.getAttributes().dimAmount < 0 ? 0.32f : mWindow.getAttributes().dimAmount)), 0, 0, 0));
            mDim.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { if (mCancelable && mCanceledOnTouchOutside) cancel(); } });
            View card = mWindow.getDecorView();
            card.setClickable(true);
            if (card.getParent() != null) ((ViewGroup) card.getParent()).removeView(card);
            WindowManager.LayoutParams a = mWindow.getAttributes();
            int w = a.width == -1 ? -1 : a.width == -2 ? -2 : a.width;
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(w, a.height == -1 ? -1 : a.height == -2 ? -2 : a.height, a.gravity == 0 ? Gravity.CENTER : a.gravity);
            int margin = Math.round(28 * d);
            lp.leftMargin = lp.rightMargin = margin; lp.topMargin = lp.bottomMargin = Math.round(40 * d);
            if (a.width == -1 && Droid.be.screenWidth() > Math.round(560 * d)) { lp.width = Math.round(500 * d); }
            mDim.addView(card, lp);
            Droid.addOverlay(mDim);
            if (mOnShow != null) Droid.guard("onShow", new Runnable() { public void run() { mOnShow.onShow(Dialog.this); } });
        }});
    }
    public void hide() { if (mDim != null) mDim.setVisibility(View.GONE); }
    public void dismiss() {
        Droid.runOnMain(new Runnable() { public void run() {
            if (!mShowing) return;
            mShowing = false;
            lab$showing.remove(Dialog.this);
            Droid.be.hideKeyboard();
            if (mDim != null) { Droid.removeOverlay(mDim); mDim.removeAllViews(); mDim = null; }
            onStop();
            if (mOnDismiss != null) Droid.guard("onDismiss", new Runnable() { public void run() { mOnDismiss.onDismiss(Dialog.this); } });
        }});
    }
    public void cancel() {
        if (mOnCancel != null) Droid.guard("onCancel", new Runnable() { public void run() { mOnCancel.onCancel(Dialog.this); } });
        dismiss();
    }
    public void onBackPressed() { if (mCancelable) cancel(); }
    // Android 13+ back handling for the dialog's own window; Back goes to the newest showing dialog before its activity
    private final android.window.OnBackInvokedDispatcher.Lab mBackDispatcher = new android.window.OnBackInvokedDispatcher.Lab();
    public android.window.OnBackInvokedDispatcher getOnBackInvokedDispatcher() { return mBackDispatcher; }
    static final java.util.ArrayList<Dialog> lab$showing = new java.util.ArrayList<Dialog>();
    /** the newest showing dialog of this activity, if any */
    /** for the bench: is a dialog of this activity showing */
    public static boolean lab$showing(Activity a) { return lab$top(a) != null; }
    static Dialog lab$top(Activity a) { for (int i = lab$showing.size() - 1; i >= 0; i--) { Dialog d = lab$showing.get(i); if (d.mShowing && (d.mOwner == null || d.mOwner == a) && (d.mDim == null || d.mDim.getVisibility() == View.VISIBLE)) return d; } return null; }
    void lab$back() { if (!mBackDispatcher.lab$dispatch()) onBackPressed(); }
    public void setCancelable(boolean c) { mCancelable = c; }
    public void setCanceledOnTouchOutside(boolean c) { if (c) mCancelable = true; mCanceledOnTouchOutside = c; }
    public void setOnCancelListener(OnCancelListener l) { mOnCancel = l; }
    public void setOnDismissListener(OnDismissListener l) { mOnDismiss = l; }
    public void setOnShowListener(OnShowListener l) { mOnShow = l; }
    public void setOnKeyListener(OnKeyListener l) { mOnKey = l; }
    public void setCancelMessage(Message m) {}
    public void setDismissMessage(Message m) {}
    public void setTitle(CharSequence title) { mTitle = title; }
    public void setTitle(int id) { setTitle(mContext.getText(id)); }
    public void setContentView(int layoutResID) { mWindow.setContentView(layoutResID); }
    public void setContentView(View view) { mWindow.setContentView(view, new ViewGroup.LayoutParams(-1, -2)); }
    public void setContentView(View view, ViewGroup.LayoutParams params) { mWindow.setContentView(view, params); }
    public void addContentView(View view, ViewGroup.LayoutParams params) { mWindow.addContentView(view, params); }
    public <T extends View> T findViewById(int id) { return mWindow.findViewById(id); }
    public final <T extends View> T requireViewById(int id) { T v = findViewById(id); if (v == null) throw new IllegalArgumentException("ID does not reference a View inside this Dialog"); return v; }
    public View getCurrentFocus() { return lab.droid.Droid.focused; }
    public final boolean requestWindowFeature(int featureId) { return mWindow.requestFeature(featureId); }
    public ActionBar getActionBar() { return null; }
    public void setVolumeControlStream(int s) {}
    public final void setFeatureDrawableResource(int f, int r) {}
    public void takeKeyEvents(boolean get) {}
    public final <T> T lab$tag() { return null; }
    CharSequence lab$title() { return mTitle; }

    // Window.Callback / KeyEvent.Callback
    public boolean dispatchKeyEvent(KeyEvent e) { if (e.getKeyCode() == KeyEvent.KEYCODE_BACK && e.getAction() == KeyEvent.ACTION_UP) { onBackPressed(); return true; } return false; }
    public boolean dispatchKeyShortcutEvent(KeyEvent e) { return false; }
    public boolean dispatchTouchEvent(MotionEvent e) { return onTouchEvent(e); }
    public boolean dispatchTrackballEvent(MotionEvent e) { return false; }
    public boolean dispatchGenericMotionEvent(MotionEvent e) { return false; }
    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent e) { return false; }
    public View onCreatePanelView(int f) { return null; }
    public boolean onCreatePanelMenu(int f, Menu m) { return false; }
    public boolean onPreparePanel(int f, View v, Menu m) { return false; }
    public boolean onMenuOpened(int f, Menu m) { return false; }
    public boolean onMenuItemSelected(int f, MenuItem i) { return false; }
    public void onWindowAttributesChanged(WindowManager.LayoutParams p) {}
    public void onContentChanged() {}
    public void onWindowFocusChanged(boolean f) {}
    public void onAttachedToWindow() {}
    public void onDetachedFromWindow() {}
    public void onPanelClosed(int f, Menu m) {}
    public boolean onSearchRequested() { return false; }
    public boolean onSearchRequested(SearchEvent e) { return false; }
    public ActionMode onWindowStartingActionMode(ActionMode.Callback cb) { return null; }
    public ActionMode onWindowStartingActionMode(ActionMode.Callback cb, int type) { return null; }
    public void onActionModeStarted(ActionMode m) {}
    public void onActionModeFinished(ActionMode m) {}
    public boolean onTouchEvent(MotionEvent e) { return false; }
    public boolean onKeyDown(int k, KeyEvent e) { return false; }
    public boolean onKeyLongPress(int k, KeyEvent e) { return false; }
    public boolean onKeyUp(int k, KeyEvent e) { if (k == KeyEvent.KEYCODE_BACK) { onBackPressed(); return true; } return false; }
    public boolean onKeyMultiple(int k, int c, KeyEvent e) { return false; }
    public void onCreateContextMenu(ContextMenu m, View v, ContextMenu.ContextMenuInfo i) {}
    public boolean onCreateOptionsMenu(Menu m) { return true; }
    public boolean onPrepareOptionsMenu(Menu m) { return true; }
    public boolean onOptionsItemSelected(MenuItem i) { return false; }
    public void onStartAnimation() {}
    static final class Color { static int argb(int a, int r, int g, int b) { return (a << 24) | (r << 16) | (g << 8) | b; } }
}
