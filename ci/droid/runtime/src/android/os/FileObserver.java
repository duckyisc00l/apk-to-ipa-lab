package android.os;

import java.io.File;
import java.util.*;

/**
 * Watches files and folders and reports changes. Android uses the kernel's inotify; the iPhone gives an app no such
 * per-file feed for its own folders, so the runtime looks every second on one shared background thread: a file that
 * appears is CREATE, one that goes is DELETE, one whose size or time changes is MODIFY then CLOSE_WRITE. Events come on
 * that background thread, as on Android. Opens and reads (ACCESS, OPEN, CLOSE_NOWRITE) can't be seen this way.
 */
public abstract class FileObserver {
    public static final int ACCESS = 0x1, MODIFY = 0x2, ATTRIB = 0x4, CLOSE_WRITE = 0x8, CLOSE_NOWRITE = 0x10, OPEN = 0x20, MOVED_FROM = 0x40, MOVED_TO = 0x80,
        CREATE = 0x100, DELETE = 0x200, DELETE_SELF = 0x400, MOVE_SELF = 0x800, ALL_EVENTS = 0xfff;
    /** at most this many entries are looked at in one folder, so a huge folder can't slow the phone */
    static final int MAX_ENTRIES = 4000;

    private final List<File> mPaths; private final int mMask;
    private final Map<File, Map<String, long[]>> mSeen = new HashMap<File, Map<String, long[]>>();
    private final Map<File, long[]> mSelf = new HashMap<File, long[]>();

    @Deprecated public FileObserver(String path) { this(new File(path), ALL_EVENTS); }
    @Deprecated public FileObserver(String path, int mask) { this(new File(path), mask); }
    public FileObserver(File file) { this(file, ALL_EVENTS); }
    public FileObserver(File file, int mask) { this(Collections.singletonList(file), mask); }
    public FileObserver(List<File> files) { this(files, ALL_EVENTS); }
    public FileObserver(List<File> files, int mask) { mPaths = new ArrayList<File>(files); mMask = mask; }

    public abstract void onEvent(int event, String path);

    public void startWatching() {
        synchronized (sWatching) {
            if (sWatching.contains(this)) return;
            for (File f : mPaths) snapshot(f);
            sWatching.add(this);
            if (sThread == null) { sThread = new Thread(new Runnable() { public void run() { loop(); } }, "FileObserver"); sThread.setDaemon(true); sThread.start(); }
        }
    }
    public void stopWatching() { synchronized (sWatching) { sWatching.remove(this); } }

    private static final List<FileObserver> sWatching = new ArrayList<FileObserver>();
    private static Thread sThread;
    private static void loop() {
        while (true) {
            try { Thread.sleep(1000); } catch (InterruptedException e) { return; }
            List<FileObserver> now;
            synchronized (sWatching) { now = new ArrayList<FileObserver>(sWatching); }
            for (FileObserver o : now) {
                try { o.check(); } catch (Throwable t) { lab.droid.Droid.log("droid-crash: FileObserver.onEvent: " + t); }
            }
        }
    }

    private static long[] stamp(File f) { return f.exists() ? new long[] { f.length(), f.lastModified(), f.isDirectory() ? 1 : 0 } : null; }
    private void snapshot(File f) {
        mSelf.put(f, stamp(f));
        if (f.isDirectory()) {
            Map<String, long[]> m = new HashMap<String, long[]>();
            String[] names = f.list();
            if (names != null) for (int i = 0; i < names.length && i < MAX_ENTRIES; i++) m.put(names[i], stamp(new File(f, names[i])));
            mSeen.put(f, m);
        } else mSeen.remove(f);
    }
    private void fire(int event, String path) { if ((mMask & event) != 0) onEvent(event, path); }
    void check() {
        for (File f : mPaths) {
            long[] was = mSelf.get(f), is = stamp(f);
            if (was != null && is == null) { fire(DELETE_SELF, null); mSelf.put(f, null); mSeen.remove(f); continue; }
            if (is == null) continue;
            if (is[2] == 0) {   // a single file
                if (was == null) fire(CREATE, null);
                else if (was[0] != is[0] || was[1] != is[1]) { fire(MODIFY, null); fire(CLOSE_WRITE, null); }
                mSelf.put(f, is); continue;
            }
            Map<String, long[]> old = mSeen.get(f);
            if (old == null) old = new HashMap<String, long[]>();
            Map<String, long[]> cur = new HashMap<String, long[]>();
            String[] names = f.list();
            if (names != null) for (int i = 0; i < names.length && i < MAX_ENTRIES; i++) cur.put(names[i], stamp(new File(f, names[i])));
            for (Map.Entry<String, long[]> e : cur.entrySet()) {
                long[] o = old.get(e.getKey()), n = e.getValue();
                if (n == null) continue;
                if (o == null) { fire(CREATE, e.getKey()); if (n[2] == 0 && n[0] > 0) fire(CLOSE_WRITE, e.getKey()); }
                else if (n[2] == 0 && (o[0] != n[0] || o[1] != n[1])) { fire(MODIFY, e.getKey()); fire(CLOSE_WRITE, e.getKey()); }
            }
            for (String name : old.keySet()) if (!cur.containsKey(name)) fire(DELETE, name);
            mSeen.put(f, cur); mSelf.put(f, is);
        }
    }
}
