package android.transition;

/** a change that Android animates; here it shows in its end state at once */
public class ChangeTransform extends Transition {
    public ChangeTransform() {}
    public ChangeTransform(android.content.Context c, android.util.AttributeSet a) {}
    @Override public void captureStartValues(TransitionValues v) {}
    @Override public void captureEndValues(TransitionValues v) {}
    boolean mOverlay = true, mReparent = true;
    public boolean getReparentWithOverlay() { return mOverlay; }
    public void setReparentWithOverlay(boolean b) { mOverlay = b; }
    public boolean getReparent() { return mReparent; }
    public void setReparent(boolean b) { mReparent = b; }
}
