package android.preference;

import android.content.Context;
import android.content.Intent;
import android.view.InflateException;
import java.lang.reflect.Constructor;
import java.util.*;
import lab.droid.Attrs;
import lab.droid.Droid;
import lab.droid.Res;

/** Builds preferences from a res/xml screen, as Android's PreferenceInflater (with <intent> and <extra> children). */
final class PrefInflater {
    private static final Map<String, Constructor<?>> CTORS = new HashMap<String, Constructor<?>>();
    private final Context mContext;
    private final PreferenceManager mManager;
    PrefInflater(Context c, PreferenceManager pm) { mContext = c; mManager = pm; }

    @SuppressWarnings("unchecked")
    PreferenceScreen inflate(int resId, PreferenceScreen root) {
        String[] n = Droid.res.name(resId);
        Object tree = n == null ? null : Droid.res.xml.get(n[0] + "/" + n[1]);
        if (!(tree instanceof Map)) throw new android.content.res.Resources.NotFoundException("preference screen " + (n == null ? "#0x" + Integer.toHexString(resId) : n[0] + "/" + n[1]));
        Map<String, Object> t = (Map<String, Object>) tree;
        Preference top = root;
        if (top == null) {
            top = create(t);
            if (!(top instanceof PreferenceScreen)) throw new InflateException("a preference screen's top element must be <PreferenceScreen> (found " + t.get("tag") + ")");
            top.onAttachedToHierarchy(mManager);
        }
        children(t, (PreferenceGroup) top);
        return (PreferenceScreen) top;
    }
    @SuppressWarnings("unchecked")
    private void children(Map<String, Object> node, Preference parent) {
        Object kids = node.get("children");
        if (!(kids instanceof List)) return;
        for (Object o : (List<Object>) kids) {
            if (!(o instanceof Map)) continue;
            Map<String, Object> k = (Map<String, Object>) o;
            String tag = String.valueOf(k.get("tag"));
            Map<String, Object> a = Res.map(k.get("attrs"));
            if ("intent".equals(tag)) { parent.setIntent(intent(k)); continue; }
            if ("extra".equals(tag)) { String name = str(a.get("android:name")); if (name != null) parent.getExtras().putString(name, str(a.get("android:value"))); continue; }
            if (!(parent instanceof PreferenceGroup)) { Droid.missing("child <" + tag + "> under a preference that isn't a group"); continue; }
            Preference p;
            try { p = create(k); }
            catch (RuntimeException e) { Droid.log("W/PreferenceInflater: skipped <" + tag + ">: " + e); continue; }
            if (p == null) continue;
            ((PreferenceGroup) parent).addItemFromInflater(p);
            children(k, p);
        }
    }
    @SuppressWarnings("unchecked")
    private Intent intent(Map<String, Object> node) {
        Map<String, Object> a = Res.map(node.get("attrs"));
        Intent i = new Intent();
        String action = str(a.get("android:action")); if (action != null) i.setAction(action);
        String data = str(a.get("android:data")), type = str(a.get("android:mimeType"));
        if (data != null && type != null) i.setDataAndType(android.net.Uri.parse(data), type);
        else if (data != null) i.setData(android.net.Uri.parse(data));
        else if (type != null) i.setType(type);
        String pkg = str(a.get("android:targetPackage")), cls = str(a.get("android:targetClass"));
        if (cls != null) i.setClassName(pkg != null ? pkg : mContext.getPackageName(), cls);
        Object kids = node.get("children");
        if (kids instanceof List) for (Object o : (List<Object>) kids) {
            if (!(o instanceof Map)) continue;
            Map<String, Object> k = (Map<String, Object>) o; Map<String, Object> ka = Res.map(k.get("attrs"));
            String tag = String.valueOf(k.get("tag"));
            if ("extra".equals(tag)) { String name = str(ka.get("android:name")); if (name != null) i.putExtra(name, str(ka.get("android:value"))); }
            else if ("category".equals(tag)) { String c = str(ka.get("android:name")); if (c != null) i.addCategory(c); }
        }
        return i;
    }
    private static String str(Object v) { if (v == null) return null; Object r = Droid.res.resolve(v); return r == null ? null : Res.unescape(r.toString()); }

    @SuppressWarnings("unchecked")
    private Preference create(Map<String, Object> node) {
        String tag = String.valueOf(node.get("tag"));
        Attrs attrs = new Attrs(tag, Res.map(node.get("attrs")));
        if ("PreferenceScreen".equals(tag) || "android.preference.PreferenceScreen".equals(tag)) return new PreferenceScreen(mContext, attrs);
        String full = tag.indexOf('.') >= 0 ? tag : "android.preference." + tag;
        Constructor<?> c;
        synchronized (CTORS) { c = CTORS.get(full); }
        try {
            if (c == null) {
                Class<?> cls = Class.forName(full);
                if (!Preference.class.isAssignableFrom(cls)) { Droid.missing("<" + tag + "> in a framework preference screen (it isn't an android.preference.Preference)"); return null; }
                c = cls.getConstructor(Context.class, android.util.AttributeSet.class);
                c.setAccessible(true);
                synchronized (CTORS) { CTORS.put(full, c); }
            }
            return (Preference) c.newInstance(mContext, attrs);
        } catch (ClassNotFoundException e) { throw new InflateException("no preference class " + full, e); }
        catch (NoSuchMethodException e) { throw new InflateException(full + " has no (Context, AttributeSet) constructor", e); }
        catch (java.lang.reflect.InvocationTargetException e) { Throwable t = e.getCause(); if (t instanceof RuntimeException) throw (RuntimeException) t; throw new InflateException("making " + full, t); }
        catch (ReflectiveOperationException e) { throw new InflateException("making " + full, e); }
    }
}
