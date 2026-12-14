package android.content;

import android.net.Uri;
import android.os.Bundle;

/** The result of one ContentProviderOperation: the inserted row's Uri, the number of rows touched, or a call's extras. */
public class ContentProviderResult implements android.os.Parcelable {
    public final Uri uri;
    public final Integer count;
    public final Bundle extras;
    public final Throwable exception;
    public ContentProviderResult(Uri uri) { this.uri = uri; count = null; extras = null; exception = null; }
    public ContentProviderResult(int count) { uri = null; this.count = count; extras = null; exception = null; }
    public ContentProviderResult(Bundle extras) { uri = null; count = null; this.extras = extras; exception = null; }
    public ContentProviderResult(Throwable e) { uri = null; count = null; extras = null; exception = e; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public String toString() { return uri != null ? "ContentProviderResult(uri=" + uri + ")" : count != null ? "ContentProviderResult(count=" + count + ")" : "ContentProviderResult(extras=" + extras + ")"; }
}
