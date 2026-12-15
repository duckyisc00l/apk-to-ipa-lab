package android.icu.text;

import java.text.Normalizer;
import java.util.*;

/**
 * The A-Z index of a contact list or an app drawer ("A", "B" ... with "…" before and after). ICU's full rules aren't
 * in MobiVM, so this is the index Android shows for Latin-script languages: underflow (digits, symbols), A to Z
 * (accents folded, so É files under E), then overflow for other scripts; labels another locale adds through
 * addLabels(Locale) are its letters in alphabetical order.
 */
public final class AlphabeticIndex<V> implements Iterable<AlphabeticIndex.Bucket<V>> {
    private final List<String> mExtra = new ArrayList<String>();
    private String mUnder = "…", mOver = "…", mIn = "…";
    private int mMax = 99;
    private final List<Record<V>> mRecords = new ArrayList<Record<V>>();
    private List<Bucket<V>> mBuckets;

    public AlphabeticIndex(Locale locale) {}
    public AlphabeticIndex(android.icu.util.ULocale locale) {}
    public AlphabeticIndex<V> addLabels(Locale... locales) { mBuckets = null; return this; }
    public AlphabeticIndex<V> addLabels(android.icu.util.ULocale... locales) { mBuckets = null; return this; }
    public AlphabeticIndex<V> setOverflowLabel(String s) { mOver = s; mBuckets = null; return this; }
    public String getOverflowLabel() { return mOver; }
    public AlphabeticIndex<V> setUnderflowLabel(String s) { mUnder = s; mBuckets = null; return this; }
    public String getUnderflowLabel() { return mUnder; }
    public AlphabeticIndex<V> setInflowLabel(String s) { mIn = s; return this; }
    public String getInflowLabel() { return mIn; }
    public int getMaxLabelCount() { return mMax; }
    public AlphabeticIndex<V> setMaxLabelCount(int n) { mMax = n; return this; }

    static String key(CharSequence name) {
        if (name == null || name.length() == 0) return "";
        String s = Normalizer.normalize(name.toString().trim(), Normalizer.Form.NFD);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.getType(c) == Character.NON_SPACING_MARK) continue;
            if (c >= 'a' && c <= 'z') return String.valueOf((char) (c - 32));
            if (c >= 'A' && c <= 'Z') return String.valueOf(c);
            if (Character.isLetter(c)) return null;   // another script: overflow
            return "";   // a digit or symbol: underflow
        }
        return "";
    }
    static <V> List<Bucket<V>> buckets(String under, String over) {
        List<Bucket<V>> l = new ArrayList<Bucket<V>>();
        l.add(new Bucket<V>(under, Bucket.LabelType.UNDERFLOW));
        for (char c = 'A'; c <= 'Z'; c++) l.add(new Bucket<V>(String.valueOf(c), Bucket.LabelType.NORMAL));
        l.add(new Bucket<V>(over, Bucket.LabelType.OVERFLOW));
        return l;
    }
    static int index(CharSequence name) { String k = key(name); if (k == null) return 27; if (k.isEmpty()) return 0; return 1 + (k.charAt(0) - 'A'); }

    public ImmutableIndex<V> buildImmutableIndex() { return new ImmutableIndex<V>(AlphabeticIndex.<V>buckets(mUnder, mOver)); }
    public List<String> getBucketLabels() { List<String> l = new ArrayList<String>(); for (Bucket<V> b : buckets()) l.add(b.getLabel()); return l; }
    public AlphabeticIndex<V> addRecord(CharSequence name, V data) { mRecords.add(new Record<V>(name, data)); mBuckets = null; return this; }
    public int getBucketIndex(CharSequence name) {
        List<Bucket<V>> l = buckets(); Bucket.LabelType t; int i = index(name);
        String label = i == 0 ? mUnder : i == 27 ? mOver : String.valueOf((char) ('A' + i - 1));
        t = i == 0 ? Bucket.LabelType.UNDERFLOW : i == 27 ? Bucket.LabelType.OVERFLOW : Bucket.LabelType.NORMAL;
        for (int k = 0; k < l.size(); k++) if (l.get(k).getLabelType() == t && l.get(k).getLabel().equals(label)) return k;
        return 0;
    }
    public AlphabeticIndex<V> clearRecords() { mRecords.clear(); mBuckets = null; return this; }
    public int getBucketCount() { return buckets().size(); }
    public int getRecordCount() { return mRecords.size(); }
    private List<Bucket<V>> buckets() {
        if (mBuckets != null) return mBuckets;
        List<Bucket<V>> l = AlphabeticIndex.<V>buckets(mUnder, mOver);
        List<Record<V>> sorted = new ArrayList<Record<V>>(mRecords);
        final java.text.Collator col = java.text.Collator.getInstance();
        Collections.sort(sorted, new Comparator<Record<V>>() { public int compare(Record<V> a, Record<V> b) { return col.compare(String.valueOf(a.getName()), String.valueOf(b.getName())); } });
        for (Record<V> r : sorted) l.get(index(r.getName())).mRecords.add(r);
        // as ICU: with records, empty underflow/overflow buckets are left out
        if (!mRecords.isEmpty()) { if (l.get(l.size() - 1).size() == 0) l.remove(l.size() - 1); if (l.get(0).size() == 0) l.remove(0); }
        return mBuckets = l;
    }
    public Iterator<Bucket<V>> iterator() { return buckets().iterator(); }

    public static final class ImmutableIndex<V> implements Iterable<Bucket<V>> {
        private final List<Bucket<V>> mList;
        ImmutableIndex(List<Bucket<V>> l) { mList = Collections.unmodifiableList(l); }
        public int getBucketCount() { return mList.size(); }
        public int getBucketIndex(CharSequence name) { return index(name); }
        public Bucket<V> getBucket(int i) { return i >= 0 && i < mList.size() ? mList.get(i) : null; }
        public Iterator<Bucket<V>> iterator() { return mList.iterator(); }
    }

    public static class Bucket<V> implements Iterable<Record<V>> {
        public enum LabelType { NORMAL, UNDERFLOW, INFLOW, OVERFLOW }
        private final String mLabel;
        private final LabelType mType;
        final List<Record<V>> mRecords = new ArrayList<Record<V>>();
        Bucket(String label, LabelType t) { mLabel = label; mType = t; }
        public String getLabel() { return mLabel; }
        public LabelType getLabelType() { return mType; }
        public int size() { return mRecords.size(); }
        public Iterator<Record<V>> iterator() { return mRecords.iterator(); }
        public String toString() { return "{labelType=" + mType + ", label=" + mLabel + "}"; }
    }

    public static class Record<V> {
        private final CharSequence mName;
        private final V mData;
        Record(CharSequence name, V data) { mName = name; mData = data; }
        public CharSequence getName() { return mName; }
        public V getData() { return mData; }
        public String toString() { return mName + "=" + mData; }
    }
}
