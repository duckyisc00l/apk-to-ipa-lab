package android.graphics.drawable;

import android.graphics.*;
import java.util.*;
import lab.droid.Bg;

/** A selector: the first item whose states match the view's state is shown. */
public class StateListDrawable extends DrawableContainer {
    private final List<int[]> mStates = new ArrayList<int[]>();
    public StateListDrawable() {}
    public void addState(int[] stateSet, Drawable d) { mStates.add(stateSet == null ? new int[0] : stateSet); lab$add(d); onStateChange(getState()); }
    public int getStateCount() { return mStates.size(); }
    public int[] getStateSet(int i) { return mStates.get(i); }
    public Drawable getStateDrawable(int i) { return lab$child(i); }
    public int findStateDrawableIndex(int[] state) { for (int i = 0; i < mStates.size(); i++) if (android.content.res.ColorStateList.lab$matches(mStates.get(i), state)) return i; return -1; }
    @Override protected boolean onStateChange(int[] state) { int i = findStateDrawableIndex(state); if (i < 0) i = findStateDrawableIndex(new int[0]); return selectDrawable(i); }
    @Override public boolean isStateful() { return true; }
}
