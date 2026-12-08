package android.content.res;

import android.graphics.drawable.Drawable;
import android.util.*;
import java.io.*;
import java.util.*;
import lab.droid.*;

public class Resources {
    public static class NotFoundException extends RuntimeException {
        public NotFoundException() {}
        public NotFoundException(String m) { super(m); }
        public NotFoundException(String m, Exception e) { super(m, e); }
    }
    public static final int ID_NULL = 0;
    private static Resources sSystem;
    private final DisplayMetrics mMetrics = new DisplayMetrics();
    private final Configuration mConfig = new Configuration();
    private AssetManager mAssets;

    public Resources() { lab$refresh(); }
    public Resources(AssetManager assets, DisplayMetrics metrics, Configuration config) { this(); }
    public static Resources getSystem() { if (sSystem == null) sSystem = new Resources(); return sSystem; }
    public void lab$refresh() {
        float d = Droid.be == null ? 3 : Droid.be.density();
        mMetrics.density = d; mMetrics.scaledDensity = d; mMetrics.densityDpi = Math.round(160 * d);
        mMetrics.xdpi = mMetrics.ydpi = 160 * d;
        if (Droid.be != null) { mMetrics.widthPixels = Droid.be.screenWidth(); mMetrics.heightPixels = Droid.be.screenHeight(); }
        mConfig.orientation = mMetrics.widthPixels > mMetrics.heightPixels ? Configuration.ORIENTATION_LANDSCAPE : Configuration.ORIENTATION_PORTRAIT;
        mConfig.screenWidthDp = Math.round(mMetrics.widthPixels / d); mConfig.screenHeightDp = Math.round(mMetrics.heightPixels / d);
        mConfig.smallestScreenWidthDp = Math.min(mConfig.screenWidthDp, mConfig.screenHeightDp);
        mConfig.densityDpi = mMetrics.densityDpi;
    }
    private String[] name(int id) { String[] n = Droid.res.name(id); if (n == null) n = Droid.res.androidName(id); if (n == null) throw new NotFoundException("Resource ID #0x" + Integer.toHexString(id)); return n; }

    public String getString(int id) { String s = Droid.res.string(id); if (s == null) { name(id); return ""; } return s; }
    public String getString(int id, Object... args) { return String.format(getString(id), args); }
    public CharSequence getText(int id) { return getString(id); }
    public CharSequence getText(int id, CharSequence def) { String s = Droid.res.string(id); return s == null ? def : s; }
    public String getQuantityString(int id, int qty) { String s = Droid.res.plural(id, qty); if (s == null) name(id); return s; }
    public String getQuantityString(int id, int qty, Object... args) { return String.format(getQuantityString(id, qty), args); }
    public CharSequence getQuantityText(int id, int qty) { return getQuantityString(id, qty); }
    public String[] getStringArray(int id) { name(id); return Droid.res.stringArray(id); }
    public CharSequence[] getTextArray(int id) { return getStringArray(id); }
    public int[] getIntArray(int id) { String[] s = getStringArray(id); int[] r = new int[s.length]; for (int i = 0; i < s.length; i++) r[i] = Res.parseInt(s[i]); return r; }
    public TypedArray obtainTypedArray(int id) { return TypedArray.lab$ofArray(this, getStringArray(id), id); }
    public int getColor(int id) { name(id); return Droid.res.color(id); }
    public int getColor(int id, Theme t) { return getColor(id); }
    public ColorStateList getColorStateList(int id) { return ColorStateList.lab$of(id); }
    public ColorStateList getColorStateList(int id, Theme t) { return getColorStateList(id); }
    public float getDimension(int id) { name(id); return Droid.res.dimen(id); }
    public int getDimensionPixelSize(int id) { float f = getDimension(id); int r = Math.round(f); return r == 0 && f > 0 ? 1 : r; }
    public int getDimensionPixelOffset(int id) { return (int) getDimension(id); }
    public float getFraction(int id, int base, int pbase) { String[] n = name(id); Object v = Droid.res.resolve("@" + n[0] + "/" + n[1]); String s = v == null ? "0" : v.toString(); boolean p = s.endsWith("%p"); float f = Float.parseFloat(s.replace("%p", "").replace("%", "")) / 100f; return f * (p ? pbase : base); }
    public float getFloat(int id) { String[] n = name(id); Object v = Droid.res.resolve("@" + n[0] + "/" + n[1]); return v == null ? 0 : Float.parseFloat(v.toString()); }
    public int getInteger(int id) { name(id); return Droid.res.integer(id); }
    public boolean getBoolean(int id) { name(id); return Droid.res.bool(id); }
    public Drawable getDrawable(int id) { String[] n = name(id); Drawable d = Drawables.from("@" + n[0] + "/" + n[1]); if (d == null) throw new NotFoundException("Drawable " + n[1]); return d; }
    public Drawable getDrawable(int id, Theme t) { return getDrawable(id); }
    public Drawable getDrawableForDensity(int id, int density) { return getDrawable(id); }
    public int getIdentifier(String name, String defType, String defPackage) {
        String n = name; int c = n.indexOf(':'); if (c >= 0) n = n.substring(c + 1);
        String type = defType; int s = n.indexOf('/'); if (s >= 0) { type = n.substring(0, s); n = n.substring(s + 1); }
        if (type == null) return 0;
        Integer i = Droid.res.byName.get(type + "/" + n);
        return i == null ? 0 : i;
    }
    public String getResourceName(int id) { String[] n = name(id); return Droid.res.pkg + ":" + n[0] + "/" + n[1]; }
    public String getResourceEntryName(int id) { return name(id)[1]; }
    public String getResourceTypeName(int id) { return name(id)[0]; }
    public String getResourcePackageName(int id) { name(id); return Droid.res.pkg; }
    public DisplayMetrics getDisplayMetrics() { lab$refresh(); return mMetrics; }
    public Configuration getConfiguration() { lab$refresh(); return mConfig; }
    @Deprecated public void updateConfiguration(Configuration c, DisplayMetrics m) {}
    public AssetManager getAssets() { if (mAssets == null) mAssets = new AssetManager(); return mAssets; }
    public InputStream openRawResource(int id) {
        String[] n = name(id);
        Object f = Droid.res.drawable(n[1]);
        String path = Res.str(Res.map(Droid.res.xml.get("files")).get(n[0] + "/" + n[1]));
        if (path == null) throw new NotFoundException("raw " + n[1]);
        try { return new FileInputStream(new File(Droid.be.bundleDir(), path)); } catch (FileNotFoundException e) { throw new NotFoundException(path, e); }
    }
    public InputStream openRawResource(int id, TypedValue v) { return openRawResource(id); }
    public AssetFileDescriptor openRawResourceFd(int id) { String[] n = name(id); String path = Res.str(Res.map(Droid.res.xml.get("files")).get(n[0] + "/" + n[1])); return new AssetFileDescriptor(new File(Droid.be.bundleDir(), path)); }
    public void getValue(int id, TypedValue out, boolean resolve) { String[] n = name(id); Object v = Droid.res.resolve("@" + n[0] + "/" + n[1]); out.string = v == null ? null : v.toString(); out.resourceId = id; out.type = TypedValue.TYPE_STRING; if (v != null) { try { out.data = Res.parseInt(v.toString()); out.type = TypedValue.TYPE_INT_DEC; } catch (Exception e) {} } }
    public android.graphics.Typeface getFont(int id) { return android.graphics.Typeface.DEFAULT; }
    public XmlResourceParser getXml(int id) { Droid.missing("Resources.getXml"); throw new NotFoundException("xml " + id); }
    public XmlResourceParser getLayout(int id) { Droid.missing("Resources.getLayout"); throw new NotFoundException("layout " + id); }
    public XmlResourceParser getAnimation(int id) { throw new NotFoundException("anim " + id); }
    public final Theme newTheme() { return new Theme(); }
    public final void flushLayoutCache() {}

    public final class Theme {
        public String lab$style;
        public void applyStyle(int resId, boolean force) { String[] n = Droid.res.name(resId); if (n != null) lab$style = n[1]; }
        public void setTo(Theme o) { lab$style = o.lab$style; }
        public TypedArray obtainStyledAttributes(int[] attrs) { return new TypedArray(Resources.this, null, attrs, null, lab$style); }
        public TypedArray obtainStyledAttributes(int resId, int[] attrs) { String[] n = Droid.res.name(resId); return new TypedArray(Resources.this, null, attrs, n == null ? null : n[1], lab$style); }
        public TypedArray obtainStyledAttributes(android.util.AttributeSet set, int[] attrs, int defStyleAttr, int defStyleRes) {
            String def = null;
            if (defStyleRes != 0) { String[] n = Droid.res.name(defStyleRes); if (n != null) def = n[1]; }
            if (def == null && defStyleAttr != 0) { String an = Droid.res.androidAttrs.get(defStyleAttr); if (an == null && Droid.res.name(defStyleAttr) != null) an = Droid.res.name(defStyleAttr)[1]; Object v = an == null ? null : Droid.res.themeAttr(an); if (v != null) def = v.toString().replace("@style/", "").replace("@android:style/", ""); }
            return new TypedArray(Resources.this, set instanceof Attrs ? (Attrs) set : null, attrs, def, lab$style);
        }
        public boolean resolveAttribute(int resid, TypedValue out, boolean resolveRefs) {
            String an = Droid.res.androidAttrs.get(resid); if (an == null && Droid.res.name(resid) != null) an = Droid.res.name(resid)[1];
            if (an == null) return false;
            Object raw = Droid.res.themeAttr(an); if (raw == null) return false;
            String s = raw.toString();
            out.resourceId = Droid.res.refId(s);
            Object v = Droid.res.resolve(s);
            out.string = v == null ? s : v.toString();
            if (v != null && v.toString().startsWith("#")) { out.type = TypedValue.TYPE_INT_COLOR_ARGB8; out.data = Res.parseColor(v.toString()); }
            else if (v != null && (v.toString().endsWith("dp") || v.toString().endsWith("sp") || v.toString().endsWith("px") || v.toString().endsWith("dip"))) { out.type = TypedValue.TYPE_DIMENSION; out.data = Math.round(Droid.res.dimen(v)); out.lab$px = Droid.res.dimen(v); }
            else if ("true".equals(String.valueOf(v)) || "false".equals(String.valueOf(v))) { out.type = TypedValue.TYPE_INT_BOOLEAN; out.data = "true".equals(String.valueOf(v)) ? 1 : 0; }
            else if (out.resourceId != 0) { out.type = TypedValue.TYPE_REFERENCE; out.data = out.resourceId; }
            else { out.type = TypedValue.TYPE_STRING; }
            return true;
        }
        public Resources getResources() { return Resources.this; }
        public Drawable getDrawable(int id) { return Resources.this.getDrawable(id); }
        public int getChangingConfigurations() { return 0; }
        public void rebase() {}
        public void dump(int p, String t, String pre) {}
    }
}
