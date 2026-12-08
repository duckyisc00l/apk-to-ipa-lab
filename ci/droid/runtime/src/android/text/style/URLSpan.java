package android.text.style;

import android.view.View;

public class URLSpan extends ClickableSpan implements android.text.ParcelableSpan {
    private final String url;
    public URLSpan(String url) { this.url = url; }
    public URLSpan(android.os.Parcel p) { this((String) null); }
    public String getURL() { return url; }
    public void onClick(View widget) {
        android.content.Intent i = new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url));
        i.putExtra("com.android.browser.application_id", widget.getContext().getPackageName());
        try { widget.getContext().startActivity(i); } catch (RuntimeException e) { android.util.Log.w("URLSpan", "Actvity was not found for intent, " + i); }
    }
    public int getSpanTypeId() { return 11; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
