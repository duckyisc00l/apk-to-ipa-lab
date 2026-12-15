package lab.droid.gms;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.*;
import android.os.*;
import java.util.*;
import lab.droid.*;

/**
 * A stand-in for Google Play services and the Play Store, in the style of microG (Apache-2.0): the app's own Play
 * services libraries talk to it through the same binders, intents and messages they use on Android, and it answers with
 * Apple's services. Location -> Core Location, Firebase Cloud Messaging -> APNs, Google Sign-In -> Sign in with Apple,
 * Play Billing -> StoreKit. Whatever needs Google's servers to vouch for the app or the user (Play Integrity,
 * SafetyNet, Google ID token checks, Play purchase checks) can't be done honestly here, so it fails cleanly and is
 * named in the run's notes ("droid-gms: ...") and the build report.
 */
public final class Gms implements Extensions.PackageProvider, Extensions.BinderProvider, Extensions.Outbound, Extensions.IntentHandler {
    public static final String GMS = "com.google.android.gms", VENDING = "com.android.vending";
    /** reported to the app: recent enough for every current Play services library */
    static final int GMS_VERSION = 250632035, VENDING_VERSION = 84522130;
    /** the public certificate Google signs Play services and the Play Store with (as microG reports it), so the app's
     *  client-side "is Play services genuine" check passes; nothing on Google's servers trusts it */
    static final String GOOGLE_CERT = "308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a";

    public static void install() {
        Gms g = new Gms();
        Extensions.addPackages(g); Extensions.addBinders(g); Extensions.addOutbound(g); Extensions.addIntentHandler(g);
        Push.install();
        Droid.log("droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)");
    }

    private static final Set<String> sNoted = new HashSet<String>();
    /** a Play services feature with no honest iPhone equivalent: noted once */
    public static void flag(String what) { synchronized (sNoted) { if (!sNoted.add(what)) return; } Droid.log("droid-gms: " + what); }
    static Extras ex() { return Extras.Holder.extras; }

    // ---- the "installed" Play services and Play Store packages ----
    public PackageInfo info(String pkg, int flags) {
        if (!GMS.equals(pkg) && !VENDING.equals(pkg)) return null;
        PackageInfo i = new PackageInfo();
        i.packageName = pkg;
        boolean g = GMS.equals(pkg);
        i.versionCode = g ? GMS_VERSION : VENDING_VERSION;
        i.versionName = g ? "25.06.32 (iPhone stand-in)" : "45.2.21 (iPhone stand-in)";
        ApplicationInfo a = new ApplicationInfo();
        a.packageName = pkg; a.enabled = true; a.flags = ApplicationInfo.FLAG_SYSTEM | ApplicationInfo.FLAG_INSTALLED;
        a.processName = pkg; a.targetSdkVersion = 35;
        i.applicationInfo = a;
        Signature s = new Signature(GOOGLE_CERT);
        i.signatures = new Signature[] { s };
        i.signingInfo = new SigningInfo(new Signature[] { s });
        i.firstInstallTime = i.lastUpdateTime = 1230768000000L;
        flag("client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)");
        return i;
    }

    // ---- bindService to Play services or the Play Store ----
    public IBinder bind(Intent i) {
        String pkg = i.getPackage() != null ? i.getPackage() : i.getComponent() != null ? i.getComponent().getPackageName() : null;
        if (!GMS.equals(pkg) && !VENDING.equals(pkg)) return null;
        String act = String.valueOf(i.getAction());
        if (act.equals("com.google.android.c2dm.intent.REGISTER")) return Push.messenger();
        if (act.equals("com.android.vending.billing.InAppBillingService.BIND")) return Billing.binder();
        if (act.contains("integrity") || act.contains("safetynet")) { flag("Play Integrity / SafetyNet asked for: not available on iPhone (Google's servers can't vouch for this app here), the app gets an error"); return null; }
        if (act.equals("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE")) return Referrer.binder();
        if (act.equals("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE")) return Review.binder();
        if (act.equals(AdId.ACTION)) return AdId.binder();
        if (act.endsWith(".START") || act.startsWith("com.google.android.gms")) return Broker.binder(act);
        flag("bind " + act + " (" + pkg + "): not available");
        return null;
    }

    // ---- startService / sendBroadcast to Play services ----
    public boolean send(Intent i, String how) {
        String pkg = i.getPackage() != null ? i.getPackage() : i.getComponent() != null ? i.getComponent().getPackageName() : null;
        if (!GMS.equals(pkg)) return false;
        String act = String.valueOf(i.getAction());
        if (act.equals("com.google.android.c2dm.intent.REGISTER") || act.equals("com.google.android.c2dm.intent.UNREGISTER") || act.equals("com.google.iid.TOKEN_REQUEST")) { Push.legacy(i); return true; }
        flag(how + " " + act + " to Play services: ignored");
        return true;
    }

    // ---- activities of Play services the app starts ----
    public boolean handle(Intent i, int requestCode, Activity from) {
        String act = i.getAction();
        if (act == null) return false;
        if (act.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !Droid.res.pkg.equals(i.getPackage())) { SignIn.start(i, requestCode, from); return true; }
        if (act.equals(Billing.BUY_ACTION)) { Billing.buy(i, requestCode, from); return true; }
        if (act.equals(Location.SETTINGS_ACTION)) { Location.settingsDialog(requestCode, from); return true; }
        if (act.equals(Review.ACTION)) { Review.show(requestCode, from); return true; }
        String pkg = i.getPackage() != null ? i.getPackage() : i.getComponent() != null ? i.getComponent().getPackageName() : null;
        if (GMS.equals(pkg)) {   // another Play services screen (settings, account picker...): finish it as cancelled
            flag("Play services screen " + act + ": not available, returned as cancelled");
            if (from != null && requestCode >= 0) from.deliverResult(requestCode, Activity.RESULT_CANCELED, null);
            return true;
        }
        return false;
    }

    // ---- calling the app's binders (callbacks) ----
    public interface Args { void write(Parcel p); }
    /** call method code on the app's binder; returns the reply (positioned after the exception header) or null */
    public static Parcel call(IBinder b, String descriptor, int code, Args args, boolean oneway) {
        if (b == null) return null;
        // a reply parcel even for one-way calls: in-process the app's stub runs here, and some stubs (ISignInCallbacks)
        // write their reply header whatever the flag says
        Parcel d = Parcel.obtain(), r = Parcel.obtain();
        try {
            d.writeInterfaceToken(descriptor);
            if (args != null) args.write(d);
            b.transact(code, d, r, oneway ? IBinder.FLAG_ONEWAY : 0);
            if (oneway) return null;
            r.setDataPosition(0); r.readException();
            return r;
        } catch (Throwable t) { Droid.log("droid-gms: callback " + descriptor + "#" + code + " failed: " + t); return null; }
    }
}
