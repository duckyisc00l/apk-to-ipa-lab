package android.accounts;
import android.os.Bundle;
public class AccountAuthenticatorResponse implements android.os.Parcelable {
    AccountManager.Done mDone;
    AccountAuthenticatorResponse(AccountManager.Done d) { mDone = d; }
    public void onResult(Bundle b) { if (mDone != null) mDone.set(b, null); }
    public void onRequestContinued() {}
    public void onError(int code, String msg) { if (mDone != null) mDone.set(null, new AuthenticatorException(code + ": " + msg)); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
}
