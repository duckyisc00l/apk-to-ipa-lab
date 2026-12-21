package lab.droid.ios;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.util.*;
import lab.droid.Droid;
import lab.droid.Res;
import org.robovm.apple.coregraphics.CGRect;
import org.robovm.apple.dispatch.DispatchQueue;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;
import org.robovm.objc.annotation.CustomClass;
import org.robovm.objc.block.VoidBlock2;

/**
 * The share extension's view controller (Info.plist NSExtensionPrincipalClass LabShare): what the person shares from
 * another app becomes the Android app's ACTION_SEND intent (text, a link, pictures or files), and the activity that
 * takes it runs in the share sheet. When that activity closes, the share is done; a swipe down cancels it.
 *
 * iOS makes this object itself, so the Java fields below start empty and are filled in on first use.
 */
@CustomClass("LabShare")
public class ShareVC extends UIViewController {
    private UIView content;
    private IosBackend be;
    private boolean started, finished;
    private CGRect last;

    public ShareVC() { super(); }
    protected ShareVC(Handle h, long handle) { super(h, handle); }

    @Override public void viewDidLoad() {
        super.viewDidLoad();
        getView().setBackgroundColor(UIColor.white());
        content = new UIView(getView().getBounds());
        content.setClipsToBounds(true);
        getView().addSubview(content);
    }

    @Override public void viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews();
        UIView v = getView(); CGRect b = v.getBounds(); UIEdgeInsets s = v.getSafeAreaInsets();
        CGRect r = new CGRect(s.getLeft(), s.getTop(), b.getWidth() - s.getLeft() - s.getRight(), b.getHeight() - s.getTop() - s.getBottom());
        if (r.getWidth() <= 0 || r.getHeight() <= 0) return;
        content.setFrame(r);
        if (!started) { started = true; start(); }
        else if (last == null || !last.equalsTo(r)) Droid.screenChanged();
        last = r;
    }

    private void start() {
        try {
            CgCanvas.warmFonts((float) UIScreen.getMainScreen().getScale());
            lab.natives.Lx.start();
            be = new IosBackend(this, content);
            Droid.onLastClosed = new Runnable() { public void run() { done(true); } };
            Droid.boot(be);
            be.setOnBack(new Runnable() { public void run() { Droid.back(); } });
            gather();
        } catch (Throwable t) { Droid.report("share start", t); }
    }

    /** what was shared: each attachment loaded (they arrive one by one), then the intent */
    private void gather() {
        final List<String> texts = new ArrayList<String>(), subjects = new ArrayList<String>();
        final List<Object[]> files = new ArrayList<Object[]>();   // {Uri, mime}
        final List<NSItemProvider> todo = new ArrayList<NSItemProvider>();
        NSExtensionContext ctx = getExtensionContext();
        if (ctx != null && ctx.getInputItems() != null) for (NSExtensionItem it : ctx.getInputItems()) {
            if (it.getAttributedContentText() != null && it.getAttributedContentText().getString() != null && !it.getAttributedContentText().getString().isEmpty())
                subjects.add(it.getAttributedContentText().getString());
            if (it.getAttachments() != null) for (NSItemProvider p : it.getAttachments()) todo.add(p);
        }
        final int[] left = { todo.size() };
        if (todo.isEmpty()) { launch(texts, subjects, files); return; }
        final File dir = new File(be.dataDir(), "shared"); dir.mkdirs();
        for (final NSItemProvider p : todo) {
            final String type = typeOf(p);
            VoidBlock2<NSObject, NSError> got = new VoidBlock2<NSObject, NSError>() {
                public void invoke(final NSObject item, NSError err) {
                    DispatchQueue.getMainQueue().async(new Runnable() { public void run() {
                        try { take(type, item, p.getSuggestedName(), dir, texts, files); }
                        catch (Throwable t) { Droid.log("droid: share item " + type + ": " + t); }
                        if (--left[0] == 0) launch(texts, subjects, files);
                    } });
                }
            };
            if (type == null) { if (--left[0] == 0) launch(texts, subjects, files); continue; }
            p.loadItemForTypeIdentifier(type, null, got);
        }
    }
    private static final String[] TYPES = { "public.url", "public.plain-text", "public.text", "public.image", "public.movie", "public.audio", "public.data" };
    private static String typeOf(NSItemProvider p) { for (String t : TYPES) if (p.hasItemConformingToTypeIdentifier(t)) return t; return null; }

    private void take(String type, NSObject item, String name, File dir, List<String> texts, List<Object[]> files) throws Exception {
        if (item instanceof NSURL && !((NSURL) item).isFileURL()) { texts.add(((NSURL) item).getAbsoluteString()); return; }
        if (item instanceof NSString) { texts.add(item.toString()); return; }
        if (item instanceof NSAttributedString) { texts.add(((NSAttributedString) item).getString()); return; }
        String mime = mimeOf(type, name);
        File out = new File(dir, System.currentTimeMillis() + "-" + (name == null ? "item" : name.replaceAll("[^A-Za-z0-9._-]", "_")) + ext(mime, name));
        if (item instanceof NSURL) {   // a file the other app lends for the share: copied, as an Android app keeps a content URI only while it runs
            NSData d = NSData.read(new File(((NSURL) item).getPath()));
            if (d == null) return;
            d.write(out, true);
            if (name == null) mime = mimeOf(type, ((NSURL) item).getLastPathComponent());
        } else if (item instanceof UIImage) {
            NSData d = ((UIImage) item).toPNGData(); if (d == null) return; d.write(out, true); mime = "image/png";
        } else if (item instanceof NSData) {
            ((NSData) item).write(out, true);
        } else return;
        files.add(new Object[] { Uri.fromFile(out), mime });
    }
    private static String mimeOf(String type, String name) {
        String n = name == null ? "" : name.toLowerCase(Locale.ROOT);
        if (n.endsWith(".jpg") || n.endsWith(".jpeg")) return "image/jpeg";
        if (n.endsWith(".png")) return "image/png";
        if (n.endsWith(".heic")) return "image/heic";
        if (n.endsWith(".gif")) return "image/gif";
        if (n.endsWith(".mp4") || n.endsWith(".mov")) return "video/mp4";
        if (n.endsWith(".pdf")) return "application/pdf";
        if (n.endsWith(".txt")) return "text/plain";
        if (type.equals("public.image")) return "image/jpeg";
        if (type.equals("public.movie")) return "video/mp4";
        if (type.equals("public.audio")) return "audio/mpeg";
        return "application/octet-stream";
    }
    private static String ext(String mime, String name) {
        if (name != null && name.contains(".")) return "";
        if (mime.equals("image/jpeg")) return ".jpg"; if (mime.equals("image/png")) return ".png"; if (mime.equals("video/mp4")) return ".mp4";
        return "";
    }

    /** the app's activity that takes this share (its SEND or SEND_MULTIPLE filter and type), started in the sheet */
    private void launch(List<String> texts, List<String> subjects, List<Object[]> files) {
        boolean many = files.size() > 1;
        String mime = files.isEmpty() ? "text/plain" : (String) files.get(0)[1];
        for (Object[] f : files) if (!f[1].equals(mime)) { mime = ((String) f[1]).split("/")[0] + "/*"; if (!mime.equals(((String) files.get(0)[1]).split("/")[0] + "/*")) mime = "*/*"; }
        String act = many ? Intent.ACTION_SEND_MULTIPLE : Intent.ACTION_SEND;
        String target = pick(act, mime);
        if (target == null && many) { act = Intent.ACTION_SEND; target = pick(act, mime); }
        if (target == null) { Droid.log("droid-missing: share: no activity of this app takes " + mime); done(false); return; }
        Intent i = new Intent(act);
        i.setComponent(new ComponentName(Droid.res.pkg, target));
        i.setType(mime);
        if (!texts.isEmpty()) { StringBuilder b = new StringBuilder(); for (String t : texts) b.append(b.length() == 0 ? "" : "\n").append(t); i.putExtra(Intent.EXTRA_TEXT, b.toString()); }
        if (!subjects.isEmpty() && !subjects.get(0).equals(i.getStringExtra(Intent.EXTRA_TEXT))) i.putExtra(Intent.EXTRA_SUBJECT, subjects.get(0));
        if (act.equals(Intent.ACTION_SEND_MULTIPLE)) { ArrayList<android.os.Parcelable> l = new ArrayList<android.os.Parcelable>(); for (Object[] f : files) l.add((Uri) f[0]); i.putParcelableArrayListExtra(Intent.EXTRA_STREAM, l); }
        else if (!files.isEmpty()) i.putExtra(Intent.EXTRA_STREAM, (Uri) files.get(0)[0]);
        i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        Droid.log("droid: share " + act + " " + mime + " (" + texts.size() + " text, " + files.size() + " file) to " + target);
        Droid.launch(i, -1, null);
    }
    static String pick(String action, String mime) {
        String best = null; int score = -1;
        for (Object o : (List<?>) (Droid.res.manifest.get("links") instanceof List ? Droid.res.manifest.get("links") : new ArrayList<Object>())) {
            Map<String, Object> l = Res.map(o);
            Object acts = l.get("actions");
            if (!(acts instanceof List) || !((List<?>) acts).contains(action)) continue;
            int s = 0;
            Object data = l.get("data");
            if (data instanceof List && !((List<?>) data).isEmpty()) {
                for (Object d : (List<?>) data) { String t = Res.str(Res.map(d).get("mimeType")); if (t != null) s = Math.max(s, match(t, mime)); }
            } else s = 1;
            if (s > score) { score = s; best = Res.str(l.get("activity")); }
        }
        return score > 0 ? best : null;
    }
    private static int match(String filter, String mime) {
        if (filter.equals(mime)) return 4;
        String[] f = filter.split("/"), m = mime.split("/");
        if (f.length == 2 && m.length == 2) {
            if (f[0].equals("*")) return 2;
            if (f[0].equals(m[0]) && (f[1].equals("*") || m[1].equals("*"))) return 3;
        }
        return 0;
    }

    /** the share is over: done (the activity closed) or cancelled */
    void done(boolean ok) {
        if (finished) return; finished = true;
        Droid.log("droid: share " + (ok ? "done" : "cancelled"));
        NSExtensionContext ctx = getExtensionContext();
        if (ctx == null) return;
        if (ok) ctx.completeRequest(new NSArray<NSExtensionItem>(), null);
        else ctx.cancelRequest(new NSError("lab.droid.share", 1, null));
    }
}
