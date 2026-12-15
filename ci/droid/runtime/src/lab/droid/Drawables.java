package lab.droid;

import android.graphics.*;
import android.graphics.drawable.*;
import java.io.File;
import java.util.*;

/** Drawables from the APK's resources: images, and XML drawables (shape, selector, layer-list, inset, ripple...). */
public final class Drawables {
    private Drawables() {}
    public static Bg toBg(Drawable d) {
        if (d == null) return null;
        Bg g = d.lab$bg();
        int t = g == null || g.image == null ? 0 : d.lab$tintColor();
        if (t != 0 && g.tint != t) { Bg c = new Bg(g.color); c.radius = g.radius; c.strokeWidth = g.strokeWidth; c.strokeColor = g.strokeColor; c.image = g.image; c.oval = g.oval; c.tint = t; g = c; }
        return g;
    }

    /** the theme (style name) a drawable is being loaded for: icons whose colour is a theme attribute take it from here */
    private static final ThreadLocal<String> THEME = new ThreadLocal<String>();
    /** like from(ref), for a context with this theme style (null: the app's theme) */
    public static Drawable from(String ref, String themeStyle) {
        if (themeStyle == null) return from(ref);
        String was = THEME.get(); THEME.set(themeStyle);
        try { return from(ref); } finally { THEME.set(was); }
    }
    /** a colour reference resolved in a theme: ?attr chains look in the theme's style first, then the app's theme */
    public static int themeColor(String ref, String themeStyle) {
        Object v = ref;
        for (int i = 0; i < 12 && v instanceof String && ((String) v).startsWith("?"); i++) {
            String s = (String) v, an = s.substring(s.indexOf('/') + 1).replace("?", "").replace("android:", "").replace("attr/", "");
            Object n = themeStyle == null ? null : Droid.res.styleItem(themeStyle, an, 0);
            if (n == null) n = Droid.res.themeAttr(an);
            if (n == null) return 0;
            v = n;
        }
        return Droid.res.colorOf(v);
    }

    /** "@drawable/x", "@mipmap/x", "@color/x", "#rrggbb", "?attr/x" -> a new Drawable (null for @null) */
    public static Drawable from(String ref) {
        if (ref == null) return null;
        Object r = Droid.res.resolve(ref);
        if (r == null) {
            // a platform drawable the app's resources don't carry, named directly or through a theme attribute
            String t = ref;
            String attr = null;
            for (int i = 0; i < 8 && t != null && t.startsWith("?"); i++) { attr = t.substring(t.indexOf('/') + 1).replace("?", "").replace("android:", "").replace("attr/", ""); Object o = Droid.res.themeAttr(attr); t = o == null ? null : o.toString(); }
            if (t != null && t.startsWith("@android:drawable/")) return platform(t);   // null for the rest, quietly as before: callers put their own default in
            if (t == null && attr != null) { Drawable g = Glyph.forAttr(attr); if (g != null) return g; }
            if (!ref.startsWith("@null")) Droid.missing("drawable " + ref + (t == null ? " (a theme attribute the theme doesn't set)" : " = " + t + " (not in the build)"));
            return null;
        }
        String s = r.toString();
        if (s.startsWith("#")) return new ColorDrawable(Res.parseColor(s));
        if (s.startsWith("@") && s.contains("/")) {
            String type = s.substring(s.startsWith("@+") ? 2 : 1, s.indexOf('/')), name = s.substring(s.indexOf('/') + 1);
            if (type.contains(":")) type = type.substring(type.indexOf(':') + 1);
            Object e = Droid.res.drawable(type, name);
            if (e != null) return fromEntry(e);
            if (type.equals("color")) return new ColorDrawable(Droid.res.colorOf(s));
            if (s.startsWith("@android:")) return platform(s);
            // say what the build knew of the name (an alias in values, or nothing), so the next round shows why
            java.util.Map<String, Object> vals = Droid.res.values.get(type); Object alias = vals == null ? null : vals.get(name);
            Droid.missing("drawable " + s + (s.equals(ref) ? "" : " (from " + ref + ")") + (alias != null ? " = " + alias : " (not in the build)"));
            return null;
        }
        return null;
    }
    /** the platform's own drawables always exist on Android, and apps read their size (a list divider's height):
     *  dividers are a thin line in the light theme's divider colour */
    static Drawable platform(String s) {
        String name = s.substring(s.indexOf('/') + 1);
        if (name.contains("divider")) { android.graphics.drawable.GradientDrawable g = new android.graphics.drawable.GradientDrawable(); g.setColor(0x1F000000); int px = Math.max(1, Math.round(Droid.res.density() * 0.5f)); g.setSize(px, px); return g; }
        return Glyph.forName(name);   // Android's own icons, drawn; others null as before: callers put their own default in (a progress bar's track, a selector)
    }
    @SuppressWarnings("unchecked")
    static Drawable fromEntry(Object e) {
        if (!(e instanceof Map)) return null;
        Map<String, Object> m = (Map<String, Object>) e;
        Object file = m.get("file");
        if (file != null) {
            String path = new File(Droid.be.bundleDir(), file.toString()).getPath();
            // the build records each picture's size; asking the platform decodes the whole image (slow on the main thread)
            int[] wh = m.get("w") instanceof Number && m.get("h") instanceof Number ? new int[] { ((Number) m.get("w")).intValue(), ((Number) m.get("h")).intValue() } : Droid.be.imageSize(path);
            if (wh == null) { Droid.missing("image " + file); return new ColorDrawable(0); }
            float bucket = m.get("d") == null ? Droid.res.density() : ((Number) m.get("d")).floatValue();
            float scale = bucket <= 0 ? 1 : Droid.res.density() / bucket;
            Drawable img = new BitmapDrawable(null, Bitmap.lab$file(path, Math.max(1, Math.round(wh[0] * scale)), Math.max(1, Math.round(wh[1] * scale))));
            // an icon drawn in a theme colour (?attr/colorControlNormal): drawn white at build time, tinted here
            Object tn = m.get("tint");
            if (tn != null) { int c = themeColor(tn.toString(), THEME.get()); if (c == 0 && m.get("tintDefault") != null) c = Res.parseColor(m.get("tintDefault").toString()); img.setTint(c == 0 ? 0xDE000000 : c); }
            if (Boolean.TRUE.equals(m.get("animated"))) return new android.graphics.drawable.AnimatedVectorDrawable(img);
            return Boolean.TRUE.equals(m.get("vector")) ? new VectorDrawable(img) : img;
        }
        if (m.get("tag") != null) return fromXml(m);
        if (m.get("color") != null) return new ColorDrawable(Droid.res.colorOf(m.get("color")));
        return null;
    }
    static String a(Map<String, Object> attrs, String n) { Object v = attrs.get("android:" + n); if (v == null) v = attrs.get("app:" + n); return v == null ? null : v.toString(); }
    @SuppressWarnings("unchecked") static List<Map<String, Object>> kids(Map<String, Object> t) { Object k = t.get("children"); return k == null ? new ArrayList<Map<String, Object>>() : (List<Map<String, Object>>) k; }
    static Map<String, Object> attrs(Map<String, Object> t) { return Res.map(t.get("attrs")); }
    /** an <item>'s drawable: its android:drawable attribute, or its first child element */
    static Drawable itemDrawable(Map<String, Object> item) {
        String d = a(attrs(item), "drawable");
        if (d != null) return from(d);
        String c = a(attrs(item), "color");
        if (c != null) return new ColorDrawable(Droid.res.colorOf(c));
        for (Map<String, Object> k : kids(item)) return fromXml(k);
        return null;
    }
    static int[] states(Map<String, Object> attrs) {
        List<Integer> st = new ArrayList<Integer>();
        String[] names = { "state_pressed", "state_focused", "state_selected", "state_checked", "state_enabled", "state_activated", "state_checkable", "state_window_focused", "state_hovered" };
        int[] ids = { 16842919, 16842908, 16842913, 16842912, 16842910, 16843518, 16842911, 16842909, 16843623 };
        for (int i = 0; i < names.length; i++) { String v = a(attrs, names[i]); if (v != null) st.add("true".equals(String.valueOf(Droid.res.resolve(v))) ? ids[i] : -ids[i]); }
        int[] r = new int[st.size()]; for (int i = 0; i < r.length; i++) r[i] = st.get(i); return r;
    }
    public static Drawable fromXml(Map<String, Object> t) {
        String tag = String.valueOf(t.get("tag"));
        Map<String, Object> at = attrs(t);
        if (tag.equals("shape")) return shape(t);
        if (tag.equals("selector") || tag.equals("animated-selector")) {
            StateListDrawable s = new StateListDrawable();
            for (Map<String, Object> item : kids(t)) if ("item".equals(item.get("tag"))) { Drawable d = itemDrawable(item); s.addState(states(attrs(item)), d == null ? new ColorDrawable(0) : d); }
            return s;
        }
        if (tag.equals("layer-list") || tag.equals("transition")) {
            List<Drawable> ls = new ArrayList<Drawable>(); List<int[]> ins = new ArrayList<int[]>(); List<Integer> ids = new ArrayList<Integer>(); List<int[]> geo = new ArrayList<int[]>();
            for (Map<String, Object> item : kids(t)) {
                if (!"item".equals(item.get("tag"))) continue;
                Map<String, Object> ia = attrs(item);
                Drawable d = itemDrawable(item); if (d == null) d = new ColorDrawable(0);
                ls.add(d);
                ins.add(new int[]{ Math.round(Droid.res.dimen(nz(a(ia, "left"), a(ia, "start")))), Math.round(Droid.res.dimen(a(ia, "top"))), Math.round(Droid.res.dimen(nz(a(ia, "right"), a(ia, "end")))), Math.round(Droid.res.dimen(a(ia, "bottom"))) });
                ids.add(Droid.res.refId(a(ia, "id")));
                geo.add(new int[] { a(ia, "gravity") == null ? 0 : android.view.Gravity.lab$parse(a(ia, "gravity"), 0), a(ia, "width") == null ? -1 : Math.round(Droid.res.dimen(a(ia, "width"))), a(ia, "height") == null ? -1 : Math.round(Droid.res.dimen(a(ia, "height"))) });
            }
            LayerDrawable l = tag.equals("transition") ? new TransitionDrawable(ls.toArray(new Drawable[0])) : new LayerDrawable(ls.toArray(new Drawable[0]));
            for (int i = 0; i < ins.size(); i++) { int[] x = ins.get(i); l.setLayerInset(i, x[0], x[1], x[2], x[3]); if (ids.get(i) != 0) l.setId(i, ids.get(i)); int[] g = geo.get(i); if (g[0] != 0) l.setLayerGravity(i, g[0]); if (g[1] >= 0 || g[2] >= 0) l.setLayerSize(i, g[1], g[2]); }
            return l;
        }
        if (tag.equals("inset")) {
            Drawable d = a(at, "drawable") != null ? from(a(at, "drawable")) : kids(t).isEmpty() ? null : fromXml(kids(t).get(0));
            int all = Math.round(Droid.res.dimen(a(at, "inset")));
            return new InsetDrawable(d, nzi(a(at, "insetLeft"), all), nzi(a(at, "insetTop"), all), nzi(a(at, "insetRight"), all), nzi(a(at, "insetBottom"), all));
        }
        if (tag.equals("ripple")) {
            // every item is a layer with its id, as Android's (apps find theirs by id); the mask item only shapes the ripple
            RippleDrawable r = new RippleDrawable(null, null, null);
            for (Map<String, Object> item : kids(t)) {
                if (!"item".equals(item.get("tag"))) continue;
                String id = a(attrs(item), "id"); int rid = Droid.res.refId(id);
                Drawable d = itemDrawable(item); if (d == null) d = new ColorDrawable(0);
                if (rid == 0x0102002e || id != null && id.endsWith("id/mask")) { r.lab$setMask(d); continue; }
                int i = r.addLayer(d); if (rid != 0) r.setId(i, rid);
            }
            return r;
        }
        if (tag.equals("bitmap") || tag.equals("nine-patch")) return from(a(at, "src"));
        if (tag.equals("color")) return new ColorDrawable(Droid.res.colorOf(a(at, "color")));
        if (tag.equals("animation-list")) {
            AnimationDrawable an = new AnimationDrawable();
            an.setOneShot("true".equals(a(at, "oneshot")));
            for (Map<String, Object> item : kids(t)) { Drawable d = itemDrawable(item); an.addFrame(d == null ? new ColorDrawable(0) : d, Res.parseInt(String.valueOf(nz(a(attrs(item), "duration"), "100")))); }
            return an;
        }
        if (tag.equals("level-list") || tag.equals("scale") || tag.equals("clip") || tag.equals("rotate") || tag.equals("animated-rotate")) {
            String d = a(at, "drawable"); if (d != null) return from(d);
            for (Map<String, Object> item : kids(t)) { Drawable x = "item".equals(item.get("tag")) ? itemDrawable(item) : fromXml(item); if (x != null) return x; }
            return null;
        }
        if (tag.equals("adaptive-icon")) {
            // background and foreground only: the monochrome layer is for themed icons, never drawn on top
            Drawable bgd = null, fgd = null;
            for (Map<String, Object> k : kids(t)) { Object kt = k.get("tag"); if ("background".equals(kt)) bgd = itemDrawable(k); else if ("foreground".equals(kt)) fgd = itemDrawable(k); }
            return new android.graphics.drawable.AdaptiveIconDrawable(bgd, fgd);
        }
        if (tag.equals("vector") || tag.equals("animated-vector")) {
            Droid.missing("vector drawable that wasn't turned into an image at build time");
            GradientDrawable g = new GradientDrawable(); g.setColor(0);
            g.setSize(Math.round(Droid.res.dimen(nz(a(at, "width"), "24dp"))), Math.round(Droid.res.dimen(nz(a(at, "height"), "24dp"))));
            return tag.equals("animated-vector") ? new android.graphics.drawable.AnimatedVectorDrawable(g) : new VectorDrawable(g);
        }
        Droid.missing("drawable xml <" + tag + ">");
        return null;
    }
    static String nz(String a, String b) { return a != null ? a : b; }
    static int nzi(String v, int def) { return v == null ? def : Math.round(Droid.res.dimen(v)); }
    static Drawable shape(Map<String, Object> t) {
        GradientDrawable g = new GradientDrawable();
        String sh = a(attrs(t), "shape");
        if (sh != null) g.setShape(sh.equals("oval") || sh.equals("1") ? GradientDrawable.OVAL : sh.equals("line") || sh.equals("2") ? GradientDrawable.LINE : sh.equals("ring") || sh.equals("3") ? GradientDrawable.RING : GradientDrawable.RECTANGLE);
        for (Map<String, Object> k : kids(t)) {
            String tag = String.valueOf(k.get("tag")); Map<String, Object> ka = attrs(k);
            if (tag.equals("solid")) { String c = a(ka, "color"); if (c != null) g.setColor(android.content.res.ColorStateList.lab$fromValue(c)); }
            else if (tag.equals("corners")) {
                float r = Droid.res.dimen(a(ka, "radius"));
                float tl = a(ka, "topLeftRadius") != null ? Droid.res.dimen(a(ka, "topLeftRadius")) : r, tr = a(ka, "topRightRadius") != null ? Droid.res.dimen(a(ka, "topRightRadius")) : r;
                float bl = a(ka, "bottomLeftRadius") != null ? Droid.res.dimen(a(ka, "bottomLeftRadius")) : r, br = a(ka, "bottomRightRadius") != null ? Droid.res.dimen(a(ka, "bottomRightRadius")) : r;
                if (tl == r && tr == r && bl == r && br == r) g.setCornerRadius(r); else g.setCornerRadii(new float[]{ tl, tl, tr, tr, br, br, bl, bl });
            }
            else if (tag.equals("stroke")) g.setStroke(Math.max(1, Math.round(Droid.res.dimen(a(ka, "width")))), Droid.res.colorOf(a(ka, "color")));
            else if (tag.equals("gradient")) {
                List<Integer> cs = new ArrayList<Integer>();
                if (a(ka, "startColor") != null) cs.add(Droid.res.colorOf(a(ka, "startColor")));
                if (a(ka, "centerColor") != null) cs.add(Droid.res.colorOf(a(ka, "centerColor")));
                if (a(ka, "endColor") != null) cs.add(Droid.res.colorOf(a(ka, "endColor")));
                int[] arr = new int[cs.size()]; for (int i = 0; i < arr.length; i++) arr[i] = cs.get(i);
                if (arr.length > 0) g.setColors(arr);
            }
            else if (tag.equals("size")) g.setSize(Math.round(Droid.res.dimen(a(ka, "width"))), Math.round(Droid.res.dimen(a(ka, "height"))));
        }
        return g;
    }
}
