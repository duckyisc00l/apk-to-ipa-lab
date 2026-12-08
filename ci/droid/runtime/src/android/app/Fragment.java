package android.app;

import android.content.*;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.*;

/** android.app.Fragment (the old framework fragments). AndroidX fragments are the app's own code and run on top of View/Activity. */
public class Fragment implements ComponentCallbacks2, View.OnCreateContextMenuListener {
    Activity mActivity; View mView; Bundle mArguments; String mTag; int mContainerId; boolean mAdded, mHidden, mRemoving, mResumed;
    public Fragment() {}
    public static Fragment instantiate(Context c, String name) { return instantiate(c, name, null); }
    public static Fragment instantiate(Context c, String name, Bundle args) { try { Fragment f = (Fragment) Class.forName(name).newInstance(); f.setArguments(args); return f; } catch (Exception e) { throw new RuntimeException(e); } }
    public final Activity getActivity() { return mActivity; }
    public Context getContext() { return mActivity; }
    public final Resources getResources() { return mActivity.getResources(); }
    public final String getString(int id) { return mActivity.getString(id); }
    public final String getString(int id, Object... a) { return mActivity.getString(id, a); }
    public final CharSequence getText(int id) { return mActivity.getText(id); }
    public final FragmentManager getFragmentManager() { return mActivity == null ? null : mActivity.getFragmentManager(); }
    public final FragmentManager getChildFragmentManager() { return getFragmentManager(); }
    public final Fragment getParentFragment() { return null; }
    public void setArguments(Bundle b) { mArguments = b; }
    public final Bundle getArguments() { return mArguments; }
    public final String getTag() { return mTag; }
    public final int getId() { return mContainerId; }
    public View getView() { return mView; }
    public final boolean isAdded() { return mAdded; }
    public final boolean isVisible() { return mAdded && !mHidden && mView != null; }
    public final boolean isHidden() { return mHidden; }
    public final boolean isRemoving() { return mRemoving; }
    public final boolean isResumed() { return mResumed; }
    public final boolean isDetached() { return !mAdded; }
    public final boolean isInLayout() { return false; }
    public void setRetainInstance(boolean r) {}
    public void setHasOptionsMenu(boolean h) { if (mActivity != null) mActivity.invalidateOptionsMenu(); }
    public void setMenuVisibility(boolean v) {}
    public void setUserVisibleHint(boolean v) {}
    public void setTargetFragment(Fragment f, int req) {}
    public void startActivity(Intent i) { mActivity.startActivity(i); }
    public void startActivityForResult(Intent i, int req) { mActivity.startActivityForResult(i, req); }
    public final void requestPermissions(String[] p, int req) { mActivity.requestPermissions(p, req); }
    public LayoutInflater getLayoutInflater() { return mActivity.getLayoutInflater(); }
    public void onAttach(Context c) {}
    @Deprecated public void onAttach(Activity a) {}
    public void onCreate(Bundle b) {}
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle b) { return null; }
    public void onViewCreated(View view, Bundle b) {}
    public void onActivityCreated(Bundle b) {}
    public void onViewStateRestored(Bundle b) {}
    public void onStart() {}
    public void onResume() {}
    public void onPause() {}
    public void onStop() {}
    public void onDestroyView() {}
    public void onDestroy() {}
    public void onDetach() {}
    public void onSaveInstanceState(Bundle b) {}
    public void onHiddenChanged(boolean h) {}
    public void onActivityResult(int req, int res, Intent data) {}
    public void onRequestPermissionsResult(int req, String[] p, int[] g) {}
    public void onCreateOptionsMenu(Menu m, MenuInflater i) {}
    public boolean onOptionsItemSelected(MenuItem i) { return false; }
    public void onPrepareOptionsMenu(Menu m) {}
    public void onCreateContextMenu(ContextMenu m, View v, ContextMenu.ContextMenuInfo i) {}
    public boolean onContextItemSelected(MenuItem i) { return false; }
    public void onConfigurationChanged(android.content.res.Configuration c) {}
    public void onLowMemory() {}
    public void onTrimMemory(int l) {}
    public void registerForContextMenu(View v) {}
    public static class SavedState implements android.os.Parcelable { public int describeContents() { return 0; } public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); } }
    public static class InstantiationException extends RuntimeException { public InstantiationException(String m, Exception e) { super(m, e); } }
}
