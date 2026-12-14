package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

public final class Space extends View {
    public Space(Context c) { super(c); }
    public Space(Context c, AttributeSet a) { super(c, a); }
    public Space(Context c, AttributeSet a, int s) { super(c, a, s); }
    public Space(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }
    @Override protected void onMeasure(int w, int h) {
        setMeasuredDimension(sz(getSuggestedMinimumWidth(), w), sz(getSuggestedMinimumHeight(), h));
    }
    private static int sz(int size, int spec) { int m = MeasureSpec.getMode(spec), s = MeasureSpec.getSize(spec); return m == MeasureSpec.UNSPECIFIED ? size : m == MeasureSpec.AT_MOST ? Math.min(size, s) : s; }
}
