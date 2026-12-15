package android.animation;

public class LayoutTransition {
    public static final int CHANGE_APPEARING = 0, CHANGE_DISAPPEARING = 1, APPEARING = 2, DISAPPEARING = 3, CHANGING = 4;
    public void enableTransitionType(int t) {}
    public void disableTransitionType(int t) {}
    public void setDuration(long d) {}
    public void setDuration(int t, long d) {}
    public void setAnimator(int t, Animator a) {}
    public void setStartDelay(int t, long d) {}
    public void setInterpolator(int t, TimeInterpolator i) {}
    public void setAnimateParentHierarchy(boolean a) {}
    public boolean isRunning() { return false; }
    public boolean isChangingLayout() { return false; }
    public boolean isTransitionTypeEnabled(int t) { return false; }
    public long getDuration(int t) { return 300; }
    public long getStartDelay(int t) { return 0; }
    public Animator getAnimator(int t) { return null; }
    public TimeInterpolator getInterpolator(int t) { return null; }
    public void setStagger(int t, long d) {}
    public long getStagger(int t) { return 0; }
    public void addTransitionListener(TransitionListener l) {}
    public void removeTransitionListener(TransitionListener l) {}
    public java.util.List<TransitionListener> getTransitionListeners() { return new java.util.ArrayList<TransitionListener>(); }
    public interface TransitionListener {
        void startTransition(LayoutTransition t, android.view.ViewGroup c, android.view.View v, int type);
        void endTransition(LayoutTransition t, android.view.ViewGroup c, android.view.View v, int type);
    }
}
