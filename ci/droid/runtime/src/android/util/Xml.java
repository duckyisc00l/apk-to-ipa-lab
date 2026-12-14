package android.util;

import java.io.*;
import org.xmlpull.v1.XmlPullParser;

/**
 * android.util.Xml. asAttributeSet is what AppCompat's menu inflater and the preference and transition inflaters use
 * to read a resource parser's attributes; the runtime's resource parsers are already AttributeSets.
 */
public class Xml {
    public static final String FEATURE_RELAXED = "http://xmlpull.org/v1/doc/features.html#relaxed";
    public enum Encoding { US_ASCII("US-ASCII"), UTF_8("UTF-8"), UTF_16("UTF-16"), ISO_8859_1("ISO-8859-1"); final String expatName; Encoding(String n) { expatName = n; } }

    public static AttributeSet asAttributeSet(XmlPullParser parser) {
        return parser instanceof AttributeSet ? (AttributeSet) parser : new PullAttrs(parser);
    }

    /** a fresh pull parser: KXmlParser where the platform has it (the iPhone build's runtime does) */
    public static XmlPullParser newPullParser() {
        try {
            XmlPullParser p = (XmlPullParser) Class.forName("org.kxml2.io.KXmlParser").newInstance();
            p.setFeature(XmlPullParser.FEATURE_PROCESS_DOCDECL, true);
            p.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true);
            return p;
        } catch (Throwable t) { lab.droid.Droid.missing("android.util.Xml.newPullParser (no pull parser here)"); throw new UnsupportedOperationException("no XML pull parser", t); }
    }
    public static XmlPullParser newFastPullParser() { return newPullParser(); }
    /** Android's XML writer (preferences, backups, exports): the Java library's own where it has one, as on Android */
    public static org.xmlpull.v1.XmlSerializer newSerializer() {
        try { return (org.xmlpull.v1.XmlSerializer) Class.forName("org.kxml2.io.KXmlSerializer").newInstance(); }
        catch (Throwable t) { return new lab.droid.XmlWriter(); }
    }
    public static org.xmlpull.v1.XmlSerializer newFastSerializer() { return newSerializer(); }
    public static org.xmlpull.v1.XmlSerializer resolveSerializer(java.io.OutputStream out) throws IOException { org.xmlpull.v1.XmlSerializer s = newSerializer(); s.setOutput(out, "UTF-8"); return s; }
    public static org.xmlpull.v1.XmlSerializer newBinarySerializer() { return newSerializer(); }
    public static XmlPullParser resolvePullParser(InputStream in) throws IOException {
        XmlPullParser p = newPullParser();
        try { p.setInput(in, "UTF-8"); } catch (Exception e) { throw new IOException(e); }
        return p;
    }

    public static void parse(String xml, org.xml.sax.ContentHandler h) throws org.xml.sax.SAXException {
        try { reader(h).parse(new org.xml.sax.InputSource(new StringReader(xml))); } catch (IOException e) { throw new RuntimeException(e); }
    }
    public static void parse(Reader in, org.xml.sax.ContentHandler h) throws IOException, org.xml.sax.SAXException { reader(h).parse(new org.xml.sax.InputSource(in)); }
    public static void parse(InputStream in, Encoding enc, org.xml.sax.ContentHandler h) throws IOException, org.xml.sax.SAXException {
        org.xml.sax.InputSource s = new org.xml.sax.InputSource(in); if (enc != null) s.setEncoding(enc.expatName); reader(h).parse(s);
    }
    public static Encoding findEncodingByName(String name) throws UnsupportedEncodingException {
        if (name == null) return Encoding.UTF_8;
        for (Encoding e : Encoding.values()) if (e.expatName.equalsIgnoreCase(name)) return e;
        throw new UnsupportedEncodingException(name);
    }
    private static org.xml.sax.XMLReader reader(org.xml.sax.ContentHandler h) throws org.xml.sax.SAXException {
        try {
            javax.xml.parsers.SAXParserFactory f = javax.xml.parsers.SAXParserFactory.newInstance(); f.setNamespaceAware(true);
            org.xml.sax.XMLReader r = f.newSAXParser().getXMLReader(); r.setContentHandler(h); return r;
        } catch (javax.xml.parsers.ParserConfigurationException e) { throw new org.xml.sax.SAXException(e); }
    }

    /** AttributeSet over any pull parser's current tag (values are read as written; no resource lookups) */
    static final class PullAttrs implements AttributeSet {
        final XmlPullParser p; PullAttrs(XmlPullParser p) { this.p = p; }
        public int getAttributeCount() { return p.getAttributeCount(); }
        public String getAttributeName(int i) { return p.getAttributeName(i); }
        public String getAttributeValue(int i) { return p.getAttributeValue(i); }
        public String getAttributeValue(String ns, String name) { return p.getAttributeValue(ns, name); }
        public String getAttributeNamespace(int i) { return p.getAttributeNamespace(i); }
        public String getPositionDescription() { return p.getPositionDescription(); }
        public int getAttributeNameResource(int i) { return 0; }
        public int getAttributeListValue(String ns, String a, String[] o, int d) { return list(getAttributeValue(ns, a), o, d); }
        public boolean getAttributeBooleanValue(String ns, String a, boolean d) { return bool(getAttributeValue(ns, a), d); }
        public int getAttributeResourceValue(String ns, String a, int d) { return d; }
        public int getAttributeIntValue(String ns, String a, int d) { return num(getAttributeValue(ns, a), d); }
        public int getAttributeUnsignedIntValue(String ns, String a, int d) { return num(getAttributeValue(ns, a), d); }
        public float getAttributeFloatValue(String ns, String a, float d) { return flt(getAttributeValue(ns, a), d); }
        public int getAttributeListValue(int i, String[] o, int d) { return list(getAttributeValue(i), o, d); }
        public boolean getAttributeBooleanValue(int i, boolean d) { return bool(getAttributeValue(i), d); }
        public int getAttributeResourceValue(int i, int d) { return d; }
        public int getAttributeIntValue(int i, int d) { return num(getAttributeValue(i), d); }
        public int getAttributeUnsignedIntValue(int i, int d) { return num(getAttributeValue(i), d); }
        public float getAttributeFloatValue(int i, float d) { return flt(getAttributeValue(i), d); }
        public String getIdAttribute() { return getAttributeValue(null, "id"); }
        public String getClassAttribute() { return getAttributeValue(null, "class"); }
        public int getIdAttributeResourceValue(int d) { return d; }
        public int getStyleAttribute() { return 0; }
        private static int list(String v, String[] o, int d) { if (v == null || o == null) return d; for (int i = 0; i < o.length; i++) if (o[i].equals(v)) return i; return d; }
        private static boolean bool(String v, boolean d) { return v == null ? d : "true".equalsIgnoreCase(v); }
        private static int num(String v, int d) { if (v == null) return d; try { return v.startsWith("0x") || v.startsWith("#") ? (int) Long.parseLong(v.substring(v.startsWith("#") ? 1 : 2), 16) : Integer.parseInt(v); } catch (NumberFormatException e) { return d; } }
        private static float flt(String v, float d) { if (v == null) return d; try { return Float.parseFloat(v); } catch (NumberFormatException e) { return d; } }
    }
}
