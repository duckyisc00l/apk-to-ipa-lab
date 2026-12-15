package android.transition;

import android.animation.TimeInterpolator;
import android.view.View;
import java.util.ArrayList;

public class TransitionSet extends Transition {
    public static final int ORDERING_TOGETHER = 0, ORDERING_SEQUENTIAL = 1;
    ArrayList<Transition> mTransitions = new ArrayList<Transition>();
    int mOrdering = ORDERING_TOGETHER;
    public TransitionSet() {}
    public TransitionSet(android.content.Context c, android.util.AttributeSet a) {}
    public TransitionSet setOrdering(int o) { mOrdering = o; return this; }
    public int getOrdering() { return mOrdering; }
    public TransitionSet addTransition(Transition t) {
        if (t != null) { mTransitions.add(t); if (mDuration >= 0) t.setDuration(mDuration); if (mInterpolator != null) t.setInterpolator(mInterpolator); }
        return this;
    }
    public int getTransitionCount() { return mTransitions.size(); }
    public Transition getTransitionAt(int i) { return i < 0 || i >= mTransitions.size() ? null : mTransitions.get(i); }
    public TransitionSet removeTransition(Transition t) { mTransitions.remove(t); return this; }
    @Override public TransitionSet setDuration(long d) { super.setDuration(d); if (d >= 0) for (Transition t : mTransitions) t.setDuration(d); return this; }
    @Override public TransitionSet setStartDelay(long d) { super.setStartDelay(d); return this; }
    @Override public TransitionSet setInterpolator(TimeInterpolator i) { super.setInterpolator(i); for (Transition t : mTransitions) t.setInterpolator(i); return this; }
    @Override public TransitionSet addTarget(View v) { for (Transition t : mTransitions) t.addTarget(v); super.addTarget(v); return this; }
    @Override public TransitionSet addTarget(int id) { for (Transition t : mTransitions) t.addTarget(id); super.addTarget(id); return this; }
    @Override public TransitionSet addTarget(String n) { for (Transition t : mTransitions) t.addTarget(n); super.addTarget(n); return this; }
    @Override public TransitionSet addTarget(Class<?> c) { for (Transition t : mTransitions) t.addTarget(c); super.addTarget(c); return this; }
    @Override public TransitionSet removeTarget(View v) { for (Transition t : mTransitions) t.removeTarget(v); super.removeTarget(v); return this; }
    @Override public TransitionSet removeTarget(int id) { for (Transition t : mTransitions) t.removeTarget(id); super.removeTarget(id); return this; }
    @Override public TransitionSet removeTarget(String n) { for (Transition t : mTransitions) t.removeTarget(n); super.removeTarget(n); return this; }
    @Override public TransitionSet removeTarget(Class<?> c) { for (Transition t : mTransitions) t.removeTarget(c); super.removeTarget(c); return this; }
    @Override public TransitionSet addListener(TransitionListener l) { super.addListener(l); return this; }
    @Override public TransitionSet removeListener(TransitionListener l) { super.removeListener(l); return this; }
    @Override public void setPathMotion(PathMotion m) { super.setPathMotion(m); for (Transition t : mTransitions) t.setPathMotion(m); }
    @Override public void setEpicenterCallback(EpicenterCallback c) { super.setEpicenterCallback(c); for (Transition t : mTransitions) t.setEpicenterCallback(c); }
    @Override public void setPropagation(TransitionPropagation p) { super.setPropagation(p); for (Transition t : mTransitions) t.setPropagation(p); }
    @Override public void captureStartValues(TransitionValues v) { for (Transition t : mTransitions) t.captureStartValues(v); }
    @Override public void captureEndValues(TransitionValues v) { for (Transition t : mTransitions) t.captureEndValues(v); }
    @Override public TransitionSet clone() {
        TransitionSet s = (TransitionSet) super.clone();
        s.mTransitions = new ArrayList<Transition>();
        for (Transition t : mTransitions) s.mTransitions.add(t.clone());
        return s;
    }
    @Override void lab$tell(boolean start) {
        if (start) super.lab$tell(true);
        for (Transition t : mTransitions) t.lab$tell(start);
        if (!start) super.lab$tell(false);
    }
}
