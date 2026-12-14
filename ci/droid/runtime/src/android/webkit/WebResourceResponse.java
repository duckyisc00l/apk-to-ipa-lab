package android.webkit;
public class WebResourceResponse {
    private String mMime, mEncoding, mReason = "OK"; private int mStatus = 200; private java.util.Map<String, String> mHeaders; private java.io.InputStream mData;
    public WebResourceResponse(String mime, String encoding, java.io.InputStream data) { mMime = mime; mEncoding = encoding; mData = data; }
    public WebResourceResponse(String mime, String encoding, int status, String reason, java.util.Map<String, String> headers, java.io.InputStream data) { this(mime, encoding, data); mStatus = status; mReason = reason; mHeaders = headers; }
    public String getMimeType() { return mMime; } public void setMimeType(String m) { mMime = m; }
    public String getEncoding() { return mEncoding; } public void setEncoding(String e) { mEncoding = e; }
    public int getStatusCode() { return mStatus; } public String getReasonPhrase() { return mReason; }
    public void setStatusCodeAndReasonPhrase(int s, String r) { mStatus = s; mReason = r; }
    public java.util.Map<String, String> getResponseHeaders() { return mHeaders; } public void setResponseHeaders(java.util.Map<String, String> h) { mHeaders = h; }
    public java.io.InputStream getData() { return mData; } public void setData(java.io.InputStream d) { mData = d; }
}
