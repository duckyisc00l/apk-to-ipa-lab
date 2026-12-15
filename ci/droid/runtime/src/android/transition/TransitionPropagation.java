package android.transition;

import android.view.ViewGroup;

public abstract class TransitionPropagation {
    public abstract long getStartDelay(ViewGroup root, Transition t, TransitionValues start, TransitionValues end);
    public abstract void captureValues(TransitionValues v);
    public abstract String[] getPropagationProperties();
}
