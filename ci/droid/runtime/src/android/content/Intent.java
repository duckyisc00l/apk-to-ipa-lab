package android.content;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.*;

public class Intent implements Parcelable, Cloneable {
    public static final String ACTION_MAIN = "android.intent.action.MAIN", ACTION_VIEW = "android.intent.action.VIEW", ACTION_SEND = "android.intent.action.SEND",
            ACTION_SEND_MULTIPLE = "android.intent.action.SEND_MULTIPLE", ACTION_SENDTO = "android.intent.action.SENDTO", ACTION_DIAL = "android.intent.action.DIAL",
            ACTION_CALL = "android.intent.action.CALL", ACTION_CHOOSER = "android.intent.action.CHOOSER", ACTION_PICK = "android.intent.action.PICK",
            ACTION_GET_CONTENT = "android.intent.action.GET_CONTENT", ACTION_OPEN_DOCUMENT = "android.intent.action.OPEN_DOCUMENT", ACTION_CREATE_DOCUMENT = "android.intent.action.CREATE_DOCUMENT",
            ACTION_EDIT = "android.intent.action.EDIT", ACTION_DELETE = "android.intent.action.DELETE", ACTION_WEB_SEARCH = "android.intent.action.WEB_SEARCH",
            ACTION_BOOT_COMPLETED = "android.intent.action.BOOT_COMPLETED", ACTION_SCREEN_ON = "android.intent.action.SCREEN_ON", ACTION_SCREEN_OFF = "android.intent.action.SCREEN_OFF",
            ACTION_BATTERY_CHANGED = "android.intent.action.BATTERY_CHANGED", ACTION_TIME_TICK = "android.intent.action.TIME_TICK", ACTION_INSERT = "android.intent.action.INSERT",
            ACTION_APPLICATION_DETAILS_SETTINGS = "android.settings.APPLICATION_DETAILS_SETTINGS", ACTION_PACKAGE_ADDED = "android.intent.action.PACKAGE_ADDED",
            ACTION_MEDIA_SCANNER_SCAN_FILE = "android.intent.action.MEDIA_SCANNER_SCAN_FILE", ACTION_HEADSET_PLUG = "android.intent.action.HEADSET_PLUG",
            ACTION_CONFIGURATION_CHANGED = "android.intent.action.CONFIGURATION_CHANGED", ACTION_LOCALE_CHANGED = "android.intent.action.LOCALE_CHANGED";
    public static final String EXTRA_TEXT = "android.intent.extra.TEXT", EXTRA_SUBJECT = "android.intent.extra.SUBJECT", EXTRA_EMAIL = "android.intent.extra.EMAIL",
            EXTRA_CC = "android.intent.extra.CC", EXTRA_BCC = "android.intent.extra.BCC", EXTRA_INTENT = "android.intent.extra.INTENT", EXTRA_TITLE = "android.intent.extra.TITLE",
            EXTRA_STREAM = "android.intent.extra.STREAM", EXTRA_MIME_TYPES = "android.intent.extra.MIME_TYPES", EXTRA_ALLOW_MULTIPLE = "android.intent.extra.ALLOW_MULTIPLE",
            EXTRA_HTML_TEXT = "android.intent.extra.HTML_TEXT", EXTRA_PHONE_NUMBER = "android.intent.extra.PHONE_NUMBER", EXTRA_INITIAL_INTENTS = "android.intent.extra.INITIAL_INTENTS",
            EXTRA_LOCAL_ONLY = "android.intent.extra.LOCAL_ONLY", EXTRA_KEY_EVENT = "android.intent.extra.KEY_EVENT";
    public static final String CATEGORY_LAUNCHER = "android.intent.category.LAUNCHER", CATEGORY_DEFAULT = "android.intent.category.DEFAULT",
            CATEGORY_BROWSABLE = "android.intent.category.BROWSABLE", CATEGORY_HOME = "android.intent.category.HOME", CATEGORY_OPENABLE = "android.intent.category.OPENABLE",
            CATEGORY_APP_MARKET = "android.intent.category.APP_MARKET";
    public static final int FLAG_ACTIVITY_NEW_TASK = 0x10000000, FLAG_ACTIVITY_CLEAR_TOP = 0x04000000, FLAG_ACTIVITY_CLEAR_TASK = 0x00008000,
            FLAG_ACTIVITY_SINGLE_TOP = 0x20000000, FLAG_ACTIVITY_NO_HISTORY = 0x40000000, FLAG_ACTIVITY_NO_ANIMATION = 0x00010000,
            FLAG_ACTIVITY_REORDER_TO_FRONT = 0x00020000, FLAG_ACTIVITY_MULTIPLE_TASK = 0x08000000, FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS = 0x00800000,
            FLAG_ACTIVITY_FORWARD_RESULT = 0x02000000, FLAG_ACTIVITY_PREVIOUS_IS_TOP = 0x01000000, FLAG_ACTIVITY_BROUGHT_TO_FRONT = 0x00400000,
            FLAG_ACTIVITY_RESET_TASK_IF_NEEDED = 0x00200000, FLAG_ACTIVITY_NEW_DOCUMENT = 0x00080000, FLAG_ACTIVITY_LAUNCH_ADJACENT = 0x1000,
            FLAG_GRANT_READ_URI_PERMISSION = 1, FLAG_GRANT_WRITE_URI_PERMISSION = 2, FLAG_INCLUDE_STOPPED_PACKAGES = 32, FLAG_RECEIVER_FOREGROUND = 0x10000000;
    public static final int URI_INTENT_SCHEME = 1;

    private String mAction, mType, mPackage;
    private Uri mData;
    private ComponentName mComponent;
    private Bundle mExtras;
    private int mFlags;
    private Set<String> mCategories;

    public Intent() {}
    public Intent(Intent o) { mAction = o.mAction; mType = o.mType; mData = o.mData; mComponent = o.mComponent; mFlags = o.mFlags; mPackage = o.mPackage; if (o.mSelector != null) mSelector = new Intent(o.mSelector);
        if (o.mExtras != null) mExtras = new Bundle(o.mExtras); if (o.mCategories != null) mCategories = new HashSet<String>(o.mCategories); }
    public Intent(String action) { mAction = action; }
    public Intent(String action, Uri uri) { mAction = action; mData = uri; }
    public Intent(Context c, Class<?> cls) { mComponent = new ComponentName(c, cls); }
    public Intent(String action, Uri uri, Context c, Class<?> cls) { this(action, uri); mComponent = new ComponentName(c, cls); }
    public Object clone() { return new Intent(this); }
    public Intent cloneFilter() { return new Intent(this); }
    public static Intent createChooser(Intent target, CharSequence title) { Intent i = new Intent(ACTION_CHOOSER); i.putExtra(EXTRA_INTENT, target); if (title != null) i.putExtra(EXTRA_TITLE, title); return i; }
    public static Intent makeMainActivity(ComponentName main) { Intent i = new Intent(ACTION_MAIN); i.setComponent(main); i.addCategory(CATEGORY_LAUNCHER); return i; }
    public static Intent makeRestartActivityTask(ComponentName main) { Intent i = makeMainActivity(main); i.addFlags(FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK); return i; }
    public static final int URI_ANDROID_APP_SCHEME = 2, URI_ALLOW_UNSAFE = 4;
    /** Reads Android's "intent:" form (and "#Intent;...;end" after any URI), the "android-app:" form, or a plain URI as ACTION_VIEW. */
    public static Intent parseUri(String uri, int flags) throws java.net.URISyntaxException {
        if (uri == null) throw new NullPointerException("uri");
        if ((flags & URI_ANDROID_APP_SCHEME) != 0 && uri.startsWith("android-app:")) {
            String rest = uri.substring(12); if (rest.startsWith("//")) rest = rest.substring(2);
            int hash = rest.indexOf('#'); String frag = hash < 0 ? null : rest.substring(hash); if (hash >= 0) rest = rest.substring(0, hash);
            String[] parts = rest.split("/", 3);
            Intent i = frag != null && frag.startsWith("#Intent;") ? parseUri("intent:" + frag, URI_INTENT_SCHEME) : new Intent(ACTION_MAIN);
            i.mPackage = parts[0];
            if (parts.length > 2 && i.mData == null) { i.mData = Uri.parse(parts[1] + "://" + parts[2]); if (frag == null) i.mAction = ACTION_VIEW; }
            else if (parts.length == 2 && i.mData == null) { i.mData = Uri.parse(parts[1] + ":"); if (frag == null) i.mAction = ACTION_VIEW; }
            return i;
        }
        int hash = uri.indexOf("#Intent;");
        if (hash < 0) {
            if (uri.startsWith("intent:")) throw new java.net.URISyntaxException(uri, "no #Intent; part");
            return new Intent(ACTION_VIEW, Uri.parse(uri));
        }
        Intent i = new Intent(ACTION_VIEW);
        String data = uri.substring(uri.startsWith("intent:") ? 7 : 0, hash), scheme = null;
        boolean explicitAction = false;
        for (String part : uri.substring(hash + 8).split(";")) {
            if (part.equals("end")) break;
            int eq = part.indexOf('='); if (eq < 0) continue;
            String k = part.substring(0, eq), v = Uri.decode(part.substring(eq + 1));
            if (k.equals("action")) { i.mAction = v; explicitAction = true; }
            else if (k.equals("category")) i.addCategory(v);
            else if (k.equals("type")) i.mType = v;
            else if (k.equals("launchFlags")) i.mFlags = v.startsWith("0x") ? (int) Long.parseLong(v.substring(2), 16) : Integer.decode(v);
            else if (k.equals("package")) i.mPackage = v;
            else if (k.equals("component")) i.mComponent = ComponentName.unflattenFromString(v);
            else if (k.equals("scheme")) scheme = v;
            else if (k.length() > 2 && k.charAt(1) == '.') {
                String n = k.substring(2); char t = k.charAt(0);
                try {
                    if (t == 'S') i.putExtra(n, v); else if (t == 'B') i.putExtra(n, Boolean.parseBoolean(v));
                    else if (t == 'b') i.putExtra(n, Byte.parseByte(v)); else if (t == 'c') i.putExtra(n, v.length() > 0 ? v.charAt(0) : (char) 0);
                    else if (t == 'd') i.putExtra(n, Double.parseDouble(v)); else if (t == 'f') i.putExtra(n, Float.parseFloat(v));
                    else if (t == 'i') i.putExtra(n, Integer.parseInt(v)); else if (t == 'l') i.putExtra(n, Long.parseLong(v));
                    else if (t == 's') i.putExtra(n, Short.parseShort(v));
                } catch (NumberFormatException e) { throw new java.net.URISyntaxException(uri, "bad extra " + k); }
            }
        }
        if (data.length() > 0) {
            if (scheme != null && !data.contains(":")) data = scheme + ":" + data;
            i.mData = Uri.parse(data);
        } else if (scheme != null) i.mData = Uri.parse(scheme + ":");
        if (!explicitAction && i.mData == null && hash == 7 && uri.startsWith("intent:")) i.mAction = ACTION_VIEW;
        return i;
    }
    @Deprecated public static Intent getIntent(String uri) throws java.net.URISyntaxException { return parseUri(uri, 0); }
    /** an &lt;intent&gt; element in a resource XML (preference screens, shortcuts): action, data, type, target class, its
     *  &lt;category&gt; and &lt;extra&gt; children */
    public static Intent parseIntent(android.content.res.Resources res, org.xmlpull.v1.XmlPullParser parser, android.util.AttributeSet attrs) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        final String A = "http://schemas.android.com/apk/res/android";
        Intent i = new Intent();
        String v = attrs.getAttributeValue(A, "action"); if (v != null) i.setAction(v);
        String data = attrs.getAttributeValue(A, "data"), type = attrs.getAttributeValue(A, "mimeType");
        if (data != null && type != null) i.setDataAndType(android.net.Uri.parse(data), type); else if (data != null) i.setData(android.net.Uri.parse(data)); else if (type != null) i.setType(type);
        String pkg = attrs.getAttributeValue(A, "targetPackage"), cls = attrs.getAttributeValue(A, "targetClass");
        if (pkg != null && cls != null) i.setClassName(pkg, cls);
        v = attrs.getAttributeValue(A, "identifier"); if (v != null) i.setIdentifier(v);
        int depth = parser.getDepth(), t;
        while ((t = parser.next()) != org.xmlpull.v1.XmlPullParser.END_DOCUMENT && (t != org.xmlpull.v1.XmlPullParser.END_TAG || parser.getDepth() > depth)) {
            if (t != org.xmlpull.v1.XmlPullParser.START_TAG) continue;
            String name = parser.getName();
            if ("category".equals(name)) { String c = attrs.getAttributeValue(A, "name"); if (c != null) i.addCategory(c); }
            else if ("extra".equals(name)) {
                String k = attrs.getAttributeValue(A, "name"), val = attrs.getAttributeValue(A, "value");
                if (k != null) i.putExtra(k, val);
            }
        }
        return i;
    }
    public static Intent getIntentOld(String uri) throws java.net.URISyntaxException { return parseUri(uri, 0); }

    public String getAction() { return mAction; }
    public Intent setAction(String a) { mAction = a; return this; }
    public Uri getData() { return mData; }
    public String getDataString() { return mData == null ? null : mData.toString(); }
    public String getScheme() { return mData == null ? null : mData.getScheme(); }
    public Intent setData(Uri d) { mData = d; mType = null; return this; }
    public Intent setDataAndNormalize(Uri d) { return setData(d); }
    public String getType() { return mType; }
    public Intent setType(String t) { mType = t; return this; }
    public Intent setTypeAndNormalize(String t) { return setType(t); }
    public Intent setDataAndType(Uri d, String t) { mData = d; mType = t; return this; }
    public String resolveType(Context c) { return mType; }
    public String resolveType(ContentResolver r) { return mType; }
    public String resolveTypeIfNeeded(ContentResolver r) { return mType; }
    public String getPackage() { return mPackage; }
    public Intent setPackage(String p) { mPackage = p; return this; }
    public void setExtrasClassLoader(ClassLoader l) {}
    public ComponentName getComponent() { return mComponent; }
    public Intent setComponent(ComponentName c) { mComponent = c; return this; }
    public Intent setClass(Context c, Class<?> cls) { mComponent = new ComponentName(c, cls); return this; }
    public Intent setClassName(Context c, String cls) { mComponent = new ComponentName(c, cls); return this; }
    public Intent setClassName(String pkg, String cls) { mComponent = new ComponentName(pkg, cls); return this; }
    public ComponentName resolveActivity(android.content.pm.PackageManager pm) { return mComponent != null ? mComponent : mAction != null && (ACTION_VIEW.equals(mAction) || ACTION_SEND.equals(mAction) || ACTION_SENDTO.equals(mAction) || ACTION_DIAL.equals(mAction) || ACTION_CHOOSER.equals(mAction)) ? new ComponentName("ios", "system") : null; }
    public int getFlags() { return mFlags; }
    public Intent setFlags(int f) { mFlags = f; return this; }
    public Intent addFlags(int f) { mFlags |= f; return this; }
    public void removeFlags(int f) { mFlags &= ~f; }
    public Intent addCategory(String c) { if (mCategories == null) mCategories = new HashSet<String>(); mCategories.add(c); return this; }
    public void removeCategory(String c) { if (mCategories != null) mCategories.remove(c); }
    public boolean hasCategory(String c) { return mCategories != null && mCategories.contains(c); }
    public Set<String> getCategories() { return mCategories; }
    private Intent mSelector;
    // as Android: void, and the selector can't be this intent or carry a selector of its own
    public void setSelector(Intent s) {
        if (s == this) throw new IllegalArgumentException("Intent being set as a selector of itself");
        if (s != null && s.mPackage != null) throw new IllegalArgumentException("Can't set selector when package name is already set");
        mSelector = s;
    }
    public Intent getSelector() { return mSelector; }
    private ClipData mClip;
    public void setClipData(ClipData c) { mClip = c; }
    public ClipData getClipData() { return mClip; }
    public void setSourceBounds(android.graphics.Rect r) {}
    public Intent setIdentifier(String id) { return this; }
    public int filterHashCode() { return String.valueOf(mAction).hashCode() * 31 * 31 + String.valueOf(mData).hashCode() * 31 + String.valueOf(mComponent).hashCode(); }
    public boolean filterEquals(Intent o) { return o != null && String.valueOf(mAction).equals(String.valueOf(o.mAction)) && String.valueOf(mData).equals(String.valueOf(o.mData)) && String.valueOf(mComponent).equals(String.valueOf(o.mComponent)); }
    /** the old name of toUri(0) */
    @Deprecated public String toURI() { return toUri(0); }
    /** Android's "intent:" form, which parseUri reads back. */
    public String toUri(int flags) {
        StringBuilder b = new StringBuilder();
        String data = mData == null ? null : mData.toString(), scheme = null;
        if ((flags & URI_INTENT_SCHEME) != 0) {
            b.append("intent:");
            if (data != null) { int c = data.indexOf(':'); if (c > 0) { scheme = data.substring(0, c); data = data.substring(c + 1); } b.append(data); }
        } else if (data != null) b.append(data);
        b.append("#Intent;");
        if (scheme != null) b.append("scheme=").append(Uri.encode(scheme)).append(';');
        if (mAction != null) b.append("action=").append(Uri.encode(mAction)).append(';');
        if (mCategories != null) for (String c : mCategories) b.append("category=").append(Uri.encode(c)).append(';');
        if (mType != null) b.append("type=").append(Uri.encode(mType, "/")).append(';');
        if (mFlags != 0) b.append("launchFlags=0x").append(Integer.toHexString(mFlags)).append(';');
        if (mPackage != null) b.append("package=").append(Uri.encode(mPackage)).append(';');
        if (mComponent != null) b.append("component=").append(Uri.encode(mComponent.flattenToShortString(), "/")).append(';');
        if (mExtras != null) for (String k : mExtras.keySet()) {
            Object v = mExtras.get(k);
            char t = v instanceof String ? 'S' : v instanceof Boolean ? 'B' : v instanceof Byte ? 'b' : v instanceof Character ? 'c' : v instanceof Double ? 'd'
                    : v instanceof Float ? 'f' : v instanceof Integer ? 'i' : v instanceof Long ? 'l' : v instanceof Short ? 's' : 0;
            if (t != 0) b.append(t).append('.').append(Uri.encode(k)).append('=').append(Uri.encode(v.toString())).append(';');
        }
        return b.append("end").toString();
    }
    public String toString() { return "Intent { act=" + mAction + (mData != null ? " dat=" + mData : "") + (mComponent != null ? " cmp=" + mComponent.flattenToShortString() : "") + (mExtras != null ? " (has extras)" : "") + " }"; }

    // ---- extras ----
    private Bundle ex() { if (mExtras == null) mExtras = new Bundle(); return mExtras; }
    public Bundle getExtras() { return mExtras == null ? null : new Bundle(mExtras); }
    public Intent putExtras(Bundle b) { ex().putAll(b); return this; }
    public Intent putExtras(Intent i) { if (i.mExtras != null) ex().putAll(i.mExtras); return this; }
    public Intent replaceExtras(Bundle b) { mExtras = b == null ? null : new Bundle(b); return this; }
    public boolean hasExtra(String n) { return mExtras != null && mExtras.containsKey(n); }
    public void removeExtra(String n) { if (mExtras != null) mExtras.remove(n); }
    public Intent putExtra(String n, boolean v) { ex().putBoolean(n, v); return this; }
    public Intent putExtra(String n, byte v) { ex().putByte(n, v); return this; }
    public Intent putExtra(String n, char v) { ex().putChar(n, v); return this; }
    public Intent putExtra(String n, short v) { ex().putShort(n, v); return this; }
    public Intent putExtra(String n, int v) { ex().putInt(n, v); return this; }
    public Intent putExtra(String n, long v) { ex().putLong(n, v); return this; }
    public Intent putExtra(String n, float v) { ex().putFloat(n, v); return this; }
    public Intent putExtra(String n, double v) { ex().putDouble(n, v); return this; }
    public Intent putExtra(String n, String v) { ex().putString(n, v); return this; }
    public Intent putExtra(String n, CharSequence v) { ex().putCharSequence(n, v); return this; }
    public Intent putExtra(String n, Parcelable v) { ex().putParcelable(n, v); return this; }
    public Intent putExtra(String n, Parcelable[] v) { ex().putParcelableArray(n, v); return this; }
    public Intent putExtra(String n, Serializable v) { ex().putSerializable(n, v); return this; }
    public Intent putExtra(String n, boolean[] v) { ex().putBooleanArray(n, v); return this; }
    public Intent putExtra(String n, byte[] v) { ex().putByteArray(n, v); return this; }
    public Intent putExtra(String n, short[] v) { ex().lab$put(n, v); return this; }
    public Intent putExtra(String n, char[] v) { ex().lab$put(n, v); return this; }
    public Intent putExtra(String n, int[] v) { ex().putIntArray(n, v); return this; }
    public Intent putExtra(String n, long[] v) { ex().putLongArray(n, v); return this; }
    public Intent putExtra(String n, float[] v) { ex().putFloatArray(n, v); return this; }
    public Intent putExtra(String n, double[] v) { ex().putDoubleArray(n, v); return this; }
    public Intent putExtra(String n, String[] v) { ex().putStringArray(n, v); return this; }
    public Intent putExtra(String n, CharSequence[] v) { ex().putCharSequenceArray(n, v); return this; }
    public Intent putExtra(String n, Bundle v) { ex().putBundle(n, v); return this; }
    public Intent putIntegerArrayListExtra(String n, ArrayList<Integer> v) { ex().putIntegerArrayList(n, v); return this; }
    public Intent putStringArrayListExtra(String n, ArrayList<String> v) { ex().putStringArrayList(n, v); return this; }
    public Intent putCharSequenceArrayListExtra(String n, ArrayList<CharSequence> v) { ex().putCharSequenceArrayList(n, v); return this; }
    public Intent putParcelableArrayListExtra(String n, ArrayList<? extends Parcelable> v) { ex().putParcelableArrayList(n, v); return this; }
    public boolean getBooleanExtra(String n, boolean d) { return mExtras == null ? d : mExtras.getBoolean(n, d); }
    public byte getByteExtra(String n, byte d) { return mExtras == null ? d : mExtras.getByte(n, d); }
    public char getCharExtra(String n, char d) { return mExtras == null ? d : mExtras.getChar(n, d); }
    public short getShortExtra(String n, short d) { return mExtras == null ? d : mExtras.getShort(n, d); }
    public int getIntExtra(String n, int d) { return mExtras == null ? d : mExtras.getInt(n, d); }
    public long getLongExtra(String n, long d) { return mExtras == null ? d : mExtras.getLong(n, d); }
    public float getFloatExtra(String n, float d) { return mExtras == null ? d : mExtras.getFloat(n, d); }
    public double getDoubleExtra(String n, double d) { return mExtras == null ? d : mExtras.getDouble(n, d); }
    public String getStringExtra(String n) { return mExtras == null ? null : mExtras.getString(n); }
    public CharSequence getCharSequenceExtra(String n) { return mExtras == null ? null : mExtras.getCharSequence(n); }
    @SuppressWarnings("unchecked") public <T extends Parcelable> T getParcelableExtra(String n) { return mExtras == null ? null : (T) mExtras.getParcelable(n); }
    public <T> T getParcelableExtra(String n, Class<T> c) { return mExtras == null ? null : mExtras.getParcelable(n, c); }
    public Parcelable[] getParcelableArrayExtra(String n) { return mExtras == null ? null : mExtras.getParcelableArray(n); }
    public <T extends Parcelable> ArrayList<T> getParcelableArrayListExtra(String n) { return mExtras == null ? null : mExtras.<T>getParcelableArrayList(n); }
    public <T> ArrayList<T> getParcelableArrayListExtra(String n, Class<? extends T> c) { return mExtras == null ? null : mExtras.<T>getParcelableArrayList(n, c); }
    public Serializable getSerializableExtra(String n) { return mExtras == null ? null : mExtras.getSerializable(n); }
    public <T extends Serializable> T getSerializableExtra(String n, Class<T> c) { return mExtras == null ? null : mExtras.getSerializable(n, c); }
    public ArrayList<Integer> getIntegerArrayListExtra(String n) { return mExtras == null ? null : mExtras.getIntegerArrayList(n); }
    public ArrayList<String> getStringArrayListExtra(String n) { return mExtras == null ? null : mExtras.getStringArrayList(n); }
    public ArrayList<CharSequence> getCharSequenceArrayListExtra(String n) { return mExtras == null ? null : mExtras.getCharSequenceArrayList(n); }
    public boolean[] getBooleanArrayExtra(String n) { return mExtras == null ? null : mExtras.getBooleanArray(n); }
    public byte[] getByteArrayExtra(String n) { return mExtras == null ? null : mExtras.getByteArray(n); }
    public int[] getIntArrayExtra(String n) { return mExtras == null ? null : mExtras.getIntArray(n); }
    public long[] getLongArrayExtra(String n) { return mExtras == null ? null : mExtras.getLongArray(n); }
    public float[] getFloatArrayExtra(String n) { return mExtras == null ? null : mExtras.getFloatArray(n); }
    public double[] getDoubleArrayExtra(String n) { return mExtras == null ? null : mExtras.getDoubleArray(n); }
    public String[] getStringArrayExtra(String n) { return mExtras == null ? null : mExtras.getStringArray(n); }
    public CharSequence[] getCharSequenceArrayExtra(String n) { return mExtras == null ? null : mExtras.getCharSequenceArray(n); }
    public Bundle getBundleExtra(String n) { return mExtras == null ? null : mExtras.getBundle(n); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static final Creator<Intent> CREATOR = new android.os.Parcel.lab$Ref<Intent>(Intent.class);
}
