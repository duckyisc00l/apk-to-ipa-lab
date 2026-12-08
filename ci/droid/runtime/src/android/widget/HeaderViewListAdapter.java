package android.widget;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/** A list adapter with header and footer views around another adapter's items (what ListView.addHeaderView uses). */
public class HeaderViewListAdapter implements WrapperListAdapter, Filterable {
    private final ListAdapter mAdapter;
    ArrayList<ListView.FixedViewInfo> mHeaderViewInfos, mFooterViewInfos;
    public HeaderViewListAdapter(ArrayList<ListView.FixedViewInfo> headers, ArrayList<ListView.FixedViewInfo> footers, ListAdapter adapter) {
        mAdapter = adapter; mHeaderViewInfos = headers == null ? new ArrayList<ListView.FixedViewInfo>() : headers; mFooterViewInfos = footers == null ? new ArrayList<ListView.FixedViewInfo>() : footers;
    }
    public int getHeadersCount() { return mHeaderViewInfos.size(); }
    public int getFootersCount() { return mFooterViewInfos.size(); }
    public boolean isEmpty() { return mAdapter == null || mAdapter.isEmpty(); }
    public boolean removeHeader(View v) { for (int i = 0; i < mHeaderViewInfos.size(); i++) if (mHeaderViewInfos.get(i).view == v) { mHeaderViewInfos.remove(i); return true; } return false; }
    public boolean removeFooter(View v) { for (int i = 0; i < mFooterViewInfos.size(); i++) if (mFooterViewInfos.get(i).view == v) { mFooterViewInfos.remove(i); return true; } return false; }
    private int inner() { return mAdapter == null ? 0 : mAdapter.getCount(); }
    public int getCount() { return getHeadersCount() + getFootersCount() + inner(); }
    public boolean areAllItemsEnabled() { return mAdapter == null || mAdapter.areAllItemsEnabled(); }
    public boolean isEnabled(int p) {
        int h = getHeadersCount(); if (p < h) return mHeaderViewInfos.get(p).isSelectable;
        int a = p - h; if (a < inner()) return mAdapter.isEnabled(a);
        return mFooterViewInfos.get(a - inner()).isSelectable;
    }
    public Object getItem(int p) {
        int h = getHeadersCount(); if (p < h) return mHeaderViewInfos.get(p).data;
        int a = p - h; if (a < inner()) return mAdapter.getItem(a);
        return mFooterViewInfos.get(a - inner()).data;
    }
    public long getItemId(int p) { int a = p - getHeadersCount(); return mAdapter != null && a >= 0 && a < inner() ? mAdapter.getItemId(a) : -1; }
    public boolean hasStableIds() { return mAdapter != null && mAdapter.hasStableIds(); }
    public View getView(int p, View convert, ViewGroup parent) {
        int h = getHeadersCount(); if (p < h) return mHeaderViewInfos.get(p).view;
        int a = p - h; if (a < inner()) return mAdapter.getView(a, convert, parent);
        return mFooterViewInfos.get(a - inner()).view;
    }
    public int getItemViewType(int p) { int a = p - getHeadersCount(); return mAdapter != null && a >= 0 && a < inner() ? mAdapter.getItemViewType(a) : AdapterView.ITEM_VIEW_TYPE_HEADER_OR_FOOTER; }
    public int getViewTypeCount() { return mAdapter == null ? 1 : mAdapter.getViewTypeCount(); }
    public void registerDataSetObserver(DataSetObserver o) { if (mAdapter != null) mAdapter.registerDataSetObserver(o); }
    public void unregisterDataSetObserver(DataSetObserver o) { if (mAdapter != null) mAdapter.unregisterDataSetObserver(o); }
    public Filter getFilter() { return mAdapter instanceof Filterable ? ((Filterable) mAdapter).getFilter() : null; }
    public ListAdapter getWrappedAdapter() { return mAdapter; }
}
