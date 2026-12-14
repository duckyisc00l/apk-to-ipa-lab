package org.xmlpull.v1;

import java.util.HashMap;

/** Headless bench only (the iPhone build has the platform's own): hands out KXmlParser, here a pull parser over the JDK's StAX. */
public class XmlPullParserFactory {
    public static final String PROPERTY_NAME = "org.xmlpull.v1.XmlPullParserFactory";
    protected final HashMap<String, Boolean> features = new HashMap<String, Boolean>();
    protected XmlPullParserFactory() {}
    public static XmlPullParserFactory newInstance() throws XmlPullParserException { return new XmlPullParserFactory(); }
    public static XmlPullParserFactory newInstance(String classNames, Class context) throws XmlPullParserException { return new XmlPullParserFactory(); }
    public void setFeature(String name, boolean state) throws XmlPullParserException { features.put(name, state); }
    public boolean getFeature(String name) { Boolean b = features.get(name); return b != null && b; }
    public void setNamespaceAware(boolean a) { features.put(XmlPullParser.FEATURE_PROCESS_NAMESPACES, a); }
    public boolean isNamespaceAware() { return getFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES); }
    public void setValidating(boolean v) { features.put(XmlPullParser.FEATURE_VALIDATION, v); }
    public boolean isValidating() { return getFeature(XmlPullParser.FEATURE_VALIDATION); }
    public XmlPullParser newPullParser() throws XmlPullParserException {
        XmlPullParser p = new org.kxml2.io.KXmlParser();
        for (java.util.Map.Entry<String, Boolean> e : features.entrySet()) if (!e.getKey().equals(XmlPullParser.FEATURE_VALIDATION)) p.setFeature(e.getKey(), e.getValue());
        return p;
    }
}
