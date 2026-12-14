package android.view.accessibility;

import java.util.ArrayList;
import java.util.List;

public final class AccessibilityEvent extends AccessibilityRecord implements android.os.Parcelable {
    public static final int INVALID_POSITION = -1, MAX_TEXT_LENGTH = 500;
    public static final int TYPE_VIEW_CLICKED = 1, TYPE_VIEW_LONG_CLICKED = 2, TYPE_VIEW_SELECTED = 4, TYPE_VIEW_FOCUSED = 8,
        TYPE_VIEW_TEXT_CHANGED = 16, TYPE_WINDOW_STATE_CHANGED = 32, TYPE_NOTIFICATION_STATE_CHANGED = 64, TYPE_VIEW_HOVER_ENTER = 128,
        TYPE_VIEW_HOVER_EXIT = 256, TYPE_TOUCH_EXPLORATION_GESTURE_START = 512, TYPE_TOUCH_EXPLORATION_GESTURE_END = 1024,
        TYPE_WINDOW_CONTENT_CHANGED = 2048, TYPE_VIEW_SCROLLED = 4096, TYPE_VIEW_TEXT_SELECTION_CHANGED = 8192, TYPE_ANNOUNCEMENT = 16384,
        TYPE_VIEW_ACCESSIBILITY_FOCUSED = 32768, TYPE_VIEW_ACCESSIBILITY_FOCUS_CLEARED = 65536,
        TYPE_VIEW_TEXT_TRAVERSED_AT_MOVEMENT_GRANULARITY = 131072, TYPE_GESTURE_DETECTION_START = 262144, TYPE_GESTURE_DETECTION_END = 524288,
        TYPE_TOUCH_INTERACTION_START = 1048576, TYPE_TOUCH_INTERACTION_END = 2097152, TYPE_WINDOWS_CHANGED = 4194304,
        TYPE_VIEW_CONTEXT_CLICKED = 8388608, TYPE_ASSIST_READING_CONTEXT = 16777216, TYPE_SPEECH_STATE_CHANGE = 33554432,
        TYPE_VIEW_TARGETED_BY_SCROLL = 67108864, TYPES_ALL_MASK = -1;
    public static final int CONTENT_CHANGE_TYPE_UNDEFINED = 0, CONTENT_CHANGE_TYPE_SUBTREE = 1, CONTENT_CHANGE_TYPE_TEXT = 2,
        CONTENT_CHANGE_TYPE_CONTENT_DESCRIPTION = 4, CONTENT_CHANGE_TYPE_STATE_DESCRIPTION = 64, CONTENT_CHANGE_TYPE_PANE_TITLE = 8,
        CONTENT_CHANGE_TYPE_PANE_APPEARED = 16, CONTENT_CHANGE_TYPE_PANE_DISAPPEARED = 32, CONTENT_CHANGE_TYPE_DRAG_STARTED = 128,
        CONTENT_CHANGE_TYPE_DRAG_DROPPED = 256, CONTENT_CHANGE_TYPE_DRAG_CANCELLED = 512, CONTENT_CHANGE_TYPE_ENABLED = 4096,
        CONTENT_CHANGE_TYPE_ERROR = 2048, CONTENT_CHANGE_TYPE_CONTENT_INVALID = 1024;
    public static final int WINDOWS_CHANGE_ADDED = 1, WINDOWS_CHANGE_REMOVED = 2, WINDOWS_CHANGE_TITLE = 4, WINDOWS_CHANGE_BOUNDS = 8,
        WINDOWS_CHANGE_LAYER = 16, WINDOWS_CHANGE_ACTIVE = 32, WINDOWS_CHANGE_FOCUSED = 64, WINDOWS_CHANGE_ACCESSIBILITY_FOCUSED = 128,
        WINDOWS_CHANGE_PARENT = 256, WINDOWS_CHANGE_CHILDREN = 512, WINDOWS_CHANGE_PIP = 1024;

    private int eventType, contentChangeTypes, action, granularity, windowChanges;
    private long eventTime;
    private CharSequence packageName;
    private final List<AccessibilityRecord> records = new ArrayList<AccessibilityRecord>();

    public AccessibilityEvent() {}
    public AccessibilityEvent(int type) { eventType = type; }
    public AccessibilityEvent(AccessibilityEvent e) { super(e); if (e != null) { eventType = e.eventType; contentChangeTypes = e.contentChangeTypes; packageName = e.packageName; } }
    public static AccessibilityEvent obtain(int type) { return new AccessibilityEvent(type); }
    public static AccessibilityEvent obtain(AccessibilityEvent e) { return new AccessibilityEvent(e); }
    public static AccessibilityEvent obtain() { return new AccessibilityEvent(); }
    public static String eventTypeToString(int t) { return "TYPE_" + Integer.toHexString(t); }

    public int getEventType() { return eventType; } public void setEventType(int t) { eventType = t; }
    public int getContentChangeTypes() { return contentChangeTypes; } public void setContentChangeTypes(int t) { contentChangeTypes = t; }
    public int getWindowChanges() { return windowChanges; }
    public long getEventTime() { return eventTime; } public void setEventTime(long t) { eventTime = t; }
    public CharSequence getPackageName() { return packageName; } public void setPackageName(CharSequence s) { packageName = s; }
    public int getAction() { return action; } public void setAction(int a) { action = a; }
    public int getMovementGranularity() { return granularity; } public void setMovementGranularity(int g) { granularity = g; }
    public boolean isAccessibilityDataSensitive() { return false; } public void setAccessibilityDataSensitive(boolean b) {}
    public int getRecordCount() { return records.size(); }
    public void appendRecord(AccessibilityRecord r) { records.add(r); }
    public AccessibilityRecord getRecord(int i) { return records.get(i); }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}
}
