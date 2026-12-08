package android.view;

public abstract class ActionMode {
    public static final int TYPE_PRIMARY = 0, TYPE_FLOATING = 1;
    public interface Callback { boolean onCreateActionMode(ActionMode m, Menu menu); boolean onPrepareActionMode(ActionMode m, Menu menu); boolean onActionItemClicked(ActionMode m, MenuItem item); void onDestroyActionMode(ActionMode m); }
    public abstract void setTitle(CharSequence t);
    public abstract void setTitle(int r);
    public abstract void setSubtitle(CharSequence s);
    public abstract void setSubtitle(int r);
    public abstract void setCustomView(View v);
    public abstract void invalidate();
    public abstract void finish();
    public abstract Menu getMenu();
    public abstract CharSequence getTitle();
    public abstract CharSequence getSubtitle();
    public abstract View getCustomView();
    public abstract MenuInflater getMenuInflater();
    public void setTag(Object t) {}
    public Object getTag() { return null; }
}
