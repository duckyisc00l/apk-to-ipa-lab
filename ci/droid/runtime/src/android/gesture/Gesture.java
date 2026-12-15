package android.gesture;

import java.util.ArrayList;

/** A drawn gesture: one or more strokes. */
public class Gesture implements android.os.Parcelable {
    private static long sIds = System.currentTimeMillis();
    private final ArrayList<GestureStroke> mStrokes = new ArrayList<GestureStroke>(); private long mId;
    private final android.graphics.RectF mBox = new android.graphics.RectF();
    public Gesture() { synchronized (Gesture.class) { mId = sIds++; } }
    public Object clone() { Gesture g = new Gesture(); g.mId = mId; for (GestureStroke s : mStrokes) g.addStroke((GestureStroke) s.clone()); return g; }
    public ArrayList<GestureStroke> getStrokes() { return mStrokes; }
    public int getStrokesCount() { return mStrokes.size(); }
    public void addStroke(GestureStroke s) { if (mStrokes.isEmpty()) mBox.set(s.boundingBox); else mBox.union(s.boundingBox); mStrokes.add(s); }
    public float getLength() { float l = 0; for (GestureStroke s : mStrokes) l += s.length; return l; }
    public android.graphics.RectF getBoundingBox() { return mBox; }
    public android.graphics.Path toPath() { android.graphics.Path p = new android.graphics.Path(); for (GestureStroke s : mStrokes) p.addPath(s.getPath()); return p; }
    public android.graphics.Path toPath(android.graphics.Path p) { if (p == null) p = new android.graphics.Path(); p.addPath(toPath()); return p; }
    public android.graphics.Path toPath(int w, int h, int edge, int samples) { return toPath(); }
    public android.graphics.Path toPath(android.graphics.Path p, int w, int h, int edge, int samples) { return toPath(p); }
    public long getID() { return mId; }
    void lab$setId(long id) { mId = id; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
    public static final Creator<Gesture> CREATOR = new android.os.Parcel.lab$Ref<Gesture>(Gesture.class);
    void write(java.io.DataOutputStream o) throws java.io.IOException { o.writeLong(mId); o.writeInt(mStrokes.size()); for (GestureStroke s : mStrokes) s.write(o); }
    static Gesture read(java.io.DataInputStream in) throws java.io.IOException {
        Gesture g = new Gesture(); g.mId = in.readLong(); int n = in.readInt();
        for (int i = 0; i < n; i++) g.addStroke(GestureStroke.read(in));
        return g;
    }
}
