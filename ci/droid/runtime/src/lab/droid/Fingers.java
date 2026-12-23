package lab.droid;

/**
 * The fingers on one view. iPhone reports each finger on its own (sets of touches that began, moved or ended); Android
 * has one stream of events per view with every finger in it: DOWN for the first, POINTER_DOWN and POINTER_UP with an
 * index for the others, MOVE with all of them, UP for the last. An id is the lowest free number and the fingers are in
 * the order of their ids, as on Android (after finger 0 lifts, the next one to land is 0 again and comes first).
 * Games with two sticks, or a button held while another is tapped, need this.
 */
public final class Fingers {
    public static final int MAX = 10, DOWN = 0, UP = 1, MOVE = 2, CANCEL = 3, POINTER_DOWN = 5, POINTER_UP = 6;
    /** a view that takes several fingers (every View does): the arrays hold {@code count} fingers and are the receiver's to keep */
    public interface Sink extends NView.TouchSink { boolean fingers(int action, int index, int count, int[] ids, float[] xs, float[] ys); }

    private final long[] key = new long[MAX];
    private final int[] id = new int[MAX];
    private final float[] x = new float[MAX], y = new float[MAX];
    private int n;

    public int count() { return n; }
    public boolean has(long k) { return at(k) >= 0; }
    private int at(long k) { for (int i = 0; i < n; i++) if (key[i] == k) return i; return -1; }

    /** a finger landed; its place in the list, or -1 (more than ten, or known already) */
    public int down(long k, float px, float py) {
        if (n >= MAX || at(k) >= 0) return -1;
        int free = 0; for (int i = 0; i < n && id[i] == free; i++) free++;   // ids are in order, so the first gap is the lowest free one
        for (int i = n; i > free; i--) { key[i] = key[i - 1]; id[i] = id[i - 1]; x[i] = x[i - 1]; y[i] = y[i - 1]; }
        key[free] = k; id[free] = free; x[free] = px; y[free] = py; n++;
        return free;
    }
    /** a finger moved: false when it isn't one of these */
    public boolean move(long k, float px, float py) { int i = at(k); if (i < 0) return false; x[i] = px; y[i] = py; return true; }
    /** a finger's place before it lifts (POINTER_UP names it while it is still in the list), or -1 */
    public int index(long k) { return at(k); }
    /** the finger has left */
    public void lift(long k) {
        int i = at(k); if (i < 0) return;
        for (n--; i < n; i++) { key[i] = key[i + 1]; id[i] = id[i + 1]; x[i] = x[i + 1]; y[i] = y[i + 1]; }
    }
    public void clear() { n = 0; }
    /** fingers whose end was never reported (the view left the screen under them) are dropped, or the next tap would look
     *  like a second finger for ever: {@code alive} are the ones still on the glass */
    public void keep(long[] alive) {
        for (int i = n - 1; i >= 0; i--) { boolean a = false; for (long k : alive) if (k == key[i]) { a = true; break; } if (!a) lift(key[i]); }
    }
    /** tells the view: an event with every finger in it */
    public boolean send(NView.TouchSink s, int action, int index) {
        if (s == null || n == 0) return false;
        int i = Math.max(0, Math.min(index, n - 1));
        if (!(s instanceof Sink)) return action != POINTER_DOWN && action != POINTER_UP && s.touch(action, x[i], y[i]);
        return ((Sink) s).fingers(action, i, n, id.clone(), x.clone(), y.clone());
    }
}
