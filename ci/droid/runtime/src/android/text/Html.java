package android.text;

/** HTML to text: tags dropped, <br> and </p> become line breaks, entities decoded. (Bold/links aren't drawn yet.) */
public class Html {
    public static final int FROM_HTML_MODE_LEGACY = 0, FROM_HTML_MODE_COMPACT = 63, TO_HTML_PARAGRAPH_LINES_CONSECUTIVE = 0, TO_HTML_PARAGRAPH_LINES_INDIVIDUAL = 1;
    public static final int FROM_HTML_SEPARATOR_LINE_BREAK_PARAGRAPH = 1, FROM_HTML_OPTION_USE_CSS_COLORS = 256;
    public interface ImageGetter { android.graphics.drawable.Drawable getDrawable(String source); }
    public interface TagHandler { void handleTag(boolean opening, String tag, Editable output, org.xml.sax.XMLReader xmlReader); }
    public static Spanned fromHtml(String source) { return fromHtml(source, FROM_HTML_MODE_LEGACY); }
    public static Spanned fromHtml(String source, int flags) { return fromHtml(source, flags, null, null); }
    public static Spanned fromHtml(String source, ImageGetter g, TagHandler h) { return fromHtml(source, FROM_HTML_MODE_LEGACY, g, h); }
    public static Spanned fromHtml(String source, int flags, ImageGetter g, TagHandler h) {
        if (source == null) source = "";
        String s = source.replaceAll("(?i)<br\\s*/?>", "\n").replaceAll("(?i)</p>\\s*", "\n\n").replaceAll("(?i)</div>", "\n").replaceAll("(?i)<li>", "• ").replaceAll("(?i)</li>", "\n")
                .replaceAll("(?s)<!--.*?-->", "").replaceAll("<[^>]*>", "");
        s = s.replace("&nbsp;", " ").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&#39;", "'").replace("&apos;", "'").replace("&copy;", "©").replace("&amp;", "&");
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("&#(x?)([0-9a-fA-F]+);").matcher(s);
        StringBuffer b = new StringBuffer();
        while (m.find()) m.appendReplacement(b, java.util.regex.Matcher.quoteReplacement(String.valueOf((char) Integer.parseInt(m.group(2), m.group(1).isEmpty() ? 10 : 16))));
        m.appendTail(b);
        String out = b.toString().replaceAll("\n{3,}", "\n\n");
        while (out.endsWith("\n")) out = out.substring(0, out.length() - 1);
        return new SpannedString(out);
    }
    public static String toHtml(Spanned text) { return TextUtils.htmlEncode(text.toString()).replace("\n", "<br>\n"); }
    public static String toHtml(Spanned text, int option) { return toHtml(text); }
    public static String escapeHtml(CharSequence text) { return TextUtils.htmlEncode(text.toString()); }
}
