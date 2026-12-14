package android.content;

public class RestrictionEntry {
    public static final int TYPE_NULL = 0, TYPE_BOOLEAN = 1, TYPE_CHOICE = 2, TYPE_MULTI_SELECT = 4, TYPE_INTEGER = 5, TYPE_STRING = 6, TYPE_BUNDLE = 7, TYPE_BUNDLE_ARRAY = 8;
    private final String mKey; private int mType; private String mValue; private String[] mValues; private String mTitle, mDescription;
    public RestrictionEntry(int type, String key) { mType = type; mKey = key; }
    public RestrictionEntry(String key, String value) { this(TYPE_STRING, key); mValue = value; }
    public RestrictionEntry(String key, boolean value) { this(TYPE_BOOLEAN, key); mValue = String.valueOf(value); }
    public RestrictionEntry(String key, int value) { this(TYPE_INTEGER, key); mValue = String.valueOf(value); }
    public RestrictionEntry(String key, String[] values) { this(TYPE_MULTI_SELECT, key); mValues = values; }
    public String getKey() { return mKey; }
    public int getType() { return mType; }
    public void setType(int t) { mType = t; }
    public String getSelectedString() { return mValue; }
    public void setSelectedString(String s) { mValue = s; }
    public String[] getAllSelectedStrings() { return mValues; }
    public void setAllSelectedStrings(String[] v) { mValues = v; }
    public boolean getSelectedState() { return Boolean.parseBoolean(mValue); }
    public void setSelectedState(boolean b) { mValue = String.valueOf(b); }
    public int getIntValue() { try { return Integer.parseInt(mValue); } catch (Exception e) { return 0; } }
    public void setIntValue(int v) { mValue = String.valueOf(v); }
    public String getTitle() { return mTitle; }
    public void setTitle(String t) { mTitle = t; }
    public String getDescription() { return mDescription; }
    public void setDescription(String d) { mDescription = d; }
}
