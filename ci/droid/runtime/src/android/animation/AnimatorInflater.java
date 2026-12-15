package android.animation;

import android.content.Context;
import android.view.animation.*;
import java.util.*;
import lab.droid.*;

/** Loads res/animator XML (converted to trees at build time): <set>, <objectAnimator>, <animator>, <propertyValuesHolder>. */
public class AnimatorInflater {
    @SuppressWarnings("unchecked")
    public static Animator loadAnimator(Context c, int id) {
        String[] n = Droid.res.name(id);
        Object tree = n == null ? null : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (!(tree instanceof Map)) { Droid.missing("AnimatorInflater.loadAnimator " + (n == null ? Framework.name(id) : n[1])); return new AnimatorSet(); }
        Animator a = build((Map<String, Object>) tree);
        return a == null ? new AnimatorSet() : a;
    }
    public static StateListAnimator loadStateListAnimator(Context c, int id) { return new StateListAnimator(); }

    static String s(Map<String, Object> a, String k) { Object v = a.get("android:" + k); return v == null ? null : String.valueOf(Droid.res.resolve(v)); }
    static long l(Map<String, Object> a, String k, long d) { String v = s(a, k); if (v == null) return d; try { return (long) Float.parseFloat(v); } catch (Exception e) { return d; } }
    static boolean colour(String v) { return v != null && v.startsWith("#"); }
    static float fl(String v) { if (v == null) return 0; try { return Float.parseFloat(v); } catch (Exception e) { return Droid.res.dimen(v); } }

    @SuppressWarnings("unchecked")
    static Animator build(Map<String, Object> t) {
        String tag = String.valueOf(t.get("tag")); Map<String, Object> a = Res.map(t.get("attrs"));
        List<Object> kids = t.get("children") instanceof List ? (List<Object>) t.get("children") : Collections.<Object>emptyList();
        if (tag.equals("set")) {
            AnimatorSet set = new AnimatorSet(); List<Animator> items = new ArrayList<Animator>();
            for (Object k : kids) if (k instanceof Map) { Animator x = build((Map<String, Object>) k); if (x != null) items.add(x); }
            String order = s(a, "ordering");
            if ("sequentially".equals(order) || "1".equals(order)) set.playSequentially(items); else set.playTogether(items);
            return set;
        }
        if (!tag.equals("objectAnimator") && !tag.equals("animator")) { Droid.missing("animator <" + tag + ">"); return null; }
        List<PropertyValuesHolder> holders = new ArrayList<PropertyValuesHolder>();
        for (Object k : kids) if (k instanceof Map && "propertyValuesHolder".equals(((Map<String, Object>) k).get("tag"))) {
            PropertyValuesHolder h = holder(Res.map(((Map<String, Object>) k).get("attrs")), s(Res.map(((Map<String, Object>) k).get("attrs")), "propertyName"));
            if (h != null) holders.add(h);
        }
        PropertyValuesHolder own = holder(a, tag.equals("objectAnimator") ? s(a, "propertyName") : "");
        if (own != null) holders.add(0, own);
        ValueAnimator va = tag.equals("objectAnimator") ? new ObjectAnimator() : new ValueAnimator();
        if (!holders.isEmpty()) va.setValues(holders.toArray(new PropertyValuesHolder[0]));
        else if (va instanceof ObjectAnimator && s(a, "propertyName") != null) ((ObjectAnimator) va).setPropertyName(s(a, "propertyName"));
        va.setDuration(l(a, "duration", 300));
        va.setStartDelay(l(a, "startOffset", 0));
        String rc = s(a, "repeatCount"); if (rc != null) va.setRepeatCount(rc.equals("infinite") ? ValueAnimator.INFINITE : (int) fl(rc));
        String rm = s(a, "repeatMode"); if (rm != null) va.setRepeatMode(rm.equals("reverse") || rm.equals("2") ? ValueAnimator.REVERSE : ValueAnimator.RESTART);
        Object in = a.get("android:interpolator"); if (in != null) va.setInterpolator(interp(String.valueOf(in)));
        return va;
    }
    /** valueFrom / valueTo with valueType (floatType, intType, colorType) or a type read off the values */
    static PropertyValuesHolder holder(Map<String, Object> a, String prop) {
        String from = s(a, "valueFrom"), to = s(a, "valueTo"), type = s(a, "valueType");
        if (from == null && to == null) return null;
        if (prop == null) prop = "";
        boolean col = "colorType".equals(type) || "3".equals(type) || (type == null && (colour(from) || colour(to)));
        boolean in = "intType".equals(type) || "1".equals(type);
        if (col) {
            int[] v = from == null ? new int[] { Res.parseColor(to) } : to == null ? new int[] { Res.parseColor(from) } : new int[] { Res.parseColor(from), Res.parseColor(to) };
            PropertyValuesHolder h = PropertyValuesHolder.ofInt(prop, v); h.setEvaluator(ArgbEvaluator.getInstance()); return h;
        }
        if (in) return PropertyValuesHolder.ofInt(prop, from == null ? new int[] { (int) fl(to) } : to == null ? new int[] { (int) fl(from) } : new int[] { (int) fl(from), (int) fl(to) });
        return PropertyValuesHolder.ofFloat(prop, from == null ? new float[] { fl(to) } : to == null ? new float[] { fl(from) } : new float[] { fl(from), fl(to) });
    }
    static TimeInterpolator interp(String s) {
        if (s.contains("fast_out_slow_in")) return new PathInterpolator(0.4f, 0f, 0.2f, 1f);
        if (s.contains("fast_out_linear_in")) return new PathInterpolator(0.4f, 0f, 1f, 1f);
        if (s.contains("linear_out_slow_in")) return new PathInterpolator(0f, 0f, 0.2f, 1f);
        if (s.contains("linear")) return new LinearInterpolator();
        if (s.contains("accelerate_decelerate")) return new AccelerateDecelerateInterpolator();
        if (s.contains("decelerate")) return new DecelerateInterpolator();
        if (s.contains("accelerate")) return new AccelerateInterpolator();
        if (s.contains("overshoot")) return new OvershootInterpolator();
        if (s.contains("bounce")) return new BounceInterpolator();
        if (s.contains("anticipate")) return new AnticipateInterpolator();
        return new AccelerateDecelerateInterpolator();
    }
}
