package android.text;

public class TextPaint extends android.graphics.Paint {
    public int bgColor, baselineShift, linkColor;
    public int[] drawableState;
    public float density = 1;
    public TextPaint() {}
    public TextPaint(int flags) { super(flags); }
    public TextPaint(android.graphics.Paint p) { super(p); }
    public void set(TextPaint tp) { super.set(tp); bgColor = tp.bgColor; linkColor = tp.linkColor; }
}
