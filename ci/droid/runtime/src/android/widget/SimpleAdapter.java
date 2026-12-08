package android.widget;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.Map;

public class SimpleAdapter extends BaseAdapter implements Filterable {
    private final int[] mTo; private final String[] mFrom; private ViewBinder mViewBinder;
    private List<? extends Map<String, ?>> mData; private int mResource, mDropDownResource; private final LayoutInflater mInflater;
    public interface ViewBinder { boolean setViewValue(View view, Object data, String textRepresentation); }
    public SimpleAdapter(Context c, List<? extends Map<String, ?>> data, int resource, String[] from, int[] to) {
        mData = data; mResource = mDropDownResource = resource; mFrom = from; mTo = to; mInflater = LayoutInflater.from(c);
    }
    public int getCount() { return mData.size(); }
    public Object getItem(int position) { return mData.get(position); }
    public long getItemId(int position) { return position; }
    public View getView(int position, View convertView, ViewGroup parent) { return make(position, convertView, parent, mResource); }
    @Override public View getDropDownView(int position, View convertView, ViewGroup parent) { return make(position, convertView, parent, mDropDownResource); }
    public void setDropDownViewResource(int r) { mDropDownResource = r; }
    private View make(int position, View convertView, ViewGroup parent, int res) {
        View v = convertView == null ? mInflater.inflate(res, parent, false) : convertView;
        Map<String, ?> data = mData.get(position);
        if (data != null) for (int i = 0; i < mTo.length; i++) {
            View t = v.findViewById(mTo[i]); if (t == null) continue;
            Object d = data.get(mFrom[i]); String text = d == null ? "" : d.toString();
            if (mViewBinder != null && mViewBinder.setViewValue(t, d, text)) continue;
            if (t instanceof Checkable) { if (d instanceof Boolean) ((Checkable) t).setChecked((Boolean) d); else if (t instanceof TextView) ((TextView) t).setText(text); }
            else if (t instanceof TextView) ((TextView) t).setText(text);
            else if (t instanceof ImageView) { if (d instanceof Integer) ((ImageView) t).setImageResource((Integer) d); else try { ((ImageView) t).setImageResource(Integer.parseInt(text)); } catch (NumberFormatException e) { ((ImageView) t).setImageURI(Uri.parse(text)); } }
        }
        return v;
    }
    public ViewBinder getViewBinder() { return mViewBinder; }
    public void setViewBinder(ViewBinder b) { mViewBinder = b; }
    public void setViewImage(ImageView v, int value) { v.setImageResource(value); }
    public void setViewImage(ImageView v, String value) { try { v.setImageResource(Integer.parseInt(value)); } catch (NumberFormatException e) { v.setImageURI(Uri.parse(value)); } }
    public void setViewText(TextView v, String text) { v.setText(text); }
    public Filter getFilter() { lab.droid.Droid.missing("SimpleAdapter.getFilter"); return null; }
}
