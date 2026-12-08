package android.widget;

import android.content.Context;
import android.view.*;
import java.util.*;

public class ArrayAdapter<T> extends BaseAdapter implements Filterable {
    private final Context mContext;
    private final LayoutInflater mInflater;
    private int mResource, mDropDownResource, mFieldId;
    private List<T> mObjects;
    private boolean mNotifyOnChange = true;
    private final Object mLock = new Object();

    public ArrayAdapter(Context c, int resource) { this(c, resource, 0, new ArrayList<T>()); }
    public ArrayAdapter(Context c, int resource, int textViewResourceId) { this(c, resource, textViewResourceId, new ArrayList<T>()); }
    public ArrayAdapter(Context c, int resource, T[] objects) { this(c, resource, 0, new ArrayList<T>(Arrays.asList(objects))); }
    public ArrayAdapter(Context c, int resource, int textViewResourceId, T[] objects) { this(c, resource, textViewResourceId, new ArrayList<T>(Arrays.asList(objects))); }
    public ArrayAdapter(Context c, int resource, List<T> objects) { this(c, resource, 0, objects); }
    public ArrayAdapter(Context c, int resource, int textViewResourceId, List<T> objects) {
        mContext = c; mInflater = LayoutInflater.from(c); mResource = mDropDownResource = resource; mFieldId = textViewResourceId; mObjects = objects;
    }
    public static ArrayAdapter<CharSequence> createFromResource(Context c, int textArrayResId, int textViewResId) {
        CharSequence[] strings = c.getResources().getTextArray(textArrayResId);
        return new ArrayAdapter<CharSequence>(c, textViewResId, 0, new ArrayList<CharSequence>(Arrays.asList(strings)));
    }
    public void add(T o) { synchronized (mLock) { mObjects.add(o); } if (mNotifyOnChange) notifyDataSetChanged(); }
    public void addAll(Collection<? extends T> c) { synchronized (mLock) { mObjects.addAll(c); } if (mNotifyOnChange) notifyDataSetChanged(); }
    public void addAll(T... items) { synchronized (mLock) { Collections.addAll(mObjects, items); } if (mNotifyOnChange) notifyDataSetChanged(); }
    public void insert(T o, int index) { synchronized (mLock) { mObjects.add(index, o); } if (mNotifyOnChange) notifyDataSetChanged(); }
    public void remove(T o) { synchronized (mLock) { mObjects.remove(o); } if (mNotifyOnChange) notifyDataSetChanged(); }
    public void clear() { synchronized (mLock) { mObjects.clear(); } if (mNotifyOnChange) notifyDataSetChanged(); }
    public void sort(Comparator<? super T> cmp) { synchronized (mLock) { Collections.sort(mObjects, cmp); } if (mNotifyOnChange) notifyDataSetChanged(); }
    @Override public void notifyDataSetChanged() { super.notifyDataSetChanged(); mNotifyOnChange = true; }
    public void setNotifyOnChange(boolean n) { mNotifyOnChange = n; }
    public Context getContext() { return mContext; }
    public int getCount() { return mObjects.size(); }
    public T getItem(int position) { return mObjects.get(position); }
    public int getPosition(T item) { return mObjects.indexOf(item); }
    public long getItemId(int position) { return position; }
    public View getView(int position, View convertView, ViewGroup parent) { return make(position, convertView, parent, mResource); }
    public void setDropDownViewResource(int resource) { mDropDownResource = resource; }
    public View getDropDownView(int position, View convertView, ViewGroup parent) { return make(position, convertView, parent, mDropDownResource); }
    private View make(int position, View convertView, ViewGroup parent, int resource) {
        View view = convertView != null ? convertView : mInflater.inflate(resource, parent, false);
        TextView text;
        try {
            text = mFieldId == 0 ? (TextView) view : (TextView) view.findViewById(mFieldId);
            if (text == null) throw new RuntimeException("Failed to find view with ID " + mFieldId + " in item layout");
        } catch (ClassCastException e) { throw new IllegalStateException("ArrayAdapter requires the resource ID to be a TextView", e); }
        T item = getItem(position);
        text.setText(item instanceof CharSequence ? (CharSequence) item : String.valueOf(item));
        return view;
    }
    public Filter getFilter() { return new Filter() {
        protected FilterResults performFiltering(CharSequence c) { FilterResults r = new FilterResults(); r.values = mObjects; r.count = mObjects.size(); return r; }
        protected void publishResults(CharSequence c, FilterResults r) { notifyDataSetChanged(); }
    }; }
}
