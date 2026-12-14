package android.widget;

import lab.droid.Droid;

/** Filters a list for a constraint: performFiltering runs on a background thread and only the newest request's results are published, on the main thread, as on Android. */
public abstract class Filter {
    public interface FilterListener { void onFilterComplete(int count); }
    public interface Delayer { long getPostingDelay(CharSequence constraint); }
    private Delayer mDelayer;
    /** hidden on Android, set by apps for typing delays (EVMap's place search); results come as soon as they're ready */
    public void setDelayer(Delayer delayer) { mDelayer = delayer; }
    protected static class FilterResults { public Object values; public int count; public FilterResults() {} }
    private static java.util.concurrent.ExecutorService sWorker;
    private static synchronized java.util.concurrent.ExecutorService worker() {
        if (sWorker == null) sWorker = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
            public Thread newThread(Runnable r) { Thread t = new Thread(r, "Filter"); t.setDaemon(true); return t; } });
        return sWorker;
    }
    private final java.util.concurrent.atomic.AtomicInteger mSeq = new java.util.concurrent.atomic.AtomicInteger();
    public Filter() {}
    protected abstract FilterResults performFiltering(CharSequence constraint);
    protected abstract void publishResults(CharSequence constraint, FilterResults results);
    public final void filter(CharSequence c) { filter(c, null); }
    public final void filter(final CharSequence c, final FilterListener l) {
        final int seq = mSeq.incrementAndGet();
        final CharSequence constraint = c == null ? null : c.toString();
        if (Droid.be == null) { FilterResults r = performFiltering(constraint); publishResults(constraint, r); if (l != null) l.onFilterComplete(r == null ? -1 : r.count); return; }
        worker().execute(new Runnable() { public void run() {
            if (seq != mSeq.get()) return;   // a newer request is queued: skip this one
            FilterResults r0;
            try { r0 = performFiltering(constraint); } catch (Throwable t) { android.util.Log.w("Filter", "An exception occured during performFiltering()!", t); r0 = null; }
            final FilterResults r = r0;
            Droid.be.post(new Runnable() { public void run() {
                if (seq != mSeq.get()) return;
                Droid.guard("Filter.publishResults", new Runnable() { public void run() {
                    publishResults(constraint, r);
                    if (l != null) l.onFilterComplete(r == null ? -1 : r.count);
                } });
            } }, 0);
        } });
    }
    public CharSequence convertResultToString(Object o) { return o == null ? "" : o.toString(); }
}
