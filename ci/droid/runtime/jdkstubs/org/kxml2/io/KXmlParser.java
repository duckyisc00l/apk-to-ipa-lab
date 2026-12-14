package org.kxml2.io;

import java.io.*;
import java.util.*;
import javax.xml.stream.*;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/**
 * Headless bench only (the iPhone build has the platform's real KXmlParser): an XmlPullParser over the JDK's StAX
 * reader, so apps that parse feeds, OPML or config XML with XmlPullParserFactory behave on the bench as on a phone.
 * DTDs and external entities are off, as the input is often from the network.
 */
public class KXmlParser implements XmlPullParser {
    private boolean namespaces, relaxed;
    private Reader reader; private InputStream stream; private String encoding;
    private XMLStreamReader x;
    private int type = START_DOCUMENT, depth;
    private String text, name, ns, prefix;
    private boolean pendingEnd;
    private final ArrayList<String[]> attrs = new ArrayList<String[]>();   // ns, local, prefix, value
    private final Map<String, String> entities = new HashMap<String, String>();

    public void setFeature(String f, boolean on) throws XmlPullParserException {
        if (FEATURE_PROCESS_NAMESPACES.equals(f)) namespaces = on;
        else if ("http://xmlpull.org/v1/doc/features.html#relaxed".equals(f)) relaxed = on;
    }
    public boolean getFeature(String f) { return FEATURE_PROCESS_NAMESPACES.equals(f) ? namespaces : "http://xmlpull.org/v1/doc/features.html#relaxed".equals(f) && relaxed; }
    public void setProperty(String n, Object v) throws XmlPullParserException {}
    public Object getProperty(String n) { return null; }
    public void setInput(Reader in) throws XmlPullParserException { reset(); reader = in; }
    public void setInput(InputStream in, String enc) throws XmlPullParserException { reset(); stream = in; encoding = enc; }
    private void reset() { x = null; reader = null; stream = null; type = START_DOCUMENT; depth = 0; text = name = ns = prefix = null; attrs.clear(); pendingEnd = false; }
    public String getInputEncoding() { return x != null && x.getEncoding() != null ? x.getEncoding() : encoding; }
    public void defineEntityReplacementText(String e, String r) { entities.put(e, r); }

    private void open() throws XmlPullParserException {
        if (x != null) return;
        try {
            XMLInputFactory f = XMLInputFactory.newInstance();
            f.setProperty(XMLInputFactory.IS_NAMESPACE_AWARE, namespaces);
            f.setProperty(XMLInputFactory.IS_COALESCING, true);
            f.setProperty(XMLInputFactory.SUPPORT_DTD, false);
            f.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
            f.setProperty(XMLInputFactory.IS_REPLACING_ENTITY_REFERENCES, true);
            if (reader != null) x = f.createXMLStreamReader(reader);
            else if (encoding != null) x = f.createXMLStreamReader(stream, encoding);
            else x = f.createXMLStreamReader(stream);
        } catch (XMLStreamException e) { throw new XmlPullParserException(e.getMessage(), this, e); }
    }

    public int next() throws XmlPullParserException, IOException {
        open();
        if (pushBack >= 0) return replay();
        if (type == END_TAG) depth--;
        attrs.clear(); text = null;
        StringBuilder sb = null;
        try {
            while (true) {
                if (!x.hasNext()) { if (sb != null) return text(sb); return type = END_DOCUMENT; }
                int e = x.next();
                switch (e) {
                    case XMLStreamConstants.CHARACTERS: case XMLStreamConstants.CDATA: case XMLStreamConstants.SPACE:
                        if (sb == null) sb = new StringBuilder(); sb.append(x.getText()); break;
                    case XMLStreamConstants.ENTITY_REFERENCE:
                        if (sb == null) sb = new StringBuilder(); String r = entities.get(x.getLocalName()); sb.append(r != null ? r : x.getText() != null ? x.getText() : ""); break;
                    case XMLStreamConstants.START_ELEMENT:
                        if (sb != null) { pushBack = e; return text(sb); }
                        return startTag();
                    case XMLStreamConstants.END_ELEMENT:
                        if (sb != null) { pushBack = e; return text(sb); }
                        return endTag();
                    case XMLStreamConstants.END_DOCUMENT:
                        if (sb != null) { pushBack = e; return text(sb); }
                        return type = END_DOCUMENT;
                    default: break;   // comments, processing instructions, DTD: next() skips them
                }
            }
        } catch (XMLStreamException e) { throw new XmlPullParserException(e.getMessage(), this, e); }
    }
    // StAX can't un-read, so an event seen while gathering text is replayed on the following call
    private int pushBack = -1;
    private int text(StringBuilder sb) { text = sb.toString(); return type = TEXT; }
    private int startTag() {
        depth++; type = START_TAG;
        name = x.getLocalName(); ns = x.getNamespaceURI(); prefix = x.getPrefix();
        if (!namespaces) { if (prefix != null && !prefix.isEmpty()) name = prefix + ":" + name; ns = ""; prefix = null; }
        if (ns == null) ns = "";
        for (int i = 0; i < x.getAttributeCount(); i++) {
            String an = x.getAttributeLocalName(i), ap = x.getAttributePrefix(i), au = x.getAttributeNamespace(i);
            if (!namespaces && ap != null && !ap.isEmpty()) { an = ap + ":" + an; au = ""; ap = null; }
            attrs.add(new String[] { au == null ? "" : au, an, ap, x.getAttributeValue(i) });
        }
        if (!namespaces) for (int i = 0; i < x.getNamespaceCount(); i++) { String p = x.getNamespacePrefix(i); attrs.add(new String[] { "", p == null || p.isEmpty() ? "xmlns" : "xmlns:" + p, null, x.getNamespaceURI(i) }); }
        return type;
    }
    private int endTag() {
        type = END_TAG;
        name = x.getLocalName(); ns = x.getNamespaceURI(); prefix = x.getPrefix();
        if (!namespaces) { if (prefix != null && !prefix.isEmpty()) name = prefix + ":" + name; ns = ""; prefix = null; }
        if (ns == null) ns = "";
        return type;
    }
    private int replay() throws XmlPullParserException {
        int e = pushBack; pushBack = -1;
        if (type == END_TAG) depth--;
        attrs.clear(); text = null;
        if (e == XMLStreamConstants.START_ELEMENT) return startTag();
        if (e == XMLStreamConstants.END_ELEMENT) return endTag();
        return type = END_DOCUMENT;
    }
    public int nextToken() throws XmlPullParserException, IOException { return next(); }

    public int getNamespaceCount(int d) { return x == null ? 0 : x.getNamespaceCount(); }
    public String getNamespacePrefix(int pos) { return x.getNamespacePrefix(pos); }
    public String getNamespaceUri(int pos) { return x.getNamespaceURI(pos); }
    public String getNamespace(String p) { if ("xml".equals(p)) return "http://www.w3.org/XML/1998/namespace"; return x == null ? null : x.getNamespaceContext().getNamespaceURI(p == null ? "" : p); }
    public int getDepth() { return depth; }
    public String getPositionDescription() { return TYPES[type] + (name != null ? " <" + name + ">" : "") + " @" + getLineNumber() + ":" + getColumnNumber(); }
    public int getLineNumber() { return x == null || x.getLocation() == null ? 1 : x.getLocation().getLineNumber(); }
    public int getColumnNumber() { return x == null || x.getLocation() == null ? 0 : x.getLocation().getColumnNumber(); }
    public boolean isWhitespace() throws XmlPullParserException { if (type != TEXT) throw new XmlPullParserException("not text"); return text.trim().isEmpty(); }
    public String getText() { return type == TEXT ? text : null; }
    public char[] getTextCharacters(int[] h) { if (text == null) { h[0] = h[1] = -1; return null; } h[0] = 0; h[1] = text.length(); return text.toCharArray(); }
    public String getNamespace() { return type == START_TAG || type == END_TAG ? ns : null; }
    public String getName() { return type == START_TAG || type == END_TAG ? name : null; }
    public String getPrefix() { return type == START_TAG || type == END_TAG ? prefix : null; }
    public boolean isEmptyElementTag() throws XmlPullParserException { return false; }
    public int getAttributeCount() { return type == START_TAG ? attrs.size() : -1; }
    public String getAttributeNamespace(int i) { return attrs.get(i)[0]; }
    public String getAttributeName(int i) { return attrs.get(i)[1]; }
    public String getAttributePrefix(int i) { return attrs.get(i)[2]; }
    public String getAttributeType(int i) { return "CDATA"; }
    public boolean isAttributeDefault(int i) { return false; }
    public String getAttributeValue(int i) { return attrs.get(i)[3]; }
    public String getAttributeValue(String n, String a) {
        for (String[] t : attrs) if (t[1].equals(a) && (n == null || n.equals(t[0]))) return t[3];
        return null;
    }
    public int getEventType() { return type; }
    public void require(int t, String n, String nm) throws XmlPullParserException {
        if (t != type || (n != null && !n.equals(getNamespace())) || (nm != null && !nm.equals(getName()))) throw new XmlPullParserException("expected " + TYPES[t] + " " + nm + " but was " + getPositionDescription(), this, null);
    }
    public String nextText() throws XmlPullParserException, IOException {
        if (type != START_TAG) throw new XmlPullParserException("nextText needs a start tag", this, null);
        int t = nextEvent(); String r = "";
        if (t == TEXT) { r = text; t = nextEvent(); }
        if (t != END_TAG) throw new XmlPullParserException("nextText: expected an end tag, " + getPositionDescription(), this, null);
        return r;
    }
    public int nextTag() throws XmlPullParserException, IOException {
        int t = nextEvent();
        if (t == TEXT && text.trim().isEmpty()) t = nextEvent();
        if (t != START_TAG && t != END_TAG) throw new XmlPullParserException("expected a tag, " + getPositionDescription(), this, null);
        return t;
    }
    private int nextEvent() throws XmlPullParserException, IOException { return next(); }
}
