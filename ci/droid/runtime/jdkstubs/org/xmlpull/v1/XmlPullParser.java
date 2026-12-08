package org.xmlpull.v1;
/** Linux test build only: the iPhone build takes the real one from robovm-rt.jar. */
public interface XmlPullParser {
    int START_DOCUMENT = 0, END_DOCUMENT = 1, START_TAG = 2, END_TAG = 3, TEXT = 4;
    int next() throws XmlPullParserException, java.io.IOException;
    int getEventType() throws XmlPullParserException;
    String getName();
    String getText();
    int getDepth();
    int getAttributeCount();
    String getAttributeName(int i);
    String getAttributeValue(int i);
    String getAttributeValue(String ns, String name);
}
