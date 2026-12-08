package android.graphics.text;

/** Line-breaking preferences (CJK strictness, phrase breaking). Text on the iPhone wraps by Core Text; these are kept. */
public final class LineBreakConfig {
    public static final int LINE_BREAK_STYLE_UNSPECIFIED = -1, LINE_BREAK_STYLE_NONE = 0, LINE_BREAK_STYLE_LOOSE = 1,
        LINE_BREAK_STYLE_NORMAL = 2, LINE_BREAK_STYLE_STRICT = 3, LINE_BREAK_STYLE_NO_BREAK = 4, LINE_BREAK_STYLE_AUTO = 5;
    public static final int LINE_BREAK_WORD_STYLE_UNSPECIFIED = -1, LINE_BREAK_WORD_STYLE_NONE = 0, LINE_BREAK_WORD_STYLE_PHRASE = 1,
        LINE_BREAK_WORD_STYLE_AUTO = 2;
    public static final int HYPHENATION_UNSPECIFIED = -1, HYPHENATION_DISABLED = 0, HYPHENATION_ENABLED = 1;
    public static final LineBreakConfig NONE = new LineBreakConfig(LINE_BREAK_STYLE_NONE, LINE_BREAK_WORD_STYLE_NONE, HYPHENATION_UNSPECIFIED);
    private final int style, wordStyle, hyphenation;
    private LineBreakConfig(int style, int wordStyle, int hyphenation) { this.style = style; this.wordStyle = wordStyle; this.hyphenation = hyphenation; }
    public static LineBreakConfig getLineBreakConfig(int style, int wordStyle) { return new LineBreakConfig(style, wordStyle, HYPHENATION_UNSPECIFIED); }
    public int getLineBreakStyle() { return style; }
    public int getLineBreakWordStyle() { return wordStyle; }
    public int getHyphenation() { return hyphenation; }
    public LineBreakConfig merge(LineBreakConfig o) {
        if (o == null) return this;
        return new LineBreakConfig(o.style == LINE_BREAK_STYLE_UNSPECIFIED ? style : o.style, o.wordStyle == LINE_BREAK_WORD_STYLE_UNSPECIFIED ? wordStyle : o.wordStyle, o.hyphenation == HYPHENATION_UNSPECIFIED ? hyphenation : o.hyphenation);
    }
    public boolean equals(Object o) { if (!(o instanceof LineBreakConfig)) return false; LineBreakConfig c = (LineBreakConfig) o; return c.style == style && c.wordStyle == wordStyle && c.hyphenation == hyphenation; }
    public int hashCode() { return (style * 31 + wordStyle) * 31 + hyphenation; }
    public static final class Builder {
        private int style = LINE_BREAK_STYLE_UNSPECIFIED, wordStyle = LINE_BREAK_WORD_STYLE_UNSPECIFIED, hyphenation = HYPHENATION_UNSPECIFIED;
        public Builder() {}
        public Builder setLineBreakStyle(int s) { style = s; return this; }
        public Builder setLineBreakWordStyle(int s) { wordStyle = s; return this; }
        public Builder setHyphenation(int h) { hyphenation = h; return this; }
        public Builder merge(LineBreakConfig c) { if (c != null) { if (c.style != LINE_BREAK_STYLE_UNSPECIFIED) style = c.style; if (c.wordStyle != LINE_BREAK_WORD_STYLE_UNSPECIFIED) wordStyle = c.wordStyle; if (c.hyphenation != HYPHENATION_UNSPECIFIED) hyphenation = c.hyphenation; } return this; }
        public Builder reset(LineBreakConfig c) { style = LINE_BREAK_STYLE_UNSPECIFIED; wordStyle = LINE_BREAK_WORD_STYLE_UNSPECIFIED; hyphenation = HYPHENATION_UNSPECIFIED; return merge(c); }
        public LineBreakConfig build() { return new LineBreakConfig(style, wordStyle, hyphenation); }
    }
}
