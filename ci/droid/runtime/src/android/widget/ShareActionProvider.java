package android.widget;

import android.content.Context;
import android.content.Intent;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/** A menu item that shares: on iPhone the share sheet already lists the apps, so tapping the item opens it with the share intent. */
public class ShareActionProvider extends ActionProvider {
    public interface OnShareTargetSelectedListener { boolean onShareTargetSelected(ShareActionProvider source, Intent intent); }
    public static final String DEFAULT_SHARE_HISTORY_FILE_NAME = "share_history.xml";
    private final Context mContext;
    private Intent mIntent;
    private OnShareTargetSelectedListener mListener;
    public ShareActionProvider(Context c) { super(c); mContext = c; }
    public void setOnShareTargetSelectedListener(OnShareTargetSelectedListener l) { mListener = l; }
    public void setShareHistoryFileName(String name) {}
    public void setShareIntent(Intent i) { mIntent = i; }
    @Override public View onCreateActionView() { return null; }
    @Override public boolean hasSubMenu() { return false; }
    @Override public void onPrepareSubMenu(SubMenu s) {}
    @Override public boolean onPerformDefaultAction() {
        if (mIntent == null) return false;
        if (mListener != null) mListener.onShareTargetSelected(this, mIntent);
        try { mContext.startActivity(Intent.createChooser(mIntent, null)); } catch (RuntimeException e) { lab.droid.Droid.missing("ShareActionProvider share (" + e + ")"); }
        return true;
    }
}
