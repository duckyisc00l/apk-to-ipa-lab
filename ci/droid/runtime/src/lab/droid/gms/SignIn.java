package lab.droid.gms;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.*;
import android.util.Base64;
import java.util.*;
import lab.droid.*;
import org.json.JSONObject;

/**
 * Google Sign-In on Sign in with Apple. The app's GoogleSignInClient starts Play services' sign-in screen; here that is
 * Apple's sign-in sheet, and the answer goes back as the GoogleSignInAccount the app expects: id = Apple's user id,
 * idToken = Apple's identity token (a JWT signed by Apple, audience = the app's bundle id), serverAuthCode = Apple's
 * authorization code. A server that checks the token with Google will refuse it: it has to check it with Apple instead.
 * Apple gives the email and name only on the first sign-in, so they are kept on the iPhone for later ones.
 */
final class SignIn extends Aidl {
    static final String DESC = "com.google.android.gms.auth.api.signin.internal.ISignInService",
            CALLBACKS = "com.google.android.gms.auth.api.signin.internal.ISignInCallbacks";
    static final int SIGN_IN_REQUIRED = 4, SIGN_IN_CANCELLED = 12501, SIGN_IN_FAILED = 12500;
    private static SignIn sInstance;
    private SignIn() { super(DESC); }
    static synchronized IBinder service() { if (sInstance == null) sInstance = new SignIn(); return sInstance; }
    static SharedPreferences prefs() { return Droid.app.getSharedPreferences("lab.gms.signin", 0); }

    /** what the app asked for (GoogleSignInOptions) */
    static final class Options {
        boolean idToken, authCode, email, profile; String serverClientId; List<String> scopes = new ArrayList<String>();
        static Options read(SafeParcel.R o) {
            Options r = new Options();
            if (o == null) { r.email = true; r.profile = true; return r; }
            List<SafeParcel.R> sc = o.objs(2);
            if (sc != null) for (SafeParcel.R s : sc) { String u = s.s(2); if (u != null) r.scopes.add(u); }
            r.idToken = o.b(4, false); r.authCode = o.b(5, false); r.serverClientId = o.s(7);
            r.email = r.scopes.contains("email") || r.idToken; r.profile = r.scopes.contains("profile");
            return r;
        }
    }

    // ---- the sign-in "screen" (SignInHubActivity starts it for result) ----
    static void start(Intent i, final int requestCode, final Activity from) {
        // SignInHubActivity puts the SignInConfiguration straight in the intent; older versions wrapped it in a Bundle
        Object cfg = i.getExtras() == null ? null : i.getExtras().get("config");
        if (cfg instanceof Bundle) cfg = ((Bundle) cfg).get("config");
        SafeParcel.R c = cfg instanceof Parcelable ? SafeParcel.of((Parcelable) cfg) : null;
        final Options o = Options.read(c == null ? null : c.obj(5));
        Gms.flag("Google Sign-In -> Sign in with Apple: the ID token is Apple's (check it on your server with Apple's keys, audience = the app's bundle id), not Google's");
        Extras x = Gms.ex();
        if (x == null) { fail(from, requestCode, SIGN_IN_FAILED); return; }
        x.appleSignIn(o.email, o.profile, new Extras.Done<String[]>() { public void done(String[] r) {
            if (r == null) { fail(from, requestCode, SIGN_IN_CANCELLED); return; }
            if (r[0] == null) { Droid.log("droid-gms: Sign in with Apple failed: " + (r.length > 6 ? r[6] : "")); fail(from, requestCode, SIGN_IN_FAILED); return; }
            try { succeed(from, requestCode, o, r); }
            catch (Throwable t) { Droid.report("Sign in with Apple result", t); fail(from, requestCode, SIGN_IN_FAILED); }
        }});
    }
    static void succeed(Activity from, int requestCode, Options o, String[] r) {
            remember(r);
            Object gsa = account(o, true);
            SafeParcel.W w = new SafeParcel.W();
            w.i(1, 1).s(4, email(r[0]));
            accountInto(w.obj(7), o, true).end();
            w.s(8, r[0]);   // userId: must not be empty
            Object sia = w.make("com.google.android.gms.auth.api.signin.SignInAccount");
            Intent out = new Intent();
            out.putExtra("signInAccount", (Parcelable) sia);
            out.putExtra("googleSignInAccount", (Parcelable) gsa);
            out.putExtra("googleSignInStatus", (Parcelable) SafeParcel.status(SafeParcel.SUCCESS, null).make());
            deliver(from, requestCode, Activity.RESULT_OK, out);
    }
    static void fail(Activity from, int requestCode, int code) {
        Intent out = new Intent(); out.putExtra("errorCode", code);
        out.putExtra("googleSignInStatus", (Parcelable) SafeParcel.status(code, code == SIGN_IN_CANCELLED ? "Sign in cancelled" : "Sign in failed").make());
        deliver(from, requestCode, code == SIGN_IN_CANCELLED ? Activity.RESULT_CANCELED : Activity.RESULT_OK, out);
    }
    static void deliver(final Activity from, final int requestCode, final int rc, final Intent out) {
        if (from == null || requestCode < 0) return;
        Droid.be.post(new Runnable() { public void run() { from.deliverResult(requestCode, rc, out); } }, 0);
    }

    // ---- the signed-in person, kept on the iPhone ----
    static synchronized void remember(String[] r) {
        SharedPreferences.Editor e = prefs().edit();
        String id = r[0];
        e.putString("id", id).putString("token", r[1]).putString("code", r[2]).putLong("at", System.currentTimeMillis());
        if (r[3] != null) e.putString("email." + id, r[3]);
        if (r[4] != null) e.putString("given." + id, r[4]);
        if (r[5] != null) e.putString("family." + id, r[5]);
        e.apply();
    }
    static String email(String id) { return prefs().getString("email." + id, null); }
    static boolean signedIn() { return prefs().getString("id", null) != null; }
    /** Apple's token is good for 10 minutes; past that the app has to sign in again to get a fresh one */
    static boolean fresh() { return System.currentTimeMillis() - prefs().getLong("at", 0) < 9 * 60 * 1000L; }
    static long expiry(String token, long at) {
        try {
            String[] parts = token.split("\\.");
            JSONObject j = new JSONObject(new String(Base64.decode(parts[1], Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING), "UTF-8"));
            long exp = j.optLong("exp", 0);
            if (exp > 0) return exp;
        } catch (Throwable t) { }
        return at / 1000 + 600;
    }
    static Object account(Options o, boolean withToken) { SafeParcel.W w = new SafeParcel.W(); accountInto(w, o, withToken); return w.make("com.google.android.gms.auth.api.signin.GoogleSignInAccount"); }
    static SafeParcel.W accountInto(SafeParcel.W w, Options o, boolean withToken) {
        SharedPreferences p = prefs();
        String id = p.getString("id", ""), given = p.getString("given." + id, null), family = p.getString("family." + id, null);
        String name = given == null ? family : family == null ? given : given + " " + family;
        String token = p.getString("token", null);
        long at = p.getLong("at", System.currentTimeMillis());
        w.i(1, 3).s(2, id);
        if (withToken && o.idToken && token != null) w.s(3, token);
        w.s(4, email(id)).s(5, name);
        if (withToken && o.authCode) w.s(7, p.getString("code", null));
        w.l(8, token != null ? expiry(token, at) : at / 1000 + 600);
        w.s(9, id);
        List<String> scopes = new ArrayList<String>(o.scopes);
        if (scopes.isEmpty()) { scopes.add("openid"); }
        w.objs(10, scopes, new SafeParcel.W.Item<String>() { public void write(SafeParcel.W into, String s) { into.i(1, 1).s(2, s); } });
        w.s(11, given).s(12, family);
        return w;
    }

    // ---- ISignInService: silent sign-in, sign out, revoke ----
    boolean call(int code, Parcel data, Parcel reply) {
        if (code < 101 || code > 103) return false;
        IBinder cb = data.readStrongBinder();
        SafeParcel.R opts = SafeParcel.readIn(data);
        reply.writeNoException();
        final Options o = Options.read(opts);
        if (code == 101) {
            final boolean ok = signedIn() && (!o.idToken && !o.authCode || fresh());
            Gms.call(cb, CALLBACKS, 101, new Gms.Args() { public void write(Parcel p) {
                if (ok) { p.writeInt(1); SafeParcel.W w = new SafeParcel.W(p); accountInto(w, o, true); w.end(); } else p.writeInt(0);
                SafeParcel.status(ok ? SafeParcel.SUCCESS : SIGN_IN_REQUIRED, ok ? null : "Sign in with Apple needed").writeIn(p);
            }}, true);
            return true;
        }
        SharedPreferences.Editor e = prefs().edit().remove("id").remove("token").remove("code").remove("at");
        if (code == 103) {
            String id = prefs().getString("id", null);
            if (id != null) e.remove("email." + id).remove("given." + id).remove("family." + id);
            Gms.flag("revokeAccess: Sign in with Apple is only revoked from your server (Apple's revoke endpoint) or by the person in Settings > Apple ID; cleared on the iPhone");
        }
        e.apply();
        Gms.call(cb, CALLBACKS, code, new Gms.Args() { public void write(Parcel p) { SafeParcel.status(SafeParcel.SUCCESS, null).writeIn(p); } }, true);
        return true;
    }
}
