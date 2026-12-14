package android.text;

/** The cursor and selection of editable text, kept as two marker spans on the text, as Android does. */
public class Selection {
    private Selection() {}
    private static final class START implements NoCopySpan {}
    private static final class END implements NoCopySpan {}
    public static final Object SELECTION_START = new START(), SELECTION_END = new END();
    public static int getSelectionStart(CharSequence text) { return text instanceof Spanned ? ((Spanned) text).getSpanStart(SELECTION_START) : -1; }
    public static int getSelectionEnd(CharSequence text) { return text instanceof Spanned ? ((Spanned) text).getSpanStart(SELECTION_END) : -1; }
    public static void setSelection(Spannable text, int start, int stop) {
        int len = text.length(); start = Math.max(0, Math.min(start, len)); stop = Math.max(0, Math.min(stop, len));
        text.setSpan(SELECTION_START, start, start, Spanned.SPAN_POINT_POINT | Spanned.SPAN_INTERMEDIATE);
        text.setSpan(SELECTION_END, stop, stop, Spanned.SPAN_POINT_POINT);
    }
    public static void setSelection(Spannable text, int index) { setSelection(text, index, index); }
    public static void selectAll(Spannable text) { setSelection(text, 0, text.length()); }
    public static void extendSelection(Spannable text, int index) { if (text.getSpanStart(SELECTION_END) != index) text.setSpan(SELECTION_END, index, index, Spanned.SPAN_POINT_POINT); }
    public static void removeSelection(Spannable text) { text.removeSpan(SELECTION_START); text.removeSpan(SELECTION_END); }
    private static int cursor(Spannable t) { return Math.max(0, getSelectionEnd(t)); }
    public static boolean moveLeft(Spannable t, Layout l) { int s = getSelectionStart(t), e = getSelectionEnd(t); if (s != e) { setSelection(t, Math.min(s, e)); return true; } if (e > 0) { setSelection(t, e - 1); return true; } return false; }
    public static boolean moveRight(Spannable t, Layout l) { int s = getSelectionStart(t), e = getSelectionEnd(t); if (s != e) { setSelection(t, Math.max(s, e)); return true; } if (e < t.length()) { setSelection(t, e + 1); return true; } return false; }
    public static boolean moveUp(Spannable t, Layout l) { if (cursor(t) == 0) return false; setSelection(t, 0); return true; }
    public static boolean moveDown(Spannable t, Layout l) { if (cursor(t) == t.length()) return false; setSelection(t, t.length()); return true; }
    public static boolean extendLeft(Spannable t, Layout l) { int e = cursor(t); if (e > 0) extendSelection(t, e - 1); return true; }
    public static boolean extendRight(Spannable t, Layout l) { int e = cursor(t); if (e < t.length()) extendSelection(t, e + 1); return true; }
    public static boolean extendUp(Spannable t, Layout l) { extendSelection(t, 0); return true; }
    public static boolean extendDown(Spannable t, Layout l) { extendSelection(t, t.length()); return true; }
    public static boolean extendToLeftEdge(Spannable t, Layout l) { extendSelection(t, 0); return true; }
    public static boolean extendToRightEdge(Spannable t, Layout l) { extendSelection(t, t.length()); return true; }
    public static boolean moveToLeftEdge(Spannable t, Layout l) { setSelection(t, 0); return true; }
    public static boolean moveToRightEdge(Spannable t, Layout l) { setSelection(t, t.length()); return true; }
}
