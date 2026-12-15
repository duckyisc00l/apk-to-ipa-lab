package android.view;

import android.content.Context;
import android.util.AttributeSet;
import lab.droid.Attrs;
import lab.droid.Droid;

/** A placeholder that takes no space until it is made visible or inflate() is called; then the layout it names replaces it. */
public final class ViewStub extends View {
    private int mLayoutResource, mInflatedId = NO_ID;
    private java.lang.ref.WeakReference<View> mInflated;
    private LayoutInflater mInflater;
    private OnInflateListener mListener;
    public interface OnInflateListener { void onInflate(ViewStub stub, View inflated); }

    public ViewStub(Context c) { this(c, (AttributeSet) null); }
    public ViewStub(Context c, int layoutResource) { this(c, (AttributeSet) null); mLayoutResource = layoutResource; }
    public ViewStub(Context c, AttributeSet a) { this(c, a, 0); }
    public ViewStub(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ViewStub(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            String l = at.get("layout"); if (l != null && l.startsWith("?")) l = Droid.res.throughAttrs(l);   // android:layout="?errorViewLayout" (Mastodon's appkit): the theme names the layout
            if (l != null) mLayoutResource = Droid.res.refId(l);
            String i = at.get("inflatedId"); if (i != null) mInflatedId = Droid.res.refId(i.replace("@+id/", "@id/"));
        }
        super.setVisibility(GONE);
        setWillNotDraw(true);
    }
    public int getInflatedId() { return mInflatedId; }
    public void setInflatedId(int id) { mInflatedId = id; }
    public int getLayoutResource() { return mLayoutResource; }
    public void setLayoutResource(int r) { mLayoutResource = r; }
    public void setLayoutInflater(LayoutInflater i) { mInflater = i; }
    public LayoutInflater getLayoutInflater() { return mInflater; }
    public void setOnInflateListener(OnInflateListener l) { mListener = l; }
    @Override protected void onMeasure(int w, int h) { setMeasuredDimension(0, 0); }
    @Override public void draw(android.graphics.Canvas c) {}
    @Override protected void dispatchDraw(android.graphics.Canvas c) {}
    @Override public void setVisibility(int v) {
        if (mInflated != null) {
            View view = mInflated.get();
            if (view == null) throw new IllegalStateException("setVisibility called on un-referenced view");
            view.setVisibility(v);
        } else {
            super.setVisibility(v);
            if ((v == VISIBLE || v == INVISIBLE) && getParent() instanceof ViewGroup) inflate();
        }
    }
    public View inflate() {
        ViewParent vp = getParent();
        if (!(vp instanceof ViewGroup)) throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        if (mLayoutResource == 0) throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        ViewGroup parent = (ViewGroup) vp;
        LayoutInflater f = mInflater != null ? mInflater : LayoutInflater.from(getContext());
        View view = f.inflate(mLayoutResource, parent, false);
        if (mInflatedId != NO_ID) view.setId(mInflatedId);
        int index = parent.indexOfChild(this);
        parent.removeViewInLayout(this);
        ViewGroup.LayoutParams lp = getLayoutParams();
        if (lp != null) parent.addView(view, index, lp); else parent.addView(view, index);
        mInflated = new java.lang.ref.WeakReference<View>(view);
        if (mListener != null) mListener.onInflate(this, view);
        return view;
    }
}
