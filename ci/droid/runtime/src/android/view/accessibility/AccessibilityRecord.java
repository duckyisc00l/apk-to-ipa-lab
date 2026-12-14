package android.view.accessibility;

import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/** Data carried by an accessibility event. Nothing reads these on the iPhone yet; they hold what the app sets. */
public class AccessibilityRecord {
    private boolean checked, enabled = true, password, fullScreen, scrollable;
    private int itemCount = -1, currentItemIndex = -1, fromIndex = -1, toIndex = -1, scrollX, scrollY, maxScrollX, maxScrollY, addedCount = -1, removedCount = -1;
    private CharSequence className, contentDescription, beforeText;
    private Parcelable parcelableData;
    private final List<CharSequence> text = new ArrayList<CharSequence>();
    private View source;

    public AccessibilityRecord() {}
    public AccessibilityRecord(AccessibilityRecord r) { if (r != null) { checked = r.checked; enabled = r.enabled; className = r.className; contentDescription = r.contentDescription; text.addAll(r.text); source = r.source; } }
    public static AccessibilityRecord obtain() { return new AccessibilityRecord(); }
    public static AccessibilityRecord obtain(AccessibilityRecord r) { return new AccessibilityRecord(r); }
    public void recycle() {}

    public void setSource(View v) { source = v; }
    public void setSource(View root, int virtualId) { source = root; }
    public AccessibilityNodeInfo getSource() { return source == null ? null : AccessibilityNodeInfo.obtain(source); }
    public int getWindowId() { return -1; }
    public boolean isChecked() { return checked; } public void setChecked(boolean b) { checked = b; }
    public boolean isEnabled() { return enabled; } public void setEnabled(boolean b) { enabled = b; }
    public boolean isPassword() { return password; } public void setPassword(boolean b) { password = b; }
    public boolean isFullScreen() { return fullScreen; } public void setFullScreen(boolean b) { fullScreen = b; }
    public boolean isScrollable() { return scrollable; } public void setScrollable(boolean b) { scrollable = b; }
    public int getItemCount() { return itemCount; } public void setItemCount(int n) { itemCount = n; }
    public int getCurrentItemIndex() { return currentItemIndex; } public void setCurrentItemIndex(int n) { currentItemIndex = n; }
    public int getFromIndex() { return fromIndex; } public void setFromIndex(int n) { fromIndex = n; }
    public int getToIndex() { return toIndex; } public void setToIndex(int n) { toIndex = n; }
    public int getScrollX() { return scrollX; } public void setScrollX(int n) { scrollX = n; }
    public int getScrollY() { return scrollY; } public void setScrollY(int n) { scrollY = n; }
    public int getMaxScrollX() { return maxScrollX; } public void setMaxScrollX(int n) { maxScrollX = n; }
    public int getMaxScrollY() { return maxScrollY; } public void setMaxScrollY(int n) { maxScrollY = n; }
    public int getScrollDeltaX() { return -1; } public void setScrollDeltaX(int n) {}
    public int getScrollDeltaY() { return -1; } public void setScrollDeltaY(int n) {}
    public int getAddedCount() { return addedCount; } public void setAddedCount(int n) { addedCount = n; }
    public int getRemovedCount() { return removedCount; } public void setRemovedCount(int n) { removedCount = n; }
    public CharSequence getClassName() { return className; } public void setClassName(CharSequence s) { className = s; }
    public List<CharSequence> getText() { return text; }
    public CharSequence getBeforeText() { return beforeText; } public void setBeforeText(CharSequence s) { beforeText = s; }
    public CharSequence getContentDescription() { return contentDescription; } public void setContentDescription(CharSequence s) { contentDescription = s; }
    public Parcelable getParcelableData() { return parcelableData; } public void setParcelableData(Parcelable p) { parcelableData = p; }
}
