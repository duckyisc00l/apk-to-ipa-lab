package android.text;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;

/** Text broken into lines. StaticLayout does the work; this declares what apps (and Compose's text) call on any layout. */
public abstract class Layout {
    public enum Alignment { ALIGN_NORMAL, ALIGN_OPPOSITE, ALIGN_CENTER, ALIGN_LEFT, ALIGN_RIGHT }
    public static final int DIR_LEFT_TO_RIGHT = 1, DIR_RIGHT_TO_LEFT = -1;
    public static final int BREAK_STRATEGY_SIMPLE = 0, BREAK_STRATEGY_HIGH_QUALITY = 1, BREAK_STRATEGY_BALANCED = 2;
    public static final int HYPHENATION_FREQUENCY_NONE = 0, HYPHENATION_FREQUENCY_NORMAL = 1, HYPHENATION_FREQUENCY_FULL = 2, HYPHENATION_FREQUENCY_NORMAL_FAST = 3, HYPHENATION_FREQUENCY_FULL_FAST = 4;
    public static final int JUSTIFICATION_MODE_NONE = 0, JUSTIFICATION_MODE_INTER_WORD = 1, JUSTIFICATION_MODE_INTER_CHARACTER = 2;
    public static final float DEFAULT_LINESPACING_MULTIPLIER = 1f, DEFAULT_LINESPACING_ADDITION = 0f;
    public static final int TEXT_SELECTION_LAYOUT_LEFT_TO_RIGHT = 0, TEXT_SELECTION_LAYOUT_RIGHT_TO_LEFT = 1;

    /** the widest line, paragraphs split at newlines */
    public static float getDesiredWidth(CharSequence s, TextPaint p) { return getDesiredWidth(s, 0, s.length(), p); }
    public static float getDesiredWidth(CharSequence s, int start, int end, TextPaint p) {
        String t = s.toString(); float max = 0; int a = start;
        while (a <= end) { int nl = t.indexOf('\n', a); int e = nl < 0 || nl > end ? end : nl; max = Math.max(max, p.measureText(t, a, e)); if (e >= end) break; a = e + 1; }
        return max;
    }
    public static float getDesiredWidth(CharSequence s, int start, int end, TextPaint p, TextDirectionHeuristic d) { return getDesiredWidth(s, start, end, p); }

    public abstract int getLineCount();
    public abstract int getLineTop(int line);
    public abstract int getLineStart(int line);
    public abstract int getEllipsisCount(int line);
    public int getEllipsisStart(int line) { return 0; }
    public int getEllipsizedWidth() { return getWidth(); }
    public int getHeight() { return getLineTop(getLineCount()); }
    public int getWidth() { return 0; }
    public int getLineForOffset(int o) { return 0; }
    public int getLineForVertical(int v) { int n = getLineCount(); for (int l = 0; l < n; l++) if (v < getLineBottom(l)) return l; return Math.max(0, n - 1); }
    public int getLineEnd(int line) { return 0; }
    public int getLineVisibleEnd(int line) { int a = getLineStart(line), e = getLineEnd(line); CharSequence t = getText(); while (e > a && e <= t.length() && Character.isWhitespace(t.charAt(e - 1))) e--; return e; }
    public float getLineWidth(int line) { return 0; }
    public float getLineMax(int line) { return getLineWidth(line); }
    public float getLineLeft(int line) { return 0; }
    public float getLineRight(int line) { return getLineLeft(line) + getLineWidth(line); }
    public int getLineBottom(int line) { return getLineTop(line + 1); }
    public int getLineBaseline(int line) { return getLineBottom(line) - getLineDescent(line); }
    public int getLineAscent(int line) { return 0; }
    public int getLineDescent(int line) { return 0; }
    public int getLineBounds(int line, Rect r) { if (r != null) { r.left = 0; r.top = getLineTop(line); r.right = getWidth(); r.bottom = getLineBottom(line); } return getLineBaseline(line); }
    public boolean getLineContainsTab(int line) { CharSequence t = getText(); for (int k = getLineStart(line); k < Math.min(getLineEnd(line), t.length()); k++) if (t.charAt(k) == '\t') return true; return false; }
    public int getTopPadding() { return 0; }
    public int getBottomPadding() { return 0; }
    public float getPrimaryHorizontal(int o) { return 0; }
    public float getSecondaryHorizontal(int o) { return getPrimaryHorizontal(o); }
    public int getOffsetForHorizontal(int line, float h) { return getLineStart(line); }
    public int getOffsetToLeftOf(int o) { return Math.max(0, o - 1); }
    public int getOffsetToRightOf(int o) { return Math.min(getText().length(), o + 1); }
    public int getParagraphDirection(int line) { return DIR_LEFT_TO_RIGHT; }
    public final Alignment getParagraphAlignment(int line) { return getAlignment(); }
    public final int getParagraphLeft(int line) { return 0; }
    public final int getParagraphRight(int line) { return getWidth(); }
    public boolean isRtlCharAt(int o) { return false; }
    public boolean isFallbackLineSpacingEnabled() { return false; }
    public Alignment getAlignment() { return Alignment.ALIGN_NORMAL; }
    public float getSpacingMultiplier() { return 1f; }
    public float getSpacingAdd() { return 0f; }
    public TextPaint getPaint() { return null; }
    public CharSequence getText() { return ""; }
    public void draw(Canvas c) {}
    public void draw(Canvas c, Path highlight, android.graphics.Paint hp, int cursorOffset) { draw(c); }
    public void getCursorPath(int point, Path dest, CharSequence editing) {
        dest.reset(); int l = getLineForOffset(point); float x = getPrimaryHorizontal(point);
        dest.moveTo(x, getLineTop(l)); dest.lineTo(x, getLineBottom(l));
    }
    public void getSelectionPath(int start, int end, Path dest) {
        dest.reset(); if (start == end) return; if (end < start) { int t = start; start = end; end = t; }
        int a = getLineForOffset(start), b = getLineForOffset(end);
        for (int l = a; l <= b; l++) {
            float x0 = l == a ? getPrimaryHorizontal(start) : getLineLeft(l), x1 = l == b ? getPrimaryHorizontal(end) : getLineRight(l);
            dest.addRect(x0, getLineTop(l), x1, getLineBottom(l), Path.Direction.CW);
        }
    }
}
