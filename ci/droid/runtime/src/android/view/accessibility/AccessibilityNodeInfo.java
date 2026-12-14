package android.view.accessibility;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A description of one view for accessibility services. On the iPhone nothing queries these yet, so this is a faithful
 * holder: AndroidX's AccessibilityDelegateCompat, RecyclerView, ViewPager2, Material components and Compose fill one in
 * through View.onInitializeAccessibilityNodeInfo and read it back, and performAction reaches the source view.
 */
public class AccessibilityNodeInfo implements android.os.Parcelable {
    public static final int ACTION_FOCUS = 1, ACTION_CLEAR_FOCUS = 2, ACTION_SELECT = 4, ACTION_CLEAR_SELECTION = 8, ACTION_CLICK = 16,
        ACTION_LONG_CLICK = 32, ACTION_ACCESSIBILITY_FOCUS = 64, ACTION_CLEAR_ACCESSIBILITY_FOCUS = 128,
        ACTION_NEXT_AT_MOVEMENT_GRANULARITY = 256, ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = 512, ACTION_NEXT_HTML_ELEMENT = 1024,
        ACTION_PREVIOUS_HTML_ELEMENT = 2048, ACTION_SCROLL_FORWARD = 4096, ACTION_SCROLL_BACKWARD = 8192, ACTION_COPY = 16384,
        ACTION_PASTE = 32768, ACTION_CUT = 65536, ACTION_SET_SELECTION = 131072, ACTION_EXPAND = 262144, ACTION_COLLAPSE = 524288,
        ACTION_DISMISS = 1048576, ACTION_SET_TEXT = 2097152;
    public static final String ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT",
        ACTION_ARGUMENT_HTML_ELEMENT_STRING = "ACTION_ARGUMENT_HTML_ELEMENT_STRING",
        ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN",
        ACTION_ARGUMENT_SELECTION_START_INT = "ACTION_ARGUMENT_SELECTION_START_INT",
        ACTION_ARGUMENT_SELECTION_END_INT = "ACTION_ARGUMENT_SELECTION_END_INT",
        ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE",
        ACTION_ARGUMENT_ROW_INT = "android.view.accessibility.action.ARGUMENT_ROW_INT",
        ACTION_ARGUMENT_COLUMN_INT = "android.view.accessibility.action.ARGUMENT_COLUMN_INT",
        ACTION_ARGUMENT_PROGRESS_VALUE = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE",
        ACTION_ARGUMENT_MOVE_WINDOW_X = "ACTION_ARGUMENT_MOVE_WINDOW_X", ACTION_ARGUMENT_MOVE_WINDOW_Y = "ACTION_ARGUMENT_MOVE_WINDOW_Y",
        ACTION_ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT",
        ACTION_ARGUMENT_DIRECTION_INT = "android.view.accessibility.action.ARGUMENT_DIRECTION_INT",
        ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT = "android.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT",
        EXTRA_DATA_TEXT_CHARACTER_LOCATION_KEY = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY",
        EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX",
        EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH",
        EXTRA_DATA_RENDERING_INFO_KEY = "android.view.accessibility.extra.DATA_RENDERING_INFO_KEY";
    public static final int EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH = 20000;
    public static final int FOCUS_INPUT = 1, FOCUS_ACCESSIBILITY = 2;
    public static final int MOVEMENT_GRANULARITY_CHARACTER = 1, MOVEMENT_GRANULARITY_WORD = 2, MOVEMENT_GRANULARITY_LINE = 4,
        MOVEMENT_GRANULARITY_PARAGRAPH = 8, MOVEMENT_GRANULARITY_PAGE = 16;
    public static final int FLAG_PREFETCH_ANCESTORS = 1, FLAG_PREFETCH_SIBLINGS = 2, FLAG_PREFETCH_DESCENDANTS_HYBRID = 4,
        FLAG_PREFETCH_DESCENDANTS_DEPTH_FIRST = 8, FLAG_PREFETCH_DESCENDANTS_BREADTH_FIRST = 16, FLAG_PREFETCH_UNINTERRUPTIBLE = 32;
    public static final int MAX_NUMBER_OF_PREFETCHED_NODES = 50;
    public static final int CHECKED_STATE_FALSE = 0, CHECKED_STATE_TRUE = 1, CHECKED_STATE_PARTIAL = 2;

    private View source, parent, labelFor, labeledBy, before, after;
    private final List<View> children = new ArrayList<View>();
    private final List<AccessibilityAction> actions = new ArrayList<AccessibilityAction>();
    private final Rect boundsInParent = new Rect(), boundsInScreen = new Rect(), boundsInWindow = new Rect();
    private boolean checkable, checked, focusable, focused, visible = true, a11yFocused, selected, clickable, longClickable, enabled = true,
        password, scrollable, editable, important = true, contentInvalid, contextClickable, dismissable, multiLine, screenReaderFocusable,
        showingHint, heading, textEntryKey, granularScroll, canOpenPopup, accessibilityDataSensitive, requestInitialFocus;
    private CharSequence packageName, className, text, hint, error, contentDescription, stateDescription, paneTitle, tooltip, containerTitle;
    private String viewId, uniqueId;
    private int selStart = -1, selEnd = -1, inputType, liveRegion, maxTextLength = -1, granularities, drawingOrder, checkedState;
    private long minDuration;
    private CollectionInfo collectionInfo; private CollectionItemInfo collectionItemInfo; private RangeInfo rangeInfo;
    private TouchDelegateInfo touchDelegateInfo;
    private Bundle extras; private List<String> extraData = Collections.emptyList();

    public AccessibilityNodeInfo() {}
    public AccessibilityNodeInfo(View v) { setSource(v); }
    public AccessibilityNodeInfo(View root, int virtualId) { setSource(root, virtualId); }
    public AccessibilityNodeInfo(AccessibilityNodeInfo o) { copy(o); }
    public static AccessibilityNodeInfo obtain() { return new AccessibilityNodeInfo(); }
    public static AccessibilityNodeInfo obtain(View v) { return new AccessibilityNodeInfo(v); }
    public static AccessibilityNodeInfo obtain(View root, int virtualId) { return new AccessibilityNodeInfo(root, virtualId); }
    public static AccessibilityNodeInfo obtain(AccessibilityNodeInfo o) { return new AccessibilityNodeInfo(o); }
    public void recycle() {}

    private void copy(AccessibilityNodeInfo o) {
        if (o == null) return;
        source = o.source; parent = o.parent; children.addAll(o.children); actions.addAll(o.actions);
        boundsInParent.set(o.boundsInParent); boundsInScreen.set(o.boundsInScreen);
        checkable = o.checkable; checked = o.checked; focusable = o.focusable; focused = o.focused; visible = o.visible; selected = o.selected;
        clickable = o.clickable; longClickable = o.longClickable; enabled = o.enabled; password = o.password; scrollable = o.scrollable;
        editable = o.editable; heading = o.heading; packageName = o.packageName; className = o.className; text = o.text; hint = o.hint;
        error = o.error; contentDescription = o.contentDescription; stateDescription = o.stateDescription; paneTitle = o.paneTitle;
        viewId = o.viewId; collectionInfo = o.collectionInfo; collectionItemInfo = o.collectionItemInfo; rangeInfo = o.rangeInfo;
        if (o.extras != null) extras = new Bundle(o.extras);
    }

    public void setSource(View v) { source = v; }
    public void setSource(View root, int virtualId) { source = root; }
    public View lab$source() { return source; }
    public int getWindowId() { return -1; }
    public boolean refresh() { return source != null; }
    public boolean refreshWithExtraData(String key, Bundle args) { return refresh(); }

    public int getChildCount() { return children.size(); }
    public AccessibilityNodeInfo getChild(int i) { return i < 0 || i >= children.size() ? null : obtain(children.get(i)); }
    public AccessibilityNodeInfo getChild(int i, int prefetch) { return getChild(i); }
    public void addChild(View v) { if (v != null) children.add(v); }
    public void addChild(View root, int virtualId) { addChild(root); }
    public boolean removeChild(View v) { return children.remove(v); }
    public boolean removeChild(View root, int virtualId) { return removeChild(root); }
    public AccessibilityNodeInfo getParent() { return parent == null ? null : obtain(parent); }
    public AccessibilityNodeInfo getParent(int prefetch) { return getParent(); }
    public void setParent(View v) { parent = v; }
    public void setParent(View root, int virtualId) { parent = root; }

    public List<AccessibilityAction> getActionList() { return Collections.unmodifiableList(actions); }
    public int getActions() { int m = 0; for (AccessibilityAction a : actions) if (a.getId() > 0 && a.getId() <= ACTION_SET_TEXT && Integer.bitCount(a.getId()) == 1) m |= a.getId(); return m; }
    public void addAction(AccessibilityAction a) { if (a == null) return; removeAction(a); actions.add(a); }
    public void addAction(int mask) { for (int bit = 1; bit != 0 && bit <= ACTION_SET_TEXT; bit <<= 1) if ((mask & bit) != 0) addAction(AccessibilityAction.of(bit)); }
    public void removeAction(int mask) { for (int bit = 1; bit != 0 && bit <= ACTION_SET_TEXT; bit <<= 1) if ((mask & bit) != 0) removeAction(AccessibilityAction.of(bit)); }
    public boolean removeAction(AccessibilityAction a) { if (a == null) return false; for (int i = 0; i < actions.size(); i++) if (actions.get(i).getId() == a.getId()) { actions.remove(i); return true; } return false; }
    public boolean performAction(int action) { return performAction(action, null); }
    public boolean performAction(int action, Bundle args) { return source != null && source.performAccessibilityAction(action, args); }
    public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String t) { return new ArrayList<AccessibilityNodeInfo>(); }
    public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId(String id) { return new ArrayList<AccessibilityNodeInfo>(); }
    public AccessibilityNodeInfo findFocus(int focus) { return null; }
    public AccessibilityNodeInfo focusSearch(int direction) { return null; }

    public void getBoundsInParent(Rect r) { r.set(boundsInParent); } public void setBoundsInParent(Rect r) { boundsInParent.set(r); }
    public void getBoundsInScreen(Rect r) { r.set(boundsInScreen); } public void setBoundsInScreen(Rect r) { boundsInScreen.set(r); }
    public void getBoundsInWindow(Rect r) { r.set(boundsInWindow); } public void setBoundsInWindow(Rect r) { boundsInWindow.set(r); }

    public boolean isCheckable() { return checkable; } public void setCheckable(boolean b) { checkable = b; }
    public boolean isChecked() { return checked; } public void setChecked(boolean b) { checked = b; checkedState = b ? 1 : 0; }
    public int getChecked() { return checkedState; } public void setChecked(int s) { checkedState = s; checked = s == CHECKED_STATE_TRUE; }
    public boolean isFocusable() { return focusable; } public void setFocusable(boolean b) { focusable = b; }
    public boolean isFocused() { return focused; } public void setFocused(boolean b) { focused = b; }
    public boolean isVisibleToUser() { return visible; } public void setVisibleToUser(boolean b) { visible = b; }
    public boolean isAccessibilityFocused() { return a11yFocused; } public void setAccessibilityFocused(boolean b) { a11yFocused = b; }
    public boolean isSelected() { return selected; } public void setSelected(boolean b) { selected = b; }
    public boolean isClickable() { return clickable; } public void setClickable(boolean b) { clickable = b; }
    public boolean isLongClickable() { return longClickable; } public void setLongClickable(boolean b) { longClickable = b; }
    public boolean isEnabled() { return enabled; } public void setEnabled(boolean b) { enabled = b; }
    public boolean isPassword() { return password; } public void setPassword(boolean b) { password = b; }
    public boolean isScrollable() { return scrollable; } public void setScrollable(boolean b) { scrollable = b; }
    public boolean isEditable() { return editable; } public void setEditable(boolean b) { editable = b; }
    public boolean isImportantForAccessibility() { return important; } public void setImportantForAccessibility(boolean b) { important = b; }
    public boolean isContentInvalid() { return contentInvalid; } public void setContentInvalid(boolean b) { contentInvalid = b; }
    public boolean isContextClickable() { return contextClickable; } public void setContextClickable(boolean b) { contextClickable = b; }
    public boolean isDismissable() { return dismissable; } public void setDismissable(boolean b) { dismissable = b; }
    public boolean isMultiLine() { return multiLine; } public void setMultiLine(boolean b) { multiLine = b; }
    public boolean isScreenReaderFocusable() { return screenReaderFocusable; } public void setScreenReaderFocusable(boolean b) { screenReaderFocusable = b; }
    public boolean isShowingHintText() { return showingHint; } public void setShowingHintText(boolean b) { showingHint = b; }
    public boolean isHeading() { return heading; } public void setHeading(boolean b) { heading = b; }
    public boolean isTextEntryKey() { return textEntryKey; } public void setTextEntryKey(boolean b) { textEntryKey = b; }
    public boolean isTextSelectable() { return false; } public void setTextSelectable(boolean b) {}
    public boolean isGranularScrollingSupported() { return granularScroll; } public void setGranularScrollingSupported(boolean b) { granularScroll = b; }
    public boolean canOpenPopup() { return canOpenPopup; } public void setCanOpenPopup(boolean b) { canOpenPopup = b; }
    public boolean isAccessibilityDataSensitive() { return accessibilityDataSensitive; } public void setAccessibilityDataSensitive(boolean b) { accessibilityDataSensitive = b; }
    public boolean hasRequestInitialAccessibilityFocus() { return requestInitialFocus; } public void setRequestInitialAccessibilityFocus(boolean b) { requestInitialFocus = b; }
    public boolean isFieldRequired() { return false; } public void setFieldRequired(boolean b) {}

    public CharSequence getPackageName() { return packageName; } public void setPackageName(CharSequence s) { packageName = s; }
    public CharSequence getClassName() { return className; } public void setClassName(CharSequence s) { className = s; }
    public CharSequence getText() { return text; } public void setText(CharSequence s) { text = s; }
    public CharSequence getHintText() { return hint; } public void setHintText(CharSequence s) { hint = s; }
    public CharSequence getError() { return error; } public void setError(CharSequence s) { error = s; }
    public CharSequence getContentDescription() { return contentDescription; } public void setContentDescription(CharSequence s) { contentDescription = s; }
    public CharSequence getStateDescription() { return stateDescription; } public void setStateDescription(CharSequence s) { stateDescription = s; }
    public CharSequence getPaneTitle() { return paneTitle; } public void setPaneTitle(CharSequence s) { paneTitle = s; }
    public CharSequence getTooltipText() { return tooltip; } public void setTooltipText(CharSequence s) { tooltip = s; }
    public CharSequence getContainerTitle() { return containerTitle; } public void setContainerTitle(CharSequence s) { containerTitle = s; }
    public String getViewIdResourceName() { return viewId; } public void setViewIdResourceName(String s) { viewId = s; }
    public String getUniqueId() { return uniqueId; } public void setUniqueId(String s) { uniqueId = s; }
    public int getTextSelectionStart() { return selStart; } public int getTextSelectionEnd() { return selEnd; }
    public void setTextSelection(int s, int e) { selStart = s; selEnd = e; }
    public int getInputType() { return inputType; } public void setInputType(int t) { inputType = t; }
    public int getLiveRegion() { return liveRegion; } public void setLiveRegion(int r) { liveRegion = r; }
    public int getMaxTextLength() { return maxTextLength; } public void setMaxTextLength(int n) { maxTextLength = n; }
    public int getMovementGranularities() { return granularities; } public void setMovementGranularities(int g) { granularities = g; }
    public int getDrawingOrder() { return drawingOrder; } public void setDrawingOrder(int n) { drawingOrder = n; }
    public long getMinDurationBetweenContentChanges() { return minDuration; }
    public CollectionInfo getCollectionInfo() { return collectionInfo; } public void setCollectionInfo(CollectionInfo c) { collectionInfo = c; }
    public CollectionItemInfo getCollectionItemInfo() { return collectionItemInfo; } public void setCollectionItemInfo(CollectionItemInfo c) { collectionItemInfo = c; }
    public RangeInfo getRangeInfo() { return rangeInfo; } public void setRangeInfo(RangeInfo r) { rangeInfo = r; }
    public TouchDelegateInfo getTouchDelegateInfo() { return touchDelegateInfo; } public void setTouchDelegateInfo(TouchDelegateInfo t) { touchDelegateInfo = t; }
    public Bundle getExtras() { if (extras == null) extras = new Bundle(); return extras; }
    public List<String> getAvailableExtraData() { return extraData; } public void setAvailableExtraData(List<String> l) { extraData = l == null ? Collections.<String>emptyList() : l; }
    public AccessibilityNodeInfo getLabelFor() { return labelFor == null ? null : obtain(labelFor); } public void setLabelFor(View v) { labelFor = v; } public void setLabelFor(View root, int id) { labelFor = root; }
    public AccessibilityNodeInfo getLabeledBy() { return labeledBy == null ? null : obtain(labeledBy); } public void setLabeledBy(View v) { labeledBy = v; } public void setLabeledBy(View root, int id) { labeledBy = root; }
    public AccessibilityNodeInfo getTraversalBefore() { return before == null ? null : obtain(before); } public void setTraversalBefore(View v) { before = v; } public void setTraversalBefore(View root, int id) { before = root; }
    public AccessibilityNodeInfo getTraversalAfter() { return after == null ? null : obtain(after); } public void setTraversalAfter(View v) { after = v; } public void setTraversalAfter(View root, int id) { after = root; }
    public android.view.accessibility.AccessibilityWindowInfo getWindow() { return null; }
    public ExtraRenderingInfo getExtraRenderingInfo() { return null; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int flags) {}
    public String toString() { return "AccessibilityNodeInfo{" + className + " " + text + "}"; }
    public boolean equals(Object o) { return o instanceof AccessibilityNodeInfo && ((AccessibilityNodeInfo) o).source == source && source != null || o == this; }
    public int hashCode() { return source == null ? super.hashCode() : source.hashCode(); }

    public static final class AccessibilityAction implements android.os.Parcelable {
        private static final java.util.Map<Integer, AccessibilityAction> sStd = new java.util.HashMap<Integer, AccessibilityAction>();
        private static AccessibilityAction std(int id) { AccessibilityAction a = new AccessibilityAction(id, null); sStd.put(id, a); return a; }
        static AccessibilityAction of(int id) { AccessibilityAction a = sStd.get(id); return a != null ? a : new AccessibilityAction(id, null); }
        public static final AccessibilityAction ACTION_FOCUS = std(1), ACTION_CLEAR_FOCUS = std(2), ACTION_SELECT = std(4),
            ACTION_CLEAR_SELECTION = std(8), ACTION_CLICK = std(16), ACTION_LONG_CLICK = std(32), ACTION_ACCESSIBILITY_FOCUS = std(64),
            ACTION_CLEAR_ACCESSIBILITY_FOCUS = std(128), ACTION_NEXT_AT_MOVEMENT_GRANULARITY = std(256),
            ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = std(512), ACTION_NEXT_HTML_ELEMENT = std(1024), ACTION_PREVIOUS_HTML_ELEMENT = std(2048),
            ACTION_SCROLL_FORWARD = std(4096), ACTION_SCROLL_BACKWARD = std(8192), ACTION_COPY = std(16384), ACTION_PASTE = std(32768),
            ACTION_CUT = std(65536), ACTION_SET_SELECTION = std(131072), ACTION_EXPAND = std(262144), ACTION_COLLAPSE = std(524288),
            ACTION_DISMISS = std(1048576), ACTION_SET_TEXT = std(2097152),
            ACTION_SHOW_ON_SCREEN = std(0x01020036), ACTION_SCROLL_TO_POSITION = std(0x01020037), ACTION_SCROLL_UP = std(0x01020038),
            ACTION_SCROLL_LEFT = std(0x01020039), ACTION_SCROLL_DOWN = std(0x0102003a), ACTION_SCROLL_RIGHT = std(0x0102003b),
            ACTION_CONTEXT_CLICK = std(0x0102003c), ACTION_SET_PROGRESS = std(0x0102003d), ACTION_MOVE_WINDOW = std(0x01020042),
            ACTION_SHOW_TOOLTIP = std(0x01020044), ACTION_HIDE_TOOLTIP = std(0x01020045), ACTION_PAGE_UP = std(0x01020046),
            ACTION_PAGE_DOWN = std(0x01020047), ACTION_PAGE_LEFT = std(0x01020048), ACTION_PAGE_RIGHT = std(0x01020049),
            ACTION_PRESS_AND_HOLD = std(0x0102004a), ACTION_IME_ENTER = std(0x01020054), ACTION_DRAG_START = std(0x01020056),
            ACTION_DRAG_DROP = std(0x01020057), ACTION_DRAG_CANCEL = std(0x01020058), ACTION_SHOW_TEXT_SUGGESTIONS = std(0x01020059),
            ACTION_SCROLL_IN_DIRECTION = std(0x0102005e), ACTION_SET_EXTENDED_SELECTION = std(0x0102005f);
        private final int id; private final CharSequence label;
        public AccessibilityAction(int id, CharSequence label) { this.id = id; this.label = label; }
        public int getId() { return id; }
        public CharSequence getLabel() { return label; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int flags) {}
        public boolean equals(Object o) { return o instanceof AccessibilityAction && ((AccessibilityAction) o).id == id; }
        public int hashCode() { return id; }
        public String toString() { return "AccessibilityAction: " + id + " - " + label; }
    }

    public static final class CollectionInfo {
        public static final int SELECTION_MODE_NONE = 0, SELECTION_MODE_SINGLE = 1, SELECTION_MODE_MULTIPLE = 2;
        public static final int UNDEFINED = -1;
        private final int rows, cols, mode, importantCount; private final boolean hierarchical;
        public CollectionInfo(int rows, int cols, boolean hierarchical) { this(rows, cols, hierarchical, 0); }
        public CollectionInfo(int rows, int cols, boolean hierarchical, int mode) { this.rows = rows; this.cols = cols; this.hierarchical = hierarchical; this.mode = mode; this.importantCount = UNDEFINED; }
        public static CollectionInfo obtain(int rows, int cols, boolean hierarchical) { return new CollectionInfo(rows, cols, hierarchical); }
        public static CollectionInfo obtain(int rows, int cols, boolean hierarchical, int mode) { return new CollectionInfo(rows, cols, hierarchical, mode); }
        public int getRowCount() { return rows; } public int getColumnCount() { return cols; }
        public boolean isHierarchical() { return hierarchical; } public int getSelectionMode() { return mode; }
        public int getItemCount() { return UNDEFINED; } public int getImportantForAccessibilityItemCount() { return importantCount; }
        public static final class Builder {
            private int rows, cols, mode; private boolean hierarchical;
            public Builder() {}
            public Builder setRowCount(int n) { rows = n; return this; } public Builder setColumnCount(int n) { cols = n; return this; }
            public Builder setHierarchical(boolean b) { hierarchical = b; return this; } public Builder setSelectionMode(int m) { mode = m; return this; }
            public Builder setItemCount(int n) { return this; } public Builder setImportantForAccessibilityItemCount(int n) { return this; }
            public CollectionInfo build() { return new CollectionInfo(rows, cols, hierarchical, mode); }
        }
    }

    public static final class CollectionItemInfo {
        private final int row, rowSpan, col, colSpan; private final boolean heading, selected; private final String rowTitle, colTitle;
        public CollectionItemInfo(int row, int rowSpan, int col, int colSpan, boolean heading) { this(row, rowSpan, col, colSpan, heading, false); }
        public CollectionItemInfo(int row, int rowSpan, int col, int colSpan, boolean heading, boolean selected) { this(row, rowSpan, col, colSpan, heading, selected, null, null); }
        CollectionItemInfo(int row, int rowSpan, int col, int colSpan, boolean heading, boolean selected, String rowTitle, String colTitle) { this.row = row; this.rowSpan = rowSpan; this.col = col; this.colSpan = colSpan; this.heading = heading; this.selected = selected; this.rowTitle = rowTitle; this.colTitle = colTitle; }
        public static CollectionItemInfo obtain(int row, int rowSpan, int col, int colSpan, boolean heading) { return new CollectionItemInfo(row, rowSpan, col, colSpan, heading); }
        public static CollectionItemInfo obtain(int row, int rowSpan, int col, int colSpan, boolean heading, boolean selected) { return new CollectionItemInfo(row, rowSpan, col, colSpan, heading, selected); }
        public int getRowIndex() { return row; } public int getRowSpan() { return rowSpan; }
        public int getColumnIndex() { return col; } public int getColumnSpan() { return colSpan; }
        public boolean isHeading() { return heading; } public boolean isSelected() { return selected; }
        public String getRowTitle() { return rowTitle; } public String getColumnTitle() { return colTitle; }
        public static final class Builder {
            private int row, rowSpan, col, colSpan; private boolean heading, selected; private String rowTitle, colTitle;
            public Builder() {}
            public Builder setRowIndex(int n) { row = n; return this; } public Builder setRowSpan(int n) { rowSpan = n; return this; }
            public Builder setColumnIndex(int n) { col = n; return this; } public Builder setColumnSpan(int n) { colSpan = n; return this; }
            public Builder setHeading(boolean b) { heading = b; return this; } public Builder setSelected(boolean b) { selected = b; return this; }
            public Builder setRowTitle(String s) { rowTitle = s; return this; } public Builder setColumnTitle(String s) { colTitle = s; return this; }
            public CollectionItemInfo build() { return new CollectionItemInfo(row, rowSpan, col, colSpan, heading, selected, rowTitle, colTitle); }
        }
    }

    public static final class RangeInfo {
        public static final int RANGE_TYPE_INT = 0, RANGE_TYPE_FLOAT = 1, RANGE_TYPE_PERCENT = 2, RANGE_TYPE_INDETERMINATE = 3;
        private final int type; private final float min, max, current;
        public RangeInfo(int type, float min, float max, float current) { this.type = type; this.min = min; this.max = max; this.current = current; }
        public static RangeInfo obtain(int type, float min, float max, float current) { return new RangeInfo(type, min, max, current); }
        public int getType() { return type; } public float getMin() { return min; } public float getMax() { return max; } public float getCurrent() { return current; }
    }

    public static final class TouchDelegateInfo implements android.os.Parcelable {
        private final java.util.Map<android.graphics.Region, View> map;
        public TouchDelegateInfo(java.util.Map<android.graphics.Region, View> map) { this.map = map; }
        public int getRegionCount() { return map == null ? 0 : map.size(); }
        public android.graphics.Region getRegionAt(int i) { int k = 0; if (map != null) for (android.graphics.Region r : map.keySet()) if (k++ == i) return r; return null; }
        public AccessibilityNodeInfo getTargetForRegion(android.graphics.Region r) { View v = map == null ? null : map.get(r); return v == null ? null : obtain(v); }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel p, int flags) {}
    }

    public static final class ExtraRenderingInfo {
        public android.util.Size getLayoutSize() { return null; }
        public float getTextSizeInPx() { return -1; }
        public int getTextSizeUnit() { return -1; }
    }
}
