package lab.droid;

import android.content.res.XmlResourceParser;
import java.util.*;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/**
 * XmlResourceParser over a resource XML tree from the build's bundle (layouts, menus, xml/, anim/...),
 * so app and library code that reads resources with a pull parser (menu inflaters, preference screens,
 * App Startup, transitions) gets the same events and attributes it would on Android.
 */
public final class TreeParser implements XmlResourceParser {
    private static final class Ev { final int type; final Map<String, Object> node; final int depth; final String text; Ev(int t, Map<String, Object> n, int d, String x) { type = t; node = n; depth = d; text = x; } }
    private final List<Ev> evs = new ArrayList<Ev>();
    private final String where;
    private int pos = 0;
    private Attrs attrs;

    public TreeParser(Map<String, Object> root, String where) {
        this.where = where;
        evs.add(new Ev(START_DOCUMENT, null, 0, null));
        if (root != null) walk(root, 1);
        evs.add(new Ev(END_DOCUMENT, null, 0, null));
        sync();
    }
    @SuppressWarnings("unchecked")
    private void walk(Map<String, Object> n, int depth) {
        evs.add(new Ev(START_TAG, n, depth, null));
        Object t = n.get("text"); if (t != null) evs.add(new Ev(TEXT, n, depth, t.toString()));
        Object k = n.get("children");
        if (k instanceof List) for (Object c : (List<Object>) k) if (c instanceof Map) walk((Map<String, Object>) c, depth + 1);
        evs.add(new Ev(END_TAG, n, depth, null));
    }
    private Ev cur() { return evs.get(pos); }
    private void sync() { Ev e = cur(); attrs = e.type == START_TAG ? new Attrs(name(e), Res.map(e.node.get("attrs"))) : null; }
    private static String name(Ev e) { return e.node == null ? null : String.valueOf(e.node.get("tag")); }
    /** the current element's attributes, for code that wants the runtime's own view of them */
    public Attrs lab$attrs() { return attrs != null ? attrs : new Attrs(null, null); }

    // ---- XmlPullParser ----
    public int next() throws XmlPullParserException { if (pos < evs.size() - 1) pos++; sync(); return cur().type; }
    public int nextToken() throws XmlPullParserException { return next(); }
    public int getEventType() { return cur().type; }
    public String getName() { int t = cur().type; return t == START_TAG || t == END_TAG ? name(cur()) : null; }
    public String getText() { return cur().type == TEXT ? cur().text : null; }
    public char[] getTextCharacters(int[] hl) { String t = getText(); if (t == null) { hl[0] = -1; hl[1] = -1; return null; } hl[0] = 0; hl[1] = t.length(); return t.toCharArray(); }
    public boolean isWhitespace() { String t = getText(); return t != null && t.trim().isEmpty(); }
    public int getDepth() { Ev e = cur(); return e.type == END_TAG ? e.depth : e.type == START_TAG ? e.depth : e.type == TEXT ? e.depth : 0; }
    public String getPositionDescription() { return where + " " + (getName() != null ? "<" + getName() + ">" : TYPES[cur().type]); }
    public int getLineNumber() { return -1; }
    public int getColumnNumber() { return -1; }
    public String getNamespace() { return ""; }
    public String getNamespace(String prefix) { return "android".equals(prefix) ? Attrs.NS_ANDROID : "app".equals(prefix) ? "http://schemas.android.com/apk/res-auto" : null; }
    public String getPrefix() { return null; }
    public boolean isEmptyElementTag() { return cur().type == START_TAG && pos + 1 < evs.size() && evs.get(pos + 1).type == END_TAG && evs.get(pos + 1).node == cur().node; }
    public int getNamespaceCount(int depth) { return 0; }
    public String getNamespacePrefix(int p) { return null; }
    public String getNamespaceUri(int p) { return null; }
    public void setFeature(String n, boolean s) {}
    public boolean getFeature(String n) { return false; }
    public void setProperty(String n, Object v) {}
    public Object getProperty(String n) { return null; }
    public void setInput(java.io.Reader in) throws XmlPullParserException { throw new XmlPullParserException("resource parser has no input to set"); }
    public void setInput(java.io.InputStream in, String enc) throws XmlPullParserException { throw new XmlPullParserException("resource parser has no input to set"); }
    public String getInputEncoding() { return "UTF-8"; }
    public void defineEntityReplacementText(String a, String b) {}
    public String getAttributePrefix(int i) { String ns = getAttributeNamespace(i); return Attrs.NS_ANDROID.equals(ns) ? "android" : ns != null ? "app" : null; }
    public String getAttributeType(int i) { return "CDATA"; }
    public boolean isAttributeDefault(int i) { return false; }
    public void require(int type, String ns, String name) throws XmlPullParserException {
        if (type != getEventType() || (name != null && !name.equals(getName()))) throw new XmlPullParserException("expected " + TYPES[type] + (name != null ? " " + name : "") + " at " + getPositionDescription());
    }
    public String nextText() throws XmlPullParserException {
        if (getEventType() != START_TAG) throw new XmlPullParserException("nextText: not at a start tag");
        int t = next();
        if (t == TEXT) { String s = getText(); t = next(); if (t != END_TAG) throw new XmlPullParserException("nextText: no end tag"); return s; }
        if (t == END_TAG) return "";
        throw new XmlPullParserException("nextText: element has children");
    }
    public int nextTag() throws XmlPullParserException {
        int t = next(); if (t == TEXT && isWhitespace()) t = next();
        if (t != START_TAG && t != END_TAG) throw new XmlPullParserException("expected a tag at " + getPositionDescription());
        return t;
    }
    public void close() {}

    // ---- AttributeSet (the current start tag's) ----
    private Attrs a() { return lab$attrs(); }
    public int getAttributeCount() { return attrs == null ? -1 : attrs.getAttributeCount(); }
    public String getAttributeName(int i) { return a().getAttributeName(i); }
    public String getAttributeNamespace(int i) { return a().getAttributeNamespace(i); }
    public String getAttributeValue(int i) { return a().getAttributeValue(i); }
    public String getAttributeValue(String ns, String n) { return a().getAttributeValue(ns, n); }
    public int getAttributeNameResource(int i) { return a().getAttributeNameResource(i); }
    public int getAttributeListValue(String ns, String n, String[] o, int d) { return a().getAttributeListValue(ns, n, o, d); }
    public boolean getAttributeBooleanValue(String ns, String n, boolean d) { return a().getAttributeBooleanValue(ns, n, d); }
    public int getAttributeResourceValue(String ns, String n, int d) { return a().getAttributeResourceValue(ns, n, d); }
    public int getAttributeIntValue(String ns, String n, int d) { return a().getAttributeIntValue(ns, n, d); }
    public int getAttributeUnsignedIntValue(String ns, String n, int d) { return a().getAttributeUnsignedIntValue(ns, n, d); }
    public float getAttributeFloatValue(String ns, String n, float d) { return a().getAttributeFloatValue(ns, n, d); }
    public int getAttributeListValue(int i, String[] o, int d) { return a().getAttributeListValue(i, o, d); }
    public boolean getAttributeBooleanValue(int i, boolean d) { return a().getAttributeBooleanValue(i, d); }
    public int getAttributeResourceValue(int i, int d) { return a().getAttributeResourceValue(i, d); }
    public int getAttributeIntValue(int i, int d) { return a().getAttributeIntValue(i, d); }
    public int getAttributeUnsignedIntValue(int i, int d) { return a().getAttributeUnsignedIntValue(i, d); }
    public float getAttributeFloatValue(int i, float d) { return a().getAttributeFloatValue(i, d); }
    public String getIdAttribute() { return a().getIdAttribute(); }
    public String getClassAttribute() { return a().getClassAttribute(); }
    public int getIdAttributeResourceValue(int d) { return a().getIdAttributeResourceValue(d); }
    public int getStyleAttribute() { return a().getStyleAttribute(); }
}
