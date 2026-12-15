package android.app;

import java.util.*;
import lab.droid.Droid;

public class FragmentTransaction {
    public static final int TRANSIT_NONE = 0, TRANSIT_FRAGMENT_OPEN = 4097, TRANSIT_FRAGMENT_CLOSE = 8194, TRANSIT_FRAGMENT_FADE = 4099;
    private final FragmentManager mFm;
    private final List<Object[]> mOps = new ArrayList<Object[]>();
    private boolean mBack;
    FragmentTransaction(FragmentManager fm) { mFm = fm; }
    public FragmentTransaction add(Fragment f, String tag) { mOps.add(new Object[]{"add", f, 0, tag}); return this; }
    public FragmentTransaction add(int id, Fragment f) { return add(id, f, null); }
    public FragmentTransaction add(int id, Fragment f, String tag) { mOps.add(new Object[]{"add", f, id, tag}); return this; }
    public FragmentTransaction replace(int id, Fragment f) { return replace(id, f, null); }
    public FragmentTransaction replace(int id, Fragment f, String tag) { mOps.add(new Object[]{"replace", f, id, tag}); return this; }
    public FragmentTransaction remove(Fragment f) { mOps.add(new Object[]{"remove", f, 0, null}); return this; }
    public FragmentTransaction hide(Fragment f) { mOps.add(new Object[]{"hide", f, 0, null}); return this; }
    public FragmentTransaction show(Fragment f) { mOps.add(new Object[]{"show", f, 0, null}); return this; }
    public FragmentTransaction detach(Fragment f) { return remove(f); }
    public FragmentTransaction attach(Fragment f) { return add(f.mContainerId, f, f.mTag); }
    public FragmentTransaction addToBackStack(String name) { mBack = true; return this; }
    public FragmentTransaction disallowAddToBackStack() { return this; }
    public FragmentTransaction setTransition(int t) { return this; }
    public FragmentTransaction setCustomAnimations(int a, int b) { return this; }
    public FragmentTransaction setCustomAnimations(int a, int b, int c, int d) { return this; }
    public FragmentTransaction setReorderingAllowed(boolean r) { return this; }
    public FragmentTransaction setBreadCrumbTitle(CharSequence t) { return this; }
    public boolean isEmpty() { return mOps.isEmpty(); }
    /** as Android, a commit runs soon on the main thread, or at once when the app calls executePendingTransactions */
    public int commit() { mFm.mPending.add(this); Droid.be.post(new Runnable() { public void run() { if (mFm.mPending.remove(FragmentTransaction.this)) run1(); } }, 0); return 0; }
    public int commitAllowingStateLoss() { return commit(); }
    public void commitNow() { run1(); }
    public void commitNowAllowingStateLoss() { run1(); }
    void run1() {
        if (mBack) mFm.mBack.add(new ArrayList<Fragment>(mFm.mAdded));
        for (final Object[] op : mOps) Droid.guard("fragment " + op[0], new Runnable() { public void run() {
            Fragment f = (Fragment) op[1]; int id = (Integer) op[2]; String tag = (String) op[3];
            if (op[0].equals("add")) mFm.add(f, id, tag);
            else if (op[0].equals("replace")) { for (Fragment o : new ArrayList<Fragment>(mFm.mAdded)) if (o.mContainerId == id) mFm.remove(o); mFm.add(f, id, tag); }
            else if (op[0].equals("remove")) mFm.remove(f);
            else if (op[0].equals("hide")) { f.mHidden = true; if (f.mView != null) f.mView.setVisibility(android.view.View.GONE); f.onHiddenChanged(true); }
            else if (op[0].equals("show")) { f.mHidden = false; if (f.mView != null) f.mView.setVisibility(android.view.View.VISIBLE); f.onHiddenChanged(false); }
        }});
        if (mBack) for (FragmentManager.OnBackStackChangedListener l : mFm.mListeners) l.onBackStackChanged();
    }
}
