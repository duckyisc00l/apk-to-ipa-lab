package org.xmlpull.v1;
/** Linux test build only: the iPhone build takes the real one from robovm-rt.jar. */
public class XmlPullParserException extends Exception {
    protected Throwable detail; protected int row = -1, column = -1;
    public XmlPullParserException(String s) { super(s); }
    public XmlPullParserException(String msg, XmlPullParser parser, Throwable chain) { super(msg, chain); detail = chain; }
    public Throwable getDetail() { return detail; }
    public int getLineNumber() { return row; }
    public int getColumnNumber() { return column; }
}
