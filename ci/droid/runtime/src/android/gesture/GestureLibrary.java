package android.gesture;

import java.util.*;

public abstract class GestureLibrary {
    protected final GestureStore mStore = new GestureStore();
    protected GestureLibrary() {}
    public abstract boolean save();
    public abstract boolean load();
    public boolean isReadOnly() { return false; }
    public void setOrientationStyle(int s) { mStore.setOrientationStyle(s); }
    public int getOrientationStyle() { return mStore.getOrientationStyle(); }
    public void setSequenceType(int t) { mStore.setSequenceType(t); }
    public int getSequenceType() { return mStore.getSequenceType(); }
    public Set<String> getGestureEntries() { return mStore.getGestureEntries(); }
    public ArrayList<Prediction> recognize(Gesture g) { return mStore.recognize(g); }
    public void addGesture(String name, Gesture g) { mStore.addGesture(name, g); }
    public void removeGesture(String name, Gesture g) { mStore.removeGesture(name, g); }
    public void removeEntry(String name) { mStore.removeEntry(name); }
    public ArrayList<Gesture> getGestures(String name) { return mStore.getGestures(name); }
}
