package android.view.animation;

import android.content.Context;
import java.util.*;
import lab.droid.*;

/** Loads res/anim XML (converted to trees at build time). */
public class AnimationUtils {
    public static long currentAnimationTimeMillis() { return android.os.SystemClock.uptimeMillis(); }
    @SuppressWarnings("unchecked")
    public static Animation loadAnimation(Context c, int id) {
        String[] n = Droid.res.name(id);
        Object tree = n == null ? null : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (!(tree instanceof Map)) {
            Animation p = platform(id, n != null ? n[1] : (id >>> 16) == 0x010a ? Framework.name(id) : null);
            if (p != null) return p;
            Droid.missing("animation " + (n == null ? id : n[1])); return new AlphaAnimation(1, 1);
        }
        return build((Map<String, Object>) tree, null);
    }
    /** Android's own android.R.anim set (fade_in, fade_out, slide_in_left, slide_out_right), with its durations and curves */
    static Animation platform(int id, String name) {
        String s = name == null ? "" : name.substring(name.lastIndexOf('/') + 1);
        if (id == 0x010a0000 || s.equals("fade_in")) { Animation a = new AlphaAnimation(0, 1); a.setDuration(500); a.setInterpolator(new DecelerateInterpolator()); return a; }
        if (id == 0x010a0001 || s.equals("fade_out")) { Animation a = new AlphaAnimation(1, 0); a.setDuration(400); a.setInterpolator(new AccelerateInterpolator()); return a; }
        boolean in = id == 0x010a0002 || s.equals("slide_in_left"), out = id == 0x010a0003 || s.equals("slide_out_right");
        if (!in && !out) return null;
        AnimationSet set = new AnimationSet(true);
        set.addAnimation(new TranslateAnimation(Animation.RELATIVE_TO_PARENT, in ? -0.5f : 0, Animation.RELATIVE_TO_PARENT, in ? 0 : 0.5f, Animation.ABSOLUTE, 0, Animation.ABSOLUTE, 0));
        set.addAnimation(new AlphaAnimation(in ? 0 : 1, in ? 1 : 0));
        set.setDuration(400);
        return set;
    }
    static float f(Map<String, Object> a, String k, float d) { Object v = a.get("android:" + k); if (v == null) return d; String s = String.valueOf(Droid.res.resolve(v)); try { return Float.parseFloat(s.replace("%p", "").replace("%", "")); } catch (Exception e) { return Droid.res.dimen(s); } }
    static int type(Map<String, Object> a, String k) { Object v = a.get("android:" + k); if (v == null) return Animation.ABSOLUTE; String s = v.toString(); return s.endsWith("%p") ? Animation.RELATIVE_TO_PARENT : s.endsWith("%") ? Animation.RELATIVE_TO_SELF : Animation.ABSOLUTE; }
    static float frac(Map<String, Object> a, String k) { float v = f(a, k, 0); int t = type(a, k); return t == Animation.ABSOLUTE ? v : v / 100f; }
    @SuppressWarnings("unchecked")
    static Animation build(Map<String, Object> t, AnimationSet parent) {
        String tag = String.valueOf(t.get("tag")); Map<String, Object> a = Res.map(t.get("attrs"));
        Animation an;
        if (tag.equals("set")) {
            AnimationSet s = new AnimationSet(!"false".equals(String.valueOf(a.get("android:shareInterpolator"))));
            Object kids = t.get("children");
            if (kids instanceof List) for (Object k : (List<Object>) kids) s.addAnimation(build((Map<String, Object>) k, s));
            an = s;
        } else if (tag.equals("alpha")) an = new AlphaAnimation(f(a, "fromAlpha", 1), f(a, "toAlpha", 1));
        else if (tag.equals("translate")) an = new TranslateAnimation(type(a, "fromXDelta"), frac(a, "fromXDelta"), type(a, "toXDelta"), frac(a, "toXDelta"), type(a, "fromYDelta"), frac(a, "fromYDelta"), type(a, "toYDelta"), frac(a, "toYDelta"));
        else if (tag.equals("scale")) an = new ScaleAnimation(f(a, "fromXScale", 1), f(a, "toXScale", 1), f(a, "fromYScale", 1), f(a, "toYScale", 1));
        else if (tag.equals("rotate")) an = new RotateAnimation(f(a, "fromDegrees", 0), f(a, "toDegrees", 0));
        else { Droid.missing("animation <" + tag + ">"); an = new AlphaAnimation(1, 1); }
        if (a.containsKey("android:duration")) an.setDuration((long) f(a, "duration", 0));
        if (a.containsKey("android:startOffset")) an.setStartOffset((long) f(a, "startOffset", 0));
        if (a.containsKey("android:fillAfter")) an.setFillAfter("true".equals(String.valueOf(a.get("android:fillAfter"))));
        if (a.containsKey("android:repeatCount")) { String rc = String.valueOf(a.get("android:repeatCount")); an.setRepeatCount(rc.equals("infinite") || rc.equals("-1") ? Animation.INFINITE : Res.parseInt(rc)); }
        if (a.containsKey("android:repeatMode")) an.setRepeatMode(String.valueOf(a.get("android:repeatMode")).equals("reverse") || String.valueOf(a.get("android:repeatMode")).equals("2") ? Animation.REVERSE : Animation.RESTART);
        Object in = a.get("android:interpolator");
        if (in != null) { String s = in.toString(); an.setInterpolator(s.contains("linear") ? new LinearInterpolator() : s.contains("accelerate_decelerate") ? new AccelerateDecelerateInterpolator() : s.contains("decelerate") ? new DecelerateInterpolator() : s.contains("accelerate") ? new AccelerateInterpolator() : s.contains("overshoot") ? new OvershootInterpolator() : s.contains("bounce") ? new BounceInterpolator() : s.contains("anticipate") ? new AnticipateInterpolator() : an.getInterpolator()); }
        return an;
    }
    public static Interpolator loadInterpolator(Context c, int id) {
        String[] n = Droid.res.name(id); String s = n == null ? String.valueOf(Framework.name(id)) : n[1];
        return s.contains("linear") ? new LinearInterpolator() : s.contains("accelerate_decelerate") ? new AccelerateDecelerateInterpolator() : s.contains("decelerate") ? new DecelerateInterpolator() : s.contains("accelerate") ? new AccelerateInterpolator() : s.contains("overshoot") ? new OvershootInterpolator() : s.contains("bounce") ? new BounceInterpolator() : new AccelerateDecelerateInterpolator();
    }
    public static LayoutAnimationController loadLayoutAnimation(Context c, int id) { return new LayoutAnimationController(new AlphaAnimation(1, 1)); }
    public static Animation makeInAnimation(Context c, boolean fromLeft) { TranslateAnimation t = new TranslateAnimation(Animation.RELATIVE_TO_SELF, fromLeft ? -1 : 1, Animation.RELATIVE_TO_SELF, 0, Animation.ABSOLUTE, 0, Animation.ABSOLUTE, 0); t.setDuration(300); return t; }
    public static Animation makeOutAnimation(Context c, boolean toRight) { TranslateAnimation t = new TranslateAnimation(Animation.RELATIVE_TO_SELF, 0, Animation.RELATIVE_TO_SELF, toRight ? 1 : -1, Animation.ABSOLUTE, 0, Animation.ABSOLUTE, 0); t.setDuration(300); return t; }
}
