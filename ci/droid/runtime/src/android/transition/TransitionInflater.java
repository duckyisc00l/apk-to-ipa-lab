package android.transition;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/** reads res/transition files: each tag becomes the matching transition (Fade, ChangeBounds, a set of them...) */
public class TransitionInflater {
    private final Context mContext;
    private TransitionInflater(Context c) { mContext = c; }
    public static TransitionInflater from(Context c) { return new TransitionInflater(c); }

    public Transition inflateTransition(int id) {
        try {
            XmlResourceParser p = mContext.getResources().getXml(id);
            int t; while ((t = p.next()) != XmlPullParser.START_TAG && t != XmlPullParser.END_DOCUMENT) {}
            if (t != XmlPullParser.START_TAG) throw new IllegalStateException("empty transition file");
            Transition r = read(p, Xml.asAttributeSet(p));
            return r != null ? r : new AutoTransition();
        } catch (RuntimeException e) { throw e; }
        catch (Exception e) { throw new android.view.InflateException(e.getMessage(), e); }
    }
    public TransitionManager inflateTransitionManager(int id, ViewGroup root) { return new TransitionManager(); }

    /** the element the parser is on, with its children */
    private Transition read(XmlPullParser p, AttributeSet a) throws Exception {
        String tag = p.getName();
        Transition t = make(tag, a);
        int depth = p.getDepth(), e;
        while ((e = p.next()) != XmlPullParser.END_DOCUMENT && !(e == XmlPullParser.END_TAG && p.getDepth() == depth)) {
            if (e != XmlPullParser.START_TAG) continue;
            String c = p.getName();
            if (t != null && c.equals("targets")) continue;
            if (t != null && c.equals("target")) {
                String id = attr(a, "targetId"), name = attr(a, "targetName"), cls = attr(a, "targetClass");
                if (id != null && id.startsWith("@")) { int r = mContext.getResources().getIdentifier(id.substring(1), null, mContext.getPackageName()); if (r != 0) t.addTarget(r); }
                else if (name != null) t.addTarget(name);
                else if (cls != null) { try { t.addTarget(Class.forName(cls)); } catch (ClassNotFoundException x) {} }
                continue;
            }
            Transition child = read(p, a);
            if (t instanceof TransitionSet && child != null) ((TransitionSet) t).addTransition(child);
        }
        return t;
    }
    private Transition make(String tag, AttributeSet a) throws Exception {
        Transition t;
        if (tag.equals("fade")) { String m = attr(a, "fadingMode"); t = new Fade("fade_in".equals(m) || "1".equals(m) ? Fade.IN : "fade_out".equals(m) || "2".equals(m) ? Fade.OUT : Fade.IN | Fade.OUT); }
        else if (tag.equals("changeBounds")) t = new ChangeBounds();
        else if (tag.equals("slide")) t = new Slide();
        else if (tag.equals("explode")) t = new Explode();
        else if (tag.equals("changeImageTransform")) t = new ChangeImageTransform();
        else if (tag.equals("changeTransform")) t = new ChangeTransform();
        else if (tag.equals("changeClipBounds")) t = new ChangeClipBounds();
        else if (tag.equals("changeScroll")) t = new ChangeScroll();
        else if (tag.equals("autoTransition")) t = new AutoTransition();
        else if (tag.equals("transitionSet")) { TransitionSet s = new TransitionSet(); s.setOrdering("sequential".equals(attr(a, "transitionOrdering")) || "1".equals(attr(a, "transitionOrdering")) ? TransitionSet.ORDERING_SEQUENTIAL : TransitionSet.ORDERING_TOGETHER); t = s; }
        else if (tag.equals("transition")) {
            String cls = attr(a, "class"); t = null;
            if (cls != null) t = (Transition) Class.forName(cls).getConstructor(Context.class, AttributeSet.class).newInstance(mContext, a);
        } else if (tag.equals("pathMotion") || tag.equals("arcMotion") || tag.equals("patternPathMotion") || tag.equals("targets") || tag.equals("target")) return null;
        else { lab.droid.Droid.missing("transition tag <" + tag + ">"); return null; }
        if (t != null) {
            String d = attr(a, "duration"), s = attr(a, "startDelay");
            try { if (d != null) t.setDuration(Long.parseLong(d)); if (s != null) t.setStartDelay(Long.parseLong(s)); } catch (NumberFormatException x) {}
            if (t instanceof Slide) { String e = attr(a, "slideEdge"); if (e != null) ((Slide) t).setSlideEdge(edge(e)); }
        }
        return t;
    }
    private static int edge(String e) {
        if (e.equals("left")) return android.view.Gravity.LEFT; if (e.equals("top")) return android.view.Gravity.TOP;
        if (e.equals("right")) return android.view.Gravity.RIGHT; if (e.equals("start")) return android.view.Gravity.START;
        if (e.equals("end")) return android.view.Gravity.END;
        try { return Integer.decode(e); } catch (NumberFormatException x) { return android.view.Gravity.BOTTOM; }
    }
    private static String attr(AttributeSet a, String name) {
        String v = a.getAttributeValue("http://schemas.android.com/apk/res/android", name);
        if (v == null) for (int i = 0; i < a.getAttributeCount(); i++) if (name.equals(a.getAttributeName(i)) || a.getAttributeName(i).endsWith(":" + name)) return a.getAttributeValue(i);
        return v;
    }
}
