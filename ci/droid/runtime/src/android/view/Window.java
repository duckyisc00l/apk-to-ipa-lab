package android.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.*;
import android.os.Bundle;
import android.widget.*;
import java.util.*;
import lab.droid.*;

/**
 * An activity's (or dialog's) window: decor view, optional action bar, and the content frame
 * (id android.R.id.content) that setContentView fills.
 */
public class Window {
    public static final int FEATURE_OPTIONS_PANEL = 0, FEATURE_NO_TITLE = 1, FEATURE_PROGRESS = 2, FEATURE_LEFT_ICON = 3, FEATURE_RIGHT_ICON = 4,
            FEATURE_INDETERMINATE_PROGRESS = 5, FEATURE_CONTEXT_MENU = 6, FEATURE_CUSTOM_TITLE = 7, FEATURE_ACTION_BAR = 8, FEATURE_ACTION_BAR_OVERLAY = 9,
            FEATURE_ACTION_MODE_OVERLAY = 10, FEATURE_SWIPE_TO_DISMISS = 11, FEATURE_CONTENT_TRANSITIONS = 12, FEATURE_ACTIVITY_TRANSITIONS = 13;
    public static final int ID_ANDROID_CONTENT = 0x01020002, DECOR_CAPTION_SHADE_AUTO = 0;
    public static final int PROGRESS_VISIBILITY_ON = -1, PROGRESS_VISIBILITY_OFF = -2;
    public static final String NAVIGATION_BAR_BACKGROUND_TRANSITION_NAME = "android:navigation:background", STATUS_BAR_BACKGROUND_TRANSITION_NAME = "android:status:background";

    public interface Callback {
        boolean dispatchKeyEvent(KeyEvent event);
        boolean dispatchKeyShortcutEvent(KeyEvent event);
        boolean dispatchTouchEvent(MotionEvent event);
        boolean dispatchTrackballEvent(MotionEvent event);
        boolean dispatchGenericMotionEvent(MotionEvent event);
        boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent event);
        View onCreatePanelView(int featureId);
        boolean onCreatePanelMenu(int featureId, Menu menu);
        boolean onPreparePanel(int featureId, View view, Menu menu);
        boolean onMenuOpened(int featureId, Menu menu);
        boolean onMenuItemSelected(int featureId, MenuItem item);
        void onWindowAttributesChanged(WindowManager.LayoutParams attrs);
        void onContentChanged();
        void onWindowFocusChanged(boolean hasFocus);
        void onAttachedToWindow();
        void onDetachedFromWindow();
        void onPanelClosed(int featureId, Menu menu);
        boolean onSearchRequested();
        boolean onSearchRequested(SearchEvent searchEvent);
        ActionMode onWindowStartingActionMode(ActionMode.Callback callback);
        ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int type);
        void onActionModeStarted(ActionMode mode);
        void onActionModeFinished(ActionMode mode);
    }
    public interface OnFrameMetricsAvailableListener {}

    private final Context mContext;
    private Callback mCallback;
    final FrameLayout mDecor;
    private final LinearLayout mFrame;
    final FrameLayout mContent;
    private LinearLayout mBar;
    private TextView mTitleView, mUp;
    private ImageView mNavIcon;
    private Toolbar mBarToolbar;
    private LinearLayout mMenuArea;
    private boolean mBarVisible;
    private final WindowManager.LayoutParams mAttrs = new WindowManager.LayoutParams();
    private int mStatusColor, mNavColor;
    private LayoutInflater mInflater;
    private final Set<Integer> mFeatures = new HashSet<Integer>();

    public Window(Context context) {
        mContext = context;
        mDecor = new FrameLayout(context) {
            @Override public boolean dispatchTouchEvent(MotionEvent e) { return mCallback != null ? mCallback.dispatchTouchEvent(e) : super.dispatchTouchEvent(e); }
            // an activity that handles touches itself (GameActivity: Unity 6, the Android Game Development Kit) gets the
            // touches no view under it takes, as on Android (Pendulum's PLAY press reached nothing, Dec 22)
            @Override protected boolean lab$wantsTouch() { return lab$activityTouches(mCallback); }
        };
        mDecor.setId(0x01020002 + 0x10);
        lab$themeBackground();
        mFrame = new LinearLayout(context); mFrame.setOrientation(LinearLayout.VERTICAL);
        mContent = new FrameLayout(context); mContent.setId(ID_ANDROID_CONTENT);
        mFrame.addView(mContent, new LinearLayout.LayoutParams(-1, 0, 1));
        mDecor.addView(mFrame, new FrameLayout.LayoutParams(-1, -1));
        lab$themeBars();
    }
    private boolean mBgByApp, mStatusByApp;
    /** the decor's background from the theme's windowBackground */
    private void lab$themeBackground() {
        int bg = Droid.res.colorOf(Droid.res.themeAttr("windowBackground"));
        Object wb = Droid.res.resolve(Droid.res.themeAttr("windowBackground"));
        if (wb instanceof String && (((String) wb).startsWith("@drawable/") || ((String) wb).startsWith("@mipmap/"))) mDecor.setBackground(Drawables.from((String) wb));
        else mDecor.setBackgroundColor(bg == 0 ? 0xFFFAFAFA : bg);
    }
    private void lab$themeBars() {
        mStatusColor = Droid.res.colorOf(Droid.res.themeAttr("statusBarColor"));
        if (mStatusColor == 0) mStatusColor = Droid.res.colorOf(Droid.res.themeAttr("colorPrimaryDark"));
    }
    /** the activity switched theme before its content (a splash theme swapped for the app's): the window follows, as
     *  Android's window takes its background and bar colours from the theme when the decor is made */
    public void lab$themeChanged() {
        if (!mBgByApp) lab$themeBackground();
        if (!mStatusByApp) { lab$themeBars(); Droid.be.post(new Runnable() { public void run() { lab$systemBars(); } }, 0); }
    }

    // ---- action bar ----
    public boolean lab$actionBarVisible() { return mBarVisible; }
    public void lab$setActionBarVisible(boolean v) {
        if (v && mBar == null) lab$makeBar();
        mBarVisible = v;
        if (mBar != null) mBar.setVisibility(v ? View.VISIBLE : View.GONE);
    }
    private void lab$makeBar() {
        float d = Droid.res.density();
        mBar = new LinearLayout(mContext); mBar.setOrientation(LinearLayout.HORIZONTAL); mBar.setGravity(Gravity.CENTER_VERTICAL);
        int primary = Droid.res.colorOf(Droid.res.themeAttr("colorPrimary"));
        mBar.setBackgroundColor(primary == 0 ? 0xFF3F51B5 : primary);
        mBar.setPadding(Math.round(4 * d), 0, Math.round(4 * d), 0);
        boolean light = lab$isLight(primary);
        int fg = light ? 0xDE000000 : 0xFFFFFFFF;
        mUp = new TextView(mContext); mUp.setText("‹"); mUp.setTextSize(30); mUp.setTextColor(fg); mUp.setGravity(Gravity.CENTER);
        mUp.setPadding(Math.round(12 * d), 0, Math.round(12 * d), Math.round(4 * d)); mUp.setVisibility(View.GONE);
        mUp.setOnClickListener(new View.OnClickListener() { public void onClick(View v) {
            if (mContext instanceof android.app.Activity) {
                final android.app.Activity a = (android.app.Activity) mContext;
                a.lab$menuItemSelected(new LabMenu.Item(new LabMenu(a), 16908332, 0, ""));
            }
        }});
        mBar.addView(mUp, new LinearLayout.LayoutParams(-2, -1));
        // a navigation icon an app sets on the framework bar (through android.R.id.action_bar, see lab$barToolbar)
        mNavIcon = new ImageView(mContext); mNavIcon.setScaleType(ImageView.ScaleType.CENTER_INSIDE); mNavIcon.setVisibility(View.GONE);
        mNavIcon.setPadding(Math.round(12 * d), Math.round(14 * d), Math.round(12 * d), Math.round(14 * d));
        final View.OnClickListener home = new View.OnClickListener() { public void onClick(View v) {
            if (mContext instanceof android.app.Activity) {
                android.app.Activity a = (android.app.Activity) mContext;
                a.lab$menuItemSelected(new LabMenu.Item(new LabMenu(a), 16908332, 0, ""));
            }
        }};
        mNavIcon.setOnClickListener(home);
        mBar.addView(mNavIcon, 0, new LinearLayout.LayoutParams(Math.round(56 * d), -1));
        mTitleView = new TextView(mContext); mTitleView.setTextSize(20); mTitleView.setTextColor(fg); mTitleView.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        mTitleView.setMaxLines(1); mTitleView.setPadding(Math.round(12 * d), 0, 0, 0);
        if (mContext instanceof android.app.Activity) mTitleView.setText(((android.app.Activity) mContext).getTitle());
        mBar.addView(mTitleView, new LinearLayout.LayoutParams(0, -2, 1));
        mMenuArea = new LinearLayout(mContext); mMenuArea.setGravity(Gravity.CENTER_VERTICAL);
        mBar.addView(mMenuArea, new LinearLayout.LayoutParams(-2, -1));
        mFrame.addView(mBar, 0, new LinearLayout.LayoutParams(-1, Math.round(56 * d)));
        // Android's Material bar is a Toolbar with id android:id/action_bar; apps find it by that id and call Toolbar methods
        mBarToolbar = new Toolbar(mContext) {
            @Override public void setNavigationIcon(Drawable icon) { mNavIcon.setImageDrawable(icon); mNavIcon.setVisibility(icon == null ? View.GONE : View.VISIBLE); if (icon != null) mUp.setVisibility(View.GONE); }
            @Override public void setNavigationOnClickListener(View.OnClickListener l) { if (l != null) { mNavIcon.setOnClickListener(l); mUp.setOnClickListener(l); } }
            @Override public void setTitle(CharSequence t) { if (mContext instanceof android.app.Activity) ((android.app.Activity) mContext).setTitle(t); else mTitleView.setText(t); }
            @Override public CharSequence getTitle() { return mTitleView.getText(); }
            @Override public void setTitleTextColor(int c) { mTitleView.setTextColor(c); mUp.setTextColor(c); }
        };
        mBarToolbar.setId(Framework.id("id", "action_bar")); mBarToolbar.setVisibility(View.GONE);
        mDecor.addView(mBarToolbar, new FrameLayout.LayoutParams(0, 0));
        if (mStatusColor == 0) mStatusColor = primary;
    }
    static boolean lab$isLight(int c) { int r = (c >> 16) & 0xff, g = (c >> 8) & 0xff, b = c & 0xff; return (r * 299 + g * 587 + b * 114) / 1000 > 160; }
    public View lab$bar() { return mBar; }
    public void lab$setUpVisible(boolean v) { if (mUp != null) { mUp.setVisibility(v ? View.VISIBLE : View.GONE); mTitleView.setPadding(v ? 0 : Math.round(12 * Droid.res.density()), 0, 0, 0); } }
    public void lab$setBarColor(int c) { if (mBar != null) { mBar.setBackgroundColor(c); int fg = lab$isLight(c) ? 0xDE000000 : 0xFFFFFFFF; mTitleView.setTextColor(fg); mUp.setTextColor(fg); } }
    public void lab$setSubtitle(CharSequence s) { }
    public TextView lab$titleView() { return mTitleView; }
    public void lab$setCustomBarView(View v) { if (mBar == null) return; mTitleView.setVisibility(v == null ? View.VISIBLE : View.GONE); if (v != null) { if (v.getParent() != null) ((ViewGroup) v.getParent()).removeView(v); mBar.addView(v, 2, new LinearLayout.LayoutParams(0, -1, 1)); } }
    public void lab$showMenu(final LabMenu menu) {
        if (mMenuArea == null) return;
        mMenuArea.removeAllViews();
        lab$barExpanded(false);
        if (menu == null) return;
        float d = Droid.res.density();
        int fg = mTitleView.getCurrentTextColor();
        menu.lab$onChange = new Runnable() { public void run() { lab$showMenu(menu); } };
        final LabMenu.Item open = menu.lab$expanded();
        if (open != null) {
            // an action view opened across the bar (a search box): a back arrow that closes it, then the view
            lab$barExpanded(true);
            TextView back = new TextView(mContext); back.setText("\u2190"); back.setTextSize(22); back.setTextColor(fg); back.setGravity(Gravity.CENTER);
            back.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { open.collapseActionView(); } });
            mMenuArea.addView(back, new LinearLayout.LayoutParams(Math.round(48 * d), -1));
            View av = open.getActionView();
            if (av.getParent() != null) ((ViewGroup) av.getParent()).removeView(av);
            if (av instanceof android.widget.SearchView) ((android.widget.SearchView) av).lab$colors(fg);
            mMenuArea.addView(av, new LinearLayout.LayoutParams(0, -1, 1));
            return;
        }
        final List<MenuItem> overflow = new ArrayList<MenuItem>();
        int shown = 0;
        for (final MenuItem item : menu.lab$items()) {
            if (!item.isVisible()) continue;
            int how = item instanceof LabMenu.Item ? ((LabMenu.Item) item).lab$showAs() : 0;
            boolean always = (how & MenuItem.SHOW_AS_ACTION_ALWAYS) != 0, ifRoom = (how & MenuItem.SHOW_AS_ACTION_IF_ROOM) != 0;
            if (always || (ifRoom && shown < 2)) {
                View b;
                Drawable icon = item.getIcon();
                View av = item.getActionView();
                if (av != null && !(item instanceof LabMenu.Item && ((LabMenu.Item) item).lab$collapsible())) {
                    if (av.getParent() != null) ((ViewGroup) av.getParent()).removeView(av);
                    if (av instanceof android.widget.SearchView) ((android.widget.SearchView) av).lab$colors(fg);
                    mMenuArea.addView(av, new LinearLayout.LayoutParams(-2, -1));
                    shown++;
                    continue;
                }
                if (icon != null && (how & MenuItem.SHOW_AS_ACTION_WITH_TEXT) == 0) {
                    ImageView iv = new ImageView(mContext); iv.setImageDrawable(icon); iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    iv.setPadding(Math.round(12 * d), Math.round(14 * d), Math.round(12 * d), Math.round(14 * d)); b = iv;
                    mMenuArea.addView(b, new LinearLayout.LayoutParams(Math.round(48 * d), -1));
                } else {
                    TextView tv = new TextView(mContext); tv.setText(String.valueOf(item.getTitle()).toUpperCase()); tv.setTextColor(fg); tv.setTextSize(14);
                    tv.setTypeface(android.graphics.Typeface.DEFAULT_BOLD); tv.setGravity(Gravity.CENTER); tv.setPadding(Math.round(12 * d), 0, Math.round(12 * d), 0); b = tv;
                    mMenuArea.addView(b, new LinearLayout.LayoutParams(-2, -1));
                }
                b.setEnabled(item.isEnabled());
                b.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { lab$select(item); } });
                shown++;
            } else overflow.add(item);
        }
        if (!overflow.isEmpty()) {
            TextView more = new TextView(mContext); more.setText("⋮"); more.setTextSize(22); more.setTextColor(fg); more.setGravity(Gravity.CENTER);
            more.setPadding(Math.round(14 * d), 0, Math.round(14 * d), 0);
            more.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { lab$openOverflow(overflow); } });
            mMenuArea.addView(more, new LinearLayout.LayoutParams(-2, -1));
        }
    }
    void lab$select(MenuItem item) {
        if (item.hasSubMenu()) { lab$openOverflow(((LabMenu) item.getSubMenu()).lab$items()); return; }
        if (item.isCheckable()) item.setChecked(!item.isChecked());
        boolean done = mContext instanceof android.app.Activity && ((android.app.Activity) mContext).lab$menuItemSelected(item);
        // as Android's MenuBuilder.performItemAction: the item's action provider next (a share item opens the share sheet)
        ActionProvider p = item.getActionProvider();
        if (!done && p != null) {
            if (p.hasSubMenu()) { LabMenu sub = new LabMenu(mContext); p.onPrepareSubMenu(sub); if (sub.size() > 0) lab$openOverflow(sub); }
            else p.onPerformDefaultAction();
        }
        // as Android's MenuBuilder.performItemAction: a collapsible action view opens after the click is delivered
        if (item instanceof LabMenu.Item && ((LabMenu.Item) item).lab$collapsible()) item.expandActionView();
    }
    /** while an action view is open the title and up arrow make room for it */
    private boolean lab$expandedBar;
    private int lab$upWas = View.GONE;
    private void lab$barExpanded(boolean e) {
        if (e == lab$expandedBar || mTitleView == null) return;
        lab$expandedBar = e;
        if (e) lab$upWas = mUp.getVisibility();
        mTitleView.setVisibility(e ? View.GONE : View.VISIBLE);
        mUp.setVisibility(e ? View.GONE : lab$upWas);
        mMenuArea.setLayoutParams(e ? new LinearLayout.LayoutParams(0, -1, 1) : new LinearLayout.LayoutParams(-2, -1));
    }
    /** back while an action view is open closes it (Android's collapse on back) */
    public boolean lab$collapseActionView(LabMenu menu) { LabMenu.Item i = menu == null ? null : menu.lab$expanded(); return i != null && i.collapseActionView(); }
    public void lab$openOverflow(LabMenu m) { lab$openOverflow(m.lab$items()); }
    public void lab$openOverflow(final List<MenuItem> items) {
        final List<MenuItem> vis = new ArrayList<MenuItem>();
        for (MenuItem i : items) if (i.isVisible()) vis.add(i);
        CharSequence[] titles = new CharSequence[vis.size()];
        for (int i = 0; i < titles.length; i++) titles[i] = vis.get(i).getTitle();
        new android.app.AlertDialog.Builder(mContext).setItems(titles, new android.content.DialogInterface.OnClickListener() {
            public void onClick(android.content.DialogInterface d, int which) { lab$select(vis.get(which)); }
        }).show();
    }

    // ---- content ----
    public void setContentView(int layoutResID) { mContent.removeAllViews(); getLayoutInflater().inflate(layoutResID, mContent, true); lab$changed(); }
    public void setContentView(View view) { setContentView(view, new ViewGroup.LayoutParams(-1, -1)); }
    public void setContentView(View view, ViewGroup.LayoutParams params) { mContent.removeAllViews(); if (view.getParent() != null) ((ViewGroup) view.getParent()).removeView(view); mContent.addView(view, params); lab$changed(); }
    public void addContentView(View view, ViewGroup.LayoutParams params) { mContent.addView(view, params); lab$changed(); }
    /** as Android, content set before the window is shown is not attached yet: its views get onAttachedToWindow when
     *  the window goes on screen (after onResume for an activity, at show for a dialog). Lawnchair's Workspace reads a
     *  field in onAttachedToWindow that its onCreate sets after setContentView. */
    void lab$changed() {}
    public <T extends View> T findViewById(int id) { return mDecor.findViewById(id); }
    public final <T extends View> T requireViewById(int id) { T v = findViewById(id); if (v == null) throw new IllegalArgumentException("ID does not reference a View inside this Window"); return v; }
    public View getDecorView() { return mDecor; }
    public View peekDecorView() { return mDecor; }
    public LayoutInflater getLayoutInflater() { if (mInflater == null) mInflater = LayoutInflater.from(mContext); return mInflater; }
    public final Context getContext() { return mContext; }
    public void setCallback(Callback cb) { mCallback = cb; if (mDecor != null) mDecor.lab$wireTouch(); }
    private static boolean lab$activityTouches(Object cb) {
        if (!(cb instanceof android.app.Activity)) return false;
        for (Class<?> k = cb.getClass(); k != null && k != android.app.Activity.class && !k.getName().startsWith("android."); k = k.getSuperclass()) {
            try { k.getDeclaredMethod("onTouchEvent", MotionEvent.class); return true; } catch (NoSuchMethodException e) { /* keep looking */ } catch (Throwable t) { return false; }
            try { k.getDeclaredMethod("dispatchTouchEvent", MotionEvent.class); return true; } catch (NoSuchMethodException e) { /* keep looking */ } catch (Throwable t) { return false; }
        }
        return false;
    }
    public final Callback getCallback() { return mCallback; }
    public void setTitle(CharSequence title) { if (mTitleView != null) mTitleView.setText(title); }
    public void setTitleColor(int c) { if (mTitleView != null) mTitleView.setTextColor(c); }
    public View getCurrentFocus() { return lab.droid.Droid.focused; }
    public boolean requestFeature(int featureId) {
        mFeatures.add(featureId);
        if (featureId == FEATURE_NO_TITLE) lab$setActionBarVisible(false);
        if (featureId == FEATURE_ACTION_BAR) lab$setActionBarVisible(true);
        return true;
    }
    public boolean hasFeature(int feature) { return mFeatures.contains(feature) || (feature == FEATURE_ACTION_BAR && mBarVisible); }
    public void setFeatureInt(int f, int v) {}
    public void setFeatureDrawableResource(int f, int r) {}
    public final void makeActive() {}
    public final boolean isActive() { return true; }
    public WindowManager getWindowManager() { return (WindowManager) mContext.getSystemService(Context.WINDOW_SERVICE); }
    public void setWindowManager(WindowManager wm, android.os.IBinder token, String name) {}
    public void setWindowManager(WindowManager wm, android.os.IBinder token, String name, boolean hw) {}

    // ---- attributes ----
    public final WindowManager.LayoutParams getAttributes() { return mAttrs; }
    public void setAttributes(WindowManager.LayoutParams a) { mAttrs.copyFrom(a); lab$applyAttrs(); if (mCallback != null) mCallback.onWindowAttributesChanged(mAttrs); }
    public void setFlags(int flags, int mask) {
        mAttrs.flags = (mAttrs.flags & ~mask) | (flags & mask);
        if ((mask & WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) != 0) KeepAwake.set((flags & WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) != 0);
        lab$applyAttrs();
    }
    public void addFlags(int flags) { setFlags(flags, flags); }
    public void clearFlags(int flags) { setFlags(0, flags); }
    public void addPrivateFlags(int f) {}
    void lab$applyAttrs() { FullScreen.look(); }
    public void setLayout(int width, int height) { mAttrs.width = width; mAttrs.height = height; lab$applyAttrs(); }
    public void setGravity(int gravity) { mAttrs.gravity = gravity; lab$applyAttrs(); }
    public void setType(int type) { mAttrs.type = type; }
    public void setFormat(int f) {}
    public void setDimAmount(float a) { mAttrs.dimAmount = a; lab$applyAttrs(); }
    public void setWindowAnimations(int resId) {}
    public void setSoftInputMode(int mode) { mAttrs.softInputMode = mode; }
    public void setElevation(float e) {}
    public void setClipToOutline(boolean c) {}
    public void setStatusBarColor(int c) { mStatusByApp = true; mStatusColor = c; Droid.be.post(new Runnable() { public void run() { lab$systemBars(); } }, 0); }
    public int getStatusBarColor() { return mStatusColor; }
    public void setNavigationBarColor(int c) { mNavColor = c; }
    public int getNavigationBarColor() { return mNavColor; }
    public void setNavigationBarDividerColor(int c) {}
    public void setStatusBarContrastEnforced(boolean e) {}
    public void setNavigationBarContrastEnforced(boolean e) {}
    public void setDecorFitsSystemWindows(boolean f) {}
    public void setBackgroundDrawable(Drawable d) { mBgByApp = true; mDecor.setBackground(d); }
    public void setBackgroundDrawableResource(int resId) { mBgByApp = true; mDecor.setBackground(resId == 0 ? null : mContext.getResources().getDrawable(resId)); }
    public void setLocalFocus(boolean has, boolean inTouch) {}
    public void takeKeyEvents(boolean get) {}
    /** the window's own surface for native code (Android's NativeActivity); null gives it back. The runtime's NativeActivity
     *  has a SurfaceView instead, and Unreal calls this with null before it adds its own */
    public void takeSurface(SurfaceHolder.Callback2 cb) {
        if (cb == null) return;
        SurfaceView v = new SurfaceView(mContext); v.getHolder().addCallback(cb); setContentView(v);
    }
    public void takeInputQueue(InputQueue.Callback cb) {}
    public void setAllowEnterTransitionOverlap(boolean a) {}
    public void setAllowReturnTransitionOverlap(boolean a) {}
    public void setSharedElementsUseOverlay(boolean s) {}
    public void setEnterTransition(Object t) {}
    public void setExitTransition(Object t) {}
    public void setReturnTransition(Object t) {}
    public void setReenterTransition(Object t) {}
    public void setSharedElementEnterTransition(Object t) {}
    public void setSharedElementExitTransition(Object t) {}
    public void setTransitionBackgroundFadeDuration(long d) {}
    public void setColorMode(int m) {}
    public void setSustainedPerformanceMode(boolean e) {}
    public void setHideOverlayWindows(boolean h) {}
    public void setNavigationBarContrastEnforced() {}
    // ---- full-screen mode (lab.droid.FullScreen) ----
    private final Map<View, Integer> mUi = new WeakHashMap<View, Integer>();
    private boolean mThemeFull;
    void lab$systemUi(View v, int flags) { if (flags == 0) mUi.remove(v); else mUi.put(v, flags); FullScreen.look(); }
    int lab$systemUi() { int r = 0; for (int f : mUi.values()) r |= f; return r; }
    public void lab$themeFullScreen(boolean f) { mThemeFull = f; FullScreen.look(); }
    /** the app has the status bar hidden: by the window's flag, a view's flags, the insets controller or the theme */
    public boolean lab$fullScreen() {
        if ((mAttrs.flags & WindowManager.LayoutParams.FLAG_FORCE_NOT_FULLSCREEN) != 0) return false;
        return mThemeFull || (mAttrs.flags & WindowManager.LayoutParams.FLAG_FULLSCREEN) != 0 || (lab$systemUi() & View.SYSTEM_UI_FLAG_FULLSCREEN) != 0
            || (mInsetsController instanceof WindowInsetsController.Lab && (((WindowInsetsController.Lab) mInsetsController).hidden & 1) != 0);
    }
    private WindowInsetsController mInsetsController;
    public WindowInsetsController getInsetsController() { if (mInsetsController == null) mInsetsController = new WindowInsetsController.Lab(); return mInsetsController; }
    public boolean superDispatchTouchEvent(MotionEvent e) { return mDecor.dispatchTouchEvent(e); }
    public boolean superDispatchKeyEvent(KeyEvent e) { return mDecor != null && mDecor.dispatchKeyEvent(e); }
    public boolean superDispatchKeyShortcutEvent(KeyEvent e) { return false; }
    public boolean superDispatchGenericMotionEvent(MotionEvent e) { return false; }
    public boolean superDispatchTrackballEvent(MotionEvent e) { return false; }
    public boolean isFloating() { return false; }
    public boolean isShortcutDispatchEnabled() { return false; }
    public void closeAllPanels() {}
    public void closePanel(int f) {}
    public void openPanel(int f, KeyEvent e) {}
    public void invalidatePanelMenu(int f) { if (mContext instanceof android.app.Activity) ((android.app.Activity) mContext).invalidateOptionsMenu(); }
    public void togglePanel(int f, KeyEvent e) {}
    public boolean performPanelShortcut(int f, int k, KeyEvent e, int fl) { return false; }
    public boolean performPanelIdentifierAction(int f, int id, int fl) { return false; }
    public boolean performContextMenuIdentifierAction(int id, int fl) { return false; }
    public void onConfigurationChanged(Configuration c) {}
    public void saveHierarchyState(Bundle b) {}
    public void restoreHierarchyState(Bundle b) {}
    public Bundle saveHierarchyState() { return new Bundle(); }
    public void injectInputEvent(InputEvent e) {}
    public void setDefaultIcon(int r) {}
    public void setIcon(int r) {}
    public void setLogo(int r) {}
    public void setUiOptions(int o) {}
    public void setVolumeControlStream(int s) {}
    public int getVolumeControlStream() { return 3; }
    public void setChildDrawable(int f, Drawable d) {}
    public void setChildInt(int f, int v) {}
    public boolean isShortcutDispatchEnabled(boolean e) { return false; }
    public void addOnFrameMetricsAvailableListener(OnFrameMetricsAvailableListener l, android.os.Handler h) {}
    void lab$systemBars() { }
    public int lab$statusColor() { return mStatusColor; }
}
