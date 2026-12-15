package android.transition;

import android.view.ViewGroup;

/** changes made after beginDelayedTransition show at once; the transition's listeners still hear it start and end */
public class TransitionManager {
    public TransitionManager() {}
    public void setTransition(Scene scene, Transition t) {}
    public void setTransition(Scene from, Scene to, Transition t) {}
    public void transitionTo(Scene scene) { go(scene); }
    public static void go(Scene scene) { go(scene, null); }
    public static void go(Scene scene, Transition t) {
        if (scene == null) return;
        scene.enter();
        if (t != null) t.clone().lab$run();
    }
    public static void beginDelayedTransition(ViewGroup root) {}
    public static void beginDelayedTransition(ViewGroup root, Transition t) { if (t != null) t.clone().lab$run(); }
    public static void endTransitions(ViewGroup root) {}
}
