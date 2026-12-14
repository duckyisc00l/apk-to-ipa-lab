package android.animation;

public class StateListAnimator implements Cloneable {
    public void addState(int[] specs, Animator a) {}
    public void jumpToCurrentState() {}
    public StateListAnimator clone() { return new StateListAnimator(); }
}
