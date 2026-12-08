package android.util;

import org.xmlpull.v1.XmlPullParser;

/** android.util.Xml: attribute sets over resource parsers (the runtime's parsers are attribute sets already). */
public final class Xml {
    private Xml() {}
    public static String FEATURE_RELAXED = "http://xmlpull.org/v1/doc/features.html#relaxed";
    public static AttributeSet asAttributeSet(XmlPullParser parser) {
        if (parser instanceof AttributeSet) return (AttributeSet) parser;
        throw new UnsupportedOperationException("attribute set over a plain XML parser is not supported on this runtime");
    }
    public enum Encoding { US_ASCII, UTF_8, UTF_16, ISO_8859_1 }
}
