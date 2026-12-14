package android.widget;

import android.content.Context;
import android.util.AttributeSet;

public abstract class AbsSeekBar extends ProgressBar {
    public AbsSeekBar(Context c) { super(c); }
    public AbsSeekBar(Context c, AttributeSet a) { super(c, a); }
    public AbsSeekBar(Context c, AttributeSet a, int s) { super(c, a, s); }
    public AbsSeekBar(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }
    public void setSplitTrack(boolean s) {}
    public void setThumbTintList(android.content.res.ColorStateList t) {}
}
