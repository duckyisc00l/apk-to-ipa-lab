package android.webkit;

import java.util.List;

/** A copy of a WebView's history, as Android's copyBackForwardList gives. */
public class WebBackForwardList implements Cloneable, java.io.Serializable {
    private final List<WebHistoryItem> mItems; private final int mCurrent;
    WebBackForwardList(List<WebHistoryItem> items, int current) { mItems = items; mCurrent = current; }
    public synchronized WebHistoryItem getCurrentItem() { return mCurrent >= 0 && mCurrent < mItems.size() ? mItems.get(mCurrent) : null; }
    public synchronized int getCurrentIndex() { return mCurrent; }
    public synchronized WebHistoryItem getItemAtIndex(int index) { return index >= 0 && index < mItems.size() ? mItems.get(index) : null; }
    public synchronized int getSize() { return mItems.size(); }
    @Override protected synchronized WebBackForwardList clone() { return new WebBackForwardList(new java.util.ArrayList<WebHistoryItem>(mItems), mCurrent); }
}
