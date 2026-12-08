package lab.droid.gms;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.*;
import lab.droid.Droid;

/**
 * Play In-App Review (com.google.android.play:review) on Apple's rating prompt (SKStoreReviewController). Like Google's,
 * Apple's prompt is rationed by the system: asking doesn't always show it, and the app is never told whether it did.
 */
final class Review extends Aidl {
    static final String DESC = "com.google.android.play.core.inappreview.protocol.IInAppReviewService",
        CALLBACK = "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback",
        ACTION = "lab.droid.gms.REVIEW";
    private Review() { super(DESC); }
    static IBinder binder() { return new Review(); }
    boolean call(int code, Parcel data, Parcel reply) {
        // requestInAppReview(String packageName, in Bundle extras, IInAppReviewServiceCallback callback), oneway
        data.readString();
        if (data.readInt() != 0) Bundle.CREATOR.createFromParcel(data);
        IBinder cb = data.readStrongBinder();
        Bundle b = new Bundle();
        Intent show = new Intent(ACTION); show.setPackage(Gms.VENDING);
        b.putParcelable("confirmation_intent", PendingIntent.getActivity(Droid.app, 0, show, PendingIntent.FLAG_IMMUTABLE));
        b.putBoolean("is_review_no_op", false);
        if (cb != null) for (int c : new int[] { 2, 1 }) {   // onGetLaunchReviewFlowInfo(in Bundle)
            Parcel p = Parcel.obtain(); p.writeInterfaceToken(CALLBACK); p.writeInt(1); b.writeToParcel(p, 0);
            try { if (cb.transact(c, p, Parcel.obtain(), IBinder.FLAG_ONEWAY)) break; } catch (Exception e) { Droid.log("droid-gms: review callback failed: " + e); break; }
        }
        if (reply != null) reply.writeNoException();
        return true;
    }
    /** the app launched the review flow: ask iPhone for its rating prompt, and finish as Google's does (always OK) */
    static void show(int requestCode, Activity from) {
        if (Gms.ex() != null) Gms.ex().storeReview();
        Gms.flag("In-app review: Apple's rating prompt (iPhone decides when it shows, like Google Play does)");
        if (from != null && requestCode >= 0) from.deliverResult(requestCode, Activity.RESULT_OK, null);
    }
}
