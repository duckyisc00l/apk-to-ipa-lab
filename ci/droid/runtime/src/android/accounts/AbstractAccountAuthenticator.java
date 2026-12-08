package android.accounts;
import android.content.Context;
import android.os.Bundle;
/** The base class an app extends for its own account type. iPhone has no system account list, so the app's own authenticator is
 *  only called when the app calls it through AccountManager with its own type. */
public abstract class AbstractAccountAuthenticator {
    public static final String KEY_CUSTOM_TOKEN_EXPIRY = "android.accounts.expiry";
    final Context mContext;
    public AbstractAccountAuthenticator(Context c) { mContext = c; }
    public final android.os.IBinder getIBinder() { return new android.os.Binder(); }
    public abstract Bundle editProperties(AccountAuthenticatorResponse r, String type);
    public abstract Bundle addAccount(AccountAuthenticatorResponse r, String type, String tokenType, String[] features, Bundle options) throws NetworkErrorException;
    public abstract Bundle confirmCredentials(AccountAuthenticatorResponse r, Account a, Bundle options) throws NetworkErrorException;
    public abstract Bundle getAuthToken(AccountAuthenticatorResponse r, Account a, String tokenType, Bundle options) throws NetworkErrorException;
    public abstract String getAuthTokenLabel(String tokenType);
    public abstract Bundle updateCredentials(AccountAuthenticatorResponse r, Account a, String tokenType, Bundle options) throws NetworkErrorException;
    public abstract Bundle hasFeatures(AccountAuthenticatorResponse r, Account a, String[] features) throws NetworkErrorException;
    public Bundle getAccountRemovalAllowed(AccountAuthenticatorResponse r, Account a) throws NetworkErrorException { Bundle b = new Bundle(); b.putBoolean(AccountManager.KEY_BOOLEAN_RESULT, true); return b; }
    public Bundle getAccountCredentialsForCloning(AccountAuthenticatorResponse r, Account a) throws NetworkErrorException { return null; }
    public Bundle addAccountFromCredentials(AccountAuthenticatorResponse r, Account a, Bundle c) throws NetworkErrorException { return null; }
    public Bundle startAddAccountSession(AccountAuthenticatorResponse r, String type, String tokenType, String[] features, Bundle options) throws NetworkErrorException { return null; }
    public Bundle startUpdateCredentialsSession(AccountAuthenticatorResponse r, Account a, String tokenType, Bundle options) throws NetworkErrorException { return null; }
    public Bundle finishSession(AccountAuthenticatorResponse r, String type, Bundle session) throws NetworkErrorException { return null; }
    public Bundle isCredentialsUpdateSuggested(AccountAuthenticatorResponse r, Account a, String status) throws NetworkErrorException { return null; }
}
