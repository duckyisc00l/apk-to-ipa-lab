package android.content;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import java.util.*;

/**
 * One step of a batch of provider changes (insert, update, delete, assert, call), with back references to the
 * results of earlier steps. apply() runs it against a provider, as ContentProvider.applyBatch does on Android.
 */
public class ContentProviderOperation implements android.os.Parcelable {
    public static final int TYPE_INSERT = 1, TYPE_UPDATE = 2, TYPE_DELETE = 3, TYPE_ASSERT = 4, TYPE_CALL = 5;
    private final int mType; private final Uri mUri; private final String mMethod, mArg;
    private final ContentValues mValues; private final Map<String, Integer> mValueBackRefs; private final String mSelection;
    private final String[] mSelectionArgs; private final Map<Integer, Integer> mSelectionBackRefs; private final Integer mExpectedCount;
    private final boolean mYieldAllowed, mExceptionAllowed; private final Bundle mExtras;
    private ContentProviderOperation(Builder b) {
        mType = b.mType; mUri = b.mUri; mMethod = b.mMethod; mArg = b.mArg; mValues = b.mValues; mValueBackRefs = b.mValueBackRefs; mSelection = b.mSelection;
        mSelectionArgs = b.mSelectionArgs; mSelectionBackRefs = b.mSelectionBackRefs; mExpectedCount = b.mExpectedCount; mYieldAllowed = b.mYieldAllowed;
        mExceptionAllowed = b.mExceptionAllowed; mExtras = b.mExtras;
    }
    public static Builder newInsert(Uri uri) { return new Builder(TYPE_INSERT, uri, null, null); }
    public static Builder newUpdate(Uri uri) { return new Builder(TYPE_UPDATE, uri, null, null); }
    public static Builder newDelete(Uri uri) { return new Builder(TYPE_DELETE, uri, null, null); }
    public static Builder newAssertQuery(Uri uri) { return new Builder(TYPE_ASSERT, uri, null, null); }
    public static Builder newCall(Uri uri, String method, String arg) { return new Builder(TYPE_CALL, uri, method, arg); }

    public Uri getUri() { return mUri; }
    public int getType() { return mType; }
    public boolean isYieldAllowed() { return mYieldAllowed; }
    public boolean isExceptionAllowed() { return mExceptionAllowed; }
    public boolean isInsert() { return mType == TYPE_INSERT; }
    public boolean isUpdate() { return mType == TYPE_UPDATE; }
    public boolean isDelete() { return mType == TYPE_DELETE; }
    public boolean isAssertQuery() { return mType == TYPE_ASSERT; }
    public boolean isCall() { return mType == TYPE_CALL; }
    public boolean isWriteOperation() { return mType == TYPE_INSERT || mType == TYPE_UPDATE || mType == TYPE_DELETE; }
    public boolean isReadOperation() { return mType == TYPE_ASSERT; }

    private static long backRef(ContentProviderResult[] results, int index, int ref) {
        if (ref >= index) throw new ArrayIndexOutOfBoundsException("asked for back ref " + ref + " but there are only " + index + " back refs");
        ContentProviderResult r = results[ref];
        return r.uri != null ? ContentUris.parseId(r.uri) : r.count != null ? r.count : 0;
    }
    public ContentValues resolveValueBackReferences(ContentProviderResult[] results, int index) {
        if (mValueBackRefs == null || mValueBackRefs.isEmpty()) return mValues;
        ContentValues v = mValues == null ? new ContentValues() : new ContentValues(mValues);
        for (Map.Entry<String, Integer> e : mValueBackRefs.entrySet()) v.put(e.getKey(), backRef(results, index, e.getValue()));
        return v;
    }
    public String[] resolveSelectionArgsBackReferences(ContentProviderResult[] results, int index) {
        if (mSelectionBackRefs == null || mSelectionBackRefs.isEmpty()) return mSelectionArgs;
        int n = mSelectionArgs == null ? 0 : mSelectionArgs.length;
        for (Integer k : mSelectionBackRefs.keySet()) n = Math.max(n, k + 1);
        String[] a = new String[n]; if (mSelectionArgs != null) System.arraycopy(mSelectionArgs, 0, a, 0, mSelectionArgs.length);
        for (Map.Entry<Integer, Integer> e : mSelectionBackRefs.entrySet()) a[e.getKey()] = String.valueOf(backRef(results, index, e.getValue()));
        return a;
    }
    public Bundle resolveExtrasBackReferences(ContentProviderResult[] results, int index) { return mExtras; }

    public ContentProviderResult apply(ContentProvider provider, ContentProviderResult[] results, int index) throws OperationApplicationException {
        if (mExceptionAllowed) {
            try { return applyInternal(provider, results, index); }
            catch (Exception e) { return new ContentProviderResult(e); }
        }
        return applyInternal(provider, results, index);
    }
    private ContentProviderResult applyInternal(ContentProvider provider, ContentProviderResult[] results, int index) throws OperationApplicationException {
        ContentValues values = resolveValueBackReferences(results, index);
        String[] args = resolveSelectionArgsBackReferences(results, index);
        switch (mType) {
            case TYPE_INSERT: {
                Uri u = provider.insert(mUri, values);
                if (u == null) throw new OperationApplicationException("insert failed");
                return new ContentProviderResult(u);
            }
            case TYPE_CALL: return new ContentProviderResult(provider.call(mUri.getAuthority(), mMethod, mArg, mExtras));
            case TYPE_DELETE: return counted(provider.delete(mUri, mSelection, args));
            case TYPE_UPDATE: return counted(provider.update(mUri, values, mSelection, args));
            default: {
                String[] projection = null;
                if (values != null) projection = values.keySet().toArray(new String[0]);
                Cursor c = provider.query(mUri, projection, mSelection, args, null);
                if (c == null) throw new OperationApplicationException("assert query returned no cursor");
                int n;
                try {
                    n = c.getCount();
                    if (projection != null) while (c.moveToNext()) for (int i = 0; i < projection.length; i++) {
                        String got = c.getString(i); Object want = values.get(projection[i]);
                        if (!Objects.equals(got, want == null ? null : want.toString()))
                            throw new OperationApplicationException("Found value " + got + " when expected " + want + " for column " + projection[i]);
                    }
                } finally { c.close(); }
                return counted(n);
            }
        }
    }
    private ContentProviderResult counted(int n) throws OperationApplicationException {
        if (mExpectedCount != null && mExpectedCount != n) throw new OperationApplicationException("wrong number of rows: " + n);
        return new ContentProviderResult(n);
    }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) {}
    public String toString() { return "ContentProviderOperation(type=" + mType + ", uri=" + mUri + ")"; }

    public static class Builder {
        private final int mType; private final Uri mUri; private final String mMethod, mArg;
        private ContentValues mValues; private Map<String, Integer> mValueBackRefs; private String mSelection; private String[] mSelectionArgs;
        private Map<Integer, Integer> mSelectionBackRefs; private Integer mExpectedCount; private boolean mYieldAllowed, mExceptionAllowed; private Bundle mExtras;
        private Builder(int type, Uri uri, String method, String arg) {
            if (uri == null) throw new IllegalArgumentException("uri must not be null");
            mType = type; mUri = uri; mMethod = method; mArg = arg;
        }
        private void need(boolean ok, String what) { if (!ok) throw new IllegalArgumentException(what + " can only be used with this operation's type"); }
        public ContentProviderOperation build() {
            if (mType == TYPE_UPDATE && (mValues == null || mValues.size() == 0) && (mValueBackRefs == null || mValueBackRefs.isEmpty()))
                throw new IllegalArgumentException("Empty values");
            if (mType == TYPE_ASSERT && (mValues == null || mValues.size() == 0) && (mValueBackRefs == null || mValueBackRefs.isEmpty()) && mExpectedCount == null)
                throw new IllegalArgumentException("Empty values");
            return new ContentProviderOperation(this);
        }
        private ContentValues values() { if (mValues == null) mValues = new ContentValues(); return mValues; }
        public Builder withValues(ContentValues v) { need(mType == TYPE_INSERT || mType == TYPE_UPDATE || mType == TYPE_ASSERT, "withValues"); if (v != null) values().putAll(v); return this; }
        public Builder withValue(String key, Object value) {
            need(mType == TYPE_INSERT || mType == TYPE_UPDATE || mType == TYPE_ASSERT, "withValue");
            ContentValues v = values();
            if (value == null) v.putNull(key);
            else if (value instanceof String) v.put(key, (String) value);
            else if (value instanceof Byte) v.put(key, (Byte) value);
            else if (value instanceof Short) v.put(key, (Short) value);
            else if (value instanceof Integer) v.put(key, (Integer) value);
            else if (value instanceof Long) v.put(key, (Long) value);
            else if (value instanceof Float) v.put(key, (Float) value);
            else if (value instanceof Double) v.put(key, (Double) value);
            else if (value instanceof Boolean) v.put(key, (Boolean) value);
            else if (value instanceof byte[]) v.put(key, (byte[]) value);
            else throw new IllegalArgumentException("bad value type: " + value.getClass().getName());
            return this;
        }
        public Builder withValueBackReferences(ContentValues backRefs) {
            need(mType == TYPE_INSERT || mType == TYPE_UPDATE || mType == TYPE_ASSERT, "withValueBackReferences");
            if (backRefs != null) for (String k : backRefs.keySet()) withValueBackReference(k, backRefs.getAsInteger(k));
            return this;
        }
        public Builder withValueBackReference(String key, int previousResult) {
            need(mType == TYPE_INSERT || mType == TYPE_UPDATE || mType == TYPE_ASSERT, "withValueBackReference");
            if (mValueBackRefs == null) mValueBackRefs = new LinkedHashMap<String, Integer>();
            mValueBackRefs.put(key, previousResult); return this;
        }
        public Builder withValueBackReference(String key, int previousResult, String extrasKey) { return withValueBackReference(key, previousResult); }
        public Builder withSelection(String selection, String[] args) { need(mType == TYPE_UPDATE || mType == TYPE_DELETE || mType == TYPE_ASSERT, "withSelection"); mSelection = selection; mSelectionArgs = args; return this; }
        public Builder withSelectionBackReference(int argIndex, int previousResult) {
            need(mType == TYPE_UPDATE || mType == TYPE_DELETE || mType == TYPE_ASSERT, "withSelectionBackReference");
            if (mSelectionBackRefs == null) mSelectionBackRefs = new LinkedHashMap<Integer, Integer>();
            mSelectionBackRefs.put(argIndex, previousResult); return this;
        }
        public Builder withSelectionBackReference(int argIndex, int previousResult, String extrasKey) { return withSelectionBackReference(argIndex, previousResult); }
        public Builder withExpectedCount(int count) { need(mType == TYPE_UPDATE || mType == TYPE_DELETE || mType == TYPE_ASSERT, "withExpectedCount"); mExpectedCount = count; return this; }
        public Builder withYieldAllowed(boolean y) { mYieldAllowed = y; return this; }
        public Builder withExceptionAllowed(boolean e) { mExceptionAllowed = e; return this; }
        public Builder withExtras(Bundle b) { if (b != null) { if (mExtras == null) mExtras = new Bundle(); mExtras.putAll(b); } return this; }
        public Builder withExtra(String key, Object value) { if (mExtras == null) mExtras = new Bundle(); mExtras.putString(key, value == null ? null : value.toString()); return this; }
    }
}
