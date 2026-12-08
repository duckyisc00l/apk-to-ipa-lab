package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.*;
import java.util.*;
import lab.droid.Attrs;
import lab.droid.Droid;

public class RelativeLayout extends ViewGroup {
    public static final int TRUE = -1;
    public static final int LEFT_OF = 0, RIGHT_OF = 1, ABOVE = 2, BELOW = 3, ALIGN_BASELINE = 4, ALIGN_LEFT = 5, ALIGN_TOP = 6, ALIGN_RIGHT = 7,
            ALIGN_BOTTOM = 8, ALIGN_PARENT_LEFT = 9, ALIGN_PARENT_TOP = 10, ALIGN_PARENT_RIGHT = 11, ALIGN_PARENT_BOTTOM = 12, CENTER_IN_PARENT = 13,
            CENTER_HORIZONTAL = 14, CENTER_VERTICAL = 15, START_OF = 16, END_OF = 17, ALIGN_START = 18, ALIGN_END = 19, ALIGN_PARENT_START = 20, ALIGN_PARENT_END = 21;
    static final String[] NAMES = { "layout_toLeftOf", "layout_toRightOf", "layout_above", "layout_below", "layout_alignBaseline", "layout_alignLeft", "layout_alignTop",
            "layout_alignRight", "layout_alignBottom", "layout_alignParentLeft", "layout_alignParentTop", "layout_alignParentRight", "layout_alignParentBottom",
            "layout_centerInParent", "layout_centerHorizontal", "layout_centerVertical", "layout_toStartOf", "layout_toEndOf", "layout_alignStart", "layout_alignEnd",
            "layout_alignParentStart", "layout_alignParentEnd" };
    private int mGravity = Gravity.START | Gravity.TOP;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        final int[] rules = new int[22];
        public boolean alignWithParent;
        int pl, pt, pr, pb;
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(ViewGroup.LayoutParams s) { super(s); }
        public LayoutParams(ViewGroup.MarginLayoutParams s) { super(s); }
        public LayoutParams(LayoutParams s) { super(s); System.arraycopy(s.rules, 0, rules, 0, 22); alignWithParent = s.alignWithParent; }
        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            if (attrs instanceof Attrs) {
                Attrs a = (Attrs) attrs;
                for (int i = 0; i < 22; i++) {
                    String v = a.get(NAMES[i]); if (v == null) continue;
                    if (v.equals("true")) rules[i] = TRUE; else if (v.equals("false")) rules[i] = 0; else rules[i] = Droid.res.refId(v);
                }
                alignWithParent = a.bool("layout_alignWithParentIfMissing", false);
            }
        }
        public void addRule(int verb) { rules[verb] = TRUE; }
        public void addRule(int verb, int subject) { rules[verb] = subject; }
        public void removeRule(int verb) { rules[verb] = 0; }
        public int getRule(int verb) { return rules[verb]; }
        public int[] getRules() { return rules; }
        int r(int a, int b) { return rules[a] != 0 ? rules[a] : rules[b]; }
    }

    public RelativeLayout(Context c) { super(c); }
    public RelativeLayout(Context c, AttributeSet a) { this(c, a, 0); }
    public RelativeLayout(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public RelativeLayout(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); if (a instanceof Attrs) mGravity = Gravity.lab$parse(((Attrs) a).get("gravity"), mGravity); }
    public void setGravity(int g) { mGravity = g; requestLayout(); }
    public int getGravity() { return mGravity; }
    public void setIgnoreGravity(int id) {}
    public void setHorizontalGravity(int g) { mGravity = (mGravity & Gravity.VERTICAL_GRAVITY_MASK) | g; }
    public void setVerticalGravity(int g) { mGravity = (mGravity & Gravity.HORIZONTAL_GRAVITY_MASK) | g; }

    @Override protected ViewGroup.LayoutParams generateDefaultLayoutParams() { return new LayoutParams(-2, -2); }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    @Override protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams ? new LayoutParams((LayoutParams) p) : p instanceof MarginLayoutParams ? new LayoutParams((MarginLayoutParams) p) : new LayoutParams(p); }
    @Override protected boolean checkLayoutParams(ViewGroup.LayoutParams p) { return p instanceof LayoutParams; }

    private View sibling(int id) {
        if (id == 0 || id == TRUE) return null;
        for (int i = 0; i < getChildCount(); i++) { View c = getChildAt(i); if (c.getId() == id) return c.getVisibility() == GONE ? null : c; }
        return null;
    }
    private List<View> order() {
        List<View> out = new ArrayList<View>(), left = new ArrayList<View>();
        for (int i = 0; i < getChildCount(); i++) if (getChildAt(i).getVisibility() != GONE) left.add(getChildAt(i));
        Set<View> placed = new HashSet<View>();
        boolean progress = true;
        while (!left.isEmpty() && progress) {
            progress = false;
            for (Iterator<View> it = left.iterator(); it.hasNext();) {
                View c = it.next(); LayoutParams lp = (LayoutParams) c.getLayoutParams(); boolean ok = true;
                for (int v : lp.rules) { View s = v > 0 || v < -1 ? sibling(v) : null; if (s != null && s != c && !placed.contains(s)) { ok = false; break; } }
                if (ok) { out.add(c); placed.add(c); it.remove(); progress = true; }
            }
        }
        out.addAll(left);
        return out;
    }

    private void place(List<View> kids, int widthSpec, int heightSpec, int myW, int myH, boolean wKnown, boolean hKnown) {
        int pl = getPaddingLeft(), pt = getPaddingTop();
        for (View c : kids) {
            LayoutParams lp = (LayoutParams) c.getLayoutParams();
            int L = -1, R = -1, T = -1, B = -1;
            View a;
            if ((a = sibling(lp.r(LEFT_OF, START_OF))) != null) R = ((LayoutParams) a.getLayoutParams()).pl - ((LayoutParams) a.getLayoutParams()).leftMargin - lp.rightMargin;
            if ((a = sibling(lp.r(RIGHT_OF, END_OF))) != null) L = ((LayoutParams) a.getLayoutParams()).pr + ((LayoutParams) a.getLayoutParams()).rightMargin + lp.leftMargin;
            if ((a = sibling(lp.r(ALIGN_LEFT, ALIGN_START))) != null) L = ((LayoutParams) a.getLayoutParams()).pl + lp.leftMargin;
            if ((a = sibling(lp.r(ALIGN_RIGHT, ALIGN_END))) != null) R = ((LayoutParams) a.getLayoutParams()).pr - lp.rightMargin;
            if (lp.r(ALIGN_PARENT_LEFT, ALIGN_PARENT_START) != 0) L = pl + lp.leftMargin;
            if (lp.r(ALIGN_PARENT_RIGHT, ALIGN_PARENT_END) != 0 && wKnown) R = myW - getPaddingRight() - lp.rightMargin;
            if ((a = sibling(lp.rules[ABOVE])) != null) B = ((LayoutParams) a.getLayoutParams()).pt - ((LayoutParams) a.getLayoutParams()).topMargin - lp.bottomMargin;
            if ((a = sibling(lp.rules[BELOW])) != null) T = ((LayoutParams) a.getLayoutParams()).pb + ((LayoutParams) a.getLayoutParams()).bottomMargin + lp.topMargin;
            if ((a = sibling(lp.rules[ALIGN_TOP])) != null) T = ((LayoutParams) a.getLayoutParams()).pt + lp.topMargin;
            if ((a = sibling(lp.rules[ALIGN_BOTTOM])) != null) B = ((LayoutParams) a.getLayoutParams()).pb - lp.bottomMargin;
            if ((a = sibling(lp.rules[ALIGN_BASELINE])) != null) T = ((LayoutParams) a.getLayoutParams()).pt;
            if (lp.rules[ALIGN_PARENT_TOP] != 0) T = pt + lp.topMargin;
            if (lp.rules[ALIGN_PARENT_BOTTOM] != 0 && hKnown) B = myH - getPaddingBottom() - lp.bottomMargin;

            int ws = spec(L, R, lp.width, pl + lp.leftMargin, (wKnown ? myW : MeasureSpec.getSize(widthSpec)) - getPaddingRight() - lp.rightMargin, MeasureSpec.getMode(widthSpec), wKnown);
            int hs = spec(T, B, lp.height, pt + lp.topMargin, (hKnown ? myH : MeasureSpec.getSize(heightSpec)) - getPaddingBottom() - lp.bottomMargin, MeasureSpec.getMode(heightSpec), hKnown);
            c.measure(ws, hs);
            int w = c.getMeasuredWidth(), h = c.getMeasuredHeight();
            boolean cH = lp.rules[CENTER_IN_PARENT] != 0 || lp.rules[CENTER_HORIZONTAL] != 0, cV = lp.rules[CENTER_IN_PARENT] != 0 || lp.rules[CENTER_VERTICAL] != 0;
            if (L < 0 && R < 0) {
                if (cH && wKnown) L = (myW - w) / 2;
                else if ((mGravity & Gravity.HORIZONTAL_GRAVITY_MASK) == Gravity.CENTER_HORIZONTAL && wKnown) L = (myW - w) / 2;
                else if ((mGravity & Gravity.HORIZONTAL_GRAVITY_MASK) == Gravity.RIGHT && wKnown) L = myW - getPaddingRight() - lp.rightMargin - w;
                else L = pl + lp.leftMargin;
                R = L + w;
            } else if (L < 0) L = R - w;
            else if (R < 0) R = L + w;
            if (T < 0 && B < 0) {
                if (cV && hKnown) T = (myH - h) / 2;
                else if ((mGravity & Gravity.VERTICAL_GRAVITY_MASK) == Gravity.CENTER_VERTICAL && hKnown) T = (myH - h) / 2;
                else if ((mGravity & Gravity.VERTICAL_GRAVITY_MASK) == Gravity.BOTTOM && hKnown) T = myH - getPaddingBottom() - lp.bottomMargin - h;
                else T = pt + lp.topMargin;
                B = T + h;
            } else if (T < 0) T = B - h;
            else if (B < 0) B = T + h;
            // both edges pinned: Android lays the child out between them, whatever size it measured itself
            lp.pl = L; lp.pr = R; lp.pt = T; lp.pb = B;
        }
    }
    private static int spec(int start, int end, int dim, int minStart, int maxEnd, int parentMode, boolean known) {
        int s = start >= 0 ? start : minStart, e = end >= 0 ? end : maxEnd, avail = Math.max(0, e - s);
        // both edges pinned (e.g. alignLeft + alignParentRight): the child fills between them, whatever its own size, as on Android
        if (start >= 0 && end >= 0) return MeasureSpec.makeMeasureSpec(avail, MeasureSpec.EXACTLY);
        if (dim >= 0) return MeasureSpec.makeMeasureSpec(dim, MeasureSpec.EXACTLY);
        if (parentMode == MeasureSpec.UNSPECIFIED && !known && end < 0) return MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED);
        if (dim == -1 || (start >= 0 && end >= 0)) return MeasureSpec.makeMeasureSpec(avail, dim == -1 ? MeasureSpec.EXACTLY : MeasureSpec.AT_MOST);
        return MeasureSpec.makeMeasureSpec(avail, MeasureSpec.AT_MOST);
    }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        List<View> kids = order();
        boolean wExact = MeasureSpec.getMode(widthSpec) == MeasureSpec.EXACTLY, hExact = MeasureSpec.getMode(heightSpec) == MeasureSpec.EXACTLY;
        int myW = MeasureSpec.getSize(widthSpec), myH = MeasureSpec.getSize(heightSpec);
        place(kids, widthSpec, heightSpec, myW, myH, wExact, hExact);
        if (!wExact || !hExact) {
            int maxR = 0, maxB = 0;
            for (View c : kids) { LayoutParams lp = (LayoutParams) c.getLayoutParams(); maxR = Math.max(maxR, lp.pr + lp.rightMargin); maxB = Math.max(maxB, lp.pb + lp.bottomMargin); }
            int w = wExact ? myW : resolveSize(Math.max(maxR + getPaddingRight(), getSuggestedMinimumWidth()), widthSpec);
            int h = hExact ? myH : resolveSize(Math.max(maxB + getPaddingBottom(), getSuggestedMinimumHeight()), heightSpec);
            place(kids, widthSpec, heightSpec, w, h, true, true);
            myW = w; myH = h;
        }
        setMeasuredDimension(myW, myH);
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        for (int i = 0; i < getChildCount(); i++) {
            View c = getChildAt(i); if (c.getVisibility() == GONE) continue;
            LayoutParams lp = (LayoutParams) c.getLayoutParams();
            c.layout(lp.pl, lp.pt, lp.pr, lp.pb); // Android lays children out at their rule bounds
        }
    }
}
