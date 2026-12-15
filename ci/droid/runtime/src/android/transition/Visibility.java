package android.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;

public abstract class Visibility extends Transition {
    public static final int MODE_IN = 1, MODE_OUT = 2;
    int mMode = MODE_IN | MODE_OUT;
    public Visibility() {}
    public Visibility(android.content.Context c, android.util.AttributeSet a) {}
    public void setMode(int m) { mMode = m; }
    public int getMode() { return mMode; }
    @Override public String[] getTransitionProperties() { return new String[] { "android:visibility:visibility", "android:visibility:parent" }; }
    @Override public void captureStartValues(TransitionValues v) { lab$capture(v); }
    @Override public void captureEndValues(TransitionValues v) { lab$capture(v); }
    private static void lab$capture(TransitionValues v) {
        if (v == null || v.view == null) return;
        v.values.put("android:visibility:visibility", v.view.getVisibility());
        v.values.put("android:visibility:parent", v.view.getParent());
    }
    public boolean isVisible(TransitionValues v) {
        if (v == null) return false;
        Object vis = v.values.get("android:visibility:visibility"), p = v.values.get("android:visibility:parent");
        return vis instanceof Integer && (Integer) vis == View.VISIBLE && p != null;
    }
    public Animator onAppear(ViewGroup root, TransitionValues start, int startVis, TransitionValues end, int endVis) { return onAppear(root, end == null ? null : end.view, start, end); }
    public Animator onAppear(ViewGroup root, View v, TransitionValues start, TransitionValues end) { return null; }
    public Animator onDisappear(ViewGroup root, TransitionValues start, int startVis, TransitionValues end, int endVis) { return onDisappear(root, start == null ? null : start.view, start, end); }
    public Animator onDisappear(ViewGroup root, View v, TransitionValues start, TransitionValues end) { return null; }
}
