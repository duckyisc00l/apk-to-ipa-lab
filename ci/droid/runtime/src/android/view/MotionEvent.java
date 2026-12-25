package android.view;

/** A touch event. Up to 10 fingers; coordinates in the view's own pixels. */
public final class MotionEvent extends InputEvent {
    public static final android.os.Parcelable.Creator<MotionEvent> CREATOR = new android.os.Parcel.lab$Ref<MotionEvent>(MotionEvent.class);
    public static final int ACTION_MASK = 0xff, ACTION_DOWN = 0, ACTION_UP = 1, ACTION_MOVE = 2, ACTION_CANCEL = 3, ACTION_OUTSIDE = 4, ACTION_POINTER_DOWN = 5,
            ACTION_POINTER_UP = 6, ACTION_HOVER_MOVE = 7, ACTION_SCROLL = 8, ACTION_HOVER_ENTER = 9, ACTION_HOVER_EXIT = 10, ACTION_BUTTON_PRESS = 11, ACTION_BUTTON_RELEASE = 12,
            ACTION_POINTER_INDEX_MASK = 0xff00, ACTION_POINTER_INDEX_SHIFT = 8, ACTION_POINTER_ID_MASK = 0xff00, ACTION_POINTER_ID_SHIFT = 8,
            ACTION_POINTER_1_DOWN = 5, ACTION_POINTER_2_DOWN = 0x105, ACTION_POINTER_1_UP = 6, ACTION_POINTER_2_UP = 0x106;
    public static final int EDGE_TOP = 1, EDGE_BOTTOM = 2, EDGE_LEFT = 4, EDGE_RIGHT = 8, INVALID_POINTER_ID = -1;
    public static final int TOOL_TYPE_UNKNOWN = 0, TOOL_TYPE_FINGER = 1, TOOL_TYPE_STYLUS = 2, TOOL_TYPE_MOUSE = 3;
    public static final int BUTTON_PRIMARY = 1, BUTTON_SECONDARY = 2, BUTTON_TERTIARY = 4;
    public static final int AXIS_X = 0, AXIS_Y = 1, AXIS_PRESSURE = 2, AXIS_SIZE = 3, AXIS_VSCROLL = 9, AXIS_HSCROLL = 10;
    public static final int FLAG_WINDOW_IS_OBSCURED = 1;
    public static final class PointerCoords { public float x, y, pressure = 1, size, touchMajor, touchMinor, toolMajor, toolMinor, orientation; public void clear() { x = y = 0; } public void copyFrom(PointerCoords o) { x = o.x; y = o.y; pressure = o.pressure; } public float getAxisValue(int a) { return a == AXIS_X ? x : a == AXIS_Y ? y : 0; } public void setAxisValue(int a, float v) { if (a == AXIS_X) x = v; else if (a == AXIS_Y) y = v; } }
    public static final class PointerProperties { public int id, toolType = TOOL_TYPE_FINGER; public void clear() { id = 0; } public void copyFrom(PointerProperties o) { id = o.id; toolType = o.toolType; } }

    private int mAction, mCount = 1, mMeta, mEdge, mSource = InputDevice.SOURCE_TOUCHSCREEN;
    private long mDown, mTime;
    private float[] mX = new float[10], mY = new float[10];
    private int[] mIds = new int[10];
    private float mOffX, mOffY;
    private MotionEvent() {}

    public static MotionEvent obtain(long downTime, long eventTime, int action, float x, float y, int metaState) { MotionEvent e = new MotionEvent(); e.mDown = downTime; e.mTime = eventTime; e.mAction = action; e.mX[0] = x; e.mY[0] = y; e.mMeta = metaState; return e; }
    public static MotionEvent obtain(long d, long t, int action, float x, float y, float pressure, float size, int meta, float xp, float yp, int dev, int edge) { MotionEvent e = obtain(d, t, action, x, y, meta); e.mEdge = edge; return e; }
    public static MotionEvent obtain(long d, long t, int action, int count, float x, float y, float pressure, float size, int meta, float xp, float yp, int dev, int edge) { return obtain(d, t, action, x, y, meta); }
    public static MotionEvent obtain(long d, long t, int action, int count, PointerProperties[] props, PointerCoords[] coords, int meta, int buttons, float xp, float yp, int dev, int edge, int src, int flags) {
        MotionEvent e = new MotionEvent(); e.mDown = d; e.mTime = t; e.mAction = action; e.mCount = Math.min(10, count); e.mMeta = meta; e.mSource = src;
        for (int i = 0; i < e.mCount; i++) { e.mX[i] = coords[i].x; e.mY[i] = coords[i].y; e.mIds[i] = props[i].id; }
        return e;
    }
    public static MotionEvent obtain(long d, long t, int action, int count, int[] ids, PointerCoords[] coords, int meta, float xp, float yp, int dev, int edge, int src, int flags) {
        PointerProperties[] p = new PointerProperties[count]; for (int i = 0; i < count; i++) { p[i] = new PointerProperties(); p[i].id = ids[i]; } return obtain(d, t, action, count, p, coords, meta, 0, xp, yp, dev, edge, src, flags);
    }
    public static MotionEvent obtain(MotionEvent o) { MotionEvent e = new MotionEvent(); e.mAction = o.mAction; e.mCount = o.mCount; e.mMeta = o.mMeta; e.mDown = o.mDown; e.mTime = o.mTime; e.mX = o.mX.clone(); e.mY = o.mY.clone(); e.mIds = o.mIds.clone(); e.mOffX = o.mOffX; e.mOffY = o.mOffY; return e; }
    public static MotionEvent obtainNoHistory(MotionEvent o) { return obtain(o); }
    /** for the runtime: several fingers at once */
    public static MotionEvent lab$multi(long down, long time, int action, float[] xs, float[] ys, int[] ids, int count) { MotionEvent e = new MotionEvent(); e.mDown = down; e.mTime = time; e.mAction = action; e.mCount = Math.min(10, count); for (int i = 0; i < e.mCount; i++) { e.mX[i] = xs[i]; e.mY[i] = ys[i]; e.mIds[i] = ids[i]; } return e; }
    public void recycle() {}
    public final int getAction() { return mAction; }
    public static final int CLASSIFICATION_NONE = 0, CLASSIFICATION_AMBIGUOUS_GESTURE = 1, CLASSIFICATION_DEEP_PRESS = 2, CLASSIFICATION_TWO_FINGER_SWIPE = 3, CLASSIFICATION_MULTI_FINGER_SWIPE = 4, CLASSIFICATION_PINCH = 5;
    public int getClassification() { return CLASSIFICATION_NONE; }
    public final int getActionMasked() { return mAction & ACTION_MASK; }
    public final int getActionIndex() { return (mAction & ACTION_POINTER_INDEX_MASK) >> ACTION_POINTER_INDEX_SHIFT; }
    public final void setAction(int a) { mAction = a; }
    public final int getFlags() { return 0; }
    public final boolean isButtonPressed(int b) { return false; }
    public final int getButtonState() { return 0; }
    public final int getActionButton() { return 0; }
    public final long getDownTime() { return mDown; }
    public final void setDownTime(long t) { mDown = t; }
    public final long getEventTime() { return mTime; }
    public final long getEventTimeNanos() { return mTime * 1000000L; }
    public final float getX() { return mX[0] + mOffX; }
    public final float getY() { return mY[0] + mOffY; }
    public final float getX(int i) { return mX[i] + mOffX; }
    public final float getY(int i) { return mY[i] + mOffY; }
    public final float getRawX() { return mX[0]; }
    public final float getRawY() { return mY[0]; }
    public float getRawX(int i) { return mX[i]; }
    public float getRawY(int i) { return mY[i]; }
    public final float getPressure() { return 1; }
    public final float getPressure(int i) { return 1; }
    public final float getSize() { return 0.1f; }
    public final float getSize(int i) { return 0.1f; }
    public final float getTouchMajor() { return 30; }
    public final float getTouchMajor(int i) { return 30; }
    public final float getTouchMinor() { return 30; }
    public final float getTouchMinor(int i) { return 30; }
    public final float getToolMajor() { return 30; }
    public final float getToolMajor(int i) { return 30; }
    public final float getToolMinor() { return 30; }
    public final float getToolMinor(int i) { return 30; }
    public final float getOrientation() { return 0; }
    public final float getOrientation(int i) { return 0; }
    public final float getAxisValue(int a) { return a == AXIS_X ? getX() : a == AXIS_Y ? getY() : 0; }
    public final float getAxisValue(int a, int i) { return a == AXIS_X ? getX(i) : a == AXIS_Y ? getY(i) : 0; }
    public final int getPointerCount() { return mCount; }
    public final int getPointerId(int i) { return mIds[i]; }
    public final int getToolType(int i) { return TOOL_TYPE_FINGER; }
    public final int findPointerIndex(int id) { for (int i = 0; i < mCount; i++) if (mIds[i] == id) return i; return -1; }
    public final void getPointerCoords(int i, PointerCoords out) { out.x = getX(i); out.y = getY(i); out.pressure = 1; }
    public final void getPointerProperties(int i, PointerProperties out) { out.id = mIds[i]; out.toolType = TOOL_TYPE_FINGER; }
    public final int getMetaState() { return mMeta; }
    public final int getEdgeFlags() { return mEdge; }
    public final void setEdgeFlags(int f) { mEdge = f; }
    public final float getXPrecision() { return 1; }
    public final float getYPrecision() { return 1; }
    public final int getHistorySize() { return 0; }
    public final float getHistoricalPressure(int pos) { return getPressure(); }
    public final float getHistoricalPressure(int i, int pos) { return getPressure(i); }
    public final float getHistoricalSize(int pos) { return getSize(); }
    public final float getHistoricalSize(int i, int pos) { return getSize(i); }
    public final float getHistoricalTouchMajor(int pos) { return getTouchMajor(); }
    public final float getHistoricalTouchMajor(int i, int pos) { return getTouchMajor(i); }
    public final float getHistoricalTouchMinor(int pos) { return getTouchMinor(); }
    public final float getHistoricalTouchMinor(int i, int pos) { return getTouchMinor(i); }
    public final float getHistoricalToolMajor(int pos) { return getToolMajor(); }
    public final float getHistoricalToolMajor(int i, int pos) { return getToolMajor(i); }
    public final float getHistoricalToolMinor(int pos) { return getToolMinor(); }
    public final float getHistoricalToolMinor(int i, int pos) { return getToolMinor(i); }
    public final float getHistoricalOrientation(int pos) { return getOrientation(); }
    public final float getHistoricalOrientation(int i, int pos) { return getOrientation(i); }
    public final void getHistoricalPointerCoords(int i, int pos, PointerCoords out) { getPointerCoords(i, out); }
    public final float getHistoricalX(int pos) { return getX(); }
    public final float getHistoricalY(int pos) { return getY(); }
    public final float getHistoricalX(int i, int pos) { return getX(i); }
    public final float getHistoricalY(int i, int pos) { return getY(i); }
    public final long getHistoricalEventTime(int pos) { return mTime; }
    public final float getHistoricalAxisValue(int a, int pos) { return getAxisValue(a); }
    public final float getHistoricalAxisValue(int a, int i, int pos) { return getAxisValue(a, i); }
    public final void offsetLocation(float dx, float dy) { mOffX += dx; mOffY += dy; }
    public final void setLocation(float x, float y) { mOffX = x - mX[0]; mOffY = y - mY[0]; }
    public final void transform(android.graphics.Matrix m) { float[] p = { getX(), getY() }; m.mapPoints(p); setLocation(p[0], p[1]); }
    public final void setSource(int s) { mSource = s; }
    public final int getDeviceId() { return mSource == InputDevice.SOURCE_TOUCHSCREEN ? InputDevice.TOUCH : 0; }
    public final int getSource() { return mSource; }
    public static String actionToString(int a) { switch (a & ACTION_MASK) { case ACTION_DOWN: return "ACTION_DOWN"; case ACTION_UP: return "ACTION_UP"; case ACTION_MOVE: return "ACTION_MOVE"; case ACTION_CANCEL: return "ACTION_CANCEL"; case ACTION_POINTER_DOWN: return "ACTION_POINTER_DOWN"; case ACTION_POINTER_UP: return "ACTION_POINTER_UP"; } return String.valueOf(a); }
    public String toString() { return "MotionEvent { action=" + actionToString(mAction) + ", x=" + getX() + ", y=" + getY() + ", pointers=" + mCount + " }"; }
}
