package android.text.style;

public interface TabStopSpan extends ParagraphStyle {
    int getTabStop();
    class Standard implements TabStopSpan { private final int where; public Standard(int where) { this.where = where; } public int getTabStop() { return where; } }
}
