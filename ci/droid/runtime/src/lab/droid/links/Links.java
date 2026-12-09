package lab.droid.links;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Parcelable;
import android.widget.Toast;
import java.io.*;
import java.net.URLEncoder;
import java.util.*;
import lab.droid.*;

/**
 * Links between this app and the rest of the phone. On Android an app reaches other apps with intents; on iPhone the
 * same jobs go to iPhone's own equivalents:
 *   web links -> Safari (or the app that owns the link), Custom Tabs -> an in-app Safari sheet
 *   geo: and Google Maps navigation -> Apple Maps; tel:, sms:, mailto: -> Phone, Messages, Mail
 *   share (ACTION_SEND, files too) -> the share sheet; "open with" a file -> the share sheet
 *   pick a file (GET_CONTENT, OPEN_DOCUMENT) -> the Files picker; pick a photo (PICK, photo picker) -> the Photos picker
 *   take a photo or video (IMAGE_CAPTURE, VIDEO_CAPTURE) -> the camera
 *   save a new document (CREATE_DOCUMENT) -> the app's folder in the Files app
 *   Android settings screens -> this app's page in Settings; Play Store links -> the Play Store web page
 * and the other way: links with the app's own schemes (myapp://...) and files opened "in" the app start its activities.
 * What can't work: talking to a particular Android app (its package isn't on an iPhone) or reading its data.
 */
public final class Links implements Extensions.IntentHandler {
    static final String CUSTOM_TABS_SESSION = "android.support.customtabs.extra.SESSION";
    static final String EXTRA_OUTPUT = "output";
    private static final List<String> sPending = new ArrayList<String>();
    private static boolean sReady;

    public static void install() {
        Extensions.addIntentHandler(new Links());
        Droid.be.post(new Runnable() { public void run() { sReady = true; for (String u : new ArrayList<String>(sPending)) inbound(u); sPending.clear(); } }, 600);
    }

    static Extras ex() { return Extras.Holder.extras; }

    public boolean handle(Intent i, int requestCode, Activity from) {
        String act = i.getAction();
        ComponentName cn = i.getComponent();
        if (cn != null) {   // an activity of another app (or a component the build didn't keep)
            if (cn.getPackageName() != null && cn.getPackageName().equals(Droid.res.pkg)) return false;
            try { Class.forName(cn.getClassName()); return false; } catch (Throwable t) { /* not here */ }
            if (i.getData() != null && act == null) act = Intent.ACTION_VIEW;
            if (act == null) { otherApp(cn.getPackageName()); return true; }
        }
        if (act == null) act = i.getData() != null ? Intent.ACTION_VIEW : "";
        if (act.equals(Intent.ACTION_CHOOSER)) {
            Object inner = i.getParcelableExtra(Intent.EXTRA_INTENT);
            if (inner instanceof Intent) { Droid.launch((Intent) inner, requestCode, from); return true; }
            return false;
        }
        if (ex() == null) return false;
        if (act.equals(Intent.ACTION_VIEW) || act.equals("android.intent.action.EDIT")) return view(i, requestCode, from);
        if (act.equals(Intent.ACTION_SEND) || act.equals("android.intent.action.SEND_MULTIPLE")) { share(i); return true; }
        if (act.equals(Intent.ACTION_SENDTO)) { sendTo(i); return true; }
        if (act.equals(Intent.ACTION_DIAL) || act.equals("android.intent.action.CALL")) { open(i.getData() == null ? "tel:" : i.getData().toString()); return true; }
        if (act.equals(Intent.ACTION_GET_CONTENT) || act.equals(Intent.ACTION_OPEN_DOCUMENT) || act.equals(Intent.ACTION_PICK)
                || act.equals("android.provider.action.PICK_IMAGES")) { pick(i, requestCode, from); return true; }
        if (act.equals("android.media.action.IMAGE_CAPTURE") || act.equals("android.media.action.VIDEO_CAPTURE")
                || act.equals("android.media.action.STILL_IMAGE_CAMERA")) { capture(i, act.contains("VIDEO"), requestCode, from); return true; }
        if (act.equals(Intent.ACTION_CREATE_DOCUMENT)) { createDocument(i, requestCode, from); return true; }
        if (act.equals("android.intent.action.OPEN_DOCUMENT_TREE")) {
            toast("Picking a whole folder isn't possible on iPhone"); result(from, requestCode, Activity.RESULT_CANCELED, null); return true;
        }
        if (act.startsWith("android.settings.") || act.equals("android.intent.action.APPLICATION_DETAILS_SETTINGS")) { ex().openSettings(); return true; }
        if (act.equals("android.intent.action.INSTALL_PACKAGE") || act.equals("android.intent.action.UNINSTALL_PACKAGE") || act.equals("android.intent.action.DELETE")) {
            toast("iPhone can't install Android apps"); return true;
        }
        if (act.equals("android.intent.action.WEB_SEARCH")) {
            String q = i.getStringExtra("query"); if (q == null) return false;
            open("https://www.google.com/search?q=" + enc(q)); return true;
        }
        return false;
    }

    // ---- ACTION_VIEW ----
    boolean view(Intent i, int requestCode, Activity from) {
        Uri u = i.getData(); if (u == null) return false;
        String s = u.toString(), scheme = u.getScheme() == null ? "" : u.getScheme().toLowerCase(Locale.ROOT);
        if (scheme.equals("http") || scheme.equals("https")) {
            String host = u.getHost() == null ? "" : u.getHost();
            if (host.equals("play.google.com") || host.equals("market.android.com")) { open(s); return true; }
            if (i.hasExtra(CUSTOM_TABS_SESSION) || i.hasExtra("android.support.customtabs.extra.TOOLBAR_COLOR")) { ex().browse(s); return true; }
            open(s); return true;
        }
        if (scheme.equals("market")) {   // market://details?id=pkg: the app's Play Store page on the web
            String id = u.getQueryParameter("id");
            open(id != null ? "https://play.google.com/store/apps/details?id=" + enc(id) : "https://play.google.com/store"); return true;
        }
        if (scheme.equals("geo")) { open(appleMaps(u)); return true; }
        if (scheme.equals("google.navigation")) {
            String q = u.getQueryParameter("q"); if (q == null) q = u.getSchemeSpecificPart().replaceFirst("^q=", "");
            open("https://maps.apple.com/?daddr=" + enc(q)); return true;
        }
        if (scheme.equals("tel") || scheme.equals("mailto") || scheme.equals("sms") || scheme.equals("facetime")) { open(s); return true; }
        if (scheme.equals("smsto") || scheme.equals("mms") || scheme.equals("mmsto")) { open("sms:" + u.getSchemeSpecificPart()); return true; }
        if (scheme.equals("file") || scheme.equals("content")) {   // "open with": hand the file to another app
            File f = toFile(u, i.getType()); if (f == null) return false;
            ex().share(null, null, Collections.singletonList(f)); return true;
        }
        if (scheme.equals("intent")) {   // intent://host/path#Intent;scheme=x;package=y;S.browser_fallback_url=...;end
            String fb = between(s, "S.browser_fallback_url=", ";"), sch = between(s, ";scheme=", ";");
            if (fb != null) { open(Uri.decode(fb)); return true; }
            if (sch != null) { open(sch + ":" + s.substring(9, s.indexOf('#') < 0 ? s.length() : s.indexOf('#'))); return true; }
            return false;
        }
        // another app's own scheme (spotify:, whatsapp:, ...): iPhone opens it if an app there owns that scheme
        final String url = s;
        ex().open(url, new Extras.Done<Boolean>() { public void done(Boolean ok) { if (ok == null || !ok) { Droid.missing("link no iPhone app opens: " + url); toast("No app on this iPhone opens this link"); } } });
        return true;
    }

    static String appleMaps(Uri u) {
        // geo:lat,lng  geo:lat,lng?z=12  geo:0,0?q=lat,lng(label)  geo:0,0?q=address
        String ssp = u.getSchemeSpecificPart(); String ll = ssp, q = null;
        int qi = ssp.indexOf('?'); if (qi >= 0) { ll = ssp.substring(0, qi); q = u.getQueryParameter("q"); }
        StringBuilder b = new StringBuilder("https://maps.apple.com/?");
        boolean zero = ll.startsWith("0,0") || ll.isEmpty();
        if (q != null && !q.isEmpty()) {
            String label = null; int p = q.indexOf('(');
            if (p > 0 && q.endsWith(")")) { label = q.substring(p + 1, q.length() - 1); q = q.substring(0, p); }
            if (q.matches("\\s*-?[0-9.]+\\s*,\\s*-?[0-9.]+\\s*")) { b.append("ll=").append(q.replace(" ", "")); if (label != null) b.append("&q=").append(enc(label)); }
            else { b.append("q=").append(enc(q)); if (!zero) b.append("&sll=").append(ll); }
        } else b.append("ll=").append(ll).append("&q=").append(enc(ll));
        String z = u.getQueryParameter("z"); if (z != null) b.append("&z=").append(z);
        return b.toString();
    }

    // ---- share ----
    @SuppressWarnings("unchecked")
    static void share(Intent i) {
        CharSequence t = i.getCharSequenceExtra(Intent.EXTRA_TEXT);
        String subject = i.getStringExtra(Intent.EXTRA_SUBJECT);
        List<File> files = new ArrayList<File>();
        Object st = null;
        try { st = i.getExtras() == null ? null : i.getExtras().get(Intent.EXTRA_STREAM); } catch (Throwable e) { /* none */ }
        List<Object> uris = new ArrayList<Object>();
        if (st instanceof Uri) uris.add(st);
        else if (st instanceof List) uris.addAll((List<Object>) st);
        else if (st instanceof Parcelable[]) uris.addAll(Arrays.asList((Object[]) st));
        ClipData cd = i.getClipData();
        if (uris.isEmpty() && cd != null) for (int k = 0; k < cd.getItemCount(); k++) if (cd.getItemAt(k).getUri() != null) uris.add(cd.getItemAt(k).getUri());
        for (Object o : uris) if (o instanceof Uri) { File f = toFile((Uri) o, i.getType()); if (f != null) files.add(f); }
        if (t == null && files.isEmpty() && cd != null && cd.getItemCount() > 0) t = cd.getItemAt(0).getText();
        ex().share(t == null ? null : t.toString(), subject, files);
    }

    static void sendTo(Intent i) {
        Uri u = i.getData(); String s = u == null ? "mailto:" : u.toString();
        if (s.startsWith("mailto:")) {
            StringBuilder b = new StringBuilder(s);
            String[] to = i.getStringArrayExtra(Intent.EXTRA_EMAIL);
            if (to != null && to.length > 0 && s.equals("mailto:")) { for (int k = 0; k < to.length; k++) { if (k > 0) b.append(','); b.append(to[k]); } }
            char sep = b.indexOf("?") >= 0 ? '&' : '?';
            String subj = i.getStringExtra(Intent.EXTRA_SUBJECT); if (subj != null) { b.append(sep).append("subject=").append(enc(subj)); sep = '&'; }
            CharSequence body = i.getCharSequenceExtra(Intent.EXTRA_TEXT); if (body != null) b.append(sep).append("body=").append(enc(body.toString()));
            open(b.toString()); return;
        }
        if (s.startsWith("smsto:") || s.startsWith("sms:")) {
            String n = s.substring(s.indexOf(':') + 1);
            String body = i.getStringExtra("sms_body");
            open("sms:" + n + (body != null ? "&body=" + enc(body) : "")); return;
        }
        open(s);
    }

    // ---- pickers and camera (results come back through onActivityResult, as on Android) ----
    static void pick(final Intent i, final int req, final Activity from) {
        String type = i.getType(); Uri data = i.getData();
        String[] mimes = i.getStringArrayExtra(Intent.EXTRA_MIME_TYPES);
        boolean multiple = i.getBooleanExtra(Intent.EXTRA_ALLOW_MULTIPLE, false) || i.hasExtra("android.provider.extra.PICK_IMAGES_MAX");
        String d = data == null ? "" : data.toString();
        boolean images = type != null && type.startsWith("image/") || d.contains("images/media") || i.getAction().equals("android.provider.action.PICK_IMAGES") && (type == null || !type.startsWith("video/"));
        boolean videos = type != null && type.startsWith("video/") || d.contains("video/media") || i.getAction().equals("android.provider.action.PICK_IMAGES") && (type == null || type.startsWith("video/") || type.equals("*/*"));
        if (mimes != null) for (String m : mimes) { if (m.startsWith("image/")) images = true; else if (m.startsWith("video/")) videos = true; }
        boolean onlyMedia = (images || videos) && (mimes == null || allMedia(mimes)) && (type == null || type.startsWith("image/") || type.startsWith("video/") || type.equals("*/*") && mimes != null);
        if (d.contains("contacts")) { Droid.missing("pick a contact"); toast("Picking contacts isn't supported yet"); result(from, req, Activity.RESULT_CANCELED, null); return; }
        Extras.Done<List<File>> done = new Extras.Done<List<File>>() { public void done(List<File> fs) {
            if (fs == null || fs.isEmpty()) { result(from, req, Activity.RESULT_CANCELED, null); return; }
            Intent r = new Intent(); r.setData(Uri.fromFile(fs.get(0)));
            if (fs.size() > 1 || i.getBooleanExtra(Intent.EXTRA_ALLOW_MULTIPLE, false)) {
                ClipData c = new ClipData("picked", null, new ClipData.Item(Uri.fromFile(fs.get(0))));
                for (int k = 1; k < fs.size(); k++) c.addItem(new ClipData.Item(Uri.fromFile(fs.get(k))));
                r.setClipData(c);
            }
            r.addFlags(1 | 2);   // FLAG_GRANT_READ/WRITE_URI_PERMISSION
            result(from, req, Activity.RESULT_OK, r);
        }};
        if (onlyMedia) ex().pickMedia(images || !videos, videos, multiple, done);
        else ex().pickFiles(mimes != null ? mimes : type == null ? null : new String[] { type }, multiple, done);
    }
    static boolean allMedia(String[] mimes) { for (String m : mimes) if (!m.startsWith("image/") && !m.startsWith("video/")) return false; return true; }

    static void capture(final Intent i, final boolean video, final int req, final Activity from) {
        Object o = i.getExtras() == null ? null : i.getExtras().get(EXTRA_OUTPUT);
        final Uri out = o instanceof Uri ? (Uri) o : null;
        final File tmp = new File(cache("camera"), "capture-" + System.currentTimeMillis() + (video ? ".mov" : ".jpg"));
        ex().capture(video, tmp, new Extras.Done<Boolean>() { public void done(Boolean ok) {
            if (ok == null || !ok || !tmp.exists()) { result(from, req, Activity.RESULT_CANCELED, null); return; }
            Intent r = new Intent();
            try {
                if (out != null) { copy(new FileInputStream(tmp), Droid.app.getContentResolver().openOutputStream(out)); r.setData(out); }
                else if (video) r.setData(Uri.fromFile(tmp));
                else {   // no output Uri: Android returns a small thumbnail as the "data" extra
                    BitmapFactory.Options op = new BitmapFactory.Options(); op.inSampleSize = 8;
                    Bitmap b = BitmapFactory.decodeFile(tmp.getPath(), op);
                    if (b != null) r.putExtra("data", b);
                    r.setData(Uri.fromFile(tmp));
                }
            } catch (Throwable t) { Droid.log("links: camera result: " + t); }
            result(from, req, Activity.RESULT_OK, r);
        }});
    }

    /** CREATE_DOCUMENT: a new file in the app's Documents folder, which the Files app shows under On My iPhone */
    static void createDocument(Intent i, int req, Activity from) {
        String title = i.getStringExtra(Intent.EXTRA_TITLE);
        if (title == null || title.isEmpty()) title = "Document";
        title = title.replace('/', '_').replace(':', '_');
        File docs = Droid.be.dataDir().getParentFile();   // the iPhone app's Documents folder (data lives in Documents/droid-data)
        if (docs == null) docs = Droid.be.dataDir();
        File f = new File(docs, title);
        for (int n = 2; f.exists(); n++) { int dot = title.lastIndexOf('.'); f = new File(docs, dot > 0 ? title.substring(0, dot) + " " + n + title.substring(dot) : title + " " + n); }
        try { new FileOutputStream(f).close(); } catch (IOException e) { result(from, req, Activity.RESULT_CANCELED, null); return; }
        Intent r = new Intent(); r.setData(Uri.fromFile(f)); r.addFlags(1 | 2);
        result(from, req, Activity.RESULT_OK, r);
        toast("Saved to Files, On My iPhone");
    }

    // ---- links into this app (custom schemes, files opened in it) ----
    /** an iPhone URL opened this app: start the activity whose intent filter matches, like Android does */
    @SuppressWarnings("unchecked")
    public static void inbound(String url) {
        if (!sReady) { sPending.add(url); return; }
        Uri u = Uri.parse(url);
        String scheme = u.getScheme() == null ? "" : u.getScheme(), host = u.getHost();
        boolean file = scheme.equals("file");
        String mime = file ? mimeOf(u.getPath()) : null;
        String target = null, action = Intent.ACTION_VIEW;
        for (Object o : (List<Object>) (Droid.res.manifest.get("links") == null ? Collections.emptyList() : Droid.res.manifest.get("links"))) {
            Map<String, Object> l = (Map<String, Object>) o;
            List<Object> acts = (List<Object>) l.get("actions"); List<Object> data = (List<Object>) l.get("data");
            if (data == null) continue;
            for (Object dd : data) {
                Map<String, Object> d = (Map<String, Object>) dd;
                if (!file && acts.contains(Intent.ACTION_VIEW) && scheme.equalsIgnoreCase(String.valueOf(d.get("scheme"))) && (d.get("host") == null || "*".equals(d.get("host")) || String.valueOf(d.get("host")).equalsIgnoreCase(host))) { target = String.valueOf(l.get("activity")); break; }
                if (file && d.get("mimeType") != null && mimeMatch(String.valueOf(d.get("mimeType")), mime)) {
                    target = String.valueOf(l.get("activity")); action = acts.contains(Intent.ACTION_VIEW) ? Intent.ACTION_VIEW : String.valueOf(acts.get(0)); break;
                }
            }
            if (target != null) break;
        }
        if (target == null) { Droid.log("links: nothing in the app opens " + url); return; }
        Intent i = new Intent(action);
        if (action.equals(Intent.ACTION_VIEW)) i.setDataAndType(u, mime); else { i.setType(mime); i.putExtra(Intent.EXTRA_STREAM, u); }
        i.addCategory(Intent.CATEGORY_DEFAULT); i.addCategory("android.intent.category.BROWSABLE");
        i.setComponent(new ComponentName(Droid.res.pkg, target));
        final Activity top = Droid.top();
        if (top != null && top.getClass().getName().equals(target)) {   // already showing: onNewIntent, like singleTop
            final Intent fi = i;
            Droid.guard("onNewIntent", new Runnable() { public void run() {
                try { java.lang.reflect.Method m = Activity.class.getDeclaredMethod("onNewIntent", Intent.class); m.setAccessible(true); top.setIntent(fi); m.invoke(top, fi); }
                catch (Throwable t) { throw new RuntimeException(t.getCause() != null ? t.getCause() : t); }
            }});
            return;
        }
        Droid.launch(i, -1, null);
    }
    static boolean mimeMatch(String filter, String mime) {
        if (mime == null) return filter.equals("*/*");
        if (filter.equals("*/*") || filter.equals(mime)) return true;
        return filter.endsWith("/*") && mime.startsWith(filter.substring(0, filter.length() - 1));
    }

    // ---- helpers ----
    static void open(final String url) {
        ex().open(url, new Extras.Done<Boolean>() { public void done(Boolean ok) { if (ok == null || !ok) { Droid.missing("link no iPhone app opens: " + url); toast("No app on this iPhone opens this link"); } } });
    }
    static void otherApp(String pkg) {
        Droid.missing("start another Android app: " + pkg);
        toast("This needs another Android app, which iPhone can't run");
    }
    public static void toast(final String s) { Droid.runOnMain(new Runnable() { public void run() { try { Toast.makeText(Droid.app, s, Toast.LENGTH_SHORT).show(); } catch (Throwable t) { Droid.log("toast: " + s); } } }); }
    static void result(final Activity from, final int req, final int code, final Intent data) {
        if (from == null || req < 0) return;
        Droid.runOnMain(new Runnable() { public void run() { Droid.guard("onActivityResult", new Runnable() { public void run() { from.deliverResult(req, code, data); } }); } });
    }
    static String enc(String s) { try { return URLEncoder.encode(s, "UTF-8").replace("+", "%20"); } catch (UnsupportedEncodingException e) { return s; } }
    static String between(String s, String a, String b) { int i = s.indexOf(a); if (i < 0) return null; i += a.length(); int j = s.indexOf(b, i); return j < 0 ? s.substring(i) : s.substring(i, j); }
    public static File cache(String sub) { File d = new File(Droid.app.getCacheDir(), sub); d.mkdirs(); return d; }
    /** a file:// or content:// Uri as a real file (content is copied into the cache under its own name) */
    public static File toFile(Uri u, String type) {
        if (u == null) return null;
        if ("file".equals(u.getScheme())) return new File(u.getPath());
        try {
            String name = u.getLastPathSegment(); if (name == null || name.isEmpty()) name = "file";
            name = name.replace('/', '_');
            if (name.indexOf('.') < 0 && type != null) { String e = extOf(type); if (e != null) name += "." + e; }
            File f = new File(cache("share"), name);
            copy(Droid.app.getContentResolver().openInputStream(u), new FileOutputStream(f));
            return f;
        } catch (Throwable t) { Droid.log("links: can't read " + u + ": " + t); return null; }
    }
    static void copy(InputStream in, OutputStream out) throws IOException {
        if (in == null || out == null) throw new IOException("no stream");
        try { byte[] b = new byte[65536]; int n; while ((n = in.read(b)) > 0) out.write(b, 0, n); } finally { in.close(); out.close(); }
    }
    static final String[][] TYPES = { {"jpg","image/jpeg"},{"jpeg","image/jpeg"},{"png","image/png"},{"gif","image/gif"},{"webp","image/webp"},{"heic","image/heic"},
        {"mp4","video/mp4"},{"mov","video/quicktime"},{"mp3","audio/mpeg"},{"m4a","audio/mp4"},{"wav","audio/wav"},{"ogg","audio/ogg"},{"pdf","application/pdf"},
        {"txt","text/plain"},{"html","text/html"},{"csv","text/csv"},{"json","application/json"},{"xml","text/xml"},{"zip","application/zip"},{"epub","application/epub+zip"},
        {"opml","text/x-opml"},{"apk","application/vnd.android.package-archive"} };
    public static String mimeOf(String path) {
        if (path == null) return null; int d = path.lastIndexOf('.'); if (d < 0) return "application/octet-stream";
        String e = path.substring(d + 1).toLowerCase(Locale.ROOT);
        for (String[] t : TYPES) if (t[0].equals(e)) return t[1];
        return "application/octet-stream";
    }
    static String extOf(String mime) { for (String[] t : TYPES) if (t[1].equals(mime)) return t[0]; return null; }
}
