package android.content;

import lab.droid.Droid;

/** The iPhone pasteboard through the backend (stored in memory on the headless backend). */
public class ClipboardManager extends android.text.ClipboardManager {
    public interface OnPrimaryClipChangedListener { void onPrimaryClipChanged(); }
    private static ClipData sClip;
    public void setPrimaryClip(ClipData clip) { sClip = clip; CharSequence t = clip == null || clip.getItemCount() == 0 ? null : clip.getItemAt(0).coerceToText(null); lab.droid.Clipboard.set(t == null ? "" : t.toString()); }
    public ClipData getPrimaryClip() { String s = lab.droid.Clipboard.get(); return s == null ? sClip : ClipData.newPlainText("", s); }
    public ClipDescription getPrimaryClipDescription() { ClipData c = getPrimaryClip(); return c == null ? null : c.getDescription(); }
    public boolean hasPrimaryClip() { return getPrimaryClip() != null; }
    public void clearPrimaryClip() { sClip = null; lab.droid.Clipboard.set(""); }
    public void addPrimaryClipChangedListener(OnPrimaryClipChangedListener l) {}
    public void removePrimaryClipChangedListener(OnPrimaryClipChangedListener l) {}
    @Override public CharSequence getText() { ClipData c = getPrimaryClip(); return c == null ? null : c.getItemAt(0).getText(); }
    @Override public void setText(CharSequence t) { setPrimaryClip(ClipData.newPlainText("", t)); }
    @Override public boolean hasText() { return getText() != null; }
}
