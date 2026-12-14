package android.content;

public class ClipDescription {
    public static final String MIMETYPE_TEXT_PLAIN = "text/plain", MIMETYPE_TEXT_HTML = "text/html";
    private final CharSequence mLabel;
    public ClipDescription(CharSequence label) { mLabel = label; }
    public ClipDescription(CharSequence label, String[] types) { mLabel = label; }
    public CharSequence getLabel() { return mLabel; }
    public boolean hasMimeType(String t) { return t.startsWith("text/"); }
    public int getMimeTypeCount() { return 1; }
    public String getMimeType(int i) { return MIMETYPE_TEXT_PLAIN; }
}
