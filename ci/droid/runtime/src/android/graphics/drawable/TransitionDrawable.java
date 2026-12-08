package android.graphics.drawable;

import lab.droid.Bg;

public class TransitionDrawable extends LayerDrawable {
    private boolean mSecond;
    public TransitionDrawable(Drawable[] layers) { super(layers); }
    public void startTransition(int ms) { mSecond = true; invalidateSelf(); }
    public void reverseTransition(int ms) { mSecond = !mSecond; invalidateSelf(); }
    public void resetTransition() { mSecond = false; invalidateSelf(); }
    public void setCrossFadeEnabled(boolean e) {}
    @Override public Bg lab$bg() { int i = mSecond && getNumberOfLayers() > 1 ? 1 : 0; return getNumberOfLayers() == 0 || getDrawable(i) == null ? null : getDrawable(i).lab$bg(); }
}
