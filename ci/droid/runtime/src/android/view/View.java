package android.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.*;
import android.os.Handler;
import android.os.IBinder;
import android.util.AttributeSet;
import android.util.Property;
import java.util.*;
import lab.droid.*;

/** android.view.View on the Android-lite runtime: Android's measure/layout, drawn by a native widget. */
public class View implements Drawable.Callback, KeyEvent.Callback {
    public static final int VISIBLE = 0, INVISIBLE = 4, GONE = 8, NO_ID = -1;
    public static final int MEASURED_STATE_MASK = 0xff000000, MEASURED_SIZE_MASK = 0x00ffffff, MEASURED_STATE_TOO_SMALL = 0x01000000, MEASURED_HEIGHT_STATE_SHIFT = 16;
    public static final int LAYOUT_DIRECTION_LTR = 0, LAYOUT_DIRECTION_RTL = 1, LAYOUT_DIRECTION_INHERIT = 2, LAYOUT_DIRECTION_LOCALE = 3;
    public static final int TEXT_ALIGNMENT_INHERIT = 0, TEXT_ALIGNMENT_GRAVITY = 1, TEXT_ALIGNMENT_TEXT_START = 2, TEXT_ALIGNMENT_TEXT_END = 3, TEXT_ALIGNMENT_CENTER = 4, TEXT_ALIGNMENT_VIEW_START = 5, TEXT_ALIGNMENT_VIEW_END = 6;
    public static final int SYSTEM_UI_FLAG_VISIBLE = 0, SYSTEM_UI_FLAG_LOW_PROFILE = 1, SYSTEM_UI_FLAG_HIDE_NAVIGATION = 2, SYSTEM_UI_FLAG_FULLSCREEN = 4,
            SYSTEM_UI_FLAG_LAYOUT_STABLE = 256, SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION = 512, SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN = 1024,
            SYSTEM_UI_FLAG_IMMERSIVE = 2048, SYSTEM_UI_FLAG_IMMERSIVE_STICKY = 4096, SYSTEM_UI_FLAG_LIGHT_STATUS_BAR = 8192;
    public static final int LAYER_TYPE_NONE = 0, LAYER_TYPE_SOFTWARE = 1, LAYER_TYPE_HARDWARE = 2;
    public static final int FOCUS_BACKWARD = 1, FOCUS_FORWARD = 2, FOCUS_LEFT = 17, FOCUS_UP = 33, FOCUS_RIGHT = 66, FOCUS_DOWN = 130;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_AUTO = 0, IMPORTANT_FOR_ACCESSIBILITY_YES = 1, IMPORTANT_FOR_ACCESSIBILITY_NO = 2, IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS = 4;
    public static final int OVER_SCROLL_ALWAYS = 0, OVER_SCROLL_IF_CONTENT_SCROLLS = 1, OVER_SCROLL_NEVER = 2;
    public static final int SCROLLBARS_INSIDE_OVERLAY = 0, SCROLLBARS_OUTSIDE_OVERLAY = 0x2000000;
    public static final int DRAWING_CACHE_QUALITY_AUTO = 0;
    public static final int HAPTIC_FEEDBACK_ENABLED = 1;
    public static final int AUTOFILL_TYPE_NONE = 0;
    protected static final int[] EMPTY_STATE_SET = new int[0];
    protected static final int[] ENABLED_STATE_SET = { 16842910 };
    protected static final int[] PRESSED_ENABLED_STATE_SET = { 16842919, 16842910 };
    // the rest of AOSP's combinations of window focused, selected, focused, enabled and pressed
    protected static final int[] PRESSED_STATE_SET = { 16842919 };
    protected static final int[] FOCUSED_STATE_SET = { 16842908 };
    protected static final int[] SELECTED_STATE_SET = { 16842913 };
    protected static final int[] WINDOW_FOCUSED_STATE_SET = { 16842909 };
    protected static final int[] PRESSED_FOCUSED_STATE_SET = { 16842919, 16842908 };
    protected static final int[] PRESSED_SELECTED_STATE_SET = { 16842919, 16842913 };
    protected static final int[] PRESSED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842909 };
    protected static final int[] ENABLED_FOCUSED_STATE_SET = { 16842910, 16842908 };
    protected static final int[] ENABLED_SELECTED_STATE_SET = { 16842910, 16842913 };
    protected static final int[] ENABLED_WINDOW_FOCUSED_STATE_SET = { 16842910, 16842909 };
    protected static final int[] FOCUSED_SELECTED_STATE_SET = { 16842908, 16842913 };
    protected static final int[] FOCUSED_WINDOW_FOCUSED_STATE_SET = { 16842908, 16842909 };
    protected static final int[] SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842913, 16842909 };
    protected static final int[] PRESSED_ENABLED_FOCUSED_STATE_SET = { 16842919, 16842910, 16842908 };
    protected static final int[] PRESSED_ENABLED_SELECTED_STATE_SET = { 16842919, 16842910, 16842913 };
    protected static final int[] PRESSED_ENABLED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842910, 16842909 };
    protected static final int[] PRESSED_FOCUSED_SELECTED_STATE_SET = { 16842919, 16842908, 16842913 };
    protected static final int[] PRESSED_FOCUSED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842908, 16842909 };
    protected static final int[] PRESSED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842913, 16842909 };
    protected static final int[] ENABLED_FOCUSED_SELECTED_STATE_SET = { 16842910, 16842908, 16842913 };
    protected static final int[] ENABLED_FOCUSED_WINDOW_FOCUSED_STATE_SET = { 16842910, 16842908, 16842909 };
    protected static final int[] ENABLED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842910, 16842913, 16842909 };
    protected static final int[] FOCUSED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842908, 16842913, 16842909 };
    protected static final int[] PRESSED_ENABLED_FOCUSED_SELECTED_STATE_SET = { 16842919, 16842910, 16842908, 16842913 };
    protected static final int[] PRESSED_ENABLED_FOCUSED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842910, 16842908, 16842909 };
    protected static final int[] PRESSED_ENABLED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842910, 16842913, 16842909 };
    protected static final int[] PRESSED_FOCUSED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842908, 16842913, 16842909 };
    protected static final int[] ENABLED_FOCUSED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842910, 16842908, 16842913, 16842909 };
    protected static final int[] PRESSED_ENABLED_FOCUSED_SELECTED_WINDOW_FOCUSED_STATE_SET = { 16842919, 16842910, 16842908, 16842913, 16842909 };

    // the properties animators take (ObjectAnimator.ofFloat(view, View.ALPHA, 1f), ViewPropertyAnimator-like code)
    public static final Property<View, Float> ALPHA = new android.util.FloatProperty<View>("alpha") { public void setValue(View v, float x) { v.setAlpha(x); } public Float get(View v) { return v.getAlpha(); } };
    public static final Property<View, Float> TRANSLATION_X = new android.util.FloatProperty<View>("translationX") { public void setValue(View v, float x) { v.setTranslationX(x); } public Float get(View v) { return v.getTranslationX(); } };
    public static final Property<View, Float> TRANSLATION_Y = new android.util.FloatProperty<View>("translationY") { public void setValue(View v, float x) { v.setTranslationY(x); } public Float get(View v) { return v.getTranslationY(); } };
    public static final Property<View, Float> TRANSLATION_Z = new android.util.FloatProperty<View>("translationZ") { public void setValue(View v, float x) { v.setTranslationZ(x); } public Float get(View v) { return v.getTranslationZ(); } };
    public static final Property<View, Float> SCALE_X = new android.util.FloatProperty<View>("scaleX") { public void setValue(View v, float x) { v.setScaleX(x); } public Float get(View v) { return v.getScaleX(); } };
    public static final Property<View, Float> SCALE_Y = new android.util.FloatProperty<View>("scaleY") { public void setValue(View v, float x) { v.setScaleY(x); } public Float get(View v) { return v.getScaleY(); } };
    public static final Property<View, Float> ROTATION = new android.util.FloatProperty<View>("rotation") { public void setValue(View v, float x) { v.setRotation(x); } public Float get(View v) { return v.getRotation(); } };
    public static final Property<View, Float> ROTATION_X = new android.util.FloatProperty<View>("rotationX") { public void setValue(View v, float x) { v.setRotationX(x); } public Float get(View v) { return v.getRotationX(); } };
    public static final Property<View, Float> ROTATION_Y = new android.util.FloatProperty<View>("rotationY") { public void setValue(View v, float x) { v.setRotationY(x); } public Float get(View v) { return v.getRotationY(); } };
    public static final Property<View, Float> X = new android.util.FloatProperty<View>("x") { public void setValue(View v, float x) { v.setX(x); } public Float get(View v) { return v.getX(); } };
    public static final Property<View, Float> Y = new android.util.FloatProperty<View>("y") { public void setValue(View v, float x) { v.setY(x); } public Float get(View v) { return v.getY(); } };
    public static final Property<View, Float> Z = new android.util.FloatProperty<View>("z") { public void setValue(View v, float x) { v.setZ(x); } public Float get(View v) { return v.getZ(); } };

    // ---- listeners ----
    public interface OnClickListener { void onClick(View v); }
    public interface OnLongClickListener { boolean onLongClick(View v); }
    public interface OnTouchListener { boolean onTouch(View v, MotionEvent event); }
    public interface OnFocusChangeListener { void onFocusChange(View v, boolean hasFocus); }
    public interface OnKeyListener { boolean onKey(View v, int keyCode, KeyEvent event); }
    public interface OnLayoutChangeListener { void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob); }
    public interface OnAttachStateChangeListener { void onViewAttachedToWindow(View v); void onViewDetachedFromWindow(View v); }
    public interface OnSystemUiVisibilityChangeListener { void onSystemUiVisibilityChange(int visibility); }
    public interface OnScrollChangeListener { void onScrollChange(View v, int x, int y, int ox, int oy); }
    public interface OnCreateContextMenuListener { void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info); }
    public interface OnApplyWindowInsetsListener { WindowInsets onApplyWindowInsets(View v, WindowInsets insets); }
    public interface OnGenericMotionListener { boolean onGenericMotion(View v, MotionEvent event); }
    public interface OnDragListener { boolean onDrag(View v, DragEvent event); }
    public interface OnHoverListener { boolean onHover(View v, MotionEvent event); }

    public static class MeasureSpec {
        public static final int UNSPECIFIED = 0, EXACTLY = 1 << 30, AT_MOST = 2 << 30;
        private static final int MODE_MASK = 3 << 30;
        public static int makeMeasureSpec(int size, int mode) { return (size & ~MODE_MASK) | (mode & MODE_MASK); }
        public static int getMode(int spec) { return spec & MODE_MASK; }
        public static int getSize(int spec) { return spec & ~MODE_MASK; }
        public static String toString(int spec) { int m = getMode(spec); return (m == EXACTLY ? "EXACTLY " : m == AT_MOST ? "AT_MOST " : "UNSPECIFIED ") + getSize(spec); }
    }

    // ---- state ----
    protected Context mContext;
    ViewParent mParent;
    ViewGroup.LayoutParams mLayoutParams;
    private int mId = NO_ID;
    private Object mTag;
    private Map<Integer, Object> mKeyedTags;
    int mVisibility = VISIBLE;
    private boolean mEnabled = true, mClickable, mLongClickable, mSelected, mActivated, mFocusable, mPressed;
    protected int mPaddingLeft, mPaddingTop, mPaddingRight, mPaddingBottom;
    private int mMinWidth, mMinHeight;
    private int mMeasuredWidth, mMeasuredHeight;
    protected int mLeft, mTop, mRight, mBottom;
    private float mAlpha = 1, mTx, mTy, mScaleX = 1, mScaleY = 1, mRotation, mElevation, mPivotX, mPivotY;
    protected int mScrollX, mScrollY;
    private Drawable mBackground;
    private OnClickListener mOnClick;
    private OnLongClickListener mOnLongClick;
    private OnTouchListener mOnTouch;
    private OnFocusChangeListener mOnFocus;
    private List<OnLayoutChangeListener> mLayoutListeners;
    private List<OnAttachStateChangeListener> mAttachListeners;
    private CharSequence mContentDescription;
    boolean lab$attached;
    ViewTreeObserver lab$vto;   // floating observer until attached
    private boolean lab$layoutNeeded = true;
    private NView lab$native;

    public View(Context context) { mContext = context; }
    public View(Context context, AttributeSet attrs) { this(context, attrs, 0); }
    /** attributes from the widget's default style when it was made in code (no layout element) */
    protected Attrs lab$defAttrs;
    public View(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public View(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        mContext = context;
        Attrs at = Attrs.of(attrs);
        if (at != null) at = at.forView(this);   // not another view's default style (made from the same element's attributes)
        if (defStyleAttr != 0 || defStyleRes != 0) {
            String ds = Attrs.defStyle(context, defStyleAttr, defStyleRes);
            if (ds != null) { if (at != null) at.addDefaults(ds, this); else at = lab$defAttrs = Attrs.ofStyle(ds); }
        }
        if (at != null) lab$apply(at);
    }

    /** standard attributes every view reads from its layout element */
    protected void lab$apply(Attrs a) {
        String id = a.get("android:id") != null ? a.map.get("android:id") : null;
        if (id != null) mId = Droid.res.refId(id);
        int p = a.has("padding") ? Math.round(a.dimen("padding", 0)) : -1;
        int ph = a.has("paddingHorizontal") ? Math.round(a.dimen("paddingHorizontal", 0)) : p;
        int pv = a.has("paddingVertical") ? Math.round(a.dimen("paddingVertical", 0)) : p;
        mPaddingLeft = Math.round(a.dimen("paddingLeft", a.dimen("paddingStart", Math.max(ph, 0))));
        mPaddingRight = Math.round(a.dimen("paddingRight", a.dimen("paddingEnd", Math.max(ph, 0))));
        mPaddingTop = Math.round(a.dimen("paddingTop", Math.max(pv, 0)));
        mPaddingBottom = Math.round(a.dimen("paddingBottom", Math.max(pv, 0)));
        if (a.has("background")) setBackground(lab.droid.Drawables.from(a.get("background"), getContext() == null ? null : getContext().getTheme().lab$style));
        if (a.has("backgroundTint") && mBackground != null) mBackground.setTint(a.color("backgroundTint", 0));
        String vis = a.get("visibility");
        if (vis != null) { Object r = Droid.res.resolve(vis); String v = r == null ? "" : r.toString();
            mVisibility = v.equals("gone") || v.equals("2") ? GONE : v.equals("invisible") || v.equals("1") ? INVISIBLE : VISIBLE; }
        if (a.has("alpha")) mAlpha = a.number("alpha", 1);
        if (a.has("enabled")) mEnabled = a.bool("enabled", true);
        if (a.has("clickable")) mClickable = a.bool("clickable", false);
        if (a.has("minWidth")) mMinWidth = Math.round(a.dimen("minWidth", 0));
        if (a.has("minHeight")) mMinHeight = Math.round(a.dimen("minHeight", 0));
        if (a.has("elevation")) mElevation = a.dimen("elevation", 0);
        if (a.has("translationX")) mTx = a.dimen("translationX", 0);
        if (a.has("translationY")) mTy = a.dimen("translationY", 0);
        if (a.has("rotation")) mRotation = a.number("rotation", 0);
        if (a.has("scaleX")) mScaleX = a.number("scaleX", 1);
        if (a.has("scaleY")) mScaleY = a.number("scaleY", 1);
        if (a.has("transformPivotX")) mPivotX = a.dimen("transformPivotX", 0);
        if (a.has("transformPivotY")) mPivotY = a.dimen("transformPivotY", 0);
        if (a.has("contentDescription")) mContentDescription = a.text("contentDescription");
        String tag = a.get("android:tag") != null ? a.text("tag") : null;
        if (tag != null) mTag = tag;
        final String onClick = a.map.get("android:onClick");
        if (onClick != null) {
            setOnClickListener(new OnClickListener() { public void onClick(View v) {
                Object target = mContext;
                while (target instanceof android.content.ContextWrapper && !(target instanceof android.app.Activity)) target = ((android.content.ContextWrapper) target).getBaseContext();
                try { target.getClass().getMethod(onClick, View.class).invoke(target, v); }
                catch (java.lang.reflect.InvocationTargetException e) { throw new RuntimeException(e.getCause()); }
                catch (Exception e) { throw new IllegalStateException("android:onClick method " + onClick + " not found", e); }
            }});
        }
    }

    // ---- native widget ----
    /** what kind of native widget draws this view (see Backend.create) */
    protected String lab$kind() { return lab$drawsItself() ? "canvas" : "view"; }
    private static final Map<Class<?>, Boolean> DRAWS = new HashMap<Class<?>, Boolean>(), TOUCHES = new HashMap<Class<?>, Boolean>();
    private static boolean overrides(Map<Class<?>, Boolean> cache, Class<?> c, String name, Class<?> arg) {
        Boolean b = cache.get(c);
        if (b == null) {
            b = false;
            for (Class<?> k = c; k != null && !lab$isRuntime(k); k = k.getSuperclass())
                try { if (arg == null) k.getDeclaredMethod(name); else k.getDeclaredMethod(name, arg); b = true; break; } catch (NoSuchMethodException e) { /* keep looking */ } catch (Throwable t) { break; }
            cache.put(c, b);
        }
        return b;
    }
    /** classes of this runtime itself (android.* and the lab.droid package, not apps whose package merely starts with it) */
    static boolean lab$isRuntime(Class<?> k) { String n = k.getName(); return n.startsWith("android.") || n.startsWith("java.") || (n.startsWith("lab.droid.") && n.indexOf('.', 10) < 0); }
    protected boolean lab$drawsItself() { return overrides(DRAWS, getClass(), "onDraw", Canvas.class) || overrides(DRAWS, getClass(), "dispatchDraw", Canvas.class); }
    private boolean lab$touches() { return mOnTouch != null || overrides(TOUCHES, getClass(), "onTouchEvent", MotionEvent.class); }

    public NView nv() {
        if (lab$native == null) {
            lab$native = Droid.be.create(lab$kind(), this);
            lab$initNative(lab$native);
        }
        return lab$native;
    }
    protected boolean lab$hasNative() { return lab$native != null; }
    protected void lab$initNative(NView n) {
        if (mVisibility != VISIBLE) n.setVisible(false);
        if (mAlpha != 1) n.setAlpha(mAlpha);
        if (mScaleX != 1 || mScaleY != 1 || mRotation != 0) n.setTransform(mScaleX, mScaleY, mRotation);
        lab$pushBackground();
        lab$wireTouch();
    }
    /** lab: a runtime view that needs raw touches though the app didn't override onTouchEvent (a TextView with links) */
    protected boolean lab$wantsTouch() { return false; }
    protected final void lab$wireTouch() {
        if (lab$native == null) return;
        if (mOnClick != null || mClickable) lab$native.setOnTap(new Runnable() { public void run() { if (mEnabled) performClick(); } });
        else lab$native.setOnTap(null);
        if (mOnLongClick != null) lab$native.setOnLongPress(new Runnable() { public void run() { if (mEnabled) performLongClick(); } });
        if (lab$touches() || lab$wantsTouch() || "canvas".equals(lab$kind())) lab$native.setTouchSink(new lab.droid.Fingers.Sink() {
            private long down;   // when the gesture's first finger landed, in every event of it (as Android's getDownTime)
            private boolean send(final MotionEvent e) {
                final boolean[] res = new boolean[1];
                Droid.guard("touch", new Runnable() { public void run() { res[0] = dispatchTouchEvent(e); } });
                return res[0];
            }
            private long now(int action) { long t = android.os.SystemClock.uptimeMillis(); if (action == MotionEvent.ACTION_DOWN || down == 0) down = t; return t; }
            public boolean touch(int action, float x, float y) { long t = now(action); return send(MotionEvent.obtain(down, t, action, x, y, 0)); }
            public boolean fingers(int action, int index, int count, int[] ids, float[] xs, float[] ys) {
                long t = now(action); boolean one = action == MotionEvent.ACTION_POINTER_DOWN || action == MotionEvent.ACTION_POINTER_UP;
                return send(MotionEvent.lab$multi(down, t, one ? action | index << MotionEvent.ACTION_POINTER_INDEX_SHIFT : action, xs, ys, ids, count));
            }
        });
    }
    void lab$pushBackground() {
        if (lab$native == null) return;
        Drawable cur = mBackground == null ? null : mBackground.getCurrent();
        // a layer-list with insets or several visible layers can't be shown as one colour: the view draws it
        if (cur instanceof android.graphics.drawable.LayerDrawable && !(cur instanceof android.graphics.drawable.RippleDrawable) && ((android.graphics.drawable.LayerDrawable) cur).lab$needsDraw()) { lab$native.setBackground(null); invalidate(); return; }
        lab$native.setBackground(Drawables.toBg(mBackground));
    }

    // ---- identity ----
    public Context getContext() { return mContext; }
    public Resources getResources() { return mContext.getResources(); }
    public int getId() { return mId; }
    public void setId(int id) { mId = id; }
    public Object getTag() { return mTag; }
    public void setTag(Object tag) { mTag = tag; }
    public static final int FIND_VIEWS_WITH_TEXT = 1, FIND_VIEWS_WITH_CONTENT_DESCRIPTION = 2;
    /** the views under this one whose text or description contains the words (ignoring case), as accessibility searches do */
    public void findViewsWithText(ArrayList<View> out, CharSequence searched, int flags) {
        if (searched == null || out == null) return;
        String want = searched.toString().toLowerCase(java.util.Locale.ROOT);
        CharSequence d = getContentDescription();
        if ((flags & FIND_VIEWS_WITH_CONTENT_DESCRIPTION) != 0 && d != null && d.toString().toLowerCase(java.util.Locale.ROOT).contains(want)) { out.add(this); return; }
        if ((flags & FIND_VIEWS_WITH_TEXT) != 0 && this instanceof android.widget.TextView) { CharSequence t = ((android.widget.TextView) this).getText(); if (t != null && t.toString().toLowerCase(java.util.Locale.ROOT).contains(want)) { out.add(this); return; } }
        if (this instanceof ViewGroup) { ViewGroup g = (ViewGroup) this; for (int i = 0; i < g.getChildCount(); i++) g.getChildAt(i).findViewsWithText(out, searched, flags); }
    }
    public Object getTag(int key) { return mKeyedTags == null ? null : mKeyedTags.get(key); }
    public void setTag(int key, Object tag) { if (mKeyedTags == null) mKeyedTags = new HashMap<Integer, Object>(); mKeyedTags.put(key, tag); }
    /** a keyboard's window: the owners an app set on its window's decor (Compose's lifecycle and saved state) move to the view that is really shown */
    public void lab$copyKeyedTags(View from) { if (from != null && from.mKeyedTags != null) for (Map.Entry<Integer, Object> e : from.mKeyedTags.entrySet()) if (getTag(e.getKey()) == null) setTag(e.getKey(), e.getValue()); }
    public static int generateViewId() { return lab$ids++; }
    private static int lab$ids = 0x00100000;
    public final ViewParent getParent() { return mParent; }
    public View getRootView() { View v = this; while (v.mParent instanceof View) v = (View) v.mParent; return v; }
    public CharSequence getContentDescription() { return mContentDescription; }
    public void setContentDescription(CharSequence d) { mContentDescription = d; }
    public String toString() { return getClass().getName() + "{" + Integer.toHexString(System.identityHashCode(this)) + (mId != NO_ID ? " id " + Integer.toHexString(mId) : "") + "}"; }

    public final <T extends View> T findViewById(int id) { return (T) lab$find(id); }
    public final <T extends View> T requireViewById(int id) { View v = lab$find(id); if (v == null) throw new IllegalArgumentException("ID does not reference a View inside this View"); return (T) v; }
    protected View lab$find(int id) { return id == mId && id != NO_ID ? this : null; }
    public final <T extends View> T findViewWithTag(Object tag) { return (T) lab$findTag(tag); }
    protected View lab$findTag(Object tag) { return tag != null && tag.equals(mTag) ? this : null; }

    // ---- layout params, padding ----
    /** Android resolves start/end in layout params (margins, ConstraintLayout's start/end constraints) when they are set
     *  or the view is attached; this runtime is always left-to-right, so once, when they are set, is enough */
    static void lab$resolveLp(ViewGroup.LayoutParams p) {
        if (p == null || p.getClass() == ViewGroup.LayoutParams.class || p.getClass() == ViewGroup.MarginLayoutParams.class) return;
        try { p.resolveLayoutDirection(LAYOUT_DIRECTION_LTR); } catch (Throwable t) { Droid.report("resolveLayoutDirection", t); }
    }
    public ViewGroup.LayoutParams getLayoutParams() { return mLayoutParams; }
    public void setLayoutParams(ViewGroup.LayoutParams p) { if (p == null) throw new NullPointerException("Layout parameters cannot be null"); mLayoutParams = p; lab$resolvedParams = null; lab$resolveParams(); requestLayout(); }
    // as Android's resolveLayoutParams: layout params turn start/end into left/right for the view's direction
    // (ConstraintLayout's start/end constraints only take effect here), once per params object
    private ViewGroup.LayoutParams lab$resolvedParams;
    final void lab$resolveParams() { ViewGroup.LayoutParams p = mLayoutParams; if (p != null && p != lab$resolvedParams) { lab$resolvedParams = p; p.resolveLayoutDirection(getLayoutDirection()); } }
    public void setPadding(int l, int t, int r, int b) { if (l == mPaddingLeft && t == mPaddingTop && r == mPaddingRight && b == mPaddingBottom) return; mPaddingLeft = l; mPaddingTop = t; mPaddingRight = r; mPaddingBottom = b; requestLayout(); }
    public void setPaddingRelative(int s, int t, int e, int b) { setPadding(s, t, e, b); }
    public int getPaddingLeft() { return mPaddingLeft; }
    public int getPaddingTop() { return mPaddingTop; }
    public int getPaddingRight() { return mPaddingRight; }
    public int getPaddingBottom() { return mPaddingBottom; }
    public int getPaddingStart() { return mPaddingLeft; }
    public int getPaddingEnd() { return mPaddingRight; }
    public boolean isPaddingRelative() { return false; }
    public int getLayoutDirection() { return LAYOUT_DIRECTION_LTR; }
    public boolean isLayoutDirectionResolved() { return true; }
    public boolean isTextDirectionResolved() { return true; }
    public boolean isTextAlignmentResolved() { return true; }
    public void setLayoutDirection(int d) {}
    private int lab$textAlign = 1; public void setTextAlignment(int a) { lab$textAlign = a; } public int getTextAlignment() { return lab$textAlign; }
    private int lab$textDir;
    public void setTextDirection(int d) { lab$textDir = d; }
    /** resolved as Android: inherit (0) means first-strong (1) */
    public int getTextDirection() { return lab$textDir == 0 ? 1 : lab$textDir; }
    public int getRawTextDirection() { return lab$textDir; }
    public void onRtlPropertiesChanged(int layoutDirection) {}
    public void onWindowSystemUiVisibilityChanged(int visible) {}
    public void drawableHotspotChanged(float x, float y) {}
    public boolean onHoverEvent(MotionEvent e) { return false; }
    public boolean dispatchHoverEvent(MotionEvent e) { return onHoverEvent(e); }
    protected boolean fitSystemWindows(android.graphics.Rect insets) { return false; }
    public ViewParent getParentForAccessibility() { return getParent(); }
    private java.util.List<android.graphics.Rect> lab$gestureExcl = java.util.Collections.emptyList();
    public void setSystemGestureExclusionRects(java.util.List<android.graphics.Rect> rects) { lab$gestureExcl = rects == null ? java.util.Collections.<android.graphics.Rect>emptyList() : new java.util.ArrayList<android.graphics.Rect>(rects); }
    public java.util.List<android.graphics.Rect> getSystemGestureExclusionRects() { return lab$gestureExcl; }
    public void setFrameContentVelocity(float v) {}
    public void setTransitionVisibility(int v) { setVisibility(v); }
    // ---- nested scrolling, the child side (Android's View): a scrolling view offers its scroll to the
    // nearest parent that accepts it, which is how a list shrinks a collapsing toolbar
    private ViewParent lab$nestedParent;
    public boolean startNestedScroll(int axes) {
        if (lab$nestedParent != null) return true;
        if (!isNestedScrollingEnabled()) return false;
        View child = this;
        for (ViewParent p = getParent(); p != null; p = p.getParent()) {
            if (p.onStartNestedScroll(child, this, axes)) { lab$nestedParent = p; p.onNestedScrollAccepted(child, this, axes); return true; }
            if (p instanceof View) child = (View) p; else break;
        }
        return false;
    }
    public void stopNestedScroll() { ViewParent p = lab$nestedParent; if (p != null) { lab$nestedParent = null; p.onStopNestedScroll(this); } }
    public boolean hasNestedScrollingParent() { return lab$nestedParent != null; }
    public boolean dispatchNestedScroll(int dxC, int dyC, int dxU, int dyU, int[] offset) {
        if (!isNestedScrollingEnabled() || lab$nestedParent == null) return false;
        if (dxC == 0 && dyC == 0 && dxU == 0 && dyU == 0) { if (offset != null) { offset[0] = 0; offset[1] = 0; } return false; }
        int[] a = new int[2]; if (offset != null) getLocationInWindow(a);
        lab$nestedParent.onNestedScroll(this, dxC, dyC, dxU, dyU);
        if (offset != null) { int[] b = new int[2]; getLocationInWindow(b); offset[0] = b[0] - a[0]; offset[1] = b[1] - a[1]; }
        return true;
    }
    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offset) {
        if (!isNestedScrollingEnabled() || lab$nestedParent == null) return false;
        if (dx == 0 && dy == 0) { if (offset != null) { offset[0] = 0; offset[1] = 0; } return false; }
        int[] a = new int[2]; if (offset != null) getLocationInWindow(a);
        if (consumed == null) consumed = new int[2];
        consumed[0] = 0; consumed[1] = 0;
        lab$nestedParent.onNestedPreScroll(this, dx, dy, consumed);
        if (offset != null) { int[] b = new int[2]; getLocationInWindow(b); offset[0] = b[0] - a[0]; offset[1] = b[1] - a[1]; }
        return consumed[0] != 0 || consumed[1] != 0;
    }
    public boolean dispatchNestedFling(float vx, float vy, boolean consumed) { return isNestedScrollingEnabled() && lab$nestedParent != null && lab$nestedParent.onNestedFling(this, vx, vy, consumed); }
    public boolean dispatchNestedPreFling(float vx, float vy) { return isNestedScrollingEnabled() && lab$nestedParent != null && lab$nestedParent.onNestedPreFling(this, vx, vy); }
    /** as Android: asks each scrolling parent in turn to bring this rectangle (in this view's coordinates) into view */
    public boolean requestRectangleOnScreen(android.graphics.Rect r) { return requestRectangleOnScreen(r, false); }
    public boolean requestRectangleOnScreen(android.graphics.Rect r, boolean immediate) {
        if (r == null) return false;
        View child = this; android.graphics.Rect pos = new android.graphics.Rect(r); boolean scrolled = false;
        for (ViewParent p = mParent; p != null; ) {
            scrolled |= p.requestChildRectangleOnScreen(child, new android.graphics.Rect(pos), immediate);
            if (!(p instanceof View)) break;
            pos.offset(child.getLeft() - child.getScrollX(), child.getTop() - child.getScrollY());
            child = (View) p; p = child.getParent();
        }
        return scrolled;
    }
    public boolean getRevealOnFocusHint() { return lab$revealOnFocus; }
    public void setRevealOnFocusHint(boolean b) { lab$revealOnFocus = b; }
    private boolean lab$revealOnFocus = true;

    // ---- visibility, state ----
    public int getVisibility() { return mVisibility; }
    public void setVisibility(int v) {
        if (v == mVisibility) return;
        boolean wasGone = mVisibility == GONE; mVisibility = v;
        if (lab$native != null) lab$native.setVisible(v == VISIBLE);
        if (wasGone || v == GONE) requestLayout();
        if (lab$attached) lab$dispatchVisibility(this, v);   // Android tells the whole subtree (Material's indicators start and stop on it)
    }
    void lab$dispatchVisibility(View changed, int v) { onVisibilityChanged(changed, v); }
    protected void onVisibilityChanged(View changed, int v) {}
    public boolean isShown() { View v = this; while (v != null) { if (v.mVisibility != VISIBLE) return false; v = v.mParent instanceof View ? (View) v.mParent : null; } return lab$attached; }
    public boolean isEnabled() { return mEnabled; }
    public void setEnabled(boolean e) { mEnabled = e; if (lab$native != null) lab$native.setEnabled(e); refreshDrawableState(); }
    public boolean isClickable() { return mClickable; }
    public void setClickable(boolean c) { mClickable = c; lab$wireTouch(); }
    public boolean isLongClickable() { return mLongClickable; }
    public void setLongClickable(boolean c) { mLongClickable = c; }
    public boolean isSelected() { return mSelected; }
    public void setSelected(boolean s) { mSelected = s; refreshDrawableState(); }
    public boolean isActivated() { return mActivated; }
    public void setActivated(boolean a) { mActivated = a; refreshDrawableState(); }
    public boolean isPressed() { return mPressed; }
    public void setPressed(boolean p) { mPressed = p; }
    public boolean isFocusable() { return mFocusable; }
    public void setFocusable(boolean f) { mFocusable = f; }
    public void setFocusable(int f) { mFocusable = f != 0; }
    public void setFocusableInTouchMode(boolean f) { mFocusable = f; }
    public boolean isFocusableInTouchMode() { return mFocusable; }
    public boolean requestFocus() { return requestFocus(FOCUS_DOWN); }
    public final boolean requestFocus(int direction) { return requestFocus(direction, null); }
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        if (!lab$canFocus()) return false;
        lab$takeFocus(direction, previouslyFocusedRect); return true;
    }
    /** as Android's canTakeFocus: focusable, enabled, shown, and no ancestor blocks its children */
    boolean lab$canFocus() {
        if (!mFocusable || !mEnabled || getVisibility() != VISIBLE) return false;
        for (ViewParent p = mParent; p instanceof ViewGroup; p = ((View) p).mParent)
            if (((ViewGroup) p).getDescendantFocusability() == ViewGroup.FOCUS_BLOCK_DESCENDANTS) return false;
        return true;
    }
    private boolean lab$focused;
    /** set while a native text field reports a tap, so taking focus doesn't ask the native field again */
    public static boolean lab$nativeFocus;
    void lab$takeFocus(int direction, Rect prev) {
        if (lab$focused) { if (!lab$nativeFocus) lab$focus(); return; }
        View old = Droid.focused; Droid.focused = this;
        if (old != null) old.lab$loseFocus();
        lab$focused = true;
        if (mParent != null) mParent.requestChildFocus(this, this);
        refreshDrawableState();
        onFocusChanged(true, direction, prev);
        if (!lab$nativeFocus) lab$focus();
    }
    /** a native text field began editing (the user tapped it): focus moves here as on Android */
    public void lab$nativeFocused() { if (lab$focused) return; lab$nativeFocus = true; try { lab$takeFocus(FOCUS_DOWN, null); } finally { lab$nativeFocus = false; } }
    void lab$loseFocus() {
        if (!lab$focused) return;
        lab$focused = false; if (Droid.focused == this) Droid.focused = null;
        if (mParent != null) mParent.clearChildFocus(this);
        refreshDrawableState();
        onFocusChanged(false, 0, null);
    }
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) { lab$focusChanged(gainFocus); }
    public final boolean requestFocusFromTouch() { return requestFocus(FOCUS_DOWN); }
    public boolean hasOverlappingRendering() { return true; }
    /** the time this frame is drawn at, as Android's drawing pass gives it */
    public long getDrawingTime() { return android.view.animation.AnimationUtils.currentAnimationTimeMillis(); }
    private Rect lab$clipBounds; private float lab$transitionAlpha = 1f, lab$cameraDistance = 1280f;
    public void setClipBounds(Rect r) { lab$clipBounds = r == null ? null : new Rect(r); invalidate(); }
    public Rect getClipBounds() { return lab$clipBounds == null ? null : new Rect(lab$clipBounds); }
    public boolean getClipBounds(Rect out) { if (lab$clipBounds == null || out == null) return false; out.set(lab$clipBounds); return true; }
    public void setTransitionAlpha(float a) { lab$transitionAlpha = a; }
    public float getTransitionAlpha() { return lab$transitionAlpha; }
    public float getCameraDistance() { return lab$cameraDistance; }
    public boolean getGlobalVisibleRect(Rect r, android.graphics.Point offset) { boolean v = getGlobalVisibleRect(r); if (offset != null) { int[] l = new int[2]; getLocationInWindow(l); offset.set(l[0], l[1]); } return v; }
    protected boolean lab$focus() { return false; }
    public void clearFocus() { boolean had = lab$focused; lab$loseFocus(); if (had || onCheckIsTextEditor()) Droid.be.hideKeyboard(); }
    public boolean hasFocus() { return lab$focused; }
    public boolean isFocused() { return lab$focused; }
    public View findFocus() { return lab$focused ? this : null; }
    public void setOnFocusChangeListener(OnFocusChangeListener l) { mOnFocus = l; }
    public OnFocusChangeListener getOnFocusChangeListener() { return mOnFocus; }
    protected void lab$focusChanged(boolean f) { if (mOnFocus != null) mOnFocus.onFocusChange(this, f); }
    public int[] getDrawableState() { List<Integer> s = new ArrayList<Integer>(); if (mEnabled) s.add(16842910); if (mPressed) s.add(16842919); if (mSelected) s.add(16842913); if (lab$focused) s.add(16842908); if (mActivated) s.add(16843518); int[] r = new int[s.size()]; for (int i = 0; i < r.length; i++) r[i] = s.get(i); return r; }
    public void refreshDrawableState() { drawableStateChanged(); }
    protected void drawableStateChanged() { if (mBackground != null && mBackground.setState(getDrawableState())) lab$pushBackground(); }
    protected int[] onCreateDrawableState(int extra) { return getDrawableState(); }
    protected static int[] mergeDrawableStates(int[] base, int[] add) { int[] r = Arrays.copyOf(base, base.length + add.length); System.arraycopy(add, 0, r, base.length, add.length); return r; }
    public void jumpDrawablesToCurrentState() {}
    public void setHapticFeedbackEnabled(boolean e) {}
    public boolean performHapticFeedback(int c) { Droid.be.vibrate(10); return true; }
    public boolean performHapticFeedback(int c, int flags) { return performHapticFeedback(c); }
    public void setSoundEffectsEnabled(boolean e) {}
    public void playSoundEffect(int s) {}
    public void setKeepScreenOn(boolean k) {}
    private int lab$systemUi;
    public void setSystemUiVisibility(int v) {
        if (v == lab$systemUi) return;
        lab$systemUi = v; Window w = lab.droid.FullScreen.of(this); if (w != null) w.lab$systemUi(this, v);
    }
    public int getSystemUiVisibility() { return lab$systemUi; }
    public int getWindowSystemUiVisibility() { Window w = lab.droid.FullScreen.of(this); return w == null ? 0 : w.lab$systemUi(); }
    public void setOnSystemUiVisibilityChangeListener(OnSystemUiVisibilityChangeListener l) {}
    public void setLayerType(int t, android.graphics.Paint p) {}
    public int getLayerType() { return LAYER_TYPE_NONE; }
    public void setWillNotDraw(boolean w) { lab$willNotDraw = w; }
    private boolean lab$willNotDraw, lab$navCluster, lab$focusHighlight = true, lab$focusedByDefault;
    public boolean willNotDraw() { return lab$willNotDraw; }
    public void setKeyboardNavigationCluster(boolean c) { lab$navCluster = c; }
    public boolean isKeyboardNavigationCluster() { return lab$navCluster; }
    public void setDefaultFocusHighlightEnabled(boolean e) { lab$focusHighlight = e; }
    public boolean getDefaultFocusHighlightEnabled() { return lab$focusHighlight; }
    public void setFocusedByDefault(boolean f) { lab$focusedByDefault = f; }
    public boolean isFocusedByDefault() { return lab$focusedByDefault; }
    private WindowInsetsAnimation.Callback lab$insetsAnimCb;
    /** the keyboard slides in on iPhone too, but its animation isn't reported step by step: the callback is kept, insets arrive whole */
    public void setWindowInsetsAnimationCallback(WindowInsetsAnimation.Callback cb) { lab$insetsAnimCb = cb; }
    private boolean lab$drawingCache; private int lab$drawingCacheQuality;
    public void setDrawingCacheEnabled(boolean e) { lab$drawingCache = e; }
    public boolean isDrawingCacheEnabled() { return lab$drawingCache; }
    public void setDrawingCacheQuality(int q) { lab$drawingCacheQuality = q; }
    public int getDrawingCacheQuality() { return lab$drawingCacheQuality; }
    /** a hardware layer is drawn anyway: nothing to build ahead */
    public void buildLayer() { if (!isAttachedToWindow()) throw new IllegalStateException("View must be attached to a window before calling buildLayer()"); }
    public boolean canResolveLayoutDirection() { return getParent() == null || !(getParent() instanceof View) || ((View) getParent()).canResolveLayoutDirection(); }
    // fading edges and the fading of scroll bars: kept and read back (scroll bars here are iPhone's own and fade as iPhone's do)
    private boolean lab$hFade, lab$vFade, lab$sbFade = true;
    public void setHorizontalFadingEdgeEnabled(boolean e) { lab$hFade = e; } public boolean isHorizontalFadingEdgeEnabled() { return lab$hFade; }
    public void setVerticalFadingEdgeEnabled(boolean e) { lab$vFade = e; } public boolean isVerticalFadingEdgeEnabled() { return lab$vFade; }
    public void setScrollbarFadingEnabled(boolean e) { lab$sbFade = e; } public boolean isScrollbarFadingEnabled() { return lab$sbFade; }
    /** a context click is a mouse's right button or a stylus button: an iPhone has neither, so the listener is kept and never called */
    public interface OnContextClickListener { boolean onContextClick(View v); }
    private OnContextClickListener lab$contextClick;
    public void setOnContextClickListener(OnContextClickListener l) { if (!isContextClickable()) setContextClickable(true); lab$contextClick = l; }
    private boolean lab$contextClickable; public void setContextClickable(boolean c) { lab$contextClickable = c; } public boolean isContextClickable() { return lab$contextClickable; }
    public boolean performContextClick() { return lab$contextClick != null && lab$contextClick.onContextClick(this); }
    public boolean performContextClick(float x, float y) { return performContextClick(); }
    // handwriting (a stylus writing into a text field): iPhone's Scribble does this itself, so these are kept and read back
    private boolean lab$hwDelegate, lab$autoHw = true; private Runnable lab$hwDelegatorCb;
    public void setIsHandwritingDelegate(boolean d) { lab$hwDelegate = d; } public boolean isHandwritingDelegate() { return lab$hwDelegate; }
    public void setHandwritingDelegatorCallback(Runnable r) { lab$hwDelegatorCb = r; } public Runnable getHandwritingDelegatorCallback() { return lab$hwDelegatorCb; }
    private float[] lab$hwOffsets = new float[4];
    public void setHandwritingBoundsOffsets(float l, float t, float r, float b) { lab$hwOffsets = new float[] { l, t, r, b }; }
    public float getHandwritingBoundsOffsetLeft() { return lab$hwOffsets[0]; } public float getHandwritingBoundsOffsetTop() { return lab$hwOffsets[1]; }
    public float getHandwritingBoundsOffsetRight() { return lab$hwOffsets[2]; } public float getHandwritingBoundsOffsetBottom() { return lab$hwOffsets[3]; }
    public void setAutoHandwritingEnabled(boolean e) { lab$autoHw = e; } public boolean isAutoHandwritingEnabled() { return lab$autoHw; }
    private int lab$a11y; public void setImportantForAccessibility(int m) { lab$a11y = m; } public int getImportantForAccessibility() { return lab$a11y; }
    private AccessibilityDelegate lab$a11yDelegate; public void setAccessibilityDelegate(AccessibilityDelegate d) { lab$a11yDelegate = d; } public AccessibilityDelegate getAccessibilityDelegate() { return lab$a11yDelegate; }
    private int lab$overScroll = 1; public void setOverScrollMode(int m) { lab$overScroll = m; } public int getOverScrollMode() { return lab$overScroll; }
    public void setVerticalScrollBarEnabled(boolean e) {}
    public void setHorizontalScrollBarEnabled(boolean e) {}
    public void setScrollBarStyle(int s) {}
    public void setNestedScrollingEnabled(boolean e) { lab$nestedScrolling = e; }
    public void setFitsSystemWindows(boolean f) {}
    public boolean getFitsSystemWindows() { return false; }
    private boolean mSaveEnabled = true;
    public void setSaveEnabled(boolean e) { mSaveEnabled = e; }
    public boolean isSaveEnabled() { return mSaveEnabled; }
    private int mTransientState;
    public void setHasTransientState(boolean has) { mTransientState = has ? mTransientState + 1 : Math.max(0, mTransientState - 1); }
    public boolean hasTransientState() { return mTransientState > 0; }
    public void setOnCreateContextMenuListener(OnCreateContextMenuListener l) {}
    private OnKeyListener lab$onKey;
    public void setOnKeyListener(OnKeyListener l) { lab$onKey = l; }
    public boolean lab$hasKeyListener() { return lab$onKey != null; }
    public boolean lab$keyListener(KeyEvent e) { return lab$onKey != null && isEnabled() && lab$onKey.onKey(this, e.getKeyCode(), e); }
    private OnScrollChangeListener mScrollListener;
    public void setOnScrollChangeListener(OnScrollChangeListener l) { mScrollListener = l; }
    private OnApplyWindowInsetsListener lab$insetsL;
    public void setOnApplyWindowInsetsListener(OnApplyWindowInsetsListener l) { lab$insetsL = l; }
    public void setOnGenericMotionListener(OnGenericMotionListener l) {}
    public void setOnDragListener(OnDragListener l) {}
    public void setOnHoverListener(OnHoverListener l) {}
    public WindowInsets onApplyWindowInsets(WindowInsets i) { return i; }
    public WindowInsets dispatchApplyWindowInsets(WindowInsets i) { return lab$insetsL != null ? lab$insetsL.onApplyWindowInsets(this, i) : onApplyWindowInsets(i); }
    /** for the runtime: as Android's traversal after attach, the (empty) window insets reach every view of a newly
     *  attached tree, so apps that set a field in their insets listener find it set */
    public static void lab$applyInsets(View v) { try { v.dispatchApplyWindowInsets(new WindowInsets()); } catch (Throwable t) { lab.droid.Droid.report("window insets", t); } }
    public WindowInsets getRootWindowInsets() { return new WindowInsets(); }
    // as Android for a view that doesn't fit system windows: the caller gets the system window insets and they count as used
    public WindowInsets computeSystemWindowInsets(WindowInsets in, android.graphics.Rect outLocalInsets) {
        if (in == null) throw new NullPointerException();
        android.graphics.Insets s = in.getSystemWindowInsets();
        if (outLocalInsets != null) outLocalInsets.set(s.left, s.top, s.right, s.bottom);
        return in.consumeSystemWindowInsets();
    }
    public void requestApplyInsets() { if (lab$attached) lab$applyInsets(this); }
    private int lab$spotShadow = 0xFF000000, lab$ambientShadow = 0xFF000000;
    public void setOutlineSpotShadowColor(int c) { lab$spotShadow = c; } public int getOutlineSpotShadowColor() { return lab$spotShadow; }
    public void setOutlineAmbientShadowColor(int c) { lab$ambientShadow = c; } public int getOutlineAmbientShadowColor() { return lab$ambientShadow; }
    private ViewOutlineProvider lab$outline = ViewOutlineProvider.BACKGROUND; public void setOutlineProvider(ViewOutlineProvider p) { lab$outline = p; } public ViewOutlineProvider getOutlineProvider() { return lab$outline; }
    public void setClipToOutline(boolean c) {}
    public void invalidateOutline() { invalidate(); }
    private int lab$fadeLen = 0;
    public void setFadingEdgeLength(int len) { lab$fadeLen = len; }
    public int getVerticalFadingEdgeLength() { return lab$fadeLen; }
    public int getHorizontalFadingEdgeLength() { return lab$fadeLen; }
    private android.animation.StateListAnimator lab$sla; public void setStateListAnimator(android.animation.StateListAnimator a) { lab$sla = a; } public android.animation.StateListAnimator getStateListAnimator() { return lab$sla; }
    public void setForeground(Drawable d) {}
    public Drawable getForeground() { return null; }
    private CharSequence lab$tooltip; public void setTooltipText(CharSequence t) { lab$tooltip = t; } public CharSequence getTooltipText() { return lab$tooltip; }
    public void setAutofillHints(String... h) {}
    private int lab$autofill; public void setImportantForAutofill(int m) { lab$autofill = m; } public int getImportantForAutofill() { return lab$autofill; }
    private android.view.autofill.AutofillId mAutofillId;
    public android.view.autofill.AutofillId getAutofillId() { if (mAutofillId == null) mAutofillId = new android.view.autofill.AutofillId(); return mAutofillId; }
    public void setAutofillId(android.view.autofill.AutofillId id) { mAutofillId = id; }
    public void announceForAccessibility(CharSequence t) {}
    public void sendAccessibilityEvent(int t) { if (lab$a11yDelegate != null) lab$a11yDelegate.sendAccessibilityEvent(this, t); else lab$sendA11y(t); }
    public void setScrollContainer(boolean s) {}
    private String lab$transitionName;
    public void setTransitionName(String n) { lab$transitionName = n; }
    // content handed to the view (paste, drop, keyboard images): the listener sees it first, then the view itself
    private String[] lab$receiveTypes; private OnReceiveContentListener lab$receive;
    public void setOnReceiveContentListener(String[] mimeTypes, OnReceiveContentListener l) { lab$receiveTypes = l == null ? null : mimeTypes; lab$receive = l; }
    public String[] getReceiveContentMimeTypes() { return lab$receiveTypes; }
    public ContentInfo performReceiveContent(ContentInfo p) {
        if (lab$receive != null) { ContentInfo r = lab$receive.onReceiveContent(this, p); return r == null ? null : onReceiveContent(r); }
        return onReceiveContent(p);
    }
    public ContentInfo onReceiveContent(ContentInfo p) { return p; }
    public String getTransitionName() { return lab$transitionName; }
    public void setDuplicateParentStateEnabled(boolean e) { lab$dupParentState = e; }
    public void setSaveFromParentEnabled(boolean e) {}
    private boolean lab$filterObscured; public void setFilterTouchesWhenObscured(boolean e) { lab$filterObscured = e; } public boolean getFilterTouchesWhenObscured() { return lab$filterObscured; }
    public void setLabelFor(int id) {}
    public void setNextFocusDownId(int id) {}
    public void setNextFocusUpId(int id) {}
    public void setNextFocusForwardId(int id) {}
    public View focusSearch(int direction) { return null; }
    public boolean onCheckIsTextEditor() { return false; }
    public boolean isInEditMode() { return false; }
    public boolean isHardwareAccelerated() { return true; }
    public boolean isLaidOut() { return !lab$layoutNeeded; }
    public boolean isInLayout() { return false; }
    public boolean isLayoutRequested() { return lab$layoutNeeded; }
    public boolean isAttachedToWindow() { return lab$attached; }
    private static final KeyEvent.DispatcherState lab$keyState = new KeyEvent.DispatcherState();
    /** the window's key tracker (long presses, Back from dialogs and search views) */
    public KeyEvent.DispatcherState getKeyDispatcherState() { return lab$keyState; }
    public boolean isOpaque() { return false; }
    public boolean isDirty() { return false; }
    public boolean hasOnClickListeners() { return mOnClick != null; }
    /** as Android: the window's controller, found through the activity behind the view's context */
    public WindowInsetsController getWindowInsetsController() {
        android.content.Context c = getContext();
        for (int i = 0; i < 10 && c instanceof android.content.ContextWrapper && !(c instanceof android.app.Activity); i++) c = ((android.content.ContextWrapper) c).getBaseContext();
        if (c instanceof android.app.Activity && ((android.app.Activity) c).getWindow() != null) return ((android.app.Activity) c).getWindow().getInsetsController();
        return lab$attached ? new WindowInsetsController.Lab() : null;
    }
    public IBinder getWindowToken() { return lab$attached ? IBinder.TOKEN : null; }
    public IBinder getApplicationWindowToken() { return getWindowToken(); }
    public Display getDisplay() { return new Display(); }
    public Handler getHandler() { return new Handler(android.os.Looper.getMainLooper()); }
    public int getWindowVisibility() { return lab$attached ? VISIBLE : GONE; }
    public void getWindowVisibleDisplayFrame(Rect r) { r.set(0, 0, Droid.be.screenWidth(), Droid.be.screenHeight()); }
    public ViewTreeObserver getViewTreeObserver() { return ViewTreeObserver.lab$get(this); }

    // ---- background ----
    public void setBackgroundColor(int color) { if (mBackground instanceof ColorDrawable) ((ColorDrawable) mBackground).setColor(color); else mBackground = new ColorDrawable(color); lab$pushBackground(); }
    public void setBackgroundResource(int resid) { setBackground(resid == 0 ? null : mContext.getResources().getDrawable(resid)); }
    // as Android: setBackground goes through setBackgroundDrawable, which does the work (widgets override either)
    public static View inflate(android.content.Context context, int resource, ViewGroup root) { return LayoutInflater.from(context).inflate(resource, root); }
    public void setBackground(Drawable d) { setBackgroundDrawable(d); }
    @Deprecated public void setBackgroundDrawable(Drawable d) {
        // the same drawable again is nothing new (Material's FloatingActionButton sets it on every measure: a layout
        // request here would relayout every frame); a new one needs layout only when its size can differ, like Android
        if (d == mBackground) return;
        Drawable old = mBackground;
        if (old != null && old.getCallback() == this) old.setCallback(null);
        mBackground = d; if (d != null) { d.setCallback(this); d.setState(getDrawableState()); }
        lab$pushBackground();
        if (old == null || d == null || old.getIntrinsicWidth() != d.getIntrinsicWidth() || old.getIntrinsicHeight() != d.getIntrinsicHeight()
            || old.getMinimumWidth() != d.getMinimumWidth() || old.getMinimumHeight() != d.getMinimumHeight()) requestLayout();
        else { if (getWidth() > 0) d.setBounds(0, 0, getWidth(), getHeight()); invalidate(); }
    }
    // ---- Drawable.Callback: drawables that change or animate (Material indicators, animated vectors) redraw their view ----
    private boolean lab$repushing;
    public void invalidateDrawable(Drawable who) {
        if (!verifyDrawable(who)) return;
        if (who == mBackground && !lab$repushing) { lab$repushing = true; try { lab$pushBackground(); } finally { lab$repushing = false; } }
        lab$inval();
    }
    public void scheduleDrawable(Drawable who, Runnable what, long when) { if (what != null) Droid.be.post(lab$wrap(what), Math.max(0, when - android.os.SystemClock.uptimeMillis())); }
    public void unscheduleDrawable(Drawable who, Runnable what) { if (what != null) lab$cancel(what); }
    public void unscheduleDrawable(Drawable who) {}
    protected boolean verifyDrawable(Drawable who) { return who != null && who == mBackground; }
    public Drawable getBackground() { return mBackground; }
    public void setBackgroundTintList(android.content.res.ColorStateList t) { if (mBackground != null && t != null) { mBackground.setTintList(t); lab$pushBackground(); } }
    public void setBackgroundTintMode(android.graphics.PorterDuff.Mode m) {}
    public android.content.res.ColorStateList getBackgroundTintList() { return null; }
    public android.graphics.PorterDuff.Mode getBackgroundTintMode() { return null; }
    private int mScrollIndicators;
    public void setScrollIndicators(int i) { mScrollIndicators = i; }
    public void setScrollIndicators(int i, int mask) { mScrollIndicators = (mScrollIndicators & ~mask) | (i & mask); }
    public int getScrollIndicators() { return mScrollIndicators; }

    // ---- clicks and touch ----
    public void setOnClickListener(OnClickListener l) { if (l != null) mClickable = true; mOnClick = l; lab$wireTouch(); }
    public void setOnLongClickListener(OnLongClickListener l) { if (l != null) mLongClickable = true; mOnLongClick = l; lab$wireTouch(); }
    public void setOnTouchListener(OnTouchListener l) { mOnTouch = l; lab$wireTouch(); }
    private static final WindowId sWindowId = new WindowId();
    public WindowId getWindowId() { return isAttachedToWindow() ? sWindowId : null; }
    public android.window.OnBackInvokedDispatcher findOnBackInvokedDispatcher() {
        android.content.Context c = getContext();
        for (int i = 0; i < 20 && c instanceof android.content.ContextWrapper && !(c instanceof android.app.Activity); i++) { android.content.Context b = ((android.content.ContextWrapper) c).getBaseContext(); if (b == c) break; c = b; }
        return c instanceof android.app.Activity ? ((android.app.Activity) c).getOnBackInvokedDispatcher() : null;
    }
    public boolean performClick() {
        if (mOnClick == null) return false;
        final View self = this;
        Droid.guard("onClick", new Runnable() { public void run() { mOnClick.onClick(self); } });
        return true;
    }
    public boolean callOnClick() { return performClick(); }
    public boolean performLongClick() {
        if (mOnLongClick == null) return false;
        final boolean[] r = new boolean[1]; final View self = this;
        Droid.guard("onLongClick", new Runnable() { public void run() { r[0] = mOnLongClick.onLongClick(self); } });
        return r[0];
    }
    public boolean performLongClick(float x, float y) { return performLongClick(); }
    public boolean dispatchTouchEvent(MotionEvent e) {
        if (mOnTouch != null && mEnabled && mOnTouch.onTouch(this, e)) return true;
        return onTouchEvent(e);
    }
    public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() == MotionEvent.ACTION_DOWN) setPressed(true);
        if (e.getAction() == MotionEvent.ACTION_UP || e.getAction() == MotionEvent.ACTION_CANCEL) setPressed(false);
        return mClickable;
    }
    public boolean onInterceptTouchEvent(MotionEvent e) { return false; }
    public boolean onKeyDown(int keyCode, KeyEvent e) { return false; }
    public boolean onKeyUp(int keyCode, KeyEvent e) { return false; }
    public boolean onKeyMultiple(int keyCode, int count, KeyEvent e) { return false; }
    public boolean onKeyLongPress(int keyCode, KeyEvent e) { return false; }
    public boolean onKeyPreIme(int keyCode, KeyEvent e) { return false; }
    public boolean onKeyShortcut(int keyCode, KeyEvent e) { return false; }
    public boolean dispatchKeyEventPreIme(KeyEvent e) { return onKeyPreIme(e.getKeyCode(), e); }
    public boolean dispatchKeyShortcutEvent(KeyEvent e) { return onKeyShortcut(e.getKeyCode(), e); }
    /** as Android: the view's key listener first, then its onKeyDown / onKeyUp */
    public boolean dispatchKeyEvent(KeyEvent e) {
        if (lab$onKey != null && isEnabled() && lab$onKey.onKey(this, e.getKeyCode(), e)) return true;
        return e.dispatch(this, getKeyDispatcherState(), this);
    }
    public void cancelLongPress() {}
    public void setTouchDelegate(TouchDelegate d) {}

    // ---- measure ----
    private boolean lab$measuredOnce;
    /** lab: inside this view's own onMeasure in the window's layout pass */
    private boolean lab$inMeasure;
    // as Android: a view whose specs are unchanged and that asked for no layout keeps its last measurement, so a pass
    // after one small change only re-measures the path from that view to the window (not the whole screen)
    private boolean lab$measureDirty = true, lab$layoutRequired = true, lab$laidOutOnce;
    private int lab$oldWSpec = Integer.MIN_VALUE, lab$oldHSpec = Integer.MIN_VALUE;
    /** lab: measured at least once (a window root that hasn't been is new) */
    public final boolean lab$wasMeasured() { return lab$measuredOnce; }
    public final void measure(int widthMeasureSpec, int heightMeasureSpec) {
        boolean fresh = !lab$measuredOnce;
        if (fresh) { lab$measuredOnce = true; Droid.freshMeasures++; }
        if (!lab$measureDirty && widthMeasureSpec == lab$oldWSpec && heightMeasureSpec == lab$oldHSpec) return;
        Droid.measures++;
        lab$resolveParams();
        lab$measureDirty = false;   // cleared first: a request made while measuring (by this view or a child) holds for the next pass
        lab$oldWSpec = widthMeasureSpec; lab$oldHSpec = heightMeasureSpec;
        lab$layoutRequired = true;
        boolean was = lab$inMeasure; lab$inMeasure = Droid.inLayoutPass > 0;
        try {
            if (Droid.perf) { long outer = Droid.perfEnter(), t0 = System.nanoTime(); onMeasure(widthMeasureSpec, heightMeasureSpec); Droid.perfExit(getClass(), 0, t0, outer); }
            else onMeasure(widthMeasureSpec, heightMeasureSpec);
        } finally { lab$inMeasure = was; }
        // a new view measures again in the pass's second round (see Droid.layoutNow), and so does the path above it
        if (fresh && Droid.measureTwice) for (View v = this; v != null && !(v.lab$measureDirty && v != this); v = v.mParent instanceof View ? (View) v.mParent : null) v.lab$measureDirty = true;
    }
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec), getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec));
    }
    protected final void setMeasuredDimension(int w, int h) { mMeasuredWidth = w; mMeasuredHeight = h; }
    public final int getMeasuredWidth() { return mMeasuredWidth & MEASURED_SIZE_MASK; }
    public final int getMeasuredHeight() { return mMeasuredHeight & MEASURED_SIZE_MASK; }
    public final int getMeasuredWidthAndState() { return mMeasuredWidth; }
    public final int getMeasuredHeightAndState() { return mMeasuredHeight; }
    public final int getMeasuredState() { return (mMeasuredWidth & MEASURED_STATE_MASK) | ((mMeasuredHeight >> MEASURED_HEIGHT_STATE_SHIFT) & (MEASURED_STATE_MASK >> MEASURED_HEIGHT_STATE_SHIFT)); }
    public static int combineMeasuredStates(int a, int b) { return a | b; }
    public static int getDefaultSize(int size, int spec) {
        int mode = MeasureSpec.getMode(spec), s = MeasureSpec.getSize(spec);
        return mode == MeasureSpec.UNSPECIFIED ? size : s;
    }
    public static int resolveSize(int size, int spec) { return resolveSizeAndState(size, spec, 0) & MEASURED_SIZE_MASK; }
    public static int resolveSizeAndState(int size, int spec, int childState) {
        int mode = MeasureSpec.getMode(spec), s = MeasureSpec.getSize(spec), r;
        if (mode == MeasureSpec.AT_MOST) r = s < size ? s | MEASURED_STATE_TOO_SMALL : size;
        else if (mode == MeasureSpec.EXACTLY) r = s;
        else r = size;
        return r | (childState & MEASURED_STATE_MASK);
    }
    protected int getSuggestedMinimumWidth() { return Math.max(mMinWidth, mBackground == null ? 0 : mBackground.getMinimumWidth()); }
    protected int getSuggestedMinimumHeight() { return Math.max(mMinHeight, mBackground == null ? 0 : mBackground.getMinimumHeight()); }
    public void setMinimumWidth(int w) { if (mMinWidth == w) return; mMinWidth = w; requestLayout(); }
    public void setMinimumHeight(int h) { if (mMinHeight == h) return; mMinHeight = h; requestLayout(); }
    public int getMinimumWidth() { return mMinWidth; }
    public int getMinimumHeight() { return mMinHeight; }
    public int getBaseline() { return -1; }

    // ---- layout ----
    public void layout(int l, int t, int r, int b) {
        int ol = mLeft, ot = mTop, or = mRight, ob = mBottom;
        // through setFrame, as Android: views that override it (a zoomable image refitting its picture) see each new frame
        boolean changed = setFrame(l, t, r, b);
        if (changed || lab$layoutRequired || lab$layoutNeeded) { lab$layoutRequired = false;
            if (Droid.perf) { long outer = Droid.perfEnter(), t0 = System.nanoTime(); onLayout(changed, l, t, r, b); Droid.perfExit(getClass(), 1, t0, outer); }
            else onLayout(changed, l, t, r, b); }
        lab$layoutNeeded = false; lab$laidOutOnce = true;
        if (changed && mLayoutListeners != null) for (OnLayoutChangeListener li : new ArrayList<OnLayoutChangeListener>(mLayoutListeners)) li.onLayoutChange(this, l, t, r, b, ol, ot, or, ob);
        if (changed && lab$native != null && "canvas".equals(lab$kind())) lab$native.invalidate();
    }
    /** as Android: set the view's frame, tell it its new size; true when the frame moved or changed size */
    protected boolean setFrame(int l, int t, int r, int b) {
        int ol = mLeft, ot = mTop, or = mRight, ob = mBottom;
        boolean changed = l != ol || t != ot || r != or || b != ob;
        mLeft = l; mTop = t; mRight = r; mBottom = b;
        lab$pushFrame();
        if (changed && (r - l != or - ol || b - t != ob - ot)) onSizeChanged(r - l, b - t, or - ol, ob - ot);
        return changed;
    }
    public void setLeftTopRightBottom(int l, int t, int r, int b) { setFrame(l, t, r, b); }
    public void getFocusedRect(Rect r) { getDrawingRect(r); }
    void lab$pushFrame() {
        int px = 0, py = 0;
        if (mParent instanceof ViewGroup) { ViewGroup p = (ViewGroup) mParent; px = -p.lab$childScrollX(); py = -p.lab$childScrollY(); }
        nv().setFrame(mLeft + Math.round(mTx) + px, mTop + Math.round(mTy) + py, mRight - mLeft, mBottom - mTop);
    }
    protected void onLayout(boolean changed, int l, int t, int r, int b) {}
    protected void onSizeChanged(int w, int h, int ow, int oh) {}
    public void requestLayout() {
        // as Android: a request made by a view while the window's pass is measuring it, or made on its way up through
        // such a view (a menu bar setting its items' padding in onMeasure), is absorbed by that pass. Without this a
        // view that sets the same two paddings in turn each measure laid the window out again every frame while idle.
        if (lab$inMeasure) { lab$layoutNeeded = true; return; }
        lab$layoutNeeded = true; lab$measureDirty = true;
        if (mParent != null) mParent.requestLayout(); else if (lab$attached || this == Droid.screen) Droid.requestLayout();
    }
    public void forceLayout() { lab$layoutNeeded = true; lab$measureDirty = true; }
    public void addOnLayoutChangeListener(OnLayoutChangeListener l) { if (mLayoutListeners == null) mLayoutListeners = new ArrayList<OnLayoutChangeListener>(); mLayoutListeners.add(l); }
    public void removeOnLayoutChangeListener(OnLayoutChangeListener l) { if (mLayoutListeners != null) mLayoutListeners.remove(l); }
    public final int getLeft() { return mLeft; }
    public final int getTop() { return mTop; }
    public final int getRight() { return mRight; }
    public final int getBottom() { return mBottom; }
    public final int getWidth() { return mRight - mLeft; }
    public final int getHeight() { return mBottom - mTop; }
    public void setLeft(int l) { mLeft = l; lab$pushFrame(); }
    public void setTop(int t) { mTop = t; lab$pushFrame(); }
    public void setRight(int r) { mRight = r; lab$pushFrame(); }
    public void setBottom(int b) { mBottom = b; lab$pushFrame(); }
    public void offsetTopAndBottom(int o) { mTop += o; mBottom += o; lab$pushFrame(); }
    public void offsetLeftAndRight(int o) { mLeft += o; mRight += o; lab$pushFrame(); }
    public float getX() { return mLeft + mTx; }
    public float getY() { return mTop + mTy; }
    public void setX(float x) { setTranslationX(x - mLeft); }
    public void setY(float y) { setTranslationY(y - mTop); }
    public float getZ() { return mElevation; }
    public void setZ(float z) {}
    public float getTranslationX() { return mTx; }
    public float getTranslationY() { return mTy; }
    public float getTranslationZ() { return 0; }
    public void setTranslationX(float x) { mTx = x; if (lab$native != null) lab$pushFrame(); }
    public void setTranslationY(float y) { mTy = y; if (lab$native != null) lab$pushFrame(); }
    public void setTranslationZ(float z) {}
    public float getAlpha() { return mAlpha; }
    public void setAlpha(float a) { mAlpha = a; if (lab$native != null) lab$native.setAlpha(a); }
    public float getScaleX() { return mScaleX; }
    public float getScaleY() { return mScaleY; }
    public void setScaleX(float s) { mScaleX = s; lab$pushTransform(); }
    public void setScaleY(float s) { mScaleY = s; lab$pushTransform(); }
    public float getRotation() { return mRotation; }
    public void setRotation(float r) { mRotation = r; lab$pushTransform(); }
    void lab$pushTransform() { if (lab$native != null) lab$native.setTransform(mScaleX, mScaleY, mRotation); }
    private float lab$rotX, lab$rotY;   // kept for code that reads them back; the screen shows no 3D tilt
    public void setRotationX(float r) { lab$rotX = r; }
    public void setRotationY(float r) { lab$rotY = r; }
    public float getRotationX() { return lab$rotX; }
    public float getRotationY() { return lab$rotY; }
    private final android.graphics.Matrix lab$matrix = new android.graphics.Matrix();
    /** the view's own transform (translation, scale, rotation about the pivot; the centre when no pivot was set) */
    public android.graphics.Matrix getMatrix() {
        float px = mPivotX, py = mPivotY; if (px == 0 && py == 0) { px = getWidth() / 2f; py = getHeight() / 2f; }
        lab$matrix.reset();
        if (mScaleX != 1 || mScaleY != 1) lab$matrix.postScale(mScaleX, mScaleY, px, py);
        if (mRotation != 0) { android.graphics.Matrix r = new android.graphics.Matrix(); r.setRotate(mRotation, px, py); lab$matrix.postConcat(r); }
        if (mTx != 0 || mTy != 0) lab$matrix.postTranslate(mTx, mTy);
        return lab$matrix;
    }
    public boolean hasIdentityMatrix() { return getMatrix().isIdentity(); }
    public float getPivotX() { return mPivotX; }
    public float getPivotY() { return mPivotY; }
    public void setPivotX(float p) { mPivotX = p; }
    public void setPivotY(float p) { mPivotY = p; }
    public float getElevation() { return mElevation; }
    public void setElevation(float e) { mElevation = e; }
    public void setCameraDistance(float d) { lab$cameraDistance = d; }
    public void getLocationOnScreen(int[] out) { getLocationInWindow(out); }
    public void getLocationInWindow(int[] out) {
        int x = 0, y = 0; View v = this;
        while (v != null) { x += v.mLeft + v.mTx; y += v.mTop + v.mTy; ViewParent p = v.mParent; v = p instanceof View ? (View) p : null; if (v != null) { x -= v.mScrollX; y -= v.mScrollY; } }
        out[0] = x; out[1] = y;
    }
    public boolean getGlobalVisibleRect(Rect r) { int[] l = new int[2]; getLocationInWindow(l); r.set(l[0], l[1], l[0] + getWidth(), l[1] + getHeight()); return isShown(); }
    public final boolean getLocalVisibleRect(Rect r) { r.set(0, 0, getWidth(), getHeight()); return isShown(); }
    public void getHitRect(Rect r) { r.set(mLeft, mTop, mRight, mBottom); }
    public void getDrawingRect(Rect r) { r.set(mScrollX, mScrollY, mScrollX + getWidth(), mScrollY + getHeight()); }

    // ---- scrolling (ScrollView overrides) ----
    public void scrollTo(int x, int y) { int ox = mScrollX, oy = mScrollY; mScrollX = x; mScrollY = y; if (ox != x || oy != y) lab$scrolled(ox, oy); }
    void lab$scrolled(final int ox, final int oy) {
        final View self = this;
        Droid.guard("onScrollChanged", new Runnable() { public void run() { onScrollChanged(mScrollX, mScrollY, ox, oy); if (mScrollListener != null) mScrollListener.onScrollChange(self, mScrollX, mScrollY, ox, oy); } });
    }
    /** the user scrolled the native scroll view: record it without pushing it back */
    public void lab$nativeScrolled(int x, int y) { int ox = mScrollX, oy = mScrollY; if (ox == x && oy == y) return; mScrollX = x; mScrollY = y; lab$scrolled(ox, oy); }
    public void scrollBy(int x, int y) { scrollTo(mScrollX + x, mScrollY + y); }
    public final int getScrollX() { return mScrollX; }
    public final int getScrollY() { return mScrollY; }
    public void setScrollX(int x) { scrollTo(x, mScrollY); }
    public void setScrollY(int y) { scrollTo(mScrollX, y); }
    protected void onScrollChanged(int l, int t, int ol, int ot) {}
    public boolean canScrollVertically(int d) { return false; }
    public boolean canScrollHorizontally(int d) { return false; }
    public void computeScroll() {}
    protected int computeVerticalScrollRange() { return getHeight(); }
    protected int computeVerticalScrollOffset() { return mScrollY; }
    protected int computeVerticalScrollExtent() { return getHeight(); }
    protected int computeHorizontalScrollRange() { return getWidth(); }
    protected int computeHorizontalScrollOffset() { return mScrollX; }
    protected int computeHorizontalScrollExtent() { return getWidth(); }
    protected boolean awakenScrollBars() { return false; }

    // ---- drawing ----
    public void invalidate() { lab$inval(); }
    /** the work of invalidate, without calling an app's override of it (Android's invalidate(Rect) and invalidateDrawable don't) */
    final void lab$inval() {
        if (lab$native != null) lab$native.invalidate();
        if (lab$scrolls()) lab.droid.Frames.scroll(this);   // Android's next draw pass calls computeScroll: Scroller-driven views move on
        if (lab$drawLays()) lab.droid.Frames.predraw(this);
    }
    /** Compose's root view measures and places its content when it draws (dispatchDraw), and its content asks for that
     *  with invalidate(), not requestLayout(). Android draws in the same frame as the invalidate, before the next posted
     *  message, so code posted from a composition (a LaunchedEffect) finds content inside a Scaffold or a lazy list,
     *  laid out lazily, already composed (a NavHost's graph). Here drawing comes later, so that step runs at the frame. */
    private static final Map<Class<?>, Boolean> DRAW_LAYS = new HashMap<Class<?>, Boolean>();
    private Boolean lab$drawLays;
    final boolean lab$drawLays() {
        Boolean b = lab$drawLays;
        if (b == null) {
            Class<?> c = getClass();
            synchronized (DRAW_LAYS) {
                b = DRAW_LAYS.get(c);
                if (b == null) { b = Boolean.FALSE; for (Class<?> k = c; k != null && k != View.class; k = k.getSuperclass()) if (k.getName().endsWith("AndroidComposeView")) { b = Boolean.TRUE; break; } DRAW_LAYS.put(c, b); }
            }
            lab$drawLays = b;
        }
        return b;
    }
    /** the measure-and-place part of this view's draw (see lab$drawLays) */
    public final void lab$predraw() { if (lab$attached && getWidth() > 0) onLayout(false, getLeft(), getTop(), getRight(), getBottom()); }
    private static final Map<Class<?>, Boolean> SCROLLS = new HashMap<Class<?>, Boolean>();
    private Boolean lab$scrolls;
    final boolean lab$scrolls() { Boolean b = lab$scrolls; if (b == null) lab$scrolls = b = overrides(SCROLLS, getClass(), "computeScroll", null); return b; }
    public void invalidate(int l, int t, int r, int b) { lab$inval(); }
    public void invalidate(Rect r) { lab$inval(); }
    public void postInvalidate() { post(new Runnable() { public void run() { invalidate(); } }); }
    public void postInvalidateDelayed(long d) { postDelayed(new Runnable() { public void run() { invalidate(); } }, d); }
    public void postInvalidateOnAnimation() { lab.droid.Frames.post(lab$invalidate); }
    private final Runnable lab$invalidate = new Runnable() { public void run() { invalidate(); } };
    public void postOnAnimation(Runnable r) { lab.droid.Frames.post(lab$wrap(r)); }
    public void postOnAnimationDelayed(Runnable r, long d) { if (d <= 0) { postOnAnimation(r); return; } final Runnable w = lab$wrap(r); Droid.be.post(new Runnable() { public void run() { lab.droid.Frames.post(w); } }, d); }
    protected void onDraw(Canvas canvas) {}
    protected void dispatchDraw(Canvas canvas) {}
    public void draw(Canvas canvas) { onDraw(canvas); dispatchDraw(canvas); onDrawForeground(canvas); if (lab$overlay != null) lab$overlay.lab$draw(canvas); }
    ViewOverlay lab$overlay;
    public ViewOverlay getOverlay() { if (lab$overlay == null) lab$overlay = new ViewOverlay(this); return lab$overlay; }
    public void onDrawForeground(Canvas canvas) {}
    /** the native side calls this when the background is a drawable it can't show by itself (lab$bg() null): the drawable paints itself */
    public void lab$drawBackground(NCanvas nc) {
        final Drawable b = mBackground;
        if (b == null || !lab$laidOutOnce || getWidth() <= 0 || getHeight() <= 0) return;
        final Canvas c = new Canvas(nc, getWidth(), getHeight());
        android.graphics.Rect r = b.getBounds();
        if (r.left != 0 || r.top != 0 || r.right != getWidth() || r.bottom != getHeight()) b.setBounds(0, 0, getWidth(), getHeight());
        Droid.guard("background", new Runnable() { public void run() { b.draw(c); } });
    }
    /** the native side calls this for "canvas" views */
    public void lab$drawNative(NCanvas nc) {
        if (!lab$laidOutOnce) return;   // as Android: no onDraw before the view's first layout (onSizeChanged sets up what it draws)
        final Canvas c = new Canvas(nc, getWidth(), getHeight());
        Droid.guard("onDraw", new Runnable() { public void run() { draw(c); } });
    }
    protected void onAttachedToWindow() {}
    protected void onDetachedFromWindow() {}
    protected void onFinishInflate() {}
    public void onWindowFocusChanged(boolean f) {}
    protected void onWindowVisibilityChanged(int v) {}
    public void onScreenStateChanged(int s) {}
    protected void onConfigurationChanged(android.content.res.Configuration c) {}
    protected android.os.Parcelable onSaveInstanceState() { return AbsSavedState.EMPTY_STATE; }   // as Android: never null, so subclasses can wrap it
    protected void onRestoreInstanceState(android.os.Parcelable s) {}
    /** each view with an id saves its state under that id, as Android's dispatchSaveInstanceState does */
    public void saveHierarchyState(android.util.SparseArray<android.os.Parcelable> c) { dispatchSaveInstanceState(c); }
    public void restoreHierarchyState(android.util.SparseArray<android.os.Parcelable> c) { dispatchRestoreInstanceState(c); }
    protected void dispatchSaveInstanceState(android.util.SparseArray<android.os.Parcelable> c) {
        if (getId() != NO_ID && isSaveEnabled()) { android.os.Parcelable st = onSaveInstanceState(); if (st != null) c.put(getId(), st); }
        if (this instanceof ViewGroup) { ViewGroup g = (ViewGroup) this; for (int i = 0; i < g.getChildCount(); i++) g.getChildAt(i).dispatchSaveInstanceState(c); }
    }
    protected void dispatchRestoreInstanceState(android.util.SparseArray<android.os.Parcelable> c) {
        if (getId() != NO_ID) { android.os.Parcelable st = c.get(getId()); if (st != null) onRestoreInstanceState(st); }
        if (this instanceof ViewGroup) { ViewGroup g = (ViewGroup) this; for (int i = 0; i < g.getChildCount(); i++) g.getChildAt(i).dispatchRestoreInstanceState(c); }
    }
    public void addOnAttachStateChangeListener(OnAttachStateChangeListener l) { if (mAttachListeners == null) mAttachListeners = new ArrayList<OnAttachStateChangeListener>(); mAttachListeners.add(l); }
    public void removeOnAttachStateChangeListener(OnAttachStateChangeListener l) { if (mAttachListeners != null) mAttachListeners.remove(l); }
    void lab$attach(boolean a) {
        if (a == lab$attached) return;
        if (a) lab$attached = true;
        if (a) { ViewTreeObserver.lab$join(this); onAttachedToWindow(); if (mAttachListeners != null) for (OnAttachStateChangeListener l : new ArrayList<OnAttachStateChangeListener>(mAttachListeners)) l.onViewAttachedToWindow(this);
            onWindowVisibilityChanged(VISIBLE); onVisibilityChanged(this, mVisibility); }   // as Android's dispatchAttachedToWindow
        else {   // as Android, still attached while its detach callbacks run (Compose's AndroidView checks)
            if (lab$detaching) return;
            lab$detaching = true;
            try { if (lab$focused) lab$loseFocus(); onWindowVisibilityChanged(GONE); onDetachedFromWindow(); if (mAttachListeners != null) for (OnAttachStateChangeListener l : new ArrayList<OnAttachStateChangeListener>(mAttachListeners)) l.onViewDetachedFromWindow(this); }
            finally { lab$attached = false; lab$detaching = false; }
        }
    }
    private boolean lab$detaching;
    public void lab$finishInflate() { onFinishInflate(); }

    // ---- posting ----
    public boolean post(final Runnable r) { Droid.be.post(lab$wrap(r), 0); return true; }
    public boolean postDelayed(Runnable r, long delayMs) { Droid.be.post(lab$wrap(r), delayMs); return true; }
    private static final Map<Runnable, Runnable> lab$posted = new WeakHashMap<Runnable, Runnable>();
    static Runnable lab$wrap(final Runnable r) {
        Runnable w = new Runnable() { public void run() { synchronized (lab$posted) { if (lab$posted.get(r) != this) return; lab$posted.remove(r); } Droid.guard("posted", r); } };
        synchronized (lab$posted) { lab$posted.put(r, w); }
        return w;
    }
    public boolean removeCallbacks(Runnable r) { synchronized (lab$posted) { lab$posted.remove(r); } return true; }
    static void lab$cancel(Runnable r) { synchronized (lab$posted) { lab$posted.remove(r); } }

    public ViewPropertyAnimator animate() { return new ViewPropertyAnimator(this); }
    private android.view.animation.Animation lab$anim;
    public void clearAnimation() { android.view.animation.Animation a = lab$anim; lab$anim = null; if (a != null) a.lab$cancel(this); }
    public void startAnimation(android.view.animation.Animation a) { clearAnimation(); if (a == null) return; lab$anim = a; onAnimationStart(); a.lab$run(this); }
    public void setAnimation(android.view.animation.Animation a) { lab$anim = a; }
    public android.view.animation.Animation getAnimation() { return lab$anim; }
    protected void onAnimationStart() {}
    protected void onAnimationEnd() {}
    /** a view animation finished by itself: Android then calls the view's onAnimationEnd (after the listener) */
    public void lab$animationEnded(android.view.animation.Animation a) {
        if (lab$anim != a) return;
        if (!a.getFillAfter()) lab$anim = null;
        Droid.guard("onAnimationEnd", new Runnable() { public void run() { onAnimationEnd(); } });
    }
    public boolean startDragAndDrop(android.content.ClipData d, DragShadowBuilder b, Object local, int flags) { return false; }
    public static class DragShadowBuilder { public DragShadowBuilder(View v) {} public DragShadowBuilder() {} }
    public static class AccessibilityDelegate {
        public AccessibilityDelegate() {}
        public void sendAccessibilityEvent(View host, int eventType) { host.lab$sendA11y(eventType); }
        public boolean performAccessibilityAction(View host, int action, android.os.Bundle args) { return host.lab$performA11y(action, args); }
        public void sendAccessibilityEventUnchecked(View host, android.view.accessibility.AccessibilityEvent e) { host.lab$sendA11yUnchecked(e); }
        public boolean dispatchPopulateAccessibilityEvent(View host, android.view.accessibility.AccessibilityEvent e) { return host.lab$dispatchPopulateA11y(e); }
        public void onPopulateAccessibilityEvent(View host, android.view.accessibility.AccessibilityEvent e) { host.lab$onPopulateA11y(e); }
        public void onInitializeAccessibilityEvent(View host, android.view.accessibility.AccessibilityEvent e) { host.lab$onInitA11yEvent(e); }
        public void onInitializeAccessibilityNodeInfo(View host, android.view.accessibility.AccessibilityNodeInfo info) { host.lab$onInitA11yNode(info); }
        public void addExtraDataToAccessibilityNodeInfo(View host, android.view.accessibility.AccessibilityNodeInfo info, String key, android.os.Bundle args) {}
        public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, android.view.accessibility.AccessibilityEvent e) { return true; }
        public android.view.accessibility.AccessibilityNodeProvider getAccessibilityNodeProvider(View host) { return null; }
    }
    // Accessibility: the node and event plumbing apps and AndroidX drive. Nothing on the iPhone reads it yet, but
    // performAccessibilityAction runs the real click, long click, focus and selection, as Android does.
    public static final int ACCESSIBILITY_LIVE_REGION_NONE = 0, ACCESSIBILITY_LIVE_REGION_POLITE = 1, ACCESSIBILITY_LIVE_REGION_ASSERTIVE = 2;
    public static final int ACCESSIBILITY_DATA_SENSITIVE_AUTO = 0, ACCESSIBILITY_DATA_SENSITIVE_YES = 1, ACCESSIBILITY_DATA_SENSITIVE_NO = 2;
    private int lab$liveRegion, lab$a11yTraversalBefore = -1, lab$a11yTraversalAfter = -1, lab$labelFor = -1, lab$dataSensitive;
    private boolean lab$heading, lab$srFocusable;
    private CharSequence lab$paneTitle, lab$stateDescription;
    public void setAccessibilityLiveRegion(int m) { lab$liveRegion = m; } public int getAccessibilityLiveRegion() { return lab$liveRegion; }
    public void setAccessibilityHeading(boolean b) { lab$heading = b; } public boolean isAccessibilityHeading() { return lab$heading; }
    public void setScreenReaderFocusable(boolean b) { lab$srFocusable = b; } public boolean isScreenReaderFocusable() { return lab$srFocusable; }
    public void setAccessibilityPaneTitle(CharSequence t) { lab$paneTitle = t; } public CharSequence getAccessibilityPaneTitle() { return lab$paneTitle; }
    public void setStateDescription(CharSequence t) { lab$stateDescription = t; } public CharSequence getStateDescription() { return lab$stateDescription; }
    public void setAccessibilityTraversalBefore(int id) { lab$a11yTraversalBefore = id; } public int getAccessibilityTraversalBefore() { return lab$a11yTraversalBefore; }
    public void setAccessibilityTraversalAfter(int id) { lab$a11yTraversalAfter = id; } public int getAccessibilityTraversalAfter() { return lab$a11yTraversalAfter; }
    public int getLabelFor() { return lab$labelFor; }
    public void setAccessibilityDataSensitive(int m) { lab$dataSensitive = m; } public int getAccessibilityDataSensitive() { return lab$dataSensitive; } public boolean isAccessibilityDataSensitive() { return lab$dataSensitive == ACCESSIBILITY_DATA_SENSITIVE_YES; }
    public boolean isImportantForAccessibility() { return lab$a11y != IMPORTANT_FOR_ACCESSIBILITY_NO && lab$a11y != IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS; }
    public boolean isAccessibilityFocused() { return false; }
    public void setAccessibilitySelection(int start, int end) {}
    public boolean hasExplicitFocusable() { return isFocusable(); }
    public android.view.accessibility.AccessibilityNodeProvider getAccessibilityNodeProvider() { return lab$a11yDelegate != null ? lab$a11yDelegate.getAccessibilityNodeProvider(this) : null; }
    public android.view.accessibility.AccessibilityNodeInfo createAccessibilityNodeInfo() {
        android.view.accessibility.AccessibilityNodeProvider p = getAccessibilityNodeProvider();
        if (p != null) { android.view.accessibility.AccessibilityNodeInfo i = p.createAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeProvider.HOST_VIEW_ID); if (i != null) return i; }
        android.view.accessibility.AccessibilityNodeInfo info = android.view.accessibility.AccessibilityNodeInfo.obtain(this);
        onInitializeAccessibilityNodeInfo(info);
        return info;
    }
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo info) { if (lab$a11yDelegate != null) lab$a11yDelegate.onInitializeAccessibilityNodeInfo(this, info); else lab$onInitA11yNode(info); }
    void lab$onInitA11yNode(android.view.accessibility.AccessibilityNodeInfo info) {
        android.graphics.Rect r = new android.graphics.Rect(getLeft(), getTop(), getRight(), getBottom()); info.setBoundsInParent(r);
        int[] at = new int[2]; getLocationOnScreen(at); info.setBoundsInScreen(new android.graphics.Rect(at[0], at[1], at[0] + getWidth(), at[1] + getHeight()));
        if (getContext() != null) info.setPackageName(getContext().getPackageName());
        if (getParent() instanceof View) info.setParent((View) getParent());
        info.setClassName(getAccessibilityClassName()); info.setContentDescription(getContentDescription());
        info.setEnabled(isEnabled()); info.setClickable(isClickable()); info.setLongClickable(isLongClickable());
        info.setFocusable(isFocusable()); info.setFocused(isFocused()); info.setSelected(isSelected()); info.setVisibleToUser(isShown());
        info.setImportantForAccessibility(isImportantForAccessibility()); info.setLiveRegion(lab$liveRegion); info.setHeading(lab$heading);
        info.setScreenReaderFocusable(lab$srFocusable); info.setPaneTitle(lab$paneTitle); info.setStateDescription(lab$stateDescription); info.setTooltipText(lab$tooltip);
        if (isFocusable()) info.addAction(isFocused() ? android.view.accessibility.AccessibilityNodeInfo.ACTION_CLEAR_FOCUS : android.view.accessibility.AccessibilityNodeInfo.ACTION_FOCUS);
        info.addAction(isSelected() ? android.view.accessibility.AccessibilityNodeInfo.ACTION_CLEAR_SELECTION : android.view.accessibility.AccessibilityNodeInfo.ACTION_SELECT);
        if (isClickable() && isEnabled()) info.addAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_CLICK);
        if (isLongClickable() && isEnabled()) info.addAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_LONG_CLICK);
        if (this instanceof ViewGroup) { ViewGroup g = (ViewGroup) this; for (int i = 0; i < g.getChildCount(); i++) info.addChild(g.getChildAt(i)); }
    }
    public void addExtraDataToAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo info, String key, android.os.Bundle args) {}
    public boolean performAccessibilityAction(int action, android.os.Bundle args) { return lab$a11yDelegate != null ? lab$a11yDelegate.performAccessibilityAction(this, action, args) : lab$performA11y(action, args); }
    boolean lab$performA11y(int action, android.os.Bundle args) {
        switch (action) {
            case android.view.accessibility.AccessibilityNodeInfo.ACTION_CLICK: if (isClickable() && isEnabled()) { performClick(); return true; } return false;
            case android.view.accessibility.AccessibilityNodeInfo.ACTION_LONG_CLICK: if (isLongClickable() && isEnabled()) { performLongClick(); return true; } return false;
            case android.view.accessibility.AccessibilityNodeInfo.ACTION_FOCUS: return requestFocus();
            case android.view.accessibility.AccessibilityNodeInfo.ACTION_CLEAR_FOCUS: if (isFocused()) { clearFocus(); return true; } return false;
            case android.view.accessibility.AccessibilityNodeInfo.ACTION_SELECT: if (!isSelected()) { setSelected(true); return true; } return false;
            case android.view.accessibility.AccessibilityNodeInfo.ACTION_CLEAR_SELECTION: if (isSelected()) { setSelected(false); return true; } return false;
            default: return false;
        }
    }
    public void sendAccessibilityEventUnchecked(android.view.accessibility.AccessibilityEvent e) { if (lab$a11yDelegate != null) lab$a11yDelegate.sendAccessibilityEventUnchecked(this, e); else lab$sendA11yUnchecked(e); }
    void lab$sendA11y(int type) {}
    void lab$sendA11yUnchecked(android.view.accessibility.AccessibilityEvent e) {}
    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent e) { return lab$a11yDelegate != null ? lab$a11yDelegate.dispatchPopulateAccessibilityEvent(this, e) : lab$dispatchPopulateA11y(e); }
    boolean lab$dispatchPopulateA11y(android.view.accessibility.AccessibilityEvent e) { onPopulateAccessibilityEvent(e); return false; }
    public void onPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent e) { if (lab$a11yDelegate != null) lab$a11yDelegate.onPopulateAccessibilityEvent(this, e); else lab$onPopulateA11y(e); }
    void lab$onPopulateA11y(android.view.accessibility.AccessibilityEvent e) {}
    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent e) { if (lab$a11yDelegate != null) lab$a11yDelegate.onInitializeAccessibilityEvent(this, e); else lab$onInitA11yEvent(e); }
    void lab$onInitA11yEvent(android.view.accessibility.AccessibilityEvent e) { e.setSource(this); e.setClassName(getAccessibilityClassName()); e.setEnabled(isEnabled()); e.setContentDescription(getContentDescription()); if (getContext() != null) e.setPackageName(getContext().getPackageName()); }
    public void addChildrenForAccessibility(java.util.ArrayList<View> out) { if (this instanceof ViewGroup) { ViewGroup g = (ViewGroup) this; for (int i = 0; i < g.getChildCount(); i++) out.add(g.getChildAt(i)); } }
    public static class BaseSavedState extends android.view.AbsSavedState {
        public BaseSavedState(android.os.Parcelable superState) { super(superState); }
        public BaseSavedState(android.os.Parcel source) { super(source); }
    }
    public CharSequence getAccessibilityClassName() { return getClass().getName(); }
    // attribute-inspector bookkeeping (debug tooling only) and small helpers apps and AndroidX call
    public void saveAttributeDataForStyleable(android.content.Context c, int[] styleable, android.util.AttributeSet attrs, android.content.res.TypedArray t, int defStyleAttr, int defStyleRes) {}
    public static final int FOCUSABLES_ALL = 0, FOCUSABLES_TOUCH_MODE = 1;
    public boolean isInTouchMode() { return true; }
    public void addFocusables(java.util.ArrayList<View> views, int direction) { addFocusables(views, direction, isInTouchMode() ? FOCUSABLES_TOUCH_MODE : FOCUSABLES_ALL); }
    public void addFocusables(java.util.ArrayList<View> views, int direction, int mode) {
        if (getVisibility() == VISIBLE && isFocusable() && isEnabled() && (mode != FOCUSABLES_TOUCH_MODE || isFocusableInTouchMode())) views.add(this);
    }
    public java.util.ArrayList<View> getFocusables(int direction) { java.util.ArrayList<View> r = new java.util.ArrayList<View>(); addFocusables(r, direction); return r; }
    public boolean hasFocusable() { return getVisibility() == VISIBLE && isFocusable(); }
    public void cancelPendingInputEvents() {}
    public void bringToFront() { ViewParent p = getParent(); if (p instanceof ViewGroup) ((ViewGroup) p).bringChildToFront(this); }
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo info) { return null; }

    // ---- what Compose and newer AndroidX ask of a view ----
    private static long lab$nextDrawingId = 1;
    private long lab$drawingId;
    private boolean lab$forceDarkAllowed = true;
    private int lab$importantForContentCapture;
    private android.view.translation.ViewTranslationCallback lab$translationCallback;
    public long getUniqueDrawingId() { if (lab$drawingId == 0) lab$drawingId = lab$nextDrawingId++; return lab$drawingId; }
    public boolean hasWindowFocus() { return lab$attached; }
    public void setForceDarkAllowed(boolean a) { lab$forceDarkAllowed = a; }
    public boolean isForceDarkAllowed() { return lab$forceDarkAllowed; }
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_AUTO = 0, IMPORTANT_FOR_CONTENT_CAPTURE_YES = 1, IMPORTANT_FOR_CONTENT_CAPTURE_NO = 2,
            IMPORTANT_FOR_CONTENT_CAPTURE_YES_EXCLUDE_DESCENDANTS = 4, IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS = 8;
    public void setImportantForContentCapture(int m) { lab$importantForContentCapture = m; }
    public int getImportantForContentCapture() { return lab$importantForContentCapture; }
    public boolean isImportantForContentCapture() { return false; }
    public android.view.contentcapture.ContentCaptureSession getContentCaptureSession() { return null; }
    public void setContentCaptureSession(android.view.contentcapture.ContentCaptureSession s) {}
    public void setViewTranslationCallback(android.view.translation.ViewTranslationCallback cb) { lab$translationCallback = cb; }
    public void clearViewTranslationCallback() { lab$translationCallback = null; }
    /** maps this view's coordinates to the window's: the parents' transforms first, then this view's offset and own transform */
    public void transformMatrixToGlobal(android.graphics.Matrix m) {
        if (mParent instanceof View) { View p = (View) mParent; p.transformMatrixToGlobal(m); m.preTranslate(-p.mScrollX, -p.mScrollY); }
        m.preTranslate(mLeft, mTop);
        if (mScaleX != 1 || mScaleY != 1 || mRotation != 0 || mTx != 0 || mTy != 0) m.preConcat(getMatrix());
    }
    public void transformMatrixToLocal(android.graphics.Matrix m) {
        android.graphics.Matrix g = new android.graphics.Matrix(); transformMatrixToGlobal(g);
        android.graphics.Matrix inv = new android.graphics.Matrix(); if (g.invert(inv)) m.postConcat(inv);
    }

    // ---- hover, pointer icons, nested-scroll and duplicate-state flags, unhandled keys ----
    private boolean lab$hovered, lab$nestedScrolling, lab$dupParentState;
    private android.view.PointerIcon lab$pointerIcon;
    private java.util.ArrayList<OnUnhandledKeyEventListener> lab$unhandledKey;
    public interface OnUnhandledKeyEventListener { boolean onUnhandledKeyEvent(View v, KeyEvent event); }
    public boolean isHovered() { return lab$hovered; }
    public void setHovered(boolean h) { if (h != lab$hovered) { lab$hovered = h; refreshDrawableState(); onHoverChanged(h); } }
    public void onHoverChanged(boolean h) {}
    public final boolean isShowingLayoutBounds() { return false; }
    public void setPointerIcon(android.view.PointerIcon p) { lab$pointerIcon = p; }
    public android.view.PointerIcon getPointerIcon() { return lab$pointerIcon; }
    public android.view.PointerIcon onResolvePointerIcon(MotionEvent e, int pointerIndex) { return lab$pointerIcon; }
    public boolean isNestedScrollingEnabled() { return lab$nestedScrolling; }
    public boolean isDuplicateParentStateEnabled() { return lab$dupParentState; }
    public void addOnUnhandledKeyEventListener(OnUnhandledKeyEventListener l) { if (lab$unhandledKey == null) lab$unhandledKey = new java.util.ArrayList<OnUnhandledKeyEventListener>(); lab$unhandledKey.add(l); }
    public void removeOnUnhandledKeyEventListener(OnUnhandledKeyEventListener l) { if (lab$unhandledKey != null) lab$unhandledKey.remove(l); }
}
