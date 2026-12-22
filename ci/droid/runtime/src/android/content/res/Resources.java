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
    private String[] name(int id) { String[] n = Droid.res.name(id); if (n == null) n = Droid.res.androidName(id); if (n == null) { String f = lab.droid.Framework.name(id); int i = f == null ? -1 : f.indexOf('/'); if (i > 0) n = new String[] { f.substring(0, i), f.substring(i + 1) }; } if (n == null) throw new NotFoundException("Resource ID #0x" + Integer.toHexString(id)); return n; }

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
    public int getColor(int id, Theme t) { String ov = lab$overlayOf(t); if (ov == null) return getColor(id); Droid.res.overlay = ov; try { return getColor(id); } finally { Droid.res.overlay = null; } }
    /** a theme's own style when it differs from the activity's (a ContextThemeWrapper's overlay), else null */
    public static String lab$overlayOf(Theme t) {
        String ov = t == null ? null : t.lab$style;
        return ov == null || ov.equals(Droid.res.activityTheme) || Droid.res.overlay != null ? null : ov;
    }
    public ColorStateList getColorStateList(int id) { return ColorStateList.lab$of(id); }
    public ColorStateList getColorStateList(int id, Theme t) {
        String ov = lab$overlayOf(t);
        if (ov == null) return getColorStateList(id);
        Droid.res.overlay = ov;   // "?colorContainer" in the selector means this theme's value (on the main thread, as inflation is)
        try { return getColorStateList(id); } finally { Droid.res.overlay = null; }
    }
    public float getDimension(int id) { name(id); return Droid.res.dimen(id); }
    public int getDimensionPixelSize(int id) { float f = getDimension(id); int r = Math.round(f); return r == 0 && f > 0 ? 1 : r; }
    public int getDimensionPixelOffset(int id) { return (int) getDimension(id); }
    public float getFraction(int id, int base, int pbase) { Object v = Droid.res.resolve(lab$ref(id)); String s = v == null ? "0" : v.toString(); boolean p = s.endsWith("%p"); float f = Float.parseFloat(s.replace("%p", "").replace("%", "")) / 100f; return f * (p ? pbase : base); }
    public float getFloat(int id) { Object v = Droid.res.resolve(lab$ref(id)); return v == null ? 0 : Float.parseFloat(v.toString()); }
    public int getInteger(int id) { name(id); return Droid.res.integer(id); }
    public boolean getBoolean(int id) { name(id); return Droid.res.bool(id); }
    public Drawable getDrawable(int id) { return getDrawable(id, null); }
    public Drawable getDrawable(int id, Theme t) {
        String ref;
        try { ref = lab$ref(id); }
        catch (NotFoundException e) {
            // a platform id (0x01...) this build's table doesn't name: Android always has its own drawables, so stand in a
            // clear one as for the named ones (Lawnchair falls back to android.R.mipmap.sym_def_app_icon and loops on a throw)
            if ((id >>> 24) == 0x01) { Droid.missing("framework drawable #0x" + Integer.toHexString(id)); return new android.graphics.drawable.ColorDrawable(0); }
            // an app picture the table lacks while its neighbours are pictures: the download left out the part (a split
            // APK) that holds them, as APKPure's base-only "XAPK" files do. Show nothing there rather than stop the screen
            if (lab$lostPicture(id)) { Droid.missing("app picture #0x" + Integer.toHexString(id) + " (not in this download: its screen-size split APK is missing)"); return new android.graphics.drawable.ColorDrawable(0); }
            throw e;
        } Drawable d = Drawables.from(ref, t == null ? null : t.lab$style);
        // the platform's own drawables (selectors, dividers) aren't bundled: stand in a clear one rather than crash
        if (d == null && ref != null && ref.startsWith("@android:")) { Droid.missing("framework drawable " + ref); return new android.graphics.drawable.ColorDrawable(0); }
        if (d == null) throw new NotFoundException("Drawable " + ref); return d;
    }
    public Drawable getDrawableForDensity(int id, int density) { return getDrawable(id); }
    public int getIdentifier(String name, String defType, String defPackage) {
        String n = name; int c = n.indexOf(':'); if (c >= 0) n = n.substring(c + 1);
        String type = defType; int s = n.indexOf('/'); if (s >= 0) { type = n.substring(0, s); n = n.substring(s + 1); }
        if (type == null) return 0;
        if ("android".equals(defPackage) || name.startsWith("android:")) return lab.droid.Framework.id(type, n);
        Integer i = Droid.res.byName.get(type + "/" + n);
        return i == null ? 0 : i;
    }
    public String getResourceName(int id) { String[] n = name(id); return Droid.res.pkg + ":" + n[0] + "/" + n[1]; }
    public String getResourceEntryName(int id) { return name(id)[1]; }
    public String getResourceTypeName(int id) { return name(id)[0]; }
    public String getResourcePackageName(int id) { name(id); return Droid.res.pkg; }
    public DisplayMetrics getDisplayMetrics() { lab$refresh(); return mMetrics; }
    public Configuration getConfiguration() { lab$refresh(); if (lab$over != null) lab$applyOver(); return mConfig; }
    private Configuration lab$over;
    /** a Resources answering the same values with some of the configuration overridden (night mode, font scale,
     *  language) as a context's override configuration asks */
    public Resources lab$withOverride(Configuration over) {
        Resources r = new Resources(); r.mAssets = mAssets;
        Configuration o = new Configuration(over);
        if (lab$over != null) { Configuration base = new Configuration(lab$over); if (over.fontScale <= 0) o.fontScale = base.fontScale; }
        r.lab$over = o;
        return r;
    }
    private void lab$applyOver() {
        // as Configuration.updateFrom: the type and night parts each apply only when set (0 = undefined); -1 is
        // AppCompat's probe for an uncached context and overrides nothing
        int ui = lab$over.uiMode;
        if (ui != -1 && ui != 0) {
            int cur = mConfig.uiMode;
            if ((ui & Configuration.UI_MODE_TYPE_MASK) != 0) cur = (cur & ~Configuration.UI_MODE_TYPE_MASK) | (ui & Configuration.UI_MODE_TYPE_MASK);
            if ((ui & Configuration.UI_MODE_NIGHT_MASK) != 0) cur = (cur & ~Configuration.UI_MODE_NIGHT_MASK) | (ui & Configuration.UI_MODE_NIGHT_MASK);
            mConfig.uiMode = cur;
        }
        if (lab$over.fontScale > 0) mConfig.fontScale = lab$over.fontScale;
        if (lab$over.locale != null) mConfig.locale = lab$over.locale;
    }
    /** as Android, the configuration these resources answer changes (AppCompat's night mode for an activity that handles
     *  uiMode itself; locale changers). Only the parts an app can choose are kept: night and type, font scale, language. */
    @Deprecated public void updateConfiguration(Configuration c, DisplayMetrics m) {
        if (c == null) return;
        Configuration cur = new Configuration(getConfiguration());   // only what the caller changed sticks, so a copy-and-set-locale
        Configuration o = lab$over != null ? new Configuration(lab$over) : new Configuration();
        if (lab$over == null) { o.uiMode = 0; o.fontScale = 0; o.locale = null; }
        if (c.uiMode != 0 && c.uiMode != -1 && c.uiMode != cur.uiMode) o.uiMode = c.uiMode;   // doesn't pin day/night or text size
        if (c.fontScale > 0 && c.fontScale != cur.fontScale) o.fontScale = c.fontScale;
        if (c.locale != null && !c.locale.equals(cur.locale)) o.locale = c.locale;
        lab$over = o;
    }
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
    /** "@type/name" for the app's resources, "@android:type/name" for the framework's */
    private String lab$ref(int id) { String[] n = name(id); return (Droid.res.name(id) == null ? "@android:" : "@") + n[0] + "/" + n[1]; }
    /** an app picture id the table lacks while its neighbours are pictures (see getDrawable) */
    private static boolean lab$lostPicture(int id) {
        if ((id >>> 24) != 0x7f || Droid.res.name(id) != null) return false;
        String ty = Droid.res.typeOfRange(id); return "drawable".equals(ty) || "mipmap".equals(ty);
    }
    public void getValue(int id, TypedValue out, boolean resolve) {
        if (lab$lostPicture(id)) { out.type = TypedValue.TYPE_NULL; out.data = 0; out.string = null; out.resourceId = id; out.assetCookie = 1; return; }   // getDrawable shows nothing there
        String[] n = name(id); String ref = (Droid.res.name(id) == null ? "@android:" : "@") + n[0] + "/" + n[1];
        Object v = Droid.res.resolve(ref); String vs = v == null ? null : v.toString();
        out.string = vs; out.resourceId = id; out.type = TypedValue.TYPE_STRING; out.assetCookie = 1;
        if (vs == null && Droid.res.name(id) != null) {
            // a file resource (a font, raw data, an XML file): Android gives its path, which is how ResourcesCompat.getFont
            // tells a font file from a font-family XML
            String f = Res.str(Res.map(Droid.res.xml.get("files")).get(n[0] + "/" + n[1]));
            if (f == null && Droid.res.xml.get(n[0] + "/" + n[1]) != null) f = "res/" + n[0] + "/" + n[1] + ".xml";
            if (f != null) { out.string = f; out.data = 0; return; }
        }
        if (vs == null) { out.type = TypedValue.TYPE_NULL; out.data = 0; return; }
        if (vs.startsWith("#")) { out.type = TypedValue.TYPE_INT_COLOR_ARGB8; out.data = Res.parseColor(vs); return; }
        if (vs.equals("true") || vs.equals("false")) { out.type = TypedValue.TYPE_INT_BOOLEAN; out.data = vs.equals("true") ? 1 : 0; return; }
        if (vs.matches("-?[0-9]+")) { try { out.data = Integer.parseInt(vs); out.type = TypedValue.TYPE_INT_DEC; } catch (NumberFormatException e) {} return; }
        if (vs.matches("-?[0-9.]+(dp|dip|sp|px)")) { out.type = TypedValue.TYPE_DIMENSION; out.data = Math.round(Droid.res.dimen(vs)); out.lab$px = Droid.res.dimen(vs); }
    }
    public android.graphics.Typeface getFont(int id) { String[] n = name(id); if (n == null || !n[0].equals("font")) throw new NotFoundException("font #0x" + Integer.toHexString(id)); return android.graphics.Typeface.lab$fromRes(n[1]); }
    /** a pull parser over a bundled XML resource (layout, menu, xml, anim, animator, transition...) */
    private XmlResourceParser lab$parser(int id, String what) {
        String[] n = Droid.res.name(id);
        if (n == null && (id >>> 24) == 0x01) {   // Android's own interpolators, which apps read by number
            java.util.Map<String, Object> f = lab.droid.Framework.interpolator(lab.droid.Framework.name(id));
            if (f != null) return new lab.droid.TreeParser(f, lab.droid.Framework.name(id));
        }
        if (n == null) throw new NotFoundException(what + " #0x" + Integer.toHexString(id));
        Object t = n[0].equals("layout") ? Droid.res.layouts.get(n[1]) : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (t == null && (n[0].equals("drawable") || n[0].equals("color") || n[0].equals("mipmap"))) t = Droid.res.drawable(n[0], n[1]);
        // a vector drawn to a picture at build time: its own XML, for code that parses it (Compose vectorResource)
        if (t instanceof java.util.Map && ((java.util.Map<?, ?>) t).get("tag") == null && ((java.util.Map<?, ?>) t).get("tree") != null) t = Droid.res.vectorTree(t);
        if (t == null && n[0].equals("color")) {
            // a plain colour value read as a colour list (ResourcesCompat on a theme-dependent colour): one item, as Android's own list for it
            Object v = Droid.res.resolve("@color/" + n[1]);
            // a colour kept as a theme attribute or another colour's alias: its value now, as Android resolves it
            if (!(v instanceof String && ((String) v).startsWith("#"))) {
                try { v = String.format("#%08x", Droid.res.colorOf(Droid.res.throughAttrs(v instanceof String ? (String) v : "@color/" + n[1]))); }
                catch (RuntimeException e) { Droid.log("droid-missing: colour " + n[1] + " (" + v + ") read as a colour list"); }
            }
            if (v instanceof String && ((String) v).startsWith("#")) {
                java.util.Map<String, Object> item = new java.util.HashMap<String, Object>(), attrs = new java.util.HashMap<String, Object>(), sel = new java.util.HashMap<String, Object>();
                attrs.put("android:color", v); item.put("tag", "item"); item.put("attrs", attrs);
                sel.put("tag", "selector"); sel.put("children", java.util.Collections.singletonList(item));
                t = sel;
            }
        }
        if (!(t instanceof java.util.Map) || ((java.util.Map<?, ?>) t).get("tag") == null) throw new NotFoundException(what + " " + n[0] + "/" + n[1] + " is not a bundled XML file");
        @SuppressWarnings("unchecked") java.util.Map<String, Object> m = (java.util.Map<String, Object>) t;
        return new lab.droid.TreeParser(m, n[0] + "/" + n[1]);
    }
    public XmlResourceParser getXml(int id) { return lab$parser(id, "xml"); }
    public XmlResourceParser getLayout(int id) { return lab$parser(id, "layout"); }
    public XmlResourceParser getAnimation(int id) { return lab$parser(id, "anim"); }
    public final Theme newTheme() { return new Theme(); }
    public final void flushLayoutCache() {}

    public TypedArray obtainAttributes(android.util.AttributeSet set, int[] attrs) { return TypedArray.lab$plain(this, Attrs.of(set), attrs); }

    public final class Theme {
        public String lab$style;
        /** as Android: the style's attributes are laid over the theme's; with force false, ones the theme already sets
         *  stay (PreferenceFragmentCompat lays its overlay under an app's own preferenceFragmentCompatStyle) */
        public void applyStyle(int resId, boolean force) {
            String[] n = Droid.res.name(resId); if (n == null) return;
            String add = n[1], cur = lab$style;
            if (cur == null) cur = force ? null : Droid.res.baseThemeName();
            if (cur == null || cur.equals(add)) { lab$style = add; return; }
            java.util.List<String> parts = new java.util.ArrayList<String>(java.util.Arrays.asList(cur.split("\\+")));
            if (force) { parts.remove(add); parts.add(0, add); } else if (!parts.contains(add)) parts.add(add);
            while (parts.size() > 8) parts.remove(force ? parts.size() - 1 : parts.size() - 2);   // a theme re-applied without end stays bounded
            StringBuilder b = new StringBuilder(); for (String p : parts) { if (b.length() > 0) b.append('+'); b.append(p); }
            lab$style = b.toString();
        }
        /** this theme's own value for an attribute, then the app's */
        public Object lab$attr(String an) { Object v = lab$style == null ? null : Droid.res.styleItem(lab$style, an, 0); return v != null ? v : Droid.res.themeAttr(an); }
        public void setTo(Theme o) { lab$style = o.lab$style; }
        public TypedArray obtainStyledAttributes(int[] attrs) { return new TypedArray(Resources.this, null, attrs, null, lab$style); }
        public TypedArray obtainStyledAttributes(int resId, int[] attrs) { String[] n = Droid.res.name(resId); return new TypedArray(Resources.this, null, attrs, n == null ? null : n[1], lab$style); }
        public TypedArray obtainStyledAttributes(android.util.AttributeSet set, int[] attrs, int defStyleAttr, int defStyleRes) {
            // as Android: the theme's style for defStyleAttr wins; defStyleRes is only the fallback when the theme names none
            String def = null;
            if (defStyleAttr != 0) { String an = Droid.res.androidAttrs.get(defStyleAttr); if (an == null && Droid.res.name(defStyleAttr) != null) an = Droid.res.name(defStyleAttr)[1]; Object v = an == null ? null : lab$attr(an);
                for (int hop = 0; hop < 8 && v != null && v.toString().startsWith("?"); hop++) { String s = v.toString(); v = lab$attr(s.substring(s.indexOf('/') + 1).replace("?", "")); }   // ?floatingActionButtonStyle -> ?floatingActionButtonPrimaryStyle -> @style/...
                if (v != null) def = v.toString().replace("@style/", "").replace("@android:style/", ""); }
            if (def == null && defStyleRes != 0) { String[] n = Droid.res.name(defStyleRes); if (n != null) def = n[1]; }
            return new TypedArray(Resources.this, Attrs.of(set), attrs, def, lab$style);
        }
        public boolean resolveAttribute(int resid, TypedValue out, boolean resolveRefs) {
            String an = Droid.res.androidAttrs.get(resid); if (an == null && Droid.res.name(resid) != null) an = Droid.res.name(resid)[1];
            if (an == null) return false;
            Object raw = lab$attr(an); if (raw == null) return false;
            String s = raw.toString();
            if (s.startsWith("?")) { String t = Droid.res.throughAttrs(s); if (t == null) return false; s = t; }
            out.resourceId = Droid.res.refId(s);
            Object v = Droid.res.resolve(s);
            out.string = v == null ? s : v.toString();
            if (v != null && v.toString().startsWith("#")) { out.type = TypedValue.TYPE_INT_COLOR_ARGB8; out.data = Res.parseColor(v.toString()); if (out.resourceId == 0) out.resourceId = Droid.res.literalColorId(v.toString()); }   // a literal colour (a theme's, or a framework one this bundle has no id for) gets an id of its own
            else if (v != null && (v.toString().endsWith("dp") || v.toString().endsWith("sp") || v.toString().endsWith("px") || v.toString().endsWith("dip"))) { out.type = TypedValue.TYPE_DIMENSION; out.data = Math.round(Droid.res.dimen(v)); out.lab$px = Droid.res.dimen(v); if (out.resourceId == 0) out.resourceId = Droid.res.literalId("dimen", v.toString()); }
            else if ("true".equals(String.valueOf(v)) || "false".equals(String.valueOf(v))) { out.type = TypedValue.TYPE_INT_BOOLEAN; out.data = "true".equals(String.valueOf(v)) ? 1 : 0; }
            else if (resolveRefs && v != null && s.matches("^@(android:)?string/.+")) { out.type = TypedValue.TYPE_STRING; out.data = 0; }
            else if (resolveRefs && v != null && s.matches("^@(android:)?integer/.+") && v.toString().matches("-?\\d+")) { out.type = TypedValue.TYPE_INT_DEC; out.data = Integer.parseInt(v.toString()); }
            else if (out.resourceId != 0 && resolveRefs && lab$fileRef(s) != null) { out.type = TypedValue.TYPE_STRING; out.string = lab$fileRef(s); out.data = 0; }
            else if (out.resourceId != 0) { out.type = TypedValue.TYPE_REFERENCE; out.data = out.resourceId; }
            else { out.type = TypedValue.TYPE_STRING; }
            return true;
        }
        /** Android resolves a reference to a file resource (interpolator, anim, layout, xml...) to a string holding its
         *  path, e.g. Material's motion easing reads ?attr/motionEasing* that way. */
        private String lab$fileRef(String ref) {
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("^@(?:android:)?(interpolator|anim|animator|xml|layout|menu|transition|raw|font|navigation)/(.+)$").matcher(ref);
            if (!m.find()) return null;
            String file = Res.str(Res.map(Droid.res.xml.get("files")).get(m.group(1) + "/" + m.group(2)));   // a font file keeps its own name (.ttf, .otf)
            return file != null && !file.endsWith(".xml") ? file : "res/" + m.group(1) + "/" + m.group(2) + ".xml";
        }
        public Resources getResources() { return Resources.this; }
        public Drawable getDrawable(int id) { return Resources.this.getDrawable(id); }
        public int getChangingConfigurations() { return 0; }
        public void rebase() {}
        public void dump(int p, String t, String pre) {}
    }
    public Drawable getDrawableForDensity(int id, int density, Theme t) { return getDrawable(id, t); }
}
