package android.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import lab.droid.Droid;
import lab.droid.LabMenu;

/** Android's own pop-up menu (not AppCompat's): a menu shown in a small card under its anchor view. A tap on an item
 *  calls the item's own click listener, then this menu's listener; an item with a sub-menu opens that in its place. */
public class PopupMenu {
    public interface OnMenuItemClickListener { boolean onMenuItemClick(MenuItem item); }
    public interface OnDismissListener { void onDismiss(PopupMenu menu); }

    private final Context mContext;
    private final View mAnchor;
    private final LabMenu mMenu;
    private int mGravity;
    private OnMenuItemClickListener mClick;
    private OnDismissListener mDismiss;
    private PopupWindow mWindow;
    private boolean mForceIcons;

    public PopupMenu(Context context, View anchor) { this(context, anchor, Gravity.NO_GRAVITY); }
    public PopupMenu(Context context, View anchor, int gravity) { this(context, anchor, gravity, 0, 0); }
    public PopupMenu(Context context, View anchor, int gravity, int popupStyleAttr, int popupStyleRes) {
        mContext = context; mAnchor = anchor; mGravity = gravity; mMenu = new LabMenu(context);
    }

    public Menu getMenu() { return mMenu; }
    public MenuInflater getMenuInflater() { return new MenuInflater(mContext); }
    public void inflate(int menuRes) { getMenuInflater().inflate(menuRes, mMenu); }
    public void setOnMenuItemClickListener(OnMenuItemClickListener l) { mClick = l; }
    public void setOnDismissListener(OnDismissListener l) { mDismiss = l; }
    public void setGravity(int g) { mGravity = g; }
    public int getGravity() { return mGravity; }
    public void setForceShowIcon(boolean force) { mForceIcons = force; }
    public View.OnTouchListener getDragToOpenListener() { return new View.OnTouchListener() { public boolean onTouch(View v, android.view.MotionEvent e) { return false; } }; }

    public void show() { open(mMenu.lab$items()); }
    public void dismiss() { if (mWindow != null) mWindow.dismiss(); }

    private void open(List<MenuItem> items) {
        if (mWindow != null && mWindow.isShowing()) { PopupWindow w = mWindow; mWindow = null; w.setOnDismissListener(null); w.dismiss(); }
        float d = Droid.res.density();
        LinearLayout list = new LinearLayout(mContext); list.setOrientation(LinearLayout.VERTICAL);
        list.setPadding(0, Math.round(8 * d), 0, Math.round(8 * d));
        GradientDrawable bg = new GradientDrawable(); bg.setColor(night() ? 0xFF2B2B2F : 0xFFFFFFFF); bg.setCornerRadius(4 * d);
        list.setBackground(bg);
        int fg = night() ? 0xDEFFFFFF : 0xDE000000;
        int shown = 0;
        for (final MenuItem item : items) {
            if (!item.isVisible()) continue;
            TextView row = new TextView(mContext);
            CharSequence t = item.getTitle();
            row.setText(item.isCheckable() && item.isChecked() ? t + "  ✓" : t);
            row.setTextSize(16); row.setTextColor(item.isEnabled() ? fg : (fg & 0x00FFFFFF) | 0x61000000);
            row.setSingleLine(true); row.setGravity(Gravity.CENTER_VERTICAL);
            row.setMinWidth(Math.round(112 * d));
            row.setPadding(Math.round(16 * d), 0, Math.round(16 * d), 0);
            if (mForceIcons && item.getIcon() != null) { row.setCompoundDrawablesRelativeWithIntrinsicBounds(item.getIcon(), null, null, null); row.setCompoundDrawablePadding(Math.round(12 * d)); }
            row.setEnabled(item.isEnabled());
            row.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { choose(item); } });
            list.addView(row, new LinearLayout.LayoutParams(-1, Math.round(48 * d)));
            shown++;
        }
        if (shown == 0) return;
        ScrollView scroll = new ScrollView(mContext); scroll.addView(list);
        PopupWindow w = new PopupWindow(scroll, -2, -2, true);
        w.setElevation(8 * d); w.setOutsideTouchable(true);
        w.setOnDismissListener(new PopupWindow.OnDismissListener() { public void onDismiss() { if (mDismiss != null) mDismiss.onDismiss(PopupMenu.this); } });
        mWindow = w;
        if (mAnchor != null) w.showAsDropDown(mAnchor, 0, 0, mGravity == Gravity.NO_GRAVITY ? Gravity.TOP | Gravity.START : mGravity);
        else w.showAtLocation(null, Gravity.CENTER, 0, 0);
    }

    private boolean night() { return mContext.getResources().getConfiguration().isNightModeActive(); }

    private void choose(MenuItem item) {
        if (item.hasSubMenu()) { open(((LabMenu) item.getSubMenu()).lab$items()); return; }
        if (item.isCheckable()) item.setChecked(!item.isChecked());
        dismiss();
        boolean done = item instanceof LabMenu.Item && ((LabMenu.Item) item).lab$click();
        if (!done && mClick != null) done = mClick.onMenuItemClick(item);
        if (!done && item.getIntent() != null) { try { mContext.startActivity(item.getIntent()); } catch (RuntimeException e) { Droid.report("menu intent", e); } }
    }
}
