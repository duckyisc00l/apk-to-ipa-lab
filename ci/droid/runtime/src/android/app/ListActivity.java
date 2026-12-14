package android.app;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;

/** An activity that shows one list; the app's own layout is used when it has a ListView with id lab.droid.Framework.ID_LIST. */
public class ListActivity extends Activity {
    protected ListAdapter mAdapter;
    protected ListView mList;
    public void onContentChanged() {
        super.onContentChanged();
        View v = findViewById(lab.droid.Framework.ID_LIST);
        if (v instanceof ListView) bind((ListView) v);
        View empty = findViewById(lab.droid.Framework.ID_EMPTY);
        if (empty != null && mList != null) mList.setEmptyView(empty);
    }
    private void bind(ListView l) {
        mList = l;
        l.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) { onListItemClick(mList, v, position, id); }
        });
        if (mAdapter != null) l.setAdapter(mAdapter);
    }
    private void ensureList() {
        if (mList != null) return;
        ListView l = new ListView(this); l.setId(lab.droid.Framework.ID_LIST);
        setContentView(l);
        if (mList == null) bind(l);
    }
    protected void onListItemClick(ListView l, View v, int position, long id) {}
    protected void onRestoreInstanceState(Bundle state) { ensureList(); super.onRestoreInstanceState(state); }
    public void setListAdapter(ListAdapter adapter) { synchronized (this) { ensureList(); mAdapter = adapter; mList.setAdapter(adapter); } }
    public void setSelection(int position) { ensureList(); mList.setSelection(position); }
    public int getSelectedItemPosition() { ensureList(); return mList.getSelectedItemPosition(); }
    public long getSelectedItemId() { ensureList(); return mList.getSelectedItemId(); }
    public ListView getListView() { ensureList(); return mList; }
    public ListAdapter getListAdapter() { return mAdapter; }
}
