package android.text.style;

public class LineBreakConfigSpan {
    private final android.graphics.text.LineBreakConfig config;
    public LineBreakConfigSpan(android.graphics.text.LineBreakConfig c) { config = c; }
    public android.graphics.text.LineBreakConfig getLineBreakConfig() { return config; }
    public static LineBreakConfigSpan createNoBreakSpan() { return new LineBreakConfigSpan(new android.graphics.text.LineBreakConfig.Builder().setLineBreakStyle(android.graphics.text.LineBreakConfig.LINE_BREAK_STYLE_NO_BREAK).build()); }
    public static LineBreakConfigSpan createNoHyphenationSpan() { return new LineBreakConfigSpan(new android.graphics.text.LineBreakConfig.Builder().setHyphenation(android.graphics.text.LineBreakConfig.HYPHENATION_DISABLED).build()); }
}
