package android.view;

/** Least-squares velocity over the last 100 ms of samples, per pointer, like Android's default strategy. */
public final class VelocityTracker {
    private static final int N = 20, HORIZON = 100;
    private final java.util.HashMap<Integer, float[][]> mPts = new java.util.HashMap<>();
    private final java.util.HashMap<Integer, Integer> mCount = new java.util.HashMap<>();
    private final java.util.HashMap<Integer, float[]> mVel = new java.util.HashMap<>();
    private int mActive = -1;
    private VelocityTracker() {}
    public static VelocityTracker obtain() { return new VelocityTracker(); }
    public void recycle() { clear(); }
    public void clear() { mPts.clear(); mCount.clear(); mVel.clear(); }
    public boolean isAxisSupported(int axis) { return axis == MotionEvent.AXIS_X || axis == MotionEvent.AXIS_Y; }
    public void addMovement(MotionEvent e) {
        int a = e.getActionMasked();
        if (a == MotionEvent.ACTION_DOWN) clear();
        for (int i = 0; i < e.getPointerCount(); i++) {
            int id = e.getPointerId(i);
            if (a == MotionEvent.ACTION_POINTER_DOWN && i == e.getActionIndex()) { mPts.remove(id); mCount.remove(id); }
            float[][] p = mPts.get(id);
            if (p == null) { p = new float[N][3]; mPts.put(id, p); mCount.put(id, 0); }
            int c = mCount.get(id);
            p[c % N][0] = e.getX(i); p[c % N][1] = e.getY(i); p[c % N][2] = e.getEventTime();
            mCount.put(id, c + 1);
            if (mActive < 0 || a == MotionEvent.ACTION_DOWN) mActive = id;
        }
    }
    public void computeCurrentVelocity(int units) { computeCurrentVelocity(units, Float.MAX_VALUE); }
    public void computeCurrentVelocity(int units, float max) {
        mVel.clear();
        for (java.util.Map.Entry<Integer, float[][]> en : mPts.entrySet()) {
            float[][] p = en.getValue(); int c = mCount.get(en.getKey());
            if (c < 2) { mVel.put(en.getKey(), new float[2]); continue; }
            float last = p[(c - 1) % N][2];
            double st = 0, sx = 0, sy = 0, stt = 0, stx = 0, sty = 0; int n = 0;
            for (int k = c - 1; k >= Math.max(0, c - N); k--) {
                float[] q = p[k % N]; if (last - q[2] > HORIZON) break;
                double t = (q[2] - last) / 1000.0; st += t; sx += q[0]; sy += q[1]; stt += t * t; stx += t * q[0]; sty += t * q[1]; n++;
            }
            float vx = 0, vy = 0;
            double den = n * stt - st * st;
            if (n >= 2 && Math.abs(den) > 1e-12) { vx = (float) ((n * stx - st * sx) / den); vy = (float) ((n * sty - st * sy) / den); }
            vx = vx * units / 1000f; vy = vy * units / 1000f;
            vx = Math.max(-max, Math.min(max, vx)); vy = Math.max(-max, Math.min(max, vy));
            mVel.put(en.getKey(), new float[] { vx, vy });
        }
    }
    public float getXVelocity() { return getXVelocity(mActive); }
    public float getYVelocity() { return getYVelocity(mActive); }
    public float getXVelocity(int id) { float[] v = mVel.get(id); return v == null ? 0 : v[0]; }
    public float getYVelocity(int id) { float[] v = mVel.get(id); return v == null ? 0 : v[1]; }
    public float getAxisVelocity(int axis) { return getAxisVelocity(axis, mActive); }
    public float getAxisVelocity(int axis, int id) { return axis == MotionEvent.AXIS_X ? getXVelocity(id) : axis == MotionEvent.AXIS_Y ? getYVelocity(id) : 0; }
}
