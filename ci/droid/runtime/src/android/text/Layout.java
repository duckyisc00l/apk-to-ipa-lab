package android.text;

public abstract class Layout {
    public enum Alignment { ALIGN_NORMAL, ALIGN_OPPOSITE, ALIGN_CENTER }
    public static float getDesiredWidth(CharSequence s, TextPaint p) { return p.measureText(s.toString()); }
    public abstract int getLineCount();
    public abstract int getLineTop(int line);
    public abstract int getLineStart(int line);
    public abstract int getEllipsisCount(int line);
    public int getHeight() { return getLineTop(getLineCount()); }
    public int getWidth() { return 0; }
    public int getLineForOffset(int o) { return 0; }
    public int getLineEnd(int line) { return 0; }
    public float getLineWidth(int line) { return 0; }
    public int getLineBottom(int line) { return getLineTop(line + 1); }
    public int getLineBaseline(int line) { return getLineBottom(line); }
    public CharSequence getText() { return ""; }
}
