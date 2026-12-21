package android.widget;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import java.util.*;

/**
 * A layout and the changes to make to it, as a home screen widget (or a custom notification) describes itself. On
 * iPhone, lab.droid.Widgets applies them to real views off screen and turns the result into the picture an iPhone
 * widget shows; the views' click intents become the places where the widget opens the app.
 */
public class RemoteViews implements android.os.Parcelable, Cloneable {
    public static final android.os.Parcelable.Creator<RemoteViews> CREATOR = new android.os.Parcel.lab$Ref<RemoteViews>(RemoteViews.class);
    public static final String EXTRA_SHARED_ELEMENT_BOUNDS = "android.widget.extra.SHARED_ELEMENT_BOUNDS", EXTRA_CHECKED = "android.widget.extra.CHECKED";
    public static final int MARGIN_LEFT = 0, MARGIN_TOP = 1, MARGIN_RIGHT = 2, MARGIN_BOTTOM = 3, MARGIN_START = 4, MARGIN_END = 5;

    public interface OnClickHandler {}
    public static class RemoteResponse {
        PendingIntent pi; Intent fill;
        public static RemoteResponse fromPendingIntent(PendingIntent p) { RemoteResponse r = new RemoteResponse(); r.pi = p; return r; }
        public static RemoteResponse fromFillInIntent(Intent i) { RemoteResponse r = new RemoteResponse(); r.fill = i; return r; }
        public RemoteResponse addSharedElement(int viewId, String name) { return this; }
    }
    public static final class RemoteCollectionItems implements android.os.Parcelable {
        final List<Long> ids; final List<RemoteViews> views; final boolean stable; final int types;
        RemoteCollectionItems(List<Long> i, List<RemoteViews> v, boolean s, int t) { ids = i; views = v; stable = s; types = t; }
        public int getItemCount() { return views.size(); }
        public long getItemId(int p) { return ids.get(p); }
        public RemoteViews getItemView(int p) { return views.get(p); }
        public boolean hasStableIds() { return stable; }
        public int getViewTypeCount() { return types; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int f) {}
        public static final class Builder {
            final List<Long> ids = new ArrayList<Long>(); final List<RemoteViews> views = new ArrayList<RemoteViews>(); boolean stable; int types = 1;
            public Builder addItem(long id, RemoteViews v) { ids.add(id); views.add(v); return this; }
            public Builder setHasStableIds(boolean b) { stable = b; return this; }
            public Builder setViewTypeCount(int n) { types = n; return this; }
            public RemoteCollectionItems build() { return new RemoteCollectionItems(ids, views, stable, types); }
        }
    }
    public static class ActionException extends RuntimeException { public ActionException(String m) { super(m); } public ActionException(Exception e) { super(e); } }

    /** one change to a view of the layout */
    public interface lab$Action { void apply(View root, Context c); }

    private final String mPkg; private final int mLayout;
    final ArrayList<lab$Action> mActions = new ArrayList<lab$Action>();
    private RemoteViews mLandscape, mPortrait; private Map<android.util.SizeF, RemoteViews> mSized;
    private int mViewId = View.NO_ID;

    public RemoteViews(String packageName, int layoutId) { mPkg = packageName; mLayout = layoutId; }
    public RemoteViews(String packageName, int layoutId, int viewId) { this(packageName, layoutId); mViewId = viewId; }
    public RemoteViews(RemoteViews landscape, RemoteViews portrait) { mPkg = portrait.mPkg; mLayout = portrait.mLayout; mLandscape = landscape; mPortrait = portrait; }
    public RemoteViews(Map<android.util.SizeF, RemoteViews> sized) {
        RemoteViews first = sized.values().iterator().next(); mPkg = first.mPkg; mLayout = first.mLayout; mSized = new LinkedHashMap<android.util.SizeF, RemoteViews>(sized);
    }
    public RemoteViews(RemoteViews src) { mPkg = src.mPkg; mLayout = src.mLayout; mActions.addAll(src.mActions); mLandscape = src.mLandscape; mPortrait = src.mPortrait; mSized = src.mSized; mViewId = src.mViewId; }
    public RemoteViews(android.os.Parcel p) { this("", 0); }
    @Override public RemoteViews clone() { return new RemoteViews(this); }
    public String getPackage() { return mPkg; }
    public int getLayoutId() { return mLayout; }
    public int getViewId() { return mViewId; }
    public void setViewId(int id) { mViewId = id; }
    public boolean onLoadClass(Class c) { return true; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public void mergeRemoteViews(RemoteViews v) { if (v != null) mActions.addAll(v.mActions); }

    /** the variant for a widget of this size (dp), as the launcher picks one */
    public RemoteViews lab$forSize(float wDp, float hDp) {
        if (mSized != null) {
            RemoteViews best = null; float bestArea = -1;
            for (Map.Entry<android.util.SizeF, RemoteViews> e : mSized.entrySet()) {
                android.util.SizeF s = e.getKey();
                if (s.getWidth() <= wDp + 0.5f && s.getHeight() <= hDp + 0.5f && s.getWidth() * s.getHeight() > bestArea) { best = e.getValue(); bestArea = s.getWidth() * s.getHeight(); }
            }
            if (best == null) { float small = Float.MAX_VALUE; for (Map.Entry<android.util.SizeF, RemoteViews> e : mSized.entrySet()) { float a = e.getKey().getWidth() * e.getKey().getHeight(); if (a < small) { small = a; best = e.getValue(); } } }
            return best.lab$forSize(wDp, hDp);
        }
        if (mPortrait != null) return (wDp > hDp && mLandscape != null ? mLandscape : mPortrait).lab$forSize(wDp, hDp);
        return this;
    }

    public View apply(Context c, ViewGroup parent) { return apply(c, parent, null); }
    public View apply(Context c, ViewGroup parent, OnClickHandler h) {
        RemoteViews r = lab$forSize(10000, 5000);
        View v = LayoutInflater.from(c).inflate(r.mLayout, parent, false);
        r.reapply(c, v);
        return v;
    }
    public void reapply(Context c, View v) {
        for (lab$Action a : new ArrayList<lab$Action>(mActions)) {
            try { a.apply(v, c); } catch (Throwable t) { lab.droid.Droid.log("droid: widget change not applied: " + t); }
        }
    }
    public void reapply(Context c, View v, OnClickHandler h) { reapply(c, v); }

    private void add(lab$Action a) { mActions.add(a); }
    private interface On<T extends View> { void run(T v, Context c); }
    private <T extends View> void on(final int id, final Class<T> type, final On<T> f) {
        add(new lab$Action() { @SuppressWarnings("unchecked") public void apply(View root, Context c) {
            View v = root.getId() == id ? root : root.findViewById(id);
            if (v != null && type.isInstance(v)) f.run((T) v, c);
        } });
    }
    private static android.util.DisplayMetrics dm(Context c) { return c.getResources().getDisplayMetrics(); }

    // ---- text ----
    public void setTextViewText(int id, final CharSequence t) { on(id, TextView.class, new On<TextView>() { public void run(TextView v, Context c) { v.setText(t); } }); }
    public void setTextViewTextSize(int id, final int unit, final float size) { on(id, TextView.class, new On<TextView>() { public void run(TextView v, Context c) { v.setTextSize(unit, size); } }); }
    public void setTextColor(int id, final int color) { on(id, TextView.class, new On<TextView>() { public void run(TextView v, Context c) { v.setTextColor(color); } }); }
    public void setTextColor(int id, final android.content.res.ColorStateList colors) { on(id, TextView.class, new On<TextView>() { public void run(TextView v, Context c) { v.setTextColor(colors); } }); }
    public void setTextViewCompoundDrawables(int id, final int l, final int t, final int r, final int b) { on(id, TextView.class, new On<TextView>() { public void run(TextView v, Context c) { v.setCompoundDrawablesWithIntrinsicBounds(l, t, r, b); } }); }
    public void setTextViewCompoundDrawablesRelative(int id, int s, int t, int e, int b) { setTextViewCompoundDrawables(id, s, t, e, b); }
    public void setChronometer(int id, final long base, final String format, final boolean started) { on(id, Chronometer.class, new On<Chronometer>() { public void run(Chronometer v, Context c) { v.setBase(base); v.setFormat(format); if (started) v.start(); else v.stop(); } }); }
    public void setChronometerCountDown(int id, final boolean down) { on(id, Chronometer.class, new On<Chronometer>() { public void run(Chronometer v, Context c) { v.setCountDown(down); } }); }

    // ---- images ----
    public void setImageViewResource(int id, final int res) { on(id, ImageView.class, new On<ImageView>() { public void run(ImageView v, Context c) { v.setImageResource(res); } }); }
    public void setImageViewBitmap(int id, final Bitmap b) { on(id, ImageView.class, new On<ImageView>() { public void run(ImageView v, Context c) { v.setImageBitmap(b); } }); }
    public void setImageViewUri(int id, final Uri u) { on(id, ImageView.class, new On<ImageView>() { public void run(ImageView v, Context c) { v.setImageURI(u); } }); }
    public void setImageViewIcon(int id, final android.graphics.drawable.Icon icon) { on(id, ImageView.class, new On<ImageView>() { public void run(ImageView v, Context c) { v.setImageIcon(icon); } }); }

    // ---- views ----
    public void setViewVisibility(int id, final int vis) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setVisibility(vis); } }); }
    public void setContentDescription(int id, final CharSequence d) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setContentDescription(d); } }); }
    public void setViewPadding(int id, final int l, final int t, final int r, final int b) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setPadding(l, t, r, b); } }); }
    public void setViewEnabled(int id, final boolean e) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setEnabled(e); } }); }
    public void setViewLayoutWidth(int id, final float w, final int unit) { on(id, View.class, new On<View>() { public void run(View v, Context c) { ViewGroup.LayoutParams lp = v.getLayoutParams(); if (lp != null) { lp.width = w < 0 ? (int) w : Math.round(android.util.TypedValue.applyDimension(unit, w, dm(c))); v.setLayoutParams(lp); } } }); }
    public void setViewLayoutHeight(int id, final float h, final int unit) { on(id, View.class, new On<View>() { public void run(View v, Context c) { ViewGroup.LayoutParams lp = v.getLayoutParams(); if (lp != null) { lp.height = h < 0 ? (int) h : Math.round(android.util.TypedValue.applyDimension(unit, h, dm(c))); v.setLayoutParams(lp); } } }); }
    public void setViewLayoutMargin(int id, final int type, final float value, final int unit) { on(id, View.class, new On<View>() { public void run(View v, Context c) {
        if (!(v.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) return;
        ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) v.getLayoutParams(); int px = Math.round(android.util.TypedValue.applyDimension(unit, value, dm(c)));
        if (type == MARGIN_LEFT || type == MARGIN_START) lp.leftMargin = px; else if (type == MARGIN_TOP) lp.topMargin = px; else if (type == MARGIN_RIGHT || type == MARGIN_END) lp.rightMargin = px; else lp.bottomMargin = px;
        v.setLayoutParams(lp); } }); }
    public void setProgressBar(int id, final int max, final int progress, final boolean indeterminate) { on(id, ProgressBar.class, new On<ProgressBar>() { public void run(ProgressBar v, Context c) { v.setIndeterminate(indeterminate); if (!indeterminate) { v.setMax(max); v.setProgress(progress); } } }); }
    public void setCompoundButtonChecked(int id, final boolean checked) { on(id, CompoundButton.class, new On<CompoundButton>() { public void run(CompoundButton v, Context c) { v.setChecked(checked); } }); }
    public void setRadioGroupChecked(int id, final int checkedId) { on(id, RadioGroup.class, new On<RadioGroup>() { public void run(RadioGroup v, Context c) { v.check(checkedId); } }); }
    public void setDisplayedChild(int id, final int child) { on(id, ViewAnimator.class, new On<ViewAnimator>() { public void run(ViewAnimator v, Context c) { v.setDisplayedChild(child); } }); }
    public void showNext(int id) { on(id, ViewAnimator.class, new On<ViewAnimator>() { public void run(ViewAnimator v, Context c) { v.showNext(); } }); }
    public void showPrevious(int id) { on(id, ViewAnimator.class, new On<ViewAnimator>() { public void run(ViewAnimator v, Context c) { v.showPrevious(); } }); }
    public void addView(int id, final RemoteViews nested) { on(id, ViewGroup.class, new On<ViewGroup>() { public void run(ViewGroup v, Context c) { v.addView(nested.apply(c, v)); } }); }
    public void addView(int id, RemoteViews nested, int index) { addView(id, nested); }
    public void addStableView(int id, RemoteViews nested, int stableId) { addView(id, nested); }
    public void removeAllViews(int id) { on(id, ViewGroup.class, new On<ViewGroup>() { public void run(ViewGroup v, Context c) { v.removeAllViews(); } }); }
    public void removeAllViewsExceptId(int id, final int keep) { on(id, ViewGroup.class, new On<ViewGroup>() { public void run(ViewGroup v, Context c) { for (int i = v.getChildCount() - 1; i >= 0; i--) if (v.getChildAt(i).getId() != keep) v.removeViewAt(i); } }); }

    // ---- clicks: lab.droid.Widgets reads them back from the views' tags ----
    public static final int lab$CLICK_TAG = 0x7f7a0001, lab$FILL_TAG = 0x7f7a0002, lab$TEMPLATE_TAG = 0x7f7a0003;
    public void setOnClickPendingIntent(int id, final PendingIntent pi) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setTag(lab$CLICK_TAG, pi); } }); }
    public void setOnClickFillInIntent(int id, final Intent fill) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setTag(lab$FILL_TAG, fill); } }); }
    public void setPendingIntentTemplate(int id, final PendingIntent pi) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setTag(lab$TEMPLATE_TAG, pi); } }); }
    public void setOnClickResponse(int id, RemoteResponse r) { if (r.pi != null) setOnClickPendingIntent(id, r.pi); else if (r.fill != null) setOnClickFillInIntent(id, r.fill); }
    public void setOnCheckedChangeResponse(int id, RemoteResponse r) { setOnClickResponse(id, r); }

    // ---- lists: the items a RemoteViewsService (or the app itself) gives ----
    public static final int lab$ADAPTER_TAG = 0x7f7a0004, lab$EMPTY_TAG = 0x7f7a0005;
    public void setRemoteAdapter(int id, final Intent intent) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setTag(lab$ADAPTER_TAG, intent); } }); }
    @Deprecated public void setRemoteAdapter(int appWidgetId, int id, Intent intent) { setRemoteAdapter(id, intent); }
    public void setRemoteAdapter(int id, final RemoteCollectionItems items) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setTag(lab$ADAPTER_TAG, items); } }); }
    @Deprecated public void setRemoteAdapter(int id, java.util.ArrayList<RemoteViews> list, int viewTypeCount) { RemoteCollectionItems.Builder b = new RemoteCollectionItems.Builder(); long n = 0; for (RemoteViews r : list) b.addItem(n++, r); setRemoteAdapter(id, b.build()); }
    public void setEmptyView(int id, final int emptyId) { on(id, View.class, new On<View>() { public void run(View v, Context c) { v.setTag(lab$EMPTY_TAG, emptyId); } }); }
    public void setScrollPosition(int id, int position) {}
    public void setRelativeScrollPosition(int id, int offset) {}

    // ---- any setter by name, as Android's reflection actions ----
    private void call(final int id, final String method, final Class<?> type, final Object value) {
        add(new lab$Action() { public void apply(View root, Context c) {
            View v = root.getId() == id ? root : root.findViewById(id);
            if (v == null) return;
            Method m = find(v.getClass(), method, type);
            if (m == null) { lab.droid.Droid.missing("widget: " + v.getClass().getName() + "." + method + "(" + type.getSimpleName() + ")"); return; }
            try { m.invoke(v, value); } catch (Throwable t) { lab.droid.Droid.log("droid: widget " + method + ": " + t); }
        } });
    }
    private static Method find(Class<?> k, String name, Class<?> type) {
        for (Class<?> c = k; c != null; c = c.getSuperclass()) {
            try { Method m = c.getDeclaredMethod(name, type); m.setAccessible(true); return m; } catch (NoSuchMethodException e) { /* up */ }
        }
        return null;
    }
    public void setBoolean(int id, String m, boolean v) { call(id, m, boolean.class, v); }
    public void setByte(int id, String m, byte v) { call(id, m, byte.class, v); }
    public void setShort(int id, String m, short v) { call(id, m, short.class, v); }
    public void setInt(int id, final String m, final int v) {
        if ("setBackgroundResource".equals(m) || "setBackgroundColor".equals(m) || "setColorFilter".equals(m) || "setImageAlpha".equals(m) || "setAlpha".equals(m)) {
            on(id, View.class, new On<View>() { public void run(View view, Context c) {
                if (m.equals("setBackgroundResource")) view.setBackgroundResource(v);
                else if (m.equals("setBackgroundColor")) view.setBackgroundColor(v);
                else if (m.equals("setColorFilter") && view instanceof ImageView) ((ImageView) view).setColorFilter(v);
                else if ((m.equals("setImageAlpha") || m.equals("setAlpha")) && view instanceof ImageView) ((ImageView) view).setImageAlpha(v);
            } });
            return;
        }
        call(id, m, int.class, v);
    }
    public void setLong(int id, String m, long v) { call(id, m, long.class, v); }
    public void setFloat(int id, String m, float v) { call(id, m, float.class, v); }
    public void setDouble(int id, String m, double v) { call(id, m, double.class, v); }
    public void setChar(int id, String m, char v) { call(id, m, char.class, v); }
    public void setString(int id, String m, String v) { call(id, m, String.class, v); }
    public void setCharSequence(int id, String m, CharSequence v) { call(id, m, CharSequence.class, v); }
    public void setUri(int id, String m, Uri v) { call(id, m, Uri.class, v); }
    public void setBitmap(int id, String m, Bitmap v) { call(id, m, Bitmap.class, v); }
    public void setBundle(int id, String m, android.os.Bundle v) { call(id, m, android.os.Bundle.class, v); }
    public void setIntent(int id, String m, Intent v) { call(id, m, Intent.class, v); }
    public void setIcon(int id, String m, android.graphics.drawable.Icon v) { call(id, m, android.graphics.drawable.Icon.class, v); }
    public void setColorStateList(int id, String m, android.content.res.ColorStateList v) { call(id, m, android.content.res.ColorStateList.class, v); }
    public void setColor(int id, String m, int colorRes) { setInt(id, m, lab.droid.Droid.app.getResources().getColor(colorRes)); }
    public void setColorInt(int id, String m, int notNight, int night) { setInt(id, m, notNight); }
    public void setColorStateList(int id, String m, int colorRes) { call(id, m, android.content.res.ColorStateList.class, lab.droid.Droid.app.getResources().getColorStateList(colorRes)); }
    public void setIntDimen(int id, String m, int dimenRes) { setInt(id, m, lab.droid.Droid.app.getResources().getDimensionPixelSize(dimenRes)); }
    public void setIntDimen(int id, String m, float value, int unit) { setInt(id, m, Math.round(android.util.TypedValue.applyDimension(unit, value, lab.droid.Droid.app.getResources().getDisplayMetrics()))); }
    public void setFloatDimen(int id, String m, int dimenRes) { setFloat(id, m, lab.droid.Droid.app.getResources().getDimension(dimenRes)); }
    public void setFloatDimen(int id, String m, float value, int unit) { setFloat(id, m, android.util.TypedValue.applyDimension(unit, value, lab.droid.Droid.app.getResources().getDisplayMetrics())); }
    public void setCharSequence(int id, String m, int stringRes) { setCharSequence(id, m, lab.droid.Droid.app.getResources().getText(stringRes)); }
    public void setBlendMode(int id, String m, android.graphics.BlendMode mode) {}
    public long estimateMemoryUsage() { return 4096; }
}
