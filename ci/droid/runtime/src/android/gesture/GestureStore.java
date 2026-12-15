package android.gesture;

import java.io.*;
import java.util.*;

/** Named gestures, stored in Android's binary format, and a recogniser for them. The recogniser follows Android's
 *  approach for the default (sequence- and orientation-sensitive) style: each gesture's first stroke resampled to 16
 *  evenly timed points around its centre, compared by the smallest angle between the point vectors (Protractor). */
public class GestureStore {
    public static final int SEQUENCE_INVARIANT = 1, SEQUENCE_SENSITIVE = 2, ORIENTATION_INVARIANT = 1, ORIENTATION_SENSITIVE = 2;
    static final int ORIENTATION_SENSITIVE_4 = 4, ORIENTATION_SENSITIVE_8 = 8;
    private static final short FILE_FORMAT_VERSION = 1;
    private int mSequenceType = SEQUENCE_SENSITIVE, mOrientationStyle = ORIENTATION_SENSITIVE;
    private final Map<String, ArrayList<Gesture>> mNamed = new LinkedHashMap<String, ArrayList<Gesture>>();
    private boolean mChanged;
    public GestureStore() {}
    public void setOrientationStyle(int s) { mOrientationStyle = s; }
    public int getOrientationStyle() { return mOrientationStyle; }
    public void setSequenceType(int t) { mSequenceType = t; }
    public int getSequenceType() { return mSequenceType; }
    public Set<String> getGestureEntries() { return mNamed.keySet(); }
    public ArrayList<Gesture> getGestures(String name) { ArrayList<Gesture> l = mNamed.get(name); return l == null ? null : new ArrayList<Gesture>(l); }
    public void addGesture(String name, Gesture g) {
        if (name == null || name.length() == 0) return;
        ArrayList<Gesture> l = mNamed.get(name); if (l == null) mNamed.put(name, l = new ArrayList<Gesture>());
        l.add(g); mChanged = true;
    }
    public void removeGesture(String name, Gesture g) {
        ArrayList<Gesture> l = mNamed.get(name); if (l == null) return;
        l.remove(g); if (l.isEmpty()) mNamed.remove(name); mChanged = true;
    }
    public void removeEntry(String name) { if (mNamed.remove(name) != null) mChanged = true; }
    public boolean hasChanged() { return mChanged; }

    public ArrayList<Prediction> recognize(Gesture g) {
        ArrayList<Prediction> out = new ArrayList<Prediction>();
        float[] v = vector(g); if (v == null) return out;
        for (Map.Entry<String, ArrayList<Gesture>> e : mNamed.entrySet()) {
            double best = 0;
            for (Gesture o : e.getValue()) {
                float[] w = vector(o); if (w == null) continue;
                double d = distance(v, w), s = d == 0 ? Double.MAX_VALUE : 1 / d;
                if (s > best) best = s;
            }
            if (best > 0) out.add(new Prediction(e.getKey(), best));
        }
        Collections.sort(out, new Comparator<Prediction>() { public int compare(Prediction a, Prediction b) { return Double.compare(b.score, a.score); } });
        return out;
    }
    private static final int SAMPLES = 16;
    /** the first stroke, sampled at SAMPLES points evenly spaced along it, centred and scaled to unit length */
    private float[] vector(Gesture g) {
        if (g.getStrokesCount() == 0) return null;
        GestureStroke s = g.getStrokes().get(0); float[] p = s.points; int n = p.length / 2; if (n == 0) return null;
        float[] out = new float[SAMPLES * 2];
        float step = s.length / (SAMPLES - 1), acc = 0; int k = 0; float px = p[0], py = p[1];
        out[k++] = px; out[k++] = py;
        for (int i = 1; i < n && k < out.length; i++) {
            float x = p[i * 2], y = p[i * 2 + 1]; float d = (float) Math.hypot(x - px, y - py);
            while (step > 0 && acc + d >= step && k < out.length) {
                float t = (step - acc) / d; px += t * (x - px); py += t * (y - py);
                out[k++] = px; out[k++] = py; d = (float) Math.hypot(x - px, y - py); acc = 0;
            }
            acc += d; px = x; py = y;
        }
        while (k < out.length) { out[k++] = p[p.length - 2]; out[k++] = p[p.length - 1]; }
        float cx = 0, cy = 0; for (int i = 0; i < SAMPLES; i++) { cx += out[i * 2]; cy += out[i * 2 + 1]; }
        cx /= SAMPLES; cy /= SAMPLES; double len = 0;
        for (int i = 0; i < SAMPLES; i++) { out[i * 2] -= cx; out[i * 2 + 1] -= cy; len += out[i * 2] * out[i * 2] + out[i * 2 + 1] * out[i * 2 + 1]; }
        len = Math.sqrt(len); if (len > 0) for (int i = 0; i < out.length; i++) out[i] /= len;
        return out;
    }
    /** Protractor's angular distance, as Android's minimumCosineDistance: the default orientation-sensitive style
     *  compares the gestures as drawn; the others first turn one onto the other as far as fits best */
    private double distance(float[] a, float[] b) {
        double x = 0, y = 0;
        for (int i = 0; i < a.length; i += 2) { x += a[i] * b[i] + a[i + 1] * b[i + 1]; y += a[i] * b[i + 1] - a[i + 1] * b[i]; }
        if (mOrientationStyle == ORIENTATION_SENSITIVE || x == 0) return Math.acos(Math.max(-1, Math.min(1, x)));
        double angle = Math.atan(y / x), c = Math.cos(angle) * x + Math.sin(angle) * y;
        return Math.acos(Math.max(-1, Math.min(1, c)));
    }

    public void save(OutputStream o) throws IOException { save(o, false); }
    public void save(OutputStream o, boolean close) throws IOException {
        DataOutputStream d = new DataOutputStream(o instanceof BufferedOutputStream ? o : new BufferedOutputStream(o));
        try {
            d.writeShort(FILE_FORMAT_VERSION); d.writeInt(mNamed.size());
            for (Map.Entry<String, ArrayList<Gesture>> e : mNamed.entrySet()) {
                d.writeUTF(e.getKey()); d.writeInt(e.getValue().size());
                for (Gesture g : e.getValue()) g.write(d);
            }
            d.flush(); mChanged = false;
        } finally { if (close) d.close(); }
    }
    public void load(InputStream in) throws IOException { load(in, false); }
    public void load(InputStream in, boolean close) throws IOException {
        DataInputStream d = new DataInputStream(in instanceof BufferedInputStream ? in : new BufferedInputStream(in));
        try {
            short version = d.readShort();
            if (version != FILE_FORMAT_VERSION) return;   // Android reads only version 1 too
            int entries = d.readInt();
            for (int i = 0; i < entries; i++) {
                String name = d.readUTF(); int n = d.readInt();
                for (int j = 0; j < n; j++) addGesture(name, Gesture.read(d));
            }
            mChanged = false;
        } finally { if (close) d.close(); }
    }
}
