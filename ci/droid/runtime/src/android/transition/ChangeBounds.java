package android.transition;

/** a change that Android animates; here it shows in its end state at once */
public class ChangeBounds extends Transition {
    public ChangeBounds() {}
    public ChangeBounds(android.content.Context c, android.util.AttributeSet a) {}
    @Override public void captureStartValues(TransitionValues v) {}
    @Override public void captureEndValues(TransitionValues v) {}
    boolean mResize = true;
    public void setResizeClip(boolean r) { mResize = r; }
    public boolean getResizeClip() { return mResize; }
    @Deprecated public void setReparent(boolean r) {}
}
