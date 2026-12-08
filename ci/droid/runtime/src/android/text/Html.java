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
    /** Parses the HTML subset Android's Html handles into text with spans: bold, italic, underline, strike, links, colour, sizes, quotes, bullets, images. */
    public static Spanned fromHtml(String source, int flags, ImageGetter g, TagHandler h) {
        if (source == null) source = "";
        source = source.replaceAll("(?s)<!--.*?-->", "").replaceAll("<![^>]*>", "").replaceAll("<\\?[^>]*\\?>", "").replaceAll("(?is)<(script|style|head)[^>]*>.*?</\\1>", "");
        SpannableStringBuilder out = new SpannableStringBuilder();
        java.util.ArrayList<Object[]> open = new java.util.ArrayList<Object[]>();   // {tag, start, attrs}
        java.util.regex.Matcher m = TAG.matcher(source);
        int pos = 0;
        while (m.find()) {
            text(out, source.substring(pos, m.start()));
            pos = m.end();
            boolean close = !m.group(1).isEmpty();
            String tag = m.group(2).toLowerCase(java.util.Locale.ROOT), attrs = m.group(3);
            if (!close) {
                if (tag.equals("br")) { out.append('\n'); continue; }
                if (tag.equals("img")) {
                    String src = attr(attrs, "src"); android.graphics.drawable.Drawable d = g == null || src == null ? null : g.getDrawable(src);
                    int at = out.length(); out.append("\uFFFC");
                    if (d != null) out.setSpan(new android.text.style.ImageSpan(d, src), at, out.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    continue;
                }
                if (block(tag)) paragraph(out, tag.equals("li") ? 1 : (flags & 1) != 0 ? 1 : 2);
                if (tag.equals("li")) { out.append("\u2022 "); }
                if (h != null && !known(tag)) h.handleTag(true, tag, out, null);
                if (!m.group(4).isEmpty()) continue;   // self-closing
                open.add(new Object[]{tag, out.length(), attrs});
            } else {
                int i = open.size() - 1; while (i >= 0 && !open.get(i)[0].equals(tag)) i--;
                if (i < 0) { if (h != null && !known(tag)) h.handleTag(false, tag, out, null); continue; }
                Object[] o = open.remove(i);
                int st = (Integer) o[1], en = out.length();
                Object[] spans = spansFor(tag, (String) o[2]);
                for (Object sp : spans) if (en > st) out.setSpan(sp, st, en, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                if (block(tag)) paragraph(out, tag.equals("li") ? 1 : (flags & 1) != 0 ? 1 : 2);
                if (h != null && !known(tag)) h.handleTag(false, tag, out, null);
            }
        }
        text(out, source.substring(pos));
        int end = out.length(); while (end > 0 && out.charAt(end - 1) == '\n') end--;
        int start = 0; while (start < end && out.charAt(start) == '\n') start++;
        return new SpannedString(out.subSequence(start, end));
    }
    private static final java.util.regex.Pattern TAG = java.util.regex.Pattern.compile("<(/?)([a-zA-Z][a-zA-Z0-9]*)([^>]*?)(/?)>");
    private static boolean block(String t) { return t.equals("p") || t.equals("div") || t.equals("li") || t.equals("ul") || t.equals("ol") || t.equals("blockquote") || t.matches("h[1-6]"); }
    private static boolean known(String t) { return block(t) || INLINE.contains(t); }
    private static final java.util.Set<String> INLINE = new java.util.HashSet<String>(java.util.Arrays.asList("b", "strong", "i", "em", "cite", "dfn", "u", "ins", "s", "strike", "del", "a", "font", "span", "big", "small", "sup", "sub", "tt", "code", "br", "img", "html", "body"));
    private static void paragraph(SpannableStringBuilder out, int n) {
        if (out.length() == 0) return;
        int have = 0; for (int i = out.length() - 1; i >= 0 && out.charAt(i) == '\n'; i--) have++;
        for (; have < n; have++) out.append('\n');
    }
    private static void text(SpannableStringBuilder out, String raw) {
        if (raw.isEmpty()) return;
        String s = raw.replaceAll("\\s+", " ");
        if (s.startsWith(" ") && (out.length() == 0 || out.charAt(out.length() - 1) == '\n' || out.charAt(out.length() - 1) == ' ')) s = s.substring(1);
        if (s.isEmpty()) return;
        out.append(entities(s));
    }
    static String entities(String s) {
        if (s.indexOf('&') < 0) return s;
        s = s.replace("&nbsp;", "\u00A0").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&#39;", "'").replace("&apos;", "'").replace("&copy;", "\u00A9")
             .replace("&reg;", "\u00AE").replace("&mdash;", "\u2014").replace("&ndash;", "\u2013").replace("&hellip;", "\u2026").replace("&rsquo;", "\u2019").replace("&lsquo;", "\u2018")
             .replace("&ldquo;", "\u201C").replace("&rdquo;", "\u201D").replace("&bull;", "\u2022").replace("&euro;", "\u20AC");
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("&#(x?)([0-9a-fA-F]+);").matcher(s);
        StringBuffer b = new StringBuffer();
        while (m.find()) { int cp; try { cp = Integer.parseInt(m.group(2), m.group(1).isEmpty() ? 10 : 16); } catch (NumberFormatException e) { cp = '?'; } m.appendReplacement(b, java.util.regex.Matcher.quoteReplacement(new String(Character.toChars(cp)))); }
        m.appendTail(b);
        return b.toString().replace("&amp;", "&");
    }
    private static String attr(String attrs, String name) {
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?i)\\b" + name + "\\s*=\\s*(\"([^\"]*)\"|'([^']*)'|([^\\s>]+))").matcher(attrs);
        if (!m.find()) return null;
        return entities(m.group(2) != null ? m.group(2) : m.group(3) != null ? m.group(3) : m.group(4));
    }
    private static Object[] spansFor(String t, String attrs) {
        java.util.ArrayList<Object> r = new java.util.ArrayList<Object>();
        if (t.equals("b") || t.equals("strong")) r.add(new android.text.style.StyleSpan(android.graphics.Typeface.BOLD));
        else if (t.equals("i") || t.equals("em") || t.equals("cite") || t.equals("dfn")) r.add(new android.text.style.StyleSpan(android.graphics.Typeface.ITALIC));
        else if (t.equals("u") || t.equals("ins")) r.add(new android.text.style.UnderlineSpan());
        else if (t.equals("s") || t.equals("strike") || t.equals("del")) r.add(new android.text.style.StrikethroughSpan());
        else if (t.equals("big")) r.add(new android.text.style.RelativeSizeSpan(1.25f));
        else if (t.equals("small")) r.add(new android.text.style.RelativeSizeSpan(0.8f));
        else if (t.equals("sup")) r.add(new android.text.style.SuperscriptSpan());
        else if (t.equals("sub")) r.add(new android.text.style.SubscriptSpan());
        else if (t.equals("tt") || t.equals("code")) r.add(new android.text.style.TypefaceSpan("monospace"));
        else if (t.equals("blockquote")) r.add(new android.text.style.QuoteSpan());
        else if (t.equals("li")) r.add(new android.text.style.BulletSpan());
        else if (t.equals("a")) { String href = attr(attrs, "href"); if (href != null) r.add(new android.text.style.URLSpan(href)); }
        else if (t.length() == 2 && t.charAt(0) == 'h' && Character.isDigit(t.charAt(1))) {
            float[] sizes = { 1.5f, 1.4f, 1.3f, 1.2f, 1.1f, 1f };
            r.add(new android.text.style.RelativeSizeSpan(sizes[Math.min(5, Math.max(0, t.charAt(1) - '1'))]));
            r.add(new android.text.style.StyleSpan(android.graphics.Typeface.BOLD));
        }
        if (t.equals("font") || t.equals("span") || t.equals("p") || t.equals("div")) {
            String c = attr(attrs, "color");
            if (c == null) { String st = attr(attrs, "style"); if (st != null) { java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?i)(?:^|;)\\s*color\\s*:\\s*([^;]+)").matcher(st); if (m.find()) c = m.group(1).trim(); } }
            if (c != null) { try { r.add(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor(c))); } catch (RuntimeException ignored) {} }
            if (t.equals("font")) { String face = attr(attrs, "face"); if (face != null) r.add(new android.text.style.TypefaceSpan(face)); }
        }
        return r.toArray();
    }
    public static String toHtml(Spanned text) { return TextUtils.htmlEncode(text.toString()).replace("\n", "<br>\n"); }
    public static String toHtml(Spanned text, int option) { return toHtml(text); }
    public static String escapeHtml(CharSequence text) { return TextUtils.htmlEncode(text.toString()); }
}
