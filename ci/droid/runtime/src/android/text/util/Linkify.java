package android.text.util;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.URLSpan;
import android.util.Patterns;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Android's Linkify: finds web addresses, emails and phone numbers in text and makes them tappable URLSpans */
public class Linkify {
    public static final int WEB_URLS = 0x01, EMAIL_ADDRESSES = 0x02, PHONE_NUMBERS = 0x04, MAP_ADDRESSES = 0x08, ALL = WEB_URLS | EMAIL_ADDRESSES | PHONE_NUMBERS | MAP_ADDRESSES;
    private static final int PHONE_NUMBER_MINIMUM_DIGITS = 5;

    public interface MatchFilter { boolean acceptMatch(CharSequence s, int start, int end); }
    public interface TransformFilter { String transformUrl(Matcher match, String url); }

    /** not part of an email address: a web address right after an '@' is that email's domain */
    public static final MatchFilter sUrlMatchFilter = new MatchFilter() {
        public boolean acceptMatch(CharSequence s, int start, int end) {
            if (start > 0 && s.charAt(start - 1) == '@') return false;
            // a bare "name@host" is an email, which Android's web pattern doesn't take (it only allows a user before
            // the host after a scheme, as in ftp://user@host)
            String m = s.subSequence(start, end).toString();
            return m.indexOf('@') < 0 || m.indexOf("://") >= 0;
        }
    };
    public static final MatchFilter sPhoneNumberMatchFilter = new MatchFilter() {
        public boolean acceptMatch(CharSequence s, int start, int end) {
            int digits = 0;
            for (int i = start; i < end; i++) if (Character.isDigit(s.charAt(i))) { digits++; if (digits >= PHONE_NUMBER_MINIMUM_DIGITS) return true; }
            return false;
        }
    };
    public static final TransformFilter sPhoneNumberTransformFilter = new TransformFilter() {
        public String transformUrl(Matcher match, String url) {
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < url.length(); i++) { char c = url.charAt(i); if (c == '+' || Character.isDigit(c)) b.append(c); }
            return b.toString();
        }
    };

    private static final class Link { String url; int start, end; }

    public static final boolean addLinks(Spannable text, int mask) {
        if (text == null || mask == 0) return false;
        // Android replaces the URLSpans it may have added before, keeping the app's own other spans
        URLSpan[] old = text.getSpans(0, text.length(), URLSpan.class);
        for (int i = old.length - 1; i >= 0; i--) text.removeSpan(old[i]);
        ArrayList<Link> links = new ArrayList<Link>();
        if ((mask & WEB_URLS) != 0) gather(links, text, Patterns.WEB_URL, new String[] { "http://", "https://", "rtsp://" }, sUrlMatchFilter, null);
        if ((mask & EMAIL_ADDRESSES) != 0) gather(links, text, Patterns.EMAIL_ADDRESS, new String[] { "mailto:" }, null, null);
        if ((mask & PHONE_NUMBERS) != 0) gather(links, text, Patterns.PHONE, new String[] { "tel:" }, sPhoneNumberMatchFilter, sPhoneNumberTransformFilter);
        // MAP_ADDRESSES needs a street-address finder Android itself has deprecated; nothing is linked for it
        prune(links);
        if (links.isEmpty()) return false;
        for (Link l : links) text.setSpan(new URLSpan(l.url), l.start, l.end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return true;
    }
    public static final boolean addLinks(TextView text, int mask) {
        if (mask == 0) return false;
        CharSequence t = text.getText();
        if (t instanceof Spannable) {
            if (addLinks((Spannable) t, mask)) { addLinkMovementMethod(text); text.setText(t); return true; }
            return false;
        }
        SpannableString s = SpannableString.valueOf(t);
        if (addLinks(s, mask)) { addLinkMovementMethod(text); text.setText(s); return true; }
        return false;
    }
    public static final void addLinks(TextView text, Pattern pattern, String scheme) { addLinks(text, pattern, scheme, null, null, null); }
    public static final void addLinks(TextView text, Pattern pattern, String scheme, MatchFilter matchFilter, TransformFilter transformFilter) { addLinks(text, pattern, scheme, null, matchFilter, transformFilter); }
    public static final void addLinks(TextView text, Pattern pattern, String defaultScheme, String[] schemes, MatchFilter matchFilter, TransformFilter transformFilter) {
        SpannableString s = SpannableString.valueOf(text.getText());
        if (addLinks(s, pattern, defaultScheme, schemes, matchFilter, transformFilter)) { text.setText(s); addLinkMovementMethod(text); }
    }
    public static final boolean addLinks(Spannable text, Pattern pattern, String scheme) { return addLinks(text, pattern, scheme, null, null, null); }
    public static final boolean addLinks(Spannable s, Pattern p, String scheme, MatchFilter matchFilter, TransformFilter transformFilter) { return addLinks(s, p, scheme, null, matchFilter, transformFilter); }
    public static final boolean addLinks(Spannable spannable, Pattern pattern, String defaultScheme, String[] schemes, MatchFilter matchFilter, TransformFilter transformFilter) {
        if (spannable == null || pattern == null) return false;
        String def = defaultScheme == null ? "" : defaultScheme.toLowerCase(Locale.ROOT);
        ArrayList<String> all = new ArrayList<String>(); all.add(def);
        if (schemes != null) for (String s : schemes) if (s != null) all.add(s.toLowerCase(Locale.ROOT));
        boolean any = false;
        Matcher m = pattern.matcher(spannable);
        while (m.find()) {
            int start = m.start(), end = m.end();
            if (matchFilter != null && !matchFilter.acceptMatch(spannable, start, end)) continue;
            String url = makeUrl(m.group(0), all.toArray(new String[0]), m, transformFilter);
            spannable.setSpan(new URLSpan(url), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            any = true;
        }
        return any;
    }

    private static void addLinkMovementMethod(TextView t) {
        MovementMethod m = t.getMovementMethod();
        if (!(m instanceof LinkMovementMethod) && t.getLinksClickable()) t.setMovementMethod(LinkMovementMethod.getInstance());
    }
    private static void gather(ArrayList<Link> links, Spannable s, Pattern p, String[] schemes, MatchFilter mf, TransformFilter tf) {
        Matcher m = p.matcher(s);
        while (m.find()) {
            int start = m.start(), end = m.end();
            if (mf != null && !mf.acceptMatch(s, start, end)) continue;
            Link l = new Link(); l.url = makeUrl(m.group(0), schemes, m, tf); l.start = start; l.end = end;
            links.add(l);
        }
    }
    private static String makeUrl(String url, String[] prefixes, Matcher m, TransformFilter tf) {
        if (tf != null) url = tf.transformUrl(m, url);
        for (String p : prefixes) {
            if (p.length() > 0 && url.regionMatches(true, 0, p, 0, p.length())) {
                // Android lowers the scheme's case so the browser finds it ("HTTP://x" opens as http://x)
                return url.regionMatches(false, 0, p, 0, p.length()) ? url : p + url.substring(p.length());
            }
        }
        return prefixes.length > 0 ? prefixes[0] + url : url;
    }
    /** of overlapping finds, the earlier one wins, and of two starting together the longer one (as Android) */
    private static void prune(ArrayList<Link> links) {
        Collections.sort(links, new Comparator<Link>() {
            public int compare(Link a, Link b) { if (a.start != b.start) return a.start < b.start ? -1 : 1; return Integer.compare(b.end, a.end); }
        });
        for (int i = 0; i < links.size() - 1; ) {
            Link a = links.get(i), b = links.get(i + 1);
            if (b.start < a.end) links.remove(i + 1); else i++;
        }
    }
}
