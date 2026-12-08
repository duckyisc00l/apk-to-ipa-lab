package android.accounts;
import android.os.Bundle;
public class AccountAuthenticatorActivity extends android.app.Activity {
    private AccountAuthenticatorResponse mResponse; private Bundle mResult;
    public final void setAccountAuthenticatorResult(Bundle b) { mResult = b; }
    protected void onCreate(Bundle b) { super.onCreate(b); mResponse = getIntent() == null ? null : (AccountAuthenticatorResponse) getIntent().getParcelableExtra(AccountManager.KEY_ACCOUNT_AUTHENTICATOR_RESPONSE); }
    public void finish() { if (mResponse != null) { if (mResult != null) mResponse.onResult(mResult); else mResponse.onError(AccountManager.ERROR_CODE_CANCELED, "canceled"); mResponse = null; } super.finish(); }
}
