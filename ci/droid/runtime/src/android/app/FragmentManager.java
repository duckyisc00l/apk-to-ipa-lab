package android.app;

import android.os.Bundle;
import android.view.*;
import java.util.*;
import lab.droid.Droid;

public class FragmentManager {
    public interface OnBackStackChangedListener { void onBackStackChanged(); }
    /** the framework Fragment's lifecycle callbacks (androidx has its own); kept for the app, which on Android mostly
     *  uses them for logging and leak checks */
    public abstract static class FragmentLifecycleCallbacks {
        public void onFragmentPreAttached(FragmentManager fm, Fragment f, android.content.Context c) {}
        public void onFragmentAttached(FragmentManager fm, Fragment f, android.content.Context c) {}
        public void onFragmentPreCreated(FragmentManager fm, Fragment f, android.os.Bundle b) {}
        public void onFragmentCreated(FragmentManager fm, Fragment f, android.os.Bundle b) {}
        public void onFragmentActivityCreated(FragmentManager fm, Fragment f, android.os.Bundle b) {}
        public void onFragmentViewCreated(FragmentManager fm, Fragment f, android.view.View v, android.os.Bundle b) {}
        public void onFragmentStarted(FragmentManager fm, Fragment f) {}
        public void onFragmentResumed(FragmentManager fm, Fragment f) {}
        public void onFragmentPaused(FragmentManager fm, Fragment f) {}
        public void onFragmentStopped(FragmentManager fm, Fragment f) {}
        public void onFragmentSaveInstanceState(FragmentManager fm, Fragment f, android.os.Bundle b) {}
        public void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {}
        public void onFragmentDestroyed(FragmentManager fm, Fragment f) {}
        public void onFragmentDetached(FragmentManager fm, Fragment f) {}
    }
    private final java.util.List<FragmentLifecycleCallbacks> mLifecycleCallbacks = new java.util.concurrent.CopyOnWriteArrayList<FragmentLifecycleCallbacks>();
    public void registerFragmentLifecycleCallbacks(FragmentLifecycleCallbacks cb, boolean recursive) { mLifecycleCallbacks.add(cb); }
    public void unregisterFragmentLifecycleCallbacks(FragmentLifecycleCallbacks cb) { mLifecycleCallbacks.remove(cb); }
    public interface BackStackEntry { int getId(); String getName(); }
    final Activity mActivity;
    final List<Fragment> mAdded = new ArrayList<Fragment>();
    final List<List<Fragment>> mBack = new ArrayList<List<Fragment>>();
    final List<OnBackStackChangedListener> mListeners = new ArrayList<OnBackStackChangedListener>();
    FragmentManager(Activity a) { mActivity = a; }
    public FragmentTransaction beginTransaction() { return new FragmentTransaction(this); }
    final List<FragmentTransaction> mPending = new ArrayList<FragmentTransaction>();
    /** runs the committed transactions now, in order (apps set up the new fragment's views right after). A fragment
     *  here goes straight to resumed, so while the activity is still starting (androidx's ReportFragment is added from
     *  onCreate) they wait for the posted run, after the activity's own onResume, as before. */
    public boolean executePendingTransactions() {
        if (!mActivity.lab$resumed()) return false;
        boolean any = false;
        while (!mPending.isEmpty()) { mPending.remove(0).run1(); any = true; }
        return any;
    }
    public Fragment findFragmentById(int id) { for (int i = mAdded.size() - 1; i >= 0; i--) if (mAdded.get(i).mContainerId == id) return mAdded.get(i); return null; }
    /** also finds a fragment whose add is still waiting for the activity to start (on Android executePendingTransactions
     *  would have added it already: androidx's ProcessLifecycleOwner looks up its ReportFragment straight after, Unreal) */
    public Fragment findFragmentByTag(String tag) {
        if (tag == null) return null;
        for (Fragment f : mAdded) if (tag.equals(f.mTag)) return f;
        for (FragmentTransaction t : mPending) for (Object[] op : t.mOps) if ("add".equals(op[0]) && tag.equals(op[3])) return (Fragment) op[1];
        return null;
    }
    public List<Fragment> getFragments() { return new ArrayList<Fragment>(mAdded); }
    public int getBackStackEntryCount() { return mBack.size(); }
    public BackStackEntry getBackStackEntryAt(final int i) { return new BackStackEntry() { public int getId() { return i; } public String getName() { return null; } }; }
    public boolean popBackStackImmediate() { if (mBack.isEmpty()) return false; List<Fragment> prev = mBack.remove(mBack.size() - 1); for (Fragment f : new ArrayList<Fragment>(mAdded)) remove(f); for (Fragment f : prev) add(f, f.mContainerId, f.mTag); for (OnBackStackChangedListener l : mListeners) l.onBackStackChanged(); return true; }
    public void popBackStack() { Droid.be.post(new Runnable() { public void run() { popBackStackImmediate(); } }, 0); }
    public void popBackStack(String name, int flags) { popBackStack(); }
    public void addOnBackStackChangedListener(OnBackStackChangedListener l) { mListeners.add(l); }
    public void removeOnBackStackChangedListener(OnBackStackChangedListener l) { mListeners.remove(l); }
    public Fragment.SavedState saveFragmentInstanceState(Fragment f) { return null; }
    public void putFragment(Bundle b, String k, Fragment f) {}
    public Fragment getFragment(Bundle b, String k) { return null; }
    public boolean isDestroyed() { return mActivity.isDestroyed(); }

    void add(final Fragment f, int containerId, String tag) {
        f.mActivity = mActivity; f.mContainerId = containerId; f.mTag = tag; f.mAdded = true; f.mRemoving = false;
        mAdded.add(f);
        f.onAttach((android.content.Context) mActivity); f.onAttach(mActivity);
        mActivity.onAttachFragment(f);
        f.onCreate(f.mArguments == null ? null : null);
        ViewGroup container = containerId == 0 ? null : (ViewGroup) mActivity.findViewById(containerId);
        View v = f.onCreateView(mActivity.getLayoutInflater(), container, null);
        f.mView = v;
        if (v != null && container != null) { if (v.getParent() != null) ((ViewGroup) v.getParent()).removeView(v); container.addView(v); }
        if (v != null) f.onViewCreated(v, null);
        f.onActivityCreated(null); f.onViewStateRestored(null);
        f.onStart(); f.onResume(); f.mResumed = true;
    }
    void remove(Fragment f) {
        if (!mAdded.remove(f)) return;
        f.mRemoving = true;
        if (f.mResumed) { f.onPause(); f.mResumed = false; }
        f.onStop();
        if (f.mView != null && f.mView.getParent() instanceof ViewGroup) ((ViewGroup) f.mView.getParent()).removeView(f.mView);
        f.onDestroyView(); f.onDestroy(); f.onDetach();
        f.mAdded = false; f.mView = null;
    }
}
