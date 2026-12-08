package android.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.*;

/**
 * A reply field on a notification action. iPhone notifications here carry no text field, so no reply ever arrives from
 * the system; the results helpers still work, as apps use them to pass replies through their own intents.
 */
public final class RemoteInput implements Parcelable {
    public static final String RESULTS_CLIP_LABEL = "android.remoteinput.results", EXTRA_RESULTS_DATA = "android.remoteinput.resultsData";
    static final String EXTRA_DATA_TYPE_RESULTS_DATA = "android.remoteinput.dataTypeResultsData", EXTRA_RESULTS_SOURCE = "android.remoteinput.resultsSource";
    public static final int SOURCE_FREE_FORM_INPUT = 0, SOURCE_CHOICE = 1;
    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO = 0, EDIT_CHOICES_BEFORE_SENDING_DISABLED = 1, EDIT_CHOICES_BEFORE_SENDING_ENABLED = 2;
    private final String mKey; private final CharSequence mLabel; private final CharSequence[] mChoices; private final boolean mFreeForm; private final int mEdit;
    private final Bundle mExtras; private final Set<String> mMimeTypes;
    RemoteInput(String key, CharSequence label, CharSequence[] choices, boolean freeForm, int edit, Bundle extras, Set<String> mimes) {
        mKey = key; mLabel = label; mChoices = choices; mFreeForm = freeForm; mEdit = edit; mExtras = extras; mMimeTypes = mimes;
    }
    public String getResultKey() { return mKey; }
    public CharSequence getLabel() { return mLabel; }
    public CharSequence[] getChoices() { return mChoices; }
    public boolean getAllowFreeFormInput() { return mFreeForm; }
    public Set<String> getAllowedDataTypes() { return mMimeTypes; }
    public boolean isDataOnly() { return !mFreeForm && (mChoices == null || mChoices.length == 0) && !mMimeTypes.isEmpty(); }
    public int getEditChoicesBeforeSending() { return mEdit; }
    public Bundle getExtras() { return mExtras; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int f) {}
    public static final Parcelable.Creator<RemoteInput> CREATOR = new Parcelable.Creator<RemoteInput>() {
        public RemoteInput createFromParcel(Parcel p) { return new Builder("").build(); }
        public RemoteInput[] newArray(int n) { return new RemoteInput[n]; }
    };

    private static Bundle results(Intent i, boolean create) {
        Bundle b = i.getBundleExtra(EXTRA_RESULTS_DATA);
        if (b == null && create) { b = new Bundle(); i.putExtra(EXTRA_RESULTS_DATA, b); }
        return b;
    }
    public static void addResultsToIntent(RemoteInput[] inputs, Intent intent, Bundle values) {
        Bundle r = results(intent, true);
        for (RemoteInput in : inputs) { Object v = values.get(in.getResultKey()); if (v instanceof CharSequence) r.putCharSequence(in.getResultKey(), (CharSequence) v); }
        intent.putExtra(EXTRA_RESULTS_DATA, r);
    }
    public static void addDataResultToIntent(RemoteInput input, Intent intent, Map<String, Uri> results) {
        Bundle r = results(intent, true); Bundle d = new Bundle();
        for (Map.Entry<String, Uri> e : results.entrySet()) d.putString(e.getKey(), e.getValue() == null ? null : e.getValue().toString());
        r.putBundle(EXTRA_DATA_TYPE_RESULTS_DATA + input.getResultKey(), d);
        intent.putExtra(EXTRA_RESULTS_DATA, r);
    }
    public static Bundle getResultsFromIntent(Intent intent) {
        Bundle r = intent == null ? null : results(intent, false);
        if (r == null) return null;
        Bundle out = new Bundle(); for (String k : r.keySet()) if (!k.startsWith(EXTRA_DATA_TYPE_RESULTS_DATA)) { Object v = r.get(k); if (v instanceof CharSequence) out.putCharSequence(k, (CharSequence) v); }
        return out.isEmpty() ? null : out;
    }
    public static Map<String, Uri> getDataResultsFromIntent(Intent intent, String key) {
        Bundle r = intent == null ? null : results(intent, false);
        Bundle d = r == null ? null : r.getBundle(EXTRA_DATA_TYPE_RESULTS_DATA + key);
        if (d == null) return null;
        Map<String, Uri> m = new HashMap<String, Uri>(); for (String k : d.keySet()) { String u = d.getString(k); m.put(k, u == null ? null : Uri.parse(u)); }
        return m;
    }
    public static void setResultsSource(Intent intent, int source) { intent.putExtra(EXTRA_RESULTS_SOURCE, source); }
    public static int getResultsSource(Intent intent) { return intent == null ? SOURCE_FREE_FORM_INPUT : intent.getIntExtra(EXTRA_RESULTS_SOURCE, SOURCE_FREE_FORM_INPUT); }

    public static final class Builder {
        private final String mKey; private CharSequence mLabel; private CharSequence[] mChoices; private boolean mFreeForm = true; private int mEdit;
        private final Bundle mExtras = new Bundle(); private final Set<String> mMimes = new HashSet<String>();
        public Builder(String resultKey) { if (resultKey == null) throw new IllegalArgumentException("Result key can't be null"); mKey = resultKey; }
        public Builder setLabel(CharSequence l) { mLabel = l; return this; }
        public Builder setChoices(CharSequence[] c) { mChoices = c; return this; }
        public Builder setAllowDataType(String mime, boolean allow) { if (allow) mMimes.add(mime); else mMimes.remove(mime); return this; }
        public Builder setAllowFreeFormInput(boolean a) { mFreeForm = a; return this; }
        public Builder setEditChoicesBeforeSending(int e) { mEdit = e; return this; }
        public Builder addExtras(Bundle b) { if (b != null) mExtras.putAll(b); return this; }
        public Bundle getExtras() { return mExtras; }
        public RemoteInput build() { return new RemoteInput(mKey, mLabel, mChoices, mFreeForm, mEdit, mExtras, mMimes); }
    }
}
