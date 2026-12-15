package android.transition;

public class Slide extends Visibility {
    int mEdge = android.view.Gravity.BOTTOM;
    public Slide() {}
    public Slide(int edge) { mEdge = edge; }
    public Slide(android.content.Context c, android.util.AttributeSet a) {}
    public void setSlideEdge(int e) { mEdge = e; }
    public int getSlideEdge() { return mEdge; }
}
