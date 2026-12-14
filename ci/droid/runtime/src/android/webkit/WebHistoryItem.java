package android.webkit;

/** One page in a WebView's history, as Android's. */
public class WebHistoryItem implements Cloneable {
    private final String mUrl, mTitle;
    WebHistoryItem(String url, String title) { mUrl = url; mTitle = title; }
    @Deprecated public int getId() { return mUrl != null ? mUrl.hashCode() : 0; }
    public String getUrl() { return mUrl; }
    public String getOriginalUrl() { return mUrl; }
    public String getTitle() { return mTitle; }
    public android.graphics.Bitmap getFavicon() { return null; }
    @Override protected WebHistoryItem clone() { return new WebHistoryItem(mUrl, mTitle); }
}
