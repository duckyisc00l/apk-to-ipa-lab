package android.transition;

/** fade out, move and resize, fade in: Android's default transition */
public class AutoTransition extends TransitionSet {
    public AutoTransition() { init(); }
    public AutoTransition(android.content.Context c, android.util.AttributeSet a) { init(); }
    private void init() { setOrdering(ORDERING_SEQUENTIAL); addTransition(new Fade(Fade.OUT)).addTransition(new ChangeBounds()).addTransition(new Fade(Fade.IN)); }
}
