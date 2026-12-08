package android.accounts;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import java.io.*;
import java.util.*;
import java.util.concurrent.TimeUnit;
import lab.droid.Droid;

/**
 * iPhone keeps no system-wide list of accounts, so this AccountManager holds only the accounts the app adds itself
 * (addAccountExplicitly), kept in the app's own data folder like Android's accounts.db. Google and other apps' accounts
 * never show. Calls that would ask another app's authenticator finish with an AuthenticatorException.
 */
public class AccountManager {
    public static final String KEY_ACCOUNT_NAME = "authAccount", KEY_ACCOUNT_TYPE = "accountType", KEY_AUTHTOKEN = "authtoken",
            KEY_INTENT = "intent", KEY_PASSWORD = "password", KEY_ACCOUNTS = "accounts", KEY_BOOLEAN_RESULT = "booleanResult",
            KEY_ERROR_CODE = "errorCode", KEY_ERROR_MESSAGE = "errorMessage", KEY_USERDATA = "userdata",
            KEY_ACCOUNT_AUTHENTICATOR_RESPONSE = "accountAuthenticatorResponse", KEY_ACCOUNT_MANAGER_RESPONSE = "accountManagerResponse",
            KEY_AUTH_FAILED_MESSAGE = "authFailedMessage", KEY_AUTH_TOKEN_LABEL = "authTokenLabelKey", KEY_CALLER_UID = "callerUid",
            KEY_CALLER_PID = "callerPid", KEY_ANDROID_PACKAGE_NAME = "androidPackageName", KEY_LAST_AUTHENTICATED_TIME = "lastAuthenticatedTime",
            LOGIN_ACCOUNTS_CHANGED_ACTION = "android.accounts.LOGIN_ACCOUNTS_CHANGED", ACTION_ACCOUNT_REMOVED = "android.accounts.action.ACCOUNT_REMOVED",
            AUTHENTICATOR_INTENT_ACTION = "android.accounts.AccountAuthenticator", AUTHENTICATOR_META_DATA_NAME = "android.accounts.AccountAuthenticator",
            AUTHENTICATOR_ATTRIBUTES_NAME = "account-authenticator", PACKAGE_NAME_KEY_LEGACY_VISIBLE = "android:accounts:key_legacy_visible",
            PACKAGE_NAME_KEY_LEGACY_NOT_VISIBLE = "android:accounts:key_legacy_not_visible";
    public static final int ERROR_CODE_REMOTE_EXCEPTION = 1, ERROR_CODE_NETWORK_ERROR = 3, ERROR_CODE_CANCELED = 4, ERROR_CODE_INVALID_RESPONSE = 5,
            ERROR_CODE_UNSUPPORTED_OPERATION = 6, ERROR_CODE_BAD_ARGUMENTS = 7, ERROR_CODE_BAD_REQUEST = 8, ERROR_CODE_BAD_AUTHENTICATION = 9,
            VISIBILITY_UNDEFINED = 0, VISIBILITY_VISIBLE = 1, VISIBILITY_USER_MANAGED_VISIBLE = 2, VISIBILITY_NOT_VISIBLE = 3,
            VISIBILITY_USER_MANAGED_NOT_VISIBLE = 4;

    /** One stored account: password, user data and cached tokens. */
    static final class Rec implements Serializable {
        private static final long serialVersionUID = 1L;
        String name, type, password; HashMap<String, String> data = new HashMap<String, String>(), tokens = new HashMap<String, String>();
    }

    private static AccountManager sInstance;
    private final Context mContext;
    private final LinkedHashMap<String, Rec> mAccounts = new LinkedHashMap<String, Rec>();
    private final Map<OnAccountsUpdateListener, Handler> mListeners = new LinkedHashMap<OnAccountsUpdateListener, Handler>();

    AccountManager(Context c) { mContext = c; load(); }
    public static synchronized AccountManager get(Context c) { if (sInstance == null) sInstance = new AccountManager(c); return sInstance; }

    private static String key(Account a) { return a.type + "\u0000" + a.name; }
    private File file() { return new File(Droid.be.dataDir(), "accounts.ser"); }
    @SuppressWarnings("unchecked") private void load() {
        File f = file();
        if (!f.isFile()) return;
        try { ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(f))); try { for (Rec r : (ArrayList<Rec>) in.readObject()) mAccounts.put(r.type + "\u0000" + r.name, r); } finally { in.close(); } }
        catch (Exception e) { Droid.log("accounts: could not read " + f + ": " + e); }
    }
    private void save() {
        File f = file(), tmp = new File(f.getPath() + ".tmp");
        try { ObjectOutputStream out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(tmp))); try { out.writeObject(new ArrayList<Rec>(mAccounts.values())); } finally { out.close(); } if (!tmp.renameTo(f)) { f.delete(); tmp.renameTo(f); } }
        catch (IOException e) { Droid.log("accounts: could not write " + f + ": " + e); }
    }
    private void changed() {
        save();
        final Account[] now = getAccounts();
        for (final Map.Entry<OnAccountsUpdateListener, Handler> e : new ArrayList<Map.Entry<OnAccountsUpdateListener, Handler>>(mListeners.entrySet())) {
            Runnable r = new Runnable() { public void run() { e.getKey().onAccountsUpdated(now); } };
            if (e.getValue() != null) e.getValue().post(r); else Droid.be.post(r, 0);
        }
    }

    public synchronized Account[] getAccounts() { Account[] out = new Account[mAccounts.size()]; int i = 0; for (Rec r : mAccounts.values()) out[i++] = new Account(r.name, r.type); return out; }
    public synchronized Account[] getAccountsByType(String type) { List<Account> l = new ArrayList<Account>(); for (Rec r : mAccounts.values()) if (type == null || type.equals(r.type)) l.add(new Account(r.name, r.type)); return l.toArray(new Account[0]); }
    public Account[] getAccountsByTypeForPackage(String type, String pkg) { return getAccountsByType(type); }
    public Account[] getAccountsAsUser(int user) { return getAccounts(); }
    public AuthenticatorDescription[] getAuthenticatorTypes() { return new AuthenticatorDescription[0]; }
    public synchronized boolean addAccountExplicitly(Account a, String password, Bundle userdata) {
        if (a == null || mAccounts.containsKey(key(a))) return false;
        Rec r = new Rec(); r.name = a.name; r.type = a.type; r.password = password;
        if (userdata != null) for (String k : userdata.keySet()) { Object v = userdata.get(k); r.data.put(k, v == null ? null : v.toString()); }
        mAccounts.put(key(a), r); changed(); return true;
    }
    public boolean addAccountExplicitly(Account a, String password, Bundle userdata, Map<String, Integer> visibility) { return addAccountExplicitly(a, password, userdata); }
    public synchronized boolean removeAccountExplicitly(Account a) { if (a == null || mAccounts.remove(key(a)) == null) return false; changed(); return true; }
    public AccountManagerFuture<Boolean> removeAccount(final Account a, AccountManagerCallback<Boolean> cb, Handler h) { Done<Boolean> d = new Done<Boolean>(cb, h); d.set(removeAccountExplicitly(a), null); return d; }
    public AccountManagerFuture<Bundle> removeAccount(Account a, Activity act, AccountManagerCallback<Bundle> cb, Handler h) { Bundle b = new Bundle(); b.putBoolean(KEY_BOOLEAN_RESULT, removeAccountExplicitly(a)); Done<Bundle> d = new Done<Bundle>(cb, h); d.set(b, null); return d; }
    public AccountManagerFuture<Account> renameAccount(Account a, String newName, AccountManagerCallback<Account> cb, Handler h) {
        Done<Account> d = new Done<Account>(cb, h); Account na = new Account(newName, a.type);
        synchronized (this) { Rec r = mAccounts.remove(key(a)); if (r == null) { d.set(null, new AuthenticatorException("no such account")); return d; } r.name = newName; mAccounts.put(key(na), r); }
        changed(); d.set(na, null); return d;
    }
    private synchronized Rec rec(Account a) { return a == null ? null : mAccounts.get(key(a)); }
    public String getPassword(Account a) { Rec r = rec(a); return r == null ? null : r.password; }
    public void setPassword(Account a, String p) { synchronized (this) { Rec r = rec(a); if (r == null) return; r.password = p; r.tokens.clear(); } save(); }
    public void clearPassword(Account a) { setPassword(a, null); }
    public String getUserData(Account a, String k) { Rec r = rec(a); return r == null ? null : r.data.get(k); }
    public void setUserData(Account a, String k, String v) { synchronized (this) { Rec r = rec(a); if (r == null) return; if (v == null) r.data.remove(k); else r.data.put(k, v); } save(); }
    public String peekAuthToken(Account a, String t) { Rec r = rec(a); return r == null ? null : r.tokens.get(t); }
    public void setAuthToken(Account a, String t, String v) { synchronized (this) { Rec r = rec(a); if (r == null) return; if (v == null) r.tokens.remove(t); else r.tokens.put(t, v); } save(); }
    public void invalidateAuthToken(String type, String token) {
        boolean any = false;
        synchronized (this) { if (token != null) for (Rec r : mAccounts.values()) if (type == null || type.equals(r.type)) any |= r.tokens.values().removeAll(Collections.singleton(token)); }
        if (any) save();
    }
    public String blockingGetAuthToken(Account a, String t, boolean notify) throws OperationCanceledException, IOException, AuthenticatorException { String v = peekAuthToken(a, t); if (v == null && rec(a) == null) throw new AuthenticatorException("no such account"); return v; }
    private AccountManagerFuture<Bundle> token(Account a, String t, AccountManagerCallback<Bundle> cb, Handler h) {
        Done<Bundle> d = new Done<Bundle>(cb, h); String v = peekAuthToken(a, t);
        if (v == null) { d.set(null, new AuthenticatorException(rec(a) == null ? "no such account" : "no saved token")); return d; }
        Bundle b = new Bundle(); b.putString(KEY_ACCOUNT_NAME, a.name); b.putString(KEY_ACCOUNT_TYPE, a.type); b.putString(KEY_AUTHTOKEN, v); d.set(b, null); return d;
    }
    public AccountManagerFuture<Bundle> getAuthToken(Account a, String t, Bundle o, Activity act, AccountManagerCallback<Bundle> cb, Handler h) { return token(a, t, cb, h); }
    public AccountManagerFuture<Bundle> getAuthToken(Account a, String t, boolean notify, AccountManagerCallback<Bundle> cb, Handler h) { return token(a, t, cb, h); }
    public AccountManagerFuture<Bundle> getAuthToken(Account a, String t, Bundle o, boolean notify, AccountManagerCallback<Bundle> cb, Handler h) { return token(a, t, cb, h); }
    public AccountManagerFuture<Bundle> getAuthTokenByFeatures(String type, String t, String[] f, Activity act, Bundle ao, Bundle o, AccountManagerCallback<Bundle> cb, Handler h) {
        Account[] l = getAccountsByType(type); if (l.length > 0) return token(l[0], t, cb, h);
        Done<Bundle> d = new Done<Bundle>(cb, h); d.set(null, new AuthenticatorException("no " + type + " account on this phone")); return d;
    }
    private <V> AccountManagerFuture<V> unsupported(String what, AccountManagerCallback<V> cb, Handler h) { Droid.missing("AccountManager." + what + " (iPhone has no system accounts)"); Done<V> d = new Done<V>(cb, h); d.set(null, new AuthenticatorException(what + " is not available on iPhone")); return d; }
    public AccountManagerFuture<Bundle> addAccount(String type, String t, String[] f, Bundle o, Activity act, AccountManagerCallback<Bundle> cb, Handler h) { return unsupported("addAccount", cb, h); }
    public AccountManagerFuture<Bundle> confirmCredentials(Account a, Bundle o, Activity act, AccountManagerCallback<Bundle> cb, Handler h) { return unsupported("confirmCredentials", cb, h); }
    public AccountManagerFuture<Bundle> updateCredentials(Account a, String t, Bundle o, Activity act, AccountManagerCallback<Bundle> cb, Handler h) { return unsupported("updateCredentials", cb, h); }
    public AccountManagerFuture<Bundle> editProperties(String type, Activity act, AccountManagerCallback<Bundle> cb, Handler h) { return unsupported("editProperties", cb, h); }
    public AccountManagerFuture<Boolean> hasFeatures(Account a, String[] f, AccountManagerCallback<Boolean> cb, Handler h) { Done<Boolean> d = new Done<Boolean>(cb, h); d.set(Boolean.FALSE, null); return d; }
    public AccountManagerFuture<Account[]> getAccountsByTypeAndFeatures(String type, String[] f, AccountManagerCallback<Account[]> cb, Handler h) { Done<Account[]> d = new Done<Account[]>(cb, h); d.set(f == null || f.length == 0 ? getAccountsByType(type) : new Account[0], null); return d; }
    public AccountManagerFuture<String> getAuthTokenLabel(String type, String t, AccountManagerCallback<String> cb, Handler h) { Done<String> d = new Done<String>(cb, h); d.set(t, null); return d; }
    public static Intent newChooseAccountIntent(Account sel, ArrayList<Account> allowed, String[] types, boolean always, String desc, String t, String[] f, Bundle o) { return new Intent("android.accounts.ChooseAccountActivity"); }
    public static Intent newChooseAccountIntent(Account sel, List<Account> allowed, String[] types, String desc, String t, String[] f, Bundle o) { return new Intent("android.accounts.ChooseAccountActivity"); }
    public int getAccountVisibility(Account a, String pkg) { return VISIBILITY_VISIBLE; }
    public boolean setAccountVisibility(Account a, String pkg, int v) { return rec(a) != null; }
    public Map<String, Integer> getPackagesAndVisibilityForAccount(Account a) { return new HashMap<String, Integer>(); }
    public Map<Account, Integer> getAccountsAndVisibilityForPackage(String pkg, String type) { Map<Account, Integer> m = new LinkedHashMap<Account, Integer>(); for (Account a : getAccountsByType(type)) m.put(a, VISIBILITY_VISIBLE); return m; }
    public boolean notifyAccountAuthenticated(Account a) { return rec(a) != null; }
    public String getPreviousName(Account a) { return null; }
    public synchronized void addOnAccountsUpdatedListener(final OnAccountsUpdateListener l, Handler h, boolean now) {
        if (l == null) throw new IllegalArgumentException("the listener is null");
        if (mListeners.containsKey(l)) throw new IllegalStateException("this listener is already added");
        mListeners.put(l, h);
        if (now) { final Account[] a = getAccounts(); Runnable r = new Runnable() { public void run() { l.onAccountsUpdated(a); } }; if (h != null) h.post(r); else Droid.be.post(r, 0); }
    }
    public void addOnAccountsUpdatedListener(OnAccountsUpdateListener l, Handler h, boolean now, String[] types) { addOnAccountsUpdatedListener(l, h, now); }
    public synchronized void removeOnAccountsUpdatedListener(OnAccountsUpdateListener l) { mListeners.remove(l); }

    /** A future that is always finished by the time the call returns; the callback runs on the handler or the main thread. */
    static final class Done<V> implements AccountManagerFuture<V> {
        final AccountManagerCallback<V> mCb; final Handler mHandler; V mValue; Exception mError; boolean mDone;
        Done(AccountManagerCallback<V> cb, Handler h) { mCb = cb; mHandler = h; }
        @SuppressWarnings("unchecked") void set(Object v, Exception e) {
            synchronized (this) { if (mDone) return; mValue = (V) v; mError = e; mDone = true; notifyAll(); }
            if (mCb != null) { Runnable r = new Runnable() { public void run() { mCb.run(Done.this); } }; if (mHandler != null) mHandler.post(r); else Droid.be.post(r, 0); }
        }
        public boolean cancel(boolean i) { return false; }
        public boolean isCancelled() { return false; }
        public synchronized boolean isDone() { return mDone; }
        public V getResult() throws OperationCanceledException, IOException, AuthenticatorException { return getResult(0, null); }
        public synchronized V getResult(long t, TimeUnit u) throws OperationCanceledException, IOException, AuthenticatorException {
            if (mError instanceof AuthenticatorException) throw (AuthenticatorException) mError;
            if (mError instanceof IOException) throw (IOException) mError;
            if (mError instanceof OperationCanceledException) throw (OperationCanceledException) mError;
            return mValue;
        }
    }
}
