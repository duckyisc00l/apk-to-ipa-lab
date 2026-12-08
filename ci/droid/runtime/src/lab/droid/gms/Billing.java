package lab.droid.gms;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.*;
import java.util.*;
import lab.droid.*;
import org.json.*;

/**
 * Google Play Billing on StoreKit. The app's Billing Library binds to the Play Store's IInAppBillingService; this answers
 * it with App Store products (the same product ids must be set up in App Store Connect), buys through StoreKit's payment
 * sheet, and reports purchases in Play's JSON form. A purchase's token is its StoreKit transaction id; there is no
 * Google signature (purchases must be checked on the developer's server with Apple, using the transaction id or the
 * App Store receipt), and acknowledging or consuming a purchase finishes its StoreKit transaction.
 */
final class Billing extends Aidl {
    static final String DESC = "com.android.vending.billing.IInAppBillingService", BUY_ACTION = "lab.gms.BILLING_BUY",
            UPDATED = "com.android.vending.billing.PURCHASES_UPDATED";
    static final int OK = 0, USER_CANCELED = 1, SERVICE_UNAVAILABLE = 2, BILLING_UNAVAILABLE = 3, ITEM_UNAVAILABLE = 4, DEVELOPER_ERROR = 5, ERROR = 6, ITEM_ALREADY_OWNED = 7, ITEM_NOT_OWNED = 8;
    private static Billing sInstance;
    private Billing() { super(DESC); }
    static synchronized IBinder binder() { start(); if (sInstance == null) sInstance = new Billing(); return sInstance; }

    // ---- StoreKit transactions -> stored purchases ----
    private static boolean sStarted;
    private static final Map<String, JSONObject> sProducts = new HashMap<String, JSONObject>();
    /** a buy in progress: product id -> {requestCode, activity} */
    private static final Map<String, Object[]> sBuying = new HashMap<String, Object[]>();
    static SharedPreferences prefs() { return Droid.app.getSharedPreferences("lab.gms.billing", 0); }
    static synchronized void start() {
        if (sStarted) return;
        Extras x = Gms.ex(); if (x == null) return;
        sStarted = true;
        Gms.flag("Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple");
        x.storeObserve(new Extras.StoreSink() {
            public void transaction(String productId, int quantity, String txn, String orig, long timeMs, int state, String error) { Billing.transaction(productId, quantity, txn, orig, timeMs, state, error); }
            public void restoreFinished(String error) { Droid.log("droid-gms: App Store restore finished" + (error == null ? "" : ": " + error)); }
        });
    }
    static void transaction(String productId, int quantity, String txn, String orig, long timeMs, int state, String error) {
        if (state == 0) return;   // purchasing: the sheet is up
        Object[] buying;
        synchronized (sBuying) { buying = sBuying.remove(productId); }
        if (state == 2) {   // failed or cancelled
            if (buying != null) finishBuy(buying, "cancelled".equals(error) ? USER_CANCELED : ERROR, error, null);
            return;
        }
        JSONObject p = purchase(productId, quantity, txn, orig, timeMs, state == 4);
        if (state == 1 || state == 3) {
            JSONObject old = byToken(p.optString("purchaseToken"));
            // restored purchases, and renewals of a subscription the app already acknowledged, need nothing more from the app
            if (state == 3 || old != null && old.optBoolean("acknowledged")) {
                try { p.put("acknowledged", true); } catch (JSONException e) { }
                Extras x = Gms.ex(); if (x != null && txn != null) x.storeFinish(txn);
            }
            save(p);
        }
        ArrayList<String> data = new ArrayList<String>(); data.add(p.toString());
        if (buying != null) { finishBuy(buying, OK, null, data); return; }
        // a purchase that finished outside a buy (approved Ask to Buy, an interrupted purchase, a renewal): Play broadcasts it
        Intent i = new Intent(UPDATED); i.setPackage(Droid.res.pkg);
        i.putExtras(lists(OK, "", data));
        Droid.app.sendBroadcast(i);
    }
    static JSONObject purchase(String productId, int quantity, String txn, String orig, long timeMs, boolean pending) {
        JSONObject p = new JSONObject();
        try {
            String type = type(productId);
            String token = "subs".equals(type) && orig != null ? orig : txn;
            p.put("orderId", "APPLE." + (txn == null ? "pending" : txn));
            p.put("packageName", Droid.res.pkg);
            p.put("productId", productId);
            p.put("productIds", new JSONArray().put(productId));
            p.put("purchaseTime", timeMs);
            p.put("purchaseState", pending ? 4 : 0);
            p.put("purchaseToken", token == null ? "pending." + productId : token);
            p.put("quantity", Math.max(1, quantity));
            p.put("acknowledged", false);
            p.put("autoRenewing", "subs".equals(type));
            String acct = prefs().getString("account." + productId, null);
            if (acct != null) p.put("obfuscatedAccountId", acct);
            p.put("appStoreTransactionId", txn);
            p.put("appStoreOriginalTransactionId", orig);
        } catch (JSONException e) { }
        return p;
    }
    static String type(String productId) {
        JSONObject d = sProducts.get(productId);
        if (d != null) return d.optString("type", "inapp");
        return prefs().getString("type." + productId, "inapp");
    }
    static synchronized void save(JSONObject p) { prefs().edit().putString("p." + p.optString("purchaseToken"), p.toString()).apply(); }
    static synchronized List<JSONObject> owned(String type) {
        List<JSONObject> out = new ArrayList<JSONObject>();
        for (Map.Entry<String, ?> e : prefs().getAll().entrySet()) {
            if (!e.getKey().startsWith("p.")) continue;
            try { JSONObject p = new JSONObject(String.valueOf(e.getValue())); if (type == null || type.equals(type(p.optString("productId")))) out.add(p); } catch (JSONException x) { }
        }
        return out;
    }
    static synchronized JSONObject byToken(String token) {
        String s = prefs().getString("p." + token, null);
        try { return s == null ? null : new JSONObject(s); } catch (JSONException e) { return null; }
    }
    static Bundle result(int code, String msg) { Bundle b = new Bundle(); b.putInt("RESPONSE_CODE", code); b.putString("DEBUG_MESSAGE", msg == null ? "" : msg); return b; }
    static Bundle lists(int code, String msg, List<String> data) {
        Bundle b = result(code, msg);
        ArrayList<String> items = new ArrayList<String>(), sigs = new ArrayList<String>(), d = new ArrayList<String>(data);
        for (String s : data) { try { items.add(new JSONObject(s).optString("productId")); } catch (JSONException e) { items.add(""); } sigs.add(""); }
        b.putStringArrayList("INAPP_PURCHASE_ITEM_LIST", items);
        b.putStringArrayList("INAPP_PURCHASE_DATA_LIST", d);
        b.putStringArrayList("INAPP_DATA_SIGNATURE_LIST", sigs);
        if (data.size() == 1) { b.putString("INAPP_PURCHASE_DATA", data.get(0)); b.putString("INAPP_DATA_SIGNATURE", ""); }
        return b;
    }
    static void finishBuy(Object[] buying, int code, String msg, List<String> data) {
        final int request = (Integer) buying[0]; final Activity from = (Activity) buying[1];
        final Intent out = new Intent();
        out.putExtras(data == null ? result(code, msg) : lists(code, msg == null ? "" : msg, data));
        final int rc = code == OK ? Activity.RESULT_OK : Activity.RESULT_CANCELED;
        if (from != null) Droid.be.post(new Runnable() { public void run() { from.deliverResult(request, rc, out); } }, 0);
    }

    // ---- product details: App Store products in Play's JSON (both ProductDetails and the older SkuDetails keys) ----
    static void details(final String type, final ArrayList<String> ids, final Extras.Done<Bundle> done) {
        Extras x = Gms.ex();
        if (x == null) { done.done(result(BILLING_UNAVAILABLE, "StoreKit unavailable")); return; }
        x.storeProducts(ids.toArray(new String[0]), new Extras.Done<List<String[]>>() { public void done(List<String[]> ps) {
            if (ps == null) { done.done(result(SERVICE_UNAVAILABLE, "App Store products could not be loaded")); return; }
            ArrayList<String> list = new ArrayList<String>();
            for (String[] p : ps) {
                boolean sub = p[6] != null;
                if (sub != "subs".equals(type)) continue;   // a product of the other kind isn't listed for this query, as on Play
                try {
                    JSONObject j = new JSONObject();
                    long micros = Long.parseLong(p[4]);
                    j.put("productId", p[0]).put("type", type).put("title", p[1] + " (" + Res.str(Droid.res.manifest.get("label")) + ")").put("name", p[1]).put("description", p[2])
                     .put("skuDetailsToken", "apple:" + p[0]).put("packageName", Droid.res.pkg)
                     .put("price", p[3]).put("price_amount_micros", micros).put("price_currency_code", p[5]);
                    if (sub) {
                        j.put("subscriptionPeriod", p[6]);
                        JSONObject phase = new JSONObject().put("formattedPrice", p[3]).put("priceAmountMicros", micros).put("priceCurrencyCode", p[5])
                                .put("billingPeriod", p[6]).put("billingCycleCount", 0).put("recurrenceMode", 1);
                        JSONObject offer = new JSONObject().put("basePlanId", "apple").put("offerIdToken", "apple:" + p[0]).put("offerTags", new JSONArray())
                                .put("pricingPhases", new JSONArray().put(phase));
                        j.put("subscriptionOfferDetails", new JSONArray().put(offer));
                    } else {
                        j.put("oneTimePurchaseOfferDetails", new JSONObject().put("formattedPrice", p[3]).put("priceAmountMicros", micros).put("priceCurrencyCode", p[5]).put("offerIdToken", "apple:" + p[0]));
                    }
                    sProducts.put(p[0], j);
                    prefs().edit().putString("type." + p[0], type).apply();
                    list.add(j.toString());
                } catch (JSONException e) { }
            }
            Bundle b = result(OK, ""); b.putStringArrayList("DETAILS_LIST", list);
            done.done(b);
        }});
    }
    /** wait (off the main thread) for an asynchronous answer: the Billing Library calls these from its own threads */
    static Bundle await(final String type, final ArrayList<String> ids) {
        final Bundle[] r = new Bundle[1];
        final Object lock = new Object();
        Droid.be.post(new Runnable() { public void run() {
            details(type, ids, new Extras.Done<Bundle>() { public void done(Bundle b) { synchronized (lock) { r[0] = b; lock.notifyAll(); } } });
        }}, 0);
        long end = System.currentTimeMillis() + 30000;
        synchronized (lock) { while (r[0] == null && System.currentTimeMillis() < end) { try { lock.wait(500); } catch (InterruptedException e) { break; } } }
        return r[0] != null ? r[0] : result(SERVICE_UNAVAILABLE, "App Store didn't answer");
    }

    // ---- the buy "activity" (BUY_INTENT points here) ----
    static void buy(Intent i, int requestCode, Activity from) {
        String sku = i.getStringExtra("sku"), acct = i.getStringExtra("accountId");
        Extras x = Gms.ex();
        Object[] b = { requestCode, from };
        if (x == null || !x.storeCanPay()) { finishBuy(b, BILLING_UNAVAILABLE, "In-app purchases are turned off on this iPhone", null); return; }
        if ("inapp".equals(type(sku))) {
            for (JSONObject p : owned("inapp")) if (sku.equals(p.optString("productId")) && p.optInt("purchaseState") == 0) {
                ArrayList<String> d = new ArrayList<String>(); d.add(p.toString());
                finishBuy(b, ITEM_ALREADY_OWNED, "Item already owned", null); return;
            }
        }
        synchronized (sBuying) { sBuying.put(sku, b); }
        if (acct != null) prefs().edit().putString("account." + sku, acct).apply();
        x.storeBuy(sku, 1, acct);
    }

    boolean call(int code, Parcel data, Parcel reply) throws Exception {
        switch (code) {
            case 1: case 6: case 10: {   // isBillingSupported(api, pkg, type) / isPromoEligible / isBillingSupportedExtraParams(api, pkg, type, Bundle)
                int api = data.readInt(); data.readString(); String type = data.readString();
                reply.writeNoException();
                Extras x = Gms.ex();
                reply.writeInt(x == null ? BILLING_UNAVAILABLE : api < 3 ? BILLING_UNAVAILABLE : OK);
                return true;
            }
            case 2: case 901: {   // getSkuDetails(api, pkg, type, Bundle) / getSkuDetailsExtraParams(api, pkg, type, Bundle, Bundle)
                data.readInt(); data.readString(); String type = data.readString();
                Bundle skus = data.readInt() != 0 ? Bundle.CREATOR.createFromParcel(data) : null;
                ArrayList<String> ids = skus == null ? null : skus.getStringArrayList("ITEM_ID_LIST");
                Bundle out = ids == null || ids.isEmpty() ? result(DEVELOPER_ERROR, "SKU bundle must contain sku list") : await(type, ids);
                reply.writeNoException(); reply.writeInt(1); out.writeToParcel(reply, 0);
                return true;
            }
            case 3: case 8: case 7: {   // getBuyIntent(api, pkg, sku, type, payload) / ExtraParams(..., Bundle) / ToReplaceSkus(api, pkg, List, sku, type, payload)
                data.readInt(); data.readString();
                String sku, type;
                if (code == 7) { data.createStringArrayList(); sku = data.readString(); type = data.readString(); }
                else { sku = data.readString(); type = data.readString(); }
                data.readString();
                Bundle extra = code == 8 && data.readInt() != 0 ? Bundle.CREATOR.createFromParcel(data) : null;
                Intent buy = new Intent(BUY_ACTION); buy.setPackage(Gms.VENDING); buy.putExtra("sku", sku); buy.putExtra("type", type);
                if (extra != null && extra.getString("accountId") != null) buy.putExtra("accountId", extra.getString("accountId"));
                if (type != null) prefs().edit().putString("type." + sku, type).apply();
                Bundle out = result(OK, "");
                out.putParcelable("BUY_INTENT", PendingIntent.getActivity(Droid.app, 0, buy, PendingIntent.FLAG_IMMUTABLE));
                reply.writeNoException(); reply.writeInt(1); out.writeToParcel(reply, 0);
                return true;
            }
            case 4: case 11: case 9: {   // getPurchases(api, pkg, type, token) / getPurchasesExtraParams(..., Bundle) / getPurchaseHistory(..., Bundle)
                data.readInt(); data.readString(); String type = data.readString();
                ArrayList<String> d = new ArrayList<String>();
                for (JSONObject p : owned(type)) d.add(p.toString());
                restoreOnce(d.isEmpty());
                Bundle out = lists(OK, "", d);
                if (code == 9) { out.putStringArrayList("INAPP_PURCHASE_ITEM_LIST", out.getStringArrayList("INAPP_PURCHASE_ITEM_LIST")); }
                reply.writeNoException(); reply.writeInt(1); out.writeToParcel(reply, 0);
                return true;
            }
            case 5: case 12: {   // consumePurchase(api, pkg, token) / consumePurchaseExtraParams(api, pkg, token, Bundle)
                data.readInt(); data.readString(); String token = data.readString();
                int r = consume(token);
                reply.writeNoException();
                if (code == 5) reply.writeInt(r); else { reply.writeInt(1); result(r, "").writeToParcel(reply, 0); }
                return true;
            }
            case 902: {   // acknowledgePurchase(api, pkg, token, Bundle)
                data.readInt(); data.readString(); String token = data.readString();
                int r = acknowledge(token);
                reply.writeNoException(); reply.writeInt(1); result(r, "").writeToParcel(reply, 0);
                return true;
            }
            case 1201: case 1301: case 2101: case 1601: {   // showInAppMessages / getBillingConfig / initialize / getAlternativeBillingOnlyDialogIntent (api, pkg, Bundle, callback)
                int api = data.readInt(); data.readString(); if (data.readInt() != 0) Bundle.CREATOR.createFromParcel(data);
                IBinder cb = data.readStrongBinder();
                reply.writeNoException();
                final Bundle out;
                String cbDesc;
                if (code == 1201) { out = null; cbDesc = "com.android.vending.billing.IInAppBillingServiceCallback"; }
                else if (code == 1301) { out = result(OK, ""); out.putString("BILLING_CONFIG", new JSONObject().put("countryCode", Locale.getDefault().getCountry()).toString()); cbDesc = "com.android.vending.billing.IInAppBillingGetBillingConfigCallback"; }
                else if (code == 2101) { out = result(OK, ""); out.putInt("BILLING_API_VERSION_KEY", api); cbDesc = "com.android.vending.billing.IInAppBillingInitializeCallback"; }
                else { out = result(BILLING_UNAVAILABLE, "not available"); cbDesc = "com.android.vending.billing.IInAppBillingGetAlternativeBillingOnlyDialogIntentCallback"; }
                Gms.call(cb, cbDesc, 1, new Gms.Args() { public void write(Parcel p) { if (out == null) p.writeInt(0); else { p.writeInt(1); out.writeToParcel(p, 0); } } }, true);
                return true;
            }
            case 1401: case 1501: case 1701: case 1801: case 1901: {   // alternative billing / external offers: not offered on iPhone
                data.readInt(); data.readString(); if (data.readInt() != 0) Bundle.CREATOR.createFromParcel(data);
                IBinder cb = data.readStrongBinder(); reply.writeNoException();
                Gms.flag("alternative billing / external offers: not available on iPhone (the App Store handles payment)");
                String[] names = { "IsAlternativeBillingOnlyAvailable", "CreateAlternativeBillingOnlyToken", "IsExternalPaymentAvailable", "CreateExternalPaymentReportingDetails", "GetExternalPaymentDialogIntent" };
                int k = code == 1401 ? 0 : code == 1501 ? 1 : code == 1701 ? 2 : code == 1801 ? 3 : 4;
                final Bundle out = result(BILLING_UNAVAILABLE, "not available on iPhone");
                Gms.call(cb, "com.android.vending.billing.IInAppBilling" + names[k] + "Callback", 1, new Gms.Args() { public void write(Parcel p) { p.writeInt(1); out.writeToParcel(p, 0); } }, true);
                return true;
            }
            case 801: {   // getPriceChangeConfirmationIntent
                reply.writeNoException(); reply.writeInt(1); result(ITEM_UNAVAILABLE, "price changes are confirmed by the App Store").writeToParcel(reply, 0); return true;
            }
        }
        return false;
    }
    /** Play gives a fresh install the person's purchases; StoreKit has to be asked to restore them, once per install */
    static void restoreOnce(boolean nothingKept) {
        if (!nothingKept || prefs().getBoolean("restored", false)) return;
        prefs().edit().putBoolean("restored", true).apply();
        final Extras x = Gms.ex(); if (x == null) return;
        Gms.flag("Purchases on a fresh install: asked the App Store to restore them once (subscriptions and non-consumables); they arrive as purchase updates");
        Droid.be.post(new Runnable() { public void run() { x.storeRestore(); } }, 0);
    }
    static synchronized int consume(String token) {
        JSONObject p = byToken(token);
        if (p == null) return ITEM_NOT_OWNED;
        Extras x = Gms.ex(); String txn = p.optString("appStoreTransactionId", null);
        if (x != null && txn != null) x.storeFinish(txn);
        prefs().edit().remove("p." + token).apply();
        return OK;
    }
    static synchronized int acknowledge(String token) {
        JSONObject p = byToken(token);
        if (p == null) return ITEM_NOT_OWNED;
        Extras x = Gms.ex(); String txn = p.optString("appStoreTransactionId", null);
        if (x != null && txn != null) x.storeFinish(txn);
        try { p.put("acknowledged", true); } catch (JSONException e) { }
        save(p);
        return OK;
    }
}
